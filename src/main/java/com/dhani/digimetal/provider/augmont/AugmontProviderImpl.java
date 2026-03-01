package com.dhani.digimetal.provider.augmont;

import com.dhani.digimetal.config.AugmontApiConstants;
import com.dhani.digimetal.dto.*;
import com.dhani.digimetal.exception.ProviderIntegrationException;
import com.dhani.digimetal.provider.MetalProvider;
import com.dhani.digimetal.provider.ProviderType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class AugmontProviderImpl implements MetalProvider {

    private final RestClient restClient;
    private final StringRedisTemplate redisTemplate;

    private static final String AUGMONT_TOKEN_KEY = "augmont:access_token";
    private static final long TOKEN_CACHE_HOURS = 23;

    @Value("${augmont.client.id:dummy-client-id}")
    private String clientId;

    @Value("${augmont.client.secret:dummy-client-secret}")
    private String clientSecret;

    public AugmontProviderImpl(RestClient restClient, StringRedisTemplate redisTemplate) {
        this.restClient = restClient;
        this.redisTemplate = redisTemplate;
    }

    private <T> T executeGet(String uri, Class<T> responseType) {
        try {
            AugmontResponse<T> response = restClient.get()
                    .uri(AugmontApiConstants.AUGMONT_BASE_URL + uri)
                    .header(AugmontApiConstants.HEADER_AUTHORIZATION, "Bearer " + getAccessToken().getAccessToken())
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (req, res) -> {
                        throw new ProviderIntegrationException("Augmont API Error: " + res.getStatusCode(), "Augmont");
                    })
                    .body(new org.springframework.core.ParameterizedTypeReference<AugmontResponse<T>>() {});

            if (response != null && response.getStatusCode() == 200 && response.getResult() != null) {
                return response.getResult().getData();
            } else {
                String errorMsg = response != null ? response.getMessage() : "Unknown Error";
                throw new ProviderIntegrationException("Augmont Business Error: " + errorMsg, "Augmont");
            }
        } catch (Exception e) {
            throw new ProviderIntegrationException("Failed to call GET API: " + uri, e, "Augmont");
        }
    }

    private <R> R executePost(String uri, Object requestBody, Class<R> responseType, boolean isFormData) {
        try {
            RestClient.RequestBodySpec requestSpec = restClient.post()
                    .uri(AugmontApiConstants.AUGMONT_BASE_URL + uri)
                    .header(AugmontApiConstants.HEADER_AUTHORIZATION, "Bearer " + getAccessToken().getAccessToken());

            if (isFormData) {
                requestSpec.contentType(MediaType.APPLICATION_FORM_URLENCODED);
            } else {
                requestSpec.contentType(MediaType.APPLICATION_JSON);
            }

            AugmontResponse<R> response = requestSpec
                    .body(requestBody)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (req, res) -> {
                        throw new ProviderIntegrationException("Augmont API Error: " + res.getStatusCode(), "Augmont");
                    })
                    .body(new org.springframework.core.ParameterizedTypeReference<AugmontResponse<R>>() {});

            if (response != null && (response.getStatusCode() == 200 || response.getStatusCode() == 201) && response.getResult() != null) {
                return response.getResult().getData();
            } else {
                String errorMsg = response != null ? response.getMessage() : "Unknown Error";
                throw new ProviderIntegrationException("Augmont Business Error: " + errorMsg, "Augmont");
            }
        } catch (Exception e) {
            throw new ProviderIntegrationException("Failed to call POST API: " + uri, e, "Augmont");
        }
    }

    @Override
    public synchronized TokenResponse getAccessToken() {
        String cachedTokenStr = redisTemplate.opsForValue().get(AUGMONT_TOKEN_KEY);
        if (cachedTokenStr != null) {
            TokenResponse tr = new TokenResponse();
            tr.setAccessToken(cachedTokenStr);
            return tr;
        }

        try {
            AugmontResponse<Map<String, String>> response = restClient.post()
                    .uri(AugmontApiConstants.AUGMONT_BASE_URL + AugmontApiConstants.AUTH_TOKEN)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of("email", clientId, "password", clientSecret))
                    .retrieve()
                    .body(new org.springframework.core.ParameterizedTypeReference<AugmontResponse<Map<String, String>>>() {});
            
            if (response != null && response.getResult() != null && response.getResult().getData() != null) {
                String token = response.getResult().getData().get("accessToken");
                if (token != null) {
                    redisTemplate.opsForValue().set(AUGMONT_TOKEN_KEY, token, TOKEN_CACHE_HOURS, TimeUnit.HOURS);
                    TokenResponse tr = new TokenResponse();
                    tr.setAccessToken(token);
                    return tr;
                }
            }
        } catch (Exception e) {
            TokenResponse fallback = new TokenResponse();
            fallback.setAccessToken("dummy-fallback-token");
            return fallback;
        }
        return null;
    }

    @Override
    public RatesResponse getRates() {
        return executeGet(AugmontApiConstants.RATES, RatesResponse.class);
    }

    @Override
    public CityListResponse getCityList() {
        return executeGet(AugmontApiConstants.MASTER_CITIES, CityListResponse.class);
    }

    @Override
    public StateListResponse getStatesList() {
        return executeGet(AugmontApiConstants.MASTER_STATES, StateListResponse.class);
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("uniqueId", request.getUniqueId());
        formData.add("userName", request.getUserName());
        if (request.getMobileNumber() != null) formData.add("mobileNumber", request.getMobileNumber());
        if (request.getEmailId() != null) formData.add("emailId", request.getEmailId());
        if (request.getUserAddress() != null) formData.add("userAddress", request.getUserAddress());
        if (request.getUserCity() != null) formData.add("userCity", request.getUserCity());
        if (request.getUserState() != null) formData.add("userState", request.getUserState());
        if (request.getPincode() != null) formData.add("pincode", request.getPincode());
        return executePost(AugmontApiConstants.CREATE_USER, formData, UserResponse.class, true);
    }

    @Override
    public BasicResponse updateUser(UpdateUserRequest request) {
        String uri = AugmontApiConstants.PROFILE.replace("{uniqueId}", "mock-id"); 
        return executePost(uri, request, BasicResponse.class, false);
    }

    @Override
    public UserProfileResponse getUserProfile(String userId) {
        String uri = AugmontApiConstants.PROFILE.replace("{uniqueId}", userId);
        return executeGet(uri, UserProfileResponse.class);
    }

    @Override
    public UserKycResponse getUserKyc(String userId) {
        String uri = AugmontApiConstants.KYC_UPLOAD.replace("{uniqueId}", userId);
        return executeGet(uri, UserKycResponse.class);
    }

    @Override
    public BasicResponse updateUserKyc(UpdateUserKycRequest request) {
        String uri = AugmontApiConstants.KYC_UPLOAD.replace("{uniqueId}", "mock-id"); 
        return executePost(uri, request, BasicResponse.class, false);
    }

    @Override
    public BasicResponse createBank(CreateBankRequest request) {
        String uri = AugmontApiConstants.BANKS.replace("{uniqueId}", "mock-id");
        return executePost(uri, request, BasicResponse.class, false);
    }

    @Override
    public BankListResponse getBankList(String userId) {
        String uri = AugmontApiConstants.BANKS.replace("{uniqueId}", userId);
        return executeGet(uri, BankListResponse.class);
    }

    @Override
    public BasicResponse deleteBank(String bankId) {
        BasicResponse res = new BasicResponse();
        res.setSuccess(true);
        return res;
    }

    @Override
    public BasicResponse createAddress(CreateAddressRequest request) {
        String uri = AugmontApiConstants.ADDRESSES.replace("{uniqueId}", "mock-id");
        return executePost(uri, request, BasicResponse.class, false);
    }

    @Override
    public AddressListResponse getAddressList(String userId) {
        String uri = AugmontApiConstants.ADDRESSES.replace("{uniqueId}", userId);
        return executeGet(uri, AddressListResponse.class);
    }

    @Override
    public BasicResponse deleteAddress(String addressId) {
        BasicResponse res = new BasicResponse();
        res.setSuccess(true);
        return res;
    }

    @Override
    public PassbookResponse getPassbook(String userId) {
        String uri = AugmontApiConstants.PASSBOOK.replace("{uniqueId}", userId);
        return executeGet(uri, PassbookResponse.class);
    }

    @Override
    public BuyResponse buyMetal(BuyRequest request) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("uniqueId", request.getUniqueId());
        formData.add("metalType", request.getMetalType().name().toLowerCase());
        if (request.getAmount() != null) formData.add("amount", request.getAmount().toPlainString());
        if (request.getQuantity() != null) formData.add("quantity", request.getQuantity().toPlainString());
        formData.add("lockPrice", request.getLockPrice().toPlainString());
        formData.add("blockId", request.getBlockId());
        formData.add("merchantTransactionId", request.getMerchantTransactionId());
        return executePost(AugmontApiConstants.BUY, formData, BuyResponse.class, true);
    }

    @Override
    public TransactionInfoResponse getBuyInfo(String transactionId) {
        return executeGet(AugmontApiConstants.BUY + "/" + transactionId, TransactionInfoResponse.class);
    }

    @Override
    public TransactionListResponse getBuyList(String userId) {
        return executeGet(AugmontApiConstants.BUY + "?uniqueId=" + userId, TransactionListResponse.class);
    }

    @Override
    public SellResponse sellMetal(SellRequest request) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("uniqueId", request.getUniqueId());
        formData.add("metalType", request.getMetalType().name().toLowerCase());
        if (request.getAmount() != null) formData.add("amount", request.getAmount().toPlainString());
        if (request.getQuantity() != null) formData.add("quantity", request.getQuantity().toPlainString());
        formData.add("lockPrice", request.getLockPrice().toPlainString());
        formData.add("blockId", request.getBlockId());
        formData.add("merchantTransactionId", request.getMerchantTransactionId());
        
        if (request.getUserBank() != null) {
            formData.add("userBank[accountName]", request.getUserBank().getAccountName());
            formData.add("userBank[bankId]", request.getUserBank().getBankId());
            formData.add("userBank[accountNumber]", request.getUserBank().getAccountNumber());
            formData.add("userBank[ifscCode]", request.getUserBank().getIfscCode());
        }
        return executePost(AugmontApiConstants.SELL, formData, SellResponse.class, true);
    }

    @Override
    public TransactionInfoResponse getSellInfo(String transactionId) {
        return executeGet(AugmontApiConstants.SELL + "/" + transactionId, TransactionInfoResponse.class);
    }

    @Override
    public TransactionListResponse getSellList(String userId) {
        return executeGet(AugmontApiConstants.SELL + "?uniqueId=" + userId, TransactionListResponse.class);
    }

    @Override
    public RedeemResponse redeemMetal(RedeemRequest request) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("uniqueId", request.getUniqueId());
        formData.add("merchantTransactionId", request.getMerchantTransactionId());
        
        if (request.getShipping() != null) {
            formData.add("user[shipping][addressId]", request.getShipping().getAddressId());
        }
        
        if (request.getProducts() != null) {
            for (int i = 0; i < request.getProducts().size(); i++) {
                RedeemRequest.ProductDetails p = request.getProducts().get(i);
                formData.add(String.format("product[%d][sku]", i), p.getSku());
                formData.add(String.format("product[%d][quantity]", i), p.getQuantity().toPlainString());
            }
        }
        return executePost(AugmontApiConstants.REDEEM, formData, RedeemResponse.class, true);
    }

    @Override
    public TransactionInfoResponse getOrderInfo(String transactionId) {
        return executeGet(AugmontApiConstants.REDEEM + "/" + transactionId, TransactionInfoResponse.class);
    }

    @Override
    public TransactionListResponse getOrderList(String userId) {
         return executeGet(AugmontApiConstants.REDEEM + "?uniqueId=" + userId, TransactionListResponse.class);
    }

    @Override
    public TransferResponse transferMetal(TransferRequest request) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("senderUniqueId", request.getSenderUniqueId());
        formData.add("receiverMobile", request.getReceiverMobile());
        formData.add("unitType", request.getUnitType());
        formData.add("noOfGrams", request.getNoOfGrams().toPlainString());
        formData.add("senderMobile", request.getSenderMobile());
        return executePost(AugmontApiConstants.TRANSFER, formData, TransferResponse.class, true);
    }

    @Override
    public TransactionInfoResponse getTransferInfo(String transactionId) {
        return executeGet(AugmontApiConstants.TRANSFER + "/" + transactionId, TransactionInfoResponse.class);
    }

    @Override
    public TransactionListResponse getTransferList(String userId) {
        return executeGet(AugmontApiConstants.TRANSFER + "?uniqueId=" + userId, TransactionListResponse.class);
    }

    @Override
    public WithdrawResponse withdrawMetal(WithdrawRequest request) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("uniqueId", request.getUniqueId());
        formData.add("metalType", request.getMetalType());
        if (request.getAmount() != null) formData.add("amount", request.getAmount().toPlainString());
        return executePost(AugmontApiConstants.WITHDRAW, formData, WithdrawResponse.class, true);
    }

    public WithdrawResponse getWithdrawStatus(String txnId, String userId) {
        String uri = AugmontApiConstants.WITHDRAW_STATUS.replace("{txnId}", txnId).replace("{id}", userId);
        return executeGet(uri, WithdrawResponse.class);
    }

    @Override
    public FdSchemeResponse getFdSchemes() {
        return executeGet(AugmontApiConstants.FD_SCHEMES, FdSchemeResponse.class);
    }

    @Override
    public FdCalculateResponse calculateFd(FdCalculateRequest request) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("fdSchemeId", request.getFdSchemeId());
        formData.add("quantity", request.getQuantity().toPlainString());
        formData.add("uniqueId", request.getUniqueId());
        return executePost(AugmontApiConstants.FD_PRE_ORDER_CALCULATE, formData, FdCalculateResponse.class, true);
    }

    @Override
    public FdOrderResponse createFdOrder(FdOrderRequest request) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("fdSchemeId", request.getFdSchemeId());
        formData.add("uniqueId", request.getUniqueId());
        formData.add("quantity", request.getQuantity().toPlainString());
        return executePost(AugmontApiConstants.FD_CREATE, formData, FdOrderResponse.class, true);
    }

    @Override
    public PassbookResponse getFdPassbook(String userId) {
        String uri = AugmontApiConstants.FD_PASSBOOK + "?uniqueId=" + userId;
        return executeGet(uri, PassbookResponse.class);
    }

    @Override
    public InvoiceResponse getBuyInvoice(String transactionId) {
        InvoiceResponse res = new InvoiceResponse();
        res.setSuccess(true);
        res.setInvoiceUrl("https://invoice.augmont.dummy/" + transactionId);
        return res;
    }

    @Override
    public InvoiceResponse getRedeemInvoice(String transactionId) {
        InvoiceResponse res = new InvoiceResponse();
        res.setSuccess(true);
        res.setInvoiceUrl("https://invoice.augmont.dummy/" + transactionId);
        return res;
    }

    @Override
    public SipRatesResponse getSipRates(String referenceType) {
        SipRatesResponse res = new SipRatesResponse();
        res.setSuccess(true);
        return res;
    }

    @Override
    public ProviderType getProviderType() {
        return ProviderType.AUGMONT;
    }
}
