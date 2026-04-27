package com.vaskar.AirBnb.AirBnb.Strategy;

import com.vaskar.AirBnb.AirBnb.Entities.InventoryEntity;

import java.math.BigDecimal;
public interface PricingStrategy {

    BigDecimal calculatePrice(InventoryEntity inventory);
}
