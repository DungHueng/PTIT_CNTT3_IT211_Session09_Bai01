package re.session09_bai01.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FlashSaleService {

    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public String applyDiscount(String userId, String code) {
        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);

        try {
            if ("FAIL".equalsIgnoreCase(code)) {
                throw new RuntimeException("Mã giảm giá không hợp lệ!");
            }
            logger.info("Thành công! Mã: {} cho user: {}", code, userId);
            return "Áp dụng thành công cho user " + userId;
        } catch (Exception e) {
            logger.error("Lỗi khi áp dụng mã: {} cho user: {}", code, userId, e);
            return "Áp dụng thất bại cho user " + userId;
        }
    }
}

