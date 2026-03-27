package com.junseok.ridi_clone.interfaces.purchase;

import com.junseok.ridi_clone.application.purchase.PurchaseService;
import com.junseok.ridi_clone.domain.purchase.dto.PurchaseRequestDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class PurchaseController {

  private final PurchaseService purchaseService;

  @PostMapping("/purchase")
  public ResponseEntity<Void> purchase(
    @AuthenticationPrincipal UserDetails userDetails,
    @RequestBody @Valid PurchaseRequestDto purchaseRequestDto
  ) {
    purchaseService.purchase(1L, purchaseRequestDto);
    return ResponseEntity.ok().build();
  }
}
