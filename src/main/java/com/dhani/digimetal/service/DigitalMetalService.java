package com.dhani.digimetal.service;

import com.dhani.digimetal.dto.*;
import com.dhani.digimetal.factory.MetalProviderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DigitalMetalService {

    private final MetalProviderFactory providerFactory;

    @Autowired
    public DigitalMetalService(MetalProviderFactory providerFactory) {
        this.providerFactory = providerFactory;
    }

    public TokenResponse getAccessToken() {
        return providerFactory.getDefaultProvider().getAccessToken();
    }

    // ==========================================
    // Master Data
    // ==========================================
    public RatesResponse getRates() {
        return providerFactory.getDefaultProvider().getRates();
    }
    public CityListResponse getCityList() {
        return providerFactory.getDefaultProvider().getCityList();
    }
    public StateListResponse getStatesList() {
        return providerFactory.getDefaultProvider().getStatesList();
    }

    // ==========================================
    // User Profile, KYC, Bank, Address
    // ==========================================
    public UserResponse createUser(UserRequest request) {
        return providerFactory.getDefaultProvider().createUser(request);
    }
    public BasicResponse updateUser(UpdateUserRequest request) {
        return providerFactory.getDefaultProvider().updateUser(request);
    }
    public UserProfileResponse getUserProfile(String userId) {
        return providerFactory.getDefaultProvider().getUserProfile(userId);
    }
    public UserKycResponse getUserKyc(String userId) {
        return providerFactory.getDefaultProvider().getUserKyc(userId);
    }
    public BasicResponse updateUserKyc(UpdateUserKycRequest request) {
        return providerFactory.getDefaultProvider().updateUserKyc(request);
    }
    public BasicResponse createBank(CreateBankRequest request) {
        return providerFactory.getDefaultProvider().createBank(request);
    }
    public BankListResponse getBankList(String userId) {
        return providerFactory.getDefaultProvider().getBankList(userId);
    }
    public BasicResponse deleteBank(String bankId) {
        return providerFactory.getDefaultProvider().deleteBank(bankId);
    }
    public BasicResponse createAddress(CreateAddressRequest request) {
        return providerFactory.getDefaultProvider().createAddress(request);
    }
    public AddressListResponse getAddressList(String userId) {
        return providerFactory.getDefaultProvider().getAddressList(userId);
    }
    public BasicResponse deleteAddress(String addressId) {
        return providerFactory.getDefaultProvider().deleteAddress(addressId);
    }

    // ==========================================
    // Passbook
    // ==========================================
    public PassbookResponse getPassbook(String userId) {
        return providerFactory.getDefaultProvider().getPassbook(userId);
    }

    // ==========================================
    // Transactions
    // ==========================================
    public BuyResponse buyMetal(BuyRequest request) {
        return providerFactory.getDefaultProvider().buyMetal(request);
    }
    public TransactionInfoResponse getBuyInfo(String transactionId) {
        return providerFactory.getDefaultProvider().getBuyInfo(transactionId);
    }
    public TransactionListResponse getBuyList(String userId) {
        return providerFactory.getDefaultProvider().getBuyList(userId);
    }

    public SellResponse sellMetal(SellRequest request) {
        return providerFactory.getDefaultProvider().sellMetal(request);
    }
    public TransactionInfoResponse getSellInfo(String transactionId) {
        return providerFactory.getDefaultProvider().getSellInfo(transactionId);
    }
    public TransactionListResponse getSellList(String userId) {
        return providerFactory.getDefaultProvider().getSellList(userId);
    }

    public RedeemResponse redeemMetal(RedeemRequest request) {
        return providerFactory.getDefaultProvider().redeemMetal(request);
    }
    public TransactionInfoResponse getOrderInfo(String transactionId) {
        return providerFactory.getDefaultProvider().getOrderInfo(transactionId);
    }
    public TransactionListResponse getOrderList(String userId) {
        return providerFactory.getDefaultProvider().getOrderList(userId);
    }

    public TransferResponse transferMetal(TransferRequest request) {
        return providerFactory.getDefaultProvider().transferMetal(request);
    }
    public TransactionInfoResponse getTransferInfo(String transactionId) {
        return providerFactory.getDefaultProvider().getTransferInfo(transactionId);
    }
    public TransactionListResponse getTransferList(String userId) {
        return providerFactory.getDefaultProvider().getTransferList(userId);
    }

    public WithdrawResponse withdrawMetal(WithdrawRequest request) {
        return providerFactory.getDefaultProvider().withdrawMetal(request);
    }

    public WithdrawResponse getWithdrawStatus(String txnId, String userId) {
        return providerFactory.getDefaultProvider().getWithdrawStatus(txnId, userId);
    }

    // ==========================================
    // Invoice
    // ==========================================
    public InvoiceResponse getBuyInvoice(String transactionId) {
        return providerFactory.getDefaultProvider().getBuyInvoice(transactionId);
    }
    public InvoiceResponse getRedeemInvoice(String transactionId) {
        return providerFactory.getDefaultProvider().getRedeemInvoice(transactionId);
    }

    // ==========================================
    // FD (Fixed Deposit)
    // ==========================================
    public FdSchemeResponse getFdSchemes() {
        return providerFactory.getDefaultProvider().getFdSchemes();
    }
    public FdCalculateResponse calculateFd(FdCalculateRequest request) {
        return providerFactory.getDefaultProvider().calculateFd(request);
    }
    public FdOrderResponse createFdOrder(FdOrderRequest request) {
        return providerFactory.getDefaultProvider().createFdOrder(request);
    }
    public PassbookResponse getFdPassbook(String userId) {
        return providerFactory.getDefaultProvider().getFdPassbook(userId);
    }

    // ==========================================
    // SIP
    // ==========================================
    public SipRatesResponse getSipRates(String referenceType) {
        return providerFactory.getDefaultProvider().getSipRates(referenceType);
    }
}
