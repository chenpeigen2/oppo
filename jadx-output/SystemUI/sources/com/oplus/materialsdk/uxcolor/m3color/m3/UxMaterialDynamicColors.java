package com.oplus.materialsdk.uxcolor.m3color.m3;

import com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm.DynamicColor;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class UxMaterialDynamicColors {
    public DynamicColor getUxS20() {
        return getUxSn(20.0d);
    }

    public DynamicColor getUxS30() {
        return getUxSn(30.0d);
    }

    public DynamicColor getUxS40() {
        return getUxSn(40.0d);
    }

    public DynamicColor getUxS60() {
        return getUxSn(60.0d);
    }

    public DynamicColor getUxS70() {
        return getUxSn(70.0d);
    }

    public DynamicColor getUxS80() {
        return getUxSn(80.0d);
    }

    public final DynamicColor getUxSn(double d) {
        if (d < 0.0d) {
            UxMaterialDynamicColors$$ExternalSyntheticLambda0 uxMaterialDynamicColors$$ExternalSyntheticLambda0 = new UxMaterialDynamicColors$$ExternalSyntheticLambda0(6);
            UxMaterialDynamicColors$$ExternalSyntheticLambda1 uxMaterialDynamicColors$$ExternalSyntheticLambda1 = new UxMaterialDynamicColors$$ExternalSyntheticLambda1(0);
            uxMaterialDynamicColors$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            return DynamicColor.fromPalette("ux_s0", uxMaterialDynamicColors$$ExternalSyntheticLambda0, uxMaterialDynamicColors$$ExternalSyntheticLambda1);
        }
        if (d > 100.0d) {
            UxMaterialDynamicColors$$ExternalSyntheticLambda0 uxMaterialDynamicColors$$ExternalSyntheticLambda02 = new UxMaterialDynamicColors$$ExternalSyntheticLambda0(7);
            UxMaterialDynamicColors$$ExternalSyntheticLambda1 uxMaterialDynamicColors$$ExternalSyntheticLambda12 = new UxMaterialDynamicColors$$ExternalSyntheticLambda1(1);
            uxMaterialDynamicColors$$ExternalSyntheticLambda12.f$0 = this;
            VarHandle.storeStoreFence();
            return DynamicColor.fromPalette("ux_s100", uxMaterialDynamicColors$$ExternalSyntheticLambda02, uxMaterialDynamicColors$$ExternalSyntheticLambda12);
        }
        String str = "ux_s" + ((int) d);
        UxMaterialDynamicColors$$ExternalSyntheticLambda0 uxMaterialDynamicColors$$ExternalSyntheticLambda03 = new UxMaterialDynamicColors$$ExternalSyntheticLambda0(8);
        UxMaterialDynamicColors$$ExternalSyntheticLambda5 uxMaterialDynamicColors$$ExternalSyntheticLambda5 = new UxMaterialDynamicColors$$ExternalSyntheticLambda5(2);
        uxMaterialDynamicColors$$ExternalSyntheticLambda5.f$0 = d;
        VarHandle.storeStoreFence();
        return DynamicColor.fromPalette(str, uxMaterialDynamicColors$$ExternalSyntheticLambda03, uxMaterialDynamicColors$$ExternalSyntheticLambda5);
    }
}
