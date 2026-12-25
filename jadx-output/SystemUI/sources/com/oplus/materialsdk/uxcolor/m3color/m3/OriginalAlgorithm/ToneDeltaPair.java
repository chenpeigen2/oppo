package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ToneDeltaPair {
    public final DynamicColor roleA;
    public final DynamicColor roleB;

    public ToneDeltaPair(DynamicColor dynamicColor, DynamicColor dynamicColor2) {
        this.roleA = dynamicColor;
        this.roleB = dynamicColor2;
    }

    public double getDelta() {
        return 15.0d;
    }

    public TonePolarity getPolarity() {
        return TonePolarity.NEARER;
    }

    public DynamicColor getRoleA() {
        return this.roleA;
    }

    public DynamicColor getRoleB() {
        return this.roleB;
    }

    public boolean getStayTogether() {
        return false;
    }
}
