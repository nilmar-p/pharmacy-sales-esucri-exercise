package service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import model.Medicine;
import model.Sale;

public class SaleService {

    public static BigDecimal calculateSaleTotal(BigDecimal medicinePrice, int medicineAmount) {
        return medicinePrice
                .multiply(BigDecimal.valueOf(medicineAmount))
                .setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal calculateSaleTotalFinal(BigDecimal medicinePrice, int medicineAmount, BigDecimal discountPercentage) {
        BigDecimal value = medicinePrice.multiply(BigDecimal.valueOf(medicineAmount));

        BigDecimal discount = value.multiply(
                discountPercentage.divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)
        );

        BigDecimal result = value.subtract(discount);

        return result.setScale(2, RoundingMode.HALF_UP);
    }

    public static Medicine updateMedicineFromSale(Sale sale) {
        Medicine m = sale.getItem();
        int newAmount = m.getAmount() - sale.getAmount();

        if (newAmount >= 0) {
            m.setAmount(newAmount);
        } else {
            return null;
        }

        return m;
    }

}
