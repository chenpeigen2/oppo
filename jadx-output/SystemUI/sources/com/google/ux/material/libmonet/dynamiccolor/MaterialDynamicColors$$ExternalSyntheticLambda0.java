package com.google.ux.material.libmonet.dynamiccolor;

import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticLambda28;
import com.android.systemui.monet.CustomDynamicColors$$ExternalSyntheticOutline0;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MaterialDynamicColors$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MaterialDynamicColors f$0;

    public /* synthetic */ MaterialDynamicColors$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.$r8$classId;
        ColorSpec2026 colorSpec2026 = MaterialDynamicColors.colorSpec;
        switch (i) {
            case 0:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("primary_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(12)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(13)).build();
            case 1:
                return colorSpec2026.outline();
            case 2:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("secondary_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda6(14)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(16)).build();
            case 3:
                return colorSpec2026.outlineVariant();
            case 4:
                return colorSpec2026.inverseSurface();
            case 5:
                return colorSpec2026.inverseOnSurface();
            case 6:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("shadow").setPalette(new ColorSpec2021$$ExternalSyntheticLambda0(0)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(11)).build();
            case 7:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("scrim").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(25)).setTone(new CustomDynamicColors$$ExternalSyntheticLambda28(11)).build();
            case 8:
                return colorSpec2026.surfaceTint();
            case 9:
                return colorSpec2026.primary();
            case 10:
                return colorSpec2026.primaryDim();
            case 11:
                return colorSpec2026.surfaceBright();
            case 12:
                return colorSpec2026.onPrimary();
            case 13:
                return colorSpec2026.primaryContainer();
            case 14:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("tertiary_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda2(29)).setTone(new ColorSpec2021$$ExternalSyntheticLambda6(0)).build();
            case 15:
                return colorSpec2026.onPrimaryContainer();
            case 16:
                return colorSpec2026.primaryFixed();
            case 17:
                return colorSpec2026.primaryFixedDim();
            case 18:
                return colorSpec2026.onPrimaryFixed();
            case 19:
                return colorSpec2026.onPrimaryFixedVariant();
            case 20:
                return colorSpec2026.inversePrimary();
            case 21:
                return colorSpec2026.secondary();
            case 22:
                return colorSpec2026.surfaceContainerLowest();
            case 23:
                return colorSpec2026.secondaryDim();
            case 24:
                return colorSpec2026.onSecondary();
            case 25:
                return colorSpec2026.secondaryContainer();
            case 26:
                return CustomDynamicColors$$ExternalSyntheticOutline0.m("neutral_palette_key_color").setPalette(new ColorSpec2021$$ExternalSyntheticLambda1(14)).setTone(new ColorSpec2021$$ExternalSyntheticLambda1(15)).build();
            case 27:
                return colorSpec2026.onSecondaryContainer();
            case 28:
                return colorSpec2026.secondaryFixed();
            default:
                return colorSpec2026.secondaryFixedDim();
        }
    }
}
