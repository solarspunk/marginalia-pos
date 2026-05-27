package com.marginalia.model.enums;

public enum AddonType {
    REGULAR(true, 0),
    PREMIUM(false, 0.80f);

    private final boolean isFree;
    private final float addonFee;

    AddonType(boolean isFree, float addonFee) {
        this.isFree = isFree;
        this.addonFee = addonFee;
    }
}
