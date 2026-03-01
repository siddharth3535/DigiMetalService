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
@RequestMapping("/api/v1/digimetal/users")
@Tag(name = "User Management", description = "Endpoints for user profiling, KYC, banks, and addresses.")
public class UserController {

    private final DigitalMetalService digitalMetalService;

    @Autowired
    public UserController(DigitalMetalService digitalMetalService) {
        this.digitalMetalService = digitalMetalService;
    }

    // --- Core User ---

    @PostMapping("/create")
    @Operation(summary = "Create User", description = "Registers a new user with the metal provider.")
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {
        return ResponseEntity.ok(digitalMetalService.createUser(request));
    }

    @PostMapping("/update")
    public ResponseEntity<BasicResponse> updateUser(@RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok(digitalMetalService.updateUser(request));
    }

    @GetMapping("/{userId}/profile")
    public ResponseEntity<UserProfileResponse> getUserProfile(@PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getUserProfile(userId));
    }

    // --- KYC ---

    @GetMapping("/{userId}/kyc")
    public ResponseEntity<UserKycResponse> getUserKyc(@PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getUserKyc(userId));
    }

    @PostMapping("/kyc/update")
    public ResponseEntity<BasicResponse> updateUserKyc(@RequestBody UpdateUserKycRequest request) {
        return ResponseEntity.ok(digitalMetalService.updateUserKyc(request));
    }

    // --- Bank ---

    @PostMapping("/bank/create")
    public ResponseEntity<BasicResponse> createBank(@RequestBody CreateBankRequest request) {
        return ResponseEntity.ok(digitalMetalService.createBank(request));
    }

    @GetMapping("/{userId}/bank")
    public ResponseEntity<BankListResponse> getBankList(@PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getBankList(userId));
    }

    @DeleteMapping("/bank/{bankId}")
    public ResponseEntity<BasicResponse> deleteBank(@PathVariable String bankId) {
        return ResponseEntity.ok(digitalMetalService.deleteBank(bankId));
    }

    // --- Address ---

    @PostMapping("/address/create")
    public ResponseEntity<BasicResponse> createAddress(@RequestBody CreateAddressRequest request) {
        return ResponseEntity.ok(digitalMetalService.createAddress(request));
    }

    @GetMapping("/{userId}/address")
    public ResponseEntity<AddressListResponse> getAddressList(@PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getAddressList(userId));
    }

    @DeleteMapping("/address/{addressId}")
    public ResponseEntity<BasicResponse> deleteAddress(@PathVariable String addressId) {
        return ResponseEntity.ok(digitalMetalService.deleteAddress(addressId));
    }

    // --- Passbook ---

    @GetMapping("/{userId}/passbook")
    public ResponseEntity<PassbookResponse> getPassbook(@PathVariable String userId) {
        return ResponseEntity.ok(digitalMetalService.getPassbook(userId));
    }
}
