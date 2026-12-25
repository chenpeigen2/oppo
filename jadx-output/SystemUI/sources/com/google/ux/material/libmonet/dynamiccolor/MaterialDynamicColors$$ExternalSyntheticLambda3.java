package com.google.ux.material.libmonet.dynamiccolor;

import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticOutline0;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MaterialDynamicColors$$ExternalSyntheticLambda3 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MaterialDynamicColors f$0;

    public /* synthetic */ MaterialDynamicColors$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.$r8$classId;
        ColorSpec2026 colorSpec2026 = MaterialDynamicColors.colorSpec;
        switch (i) {
            case 0:
                return colorSpec2026.surfaceContainerLow();
            case 1:
                return colorSpec2026.onSecondaryFixed();
            case 2:
                return colorSpec2026.onSecondaryFixedVariant();
            case 3:
                return colorSpec2026.tertiary();
            case 4:
                return colorSpec2026.tertiaryDim();
            case 5:
                return colorSpec2026.onTertiary();
            case 6:
                return colorSpec2026.tertiaryContainer();
            case 7:
                return colorSpec2026.onTertiaryContainer();
            case 8:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("neutral_variant_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda96(2)).setTone(new ColorSpec2021$$ExternalSyntheticLambda0(1)).build();
            case 9:
                return colorSpec2026.tertiaryFixed();
            case 10:
                return colorSpec2026.tertiaryFixedDim();
            case 11:
                return colorSpec2026.onTertiaryFixed();
            case 12:
                return colorSpec2026.onTertiaryFixedVariant();
            case 13:
                return colorSpec2026.error();
            case 14:
                return colorSpec2026.surfaceContainer();
            case 15:
                return colorSpec2026.errorDim();
            case 16:
                return colorSpec2026.onError();
            case 17:
                return colorSpec2026.errorContainer();
            case 18:
                return colorSpec2026.onErrorContainer();
            case 19:
                return colorSpec2026.controlActivated();
            case 20:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("error_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(18)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(19)).build();
            case 21:
                return colorSpec2026.controlNormal();
            case 22:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("control_highlight").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(26)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(27)).setOpacity(new ColorSpec2021$$ExternalSyntheticLambda1(28)).build();
            case 23:
                return colorSpec2026.textPrimaryInverse();
            case 24:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("text_secondary_and_tertiary_inverse").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(5)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(6)).build();
            case 25:
                return colorSpec2026.surfaceContainerHigh();
            case 26:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("text_primary_inverse_disable_only").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(7)).setTone(new ColorSpec2021$$ExternalSyntheticLambda2(8)).build();
            case 27:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("text_secondary_and_tertiary_inverse_disabled").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(17)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(18)).build();
            case 28:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("text_hint_inverse").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(7)).setTone(new ColorSpec2021$$ExternalSyntheticLambda0(8)).build();
            default:
                return colorSpec2026.background();
        }
    }
}
