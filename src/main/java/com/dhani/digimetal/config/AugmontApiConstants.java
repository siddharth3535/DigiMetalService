package com.dhani.digimetal.config;

public final class AugmontApiConstants {

    private AugmontApiConstants() {
        // Private constructor to prevent instantiation
    }

    // --- Base URLs ---
    public static final String AUGMONT_BASE_URL = "https://sandbox-api.augmontgold.com"; 

    // --- Endpoints ---
    public static final String AUTH_TOKEN = "/merchant/v1/user/auth/login";
    public static final String RATES = "/merchant/v1/rates";
    public static final String MASTER_CITIES = "/merchant/v1/cities";
    public static final String MASTER_STATES = "/merchant/v1/states";
    
    public static final String CREATE_USER = "/merchant/v1/users";
    public static final String PROFILE = "/merchant/v1/users/{uniqueId}";
    public static final String KYC_UPLOAD = "/merchant/v1/users/{uniqueId}/kyc";
    
    public static final String BANKS = "/merchant/v1/users/{uniqueId}/banks";
    public static final String ADDRESSES = "/merchant/v1/users/{uniqueId}/addresses";
    
    public static final String BUY = "/merchant/v1/buy";
    public static final String SELL = "/merchant/v1/sell";
    public static final String REDEEM = "/merchant/v1/order";
    public static final String TRANSFER = "/merchant/v1/transfer/transferunits";
    public static final String WITHDRAW = "/merchant/v1/withdraw";
    public static final String WITHDRAW_STATUS = "/merchant/v1/withdraw/{txnId}/{id}";
    
    public static final String PASSBOOK = "/merchant/v1/users/{uniqueId}/passbook";

    // --- FD Endpoints ---
    public static final String FD_SCHEMES = "/merchant/v1/fd/schemes";
    public static final String FD_PRE_ORDER_CALCULATE = "/merchant/v1/fd/pre-order-calculate";
    public static final String FD_CREATE = "/merchant/v1/fd/create";
    public static final String FD_ORDER_LIST = "/merchant/v1/fd/order";
    public static final String FD_ORDER_DETAIL = "/merchant/v1/fd/{transaction_id}";
    public static final String FD_PRE_CLOSE_CALCULATE = "/merchant/v1/fd/pre-close-calculate";
    public static final String FD_ORDER_PRE_CLOSE = "/merchant/v1/fd/order-pre-close";
    public static final String FD_PASSBOOK = "/merchant/v1/fd/passbook";
    public static final String FD_TRANSACTIONS = "/merchant/v1/fd/{transaction_id}/transactions";

    // --- Headers ---
    public static final String HEADER_AUTHORIZATION = "Authorization";
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String HEADER_ACCEPT = "Accept";
}
