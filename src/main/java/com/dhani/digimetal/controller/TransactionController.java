package com.dhani.digimetal.controller;

import com.dhani.digimetal.dto.*;
import com.dhani.digimetal.service.DigitalMetalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/digimetal/transactions")
@RequiredArgsConstructor
@Tag(name = "Transactions", description = "Endpoints for buying, selling, redeeming, and transferring metal.")
public class TransactionController {

    private final DigitalMetalService digitalMetalService;

    // The @RequiredArgsConstructor annotation from Lombok will generate this constructor automatically.
    // @Autowired
    // public TransactionController(DigitalMetalService digitalMetalService) {
    //     this.digitalMetalService = digitalMetalService;
    // }

    // --- BUY ---
    @PostMapping("/buy")
    @Operation(summary = "Buy Metal", description = "Executes a purchase of digital gold or silver.")
    public BuyResponse buyMetal(@RequestBody BuyRequest request) {
        return digitalMetalService.buyMetal(request);
    }

    @GetMapping("/buy/{transactionId}")
    @Operation(summary = "Get Buy Transaction Info", description = "Retrieves details of a specific buy transaction.")
    public ResponseEntity<TransactionInfoResponse> getBuyInfo(@PathVariable String transactionId) {
        return ResponseEntity.ok(digitalMetalService.getBuyInfo(transactionId));
    }

    @GetMapping("/buy/user/{userId}")
    public ResponseEntity<TransactionListResponse> getBuyList(@PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getBuyList(userId));
    }

    // --- SELL ---
    @PostMapping("/sell")
    public ResponseEntity<SellResponse> sellMetal(@RequestBody SellRequest request) {
        return ResponseEntity.ok(digitalMetalService.sellMetal(request));
    }

    @GetMapping("/sell/{transactionId}")
    public ResponseEntity<TransactionInfoResponse> getSellInfo(@PathVariable String transactionId) {
        return ResponseEntity.ok(digitalMetalService.getSellInfo(transactionId));
    }

    @GetMapping("/sell/user/{userId}")
    public ResponseEntity<TransactionListResponse> getSellList(@PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getSellList(userId));
    }

    // --- REDEEM ---
    @PostMapping("/redeem")
    public ResponseEntity<RedeemResponse> redeemMetal(@RequestBody RedeemRequest request) {
        return ResponseEntity.ok(digitalMetalService.redeemMetal(request));
    }

    @GetMapping("/redeem/{transactionId}")
    public ResponseEntity<TransactionInfoResponse> getOrderInfo(@PathVariable String transactionId) {
        return ResponseEntity.ok(digitalMetalService.getOrderInfo(transactionId));
    }

    @GetMapping("/redeem/user/{userId}")
    public ResponseEntity<TransactionListResponse> getOrderList(@PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getOrderList(userId));
    }

    // --- TRANSFER ---
    @PostMapping("/transfer")
    public ResponseEntity<TransferResponse> transferMetal(@RequestBody TransferRequest request) {
        return ResponseEntity.ok(digitalMetalService.transferMetal(request));
    }

    @GetMapping("/transfer/{transactionId}")
    public ResponseEntity<TransactionInfoResponse> getTransferInfo(@PathVariable String transactionId) {
        return ResponseEntity.ok(digitalMetalService.getTransferInfo(transactionId));
    }

    @GetMapping("/transfer/user/{userId}")
    public ResponseEntity<TransactionListResponse> getTransferList(@PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getTransferList(userId));
    }

    // --- WITHDRAW ---
    @PostMapping("/withdraw")
    public ResponseEntity<WithdrawResponse> withdrawMetal(@RequestBody WithdrawRequest request) {
        return ResponseEntity.ok(digitalMetalService.withdrawMetal(request));
    }

    @GetMapping("/withdraw/{transactionId}/user/{userId}")
    @Operation(summary = "Get Withdraw Status", description = "Retrieves the status of a withdraw transaction from Augmont.")
    public ResponseEntity<WithdrawResponse> getWithdrawStatus(@PathVariable String transactionId, @PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getWithdrawStatus(transactionId, userId));
    }

    // --- FD (Fixed Deposit) ---
    @GetMapping("/fd/schemes")
    @Operation(summary = "Get FD Schemes", description = "Retrieves available gold/silver FD schemes.")
    public ResponseEntity<FdSchemeResponse> getFdSchemes() {
        return ResponseEntity.ok(digitalMetalService.getFdSchemes());
    }

    @PostMapping("/fd/calculate")
    @Operation(summary = "Calculate FD Interest", description = "Calculates interest and maturity for an FD.")
    public ResponseEntity<FdCalculateResponse> calculateFd(@RequestBody FdCalculateRequest request) {
        return ResponseEntity.ok(digitalMetalService.calculateFd(request));
    }

    @PostMapping("/fd/order")
    @Operation(summary = "Create FD Order", description = "Creates a new gold/silver FD.")
    public ResponseEntity<FdOrderResponse> createFdOrder(@RequestBody FdOrderRequest request) {
        return ResponseEntity.ok(digitalMetalService.createFdOrder(request));
    }

    @GetMapping("/fd/passbook/{userId}")
    @Operation(summary = "Get FD Passbook", description = "Retrieves the FD passbook for a user.")
    public ResponseEntity<PassbookResponse> getFdPassbook(@PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getFdPassbook(userId));
    }
}
