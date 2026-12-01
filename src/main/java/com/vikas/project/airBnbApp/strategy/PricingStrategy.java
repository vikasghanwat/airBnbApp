package com.vikas.project.airBnbApp.strategy;


import com.vikas.project.airBnbApp.entity.Inventory;

import java.math.BigDecimal;
public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);
}
