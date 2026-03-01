package com.dhani.digimetal.provider;

import com.dhani.digimetal.dto.*;

public interface MetalProvider {
    
    /**
     * Initializes or fetches auth token for the provider
     */
    TokenResponse getAccessToken();

    // ==========================================
    // Master Data
    // ==========================================
    RatesResponse getRates();
    CityListResponse getCityList();
    StateListResponse getStatesList();

    // ==========================================
    // User Profile, KYC, Bank, Address
    // ==========================================
    UserResponse createUser(UserRequest request);
    BasicResponse updateUser(UpdateUserRequest request);
    UserProfileResponse getUserProfile(String userId);

    UserKycResponse getUserKyc(String userId);
    BasicResponse updateUserKyc(UpdateUserKycRequest request);

    BasicResponse createBank(CreateBankRequest request);
    BankListResponse getBankList(String userId);
    BasicResponse deleteBank(String bankId);

    BasicResponse createAddress(CreateAddressRequest request);
    AddressListResponse getAddressList(String userId);
    BasicResponse deleteAddress(String addressId);

    // ==========================================
    // Passbook
    // ==========================================
    PassbookResponse getPassbook(String userId);

    // ==========================================
    // Transactions
    // ==========================================
    BuyResponse buyMetal(BuyRequest request);
    TransactionInfoResponse getBuyInfo(String transactionId);
    TransactionListResponse getBuyList(String userId);

    SellResponse sellMetal(SellRequest request);
    TransactionInfoResponse getSellInfo(String transactionId);
    TransactionListResponse getSellList(String userId);

    RedeemResponse redeemMetal(RedeemRequest request);
    TransactionInfoResponse getOrderInfo(String transactionId);
    TransactionListResponse getOrderList(String userId);

    TransferResponse transferMetal(TransferRequest request);
    TransactionInfoResponse getTransferInfo(String transactionId);
    TransactionListResponse getTransferList(String userId);

    WithdrawResponse withdrawMetal(WithdrawRequest request);
    WithdrawResponse getWithdrawStatus(String txnId, String userId);

    // ==========================================
    // FD (Fixed Deposit)
    // ==========================================
    FdSchemeResponse getFdSchemes();
    FdCalculateResponse calculateFd(FdCalculateRequest request);
    FdOrderResponse createFdOrder(FdOrderRequest request);
    PassbookResponse getFdPassbook(String userId);

    // ==========================================
    // Invoice
    // ==========================================
    InvoiceResponse getBuyInvoice(String transactionId);
    InvoiceResponse getRedeemInvoice(String transactionId);

    // ==========================================
    // SIP
    // ==========================================
    SipRatesResponse getSipRates(String referenceType);

    /**
     * Identifies the provider implementing this interface
     */
    ProviderType getProviderType();
}
