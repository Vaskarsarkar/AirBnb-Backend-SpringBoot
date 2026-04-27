package com.vaskar.AirBnb.AirBnb.Strategy;

import com.vaskar.AirBnb.AirBnb.Entities.InventoryEntity;

import java.math.BigDecimal;

public class BasePricingStrategy implements PricingStrategy{
    @Override
    public BigDecimal calculatePrice(InventoryEntity inventory) {
        return inventory.getRoom().getBasePrice();
    }
}
