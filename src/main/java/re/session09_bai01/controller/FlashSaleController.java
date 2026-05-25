package re.session09_bai01.controller;

import org.springframework.web.bind.annotation.*;
import re.session09_bai01.service.FlashSaleService;

@RestController
@RequestMapping("/flashsale")
public class FlashSaleController {

    private final FlashSaleService flashSaleService;

    public FlashSaleController(FlashSaleService flashSaleService) {
        this.flashSaleService = flashSaleService;
    }

    @PostMapping("/apply")
    public String applyDiscount(@RequestParam String userId,
                                @RequestParam String code) {
        return flashSaleService.applyDiscount(userId, code);
    }
}

