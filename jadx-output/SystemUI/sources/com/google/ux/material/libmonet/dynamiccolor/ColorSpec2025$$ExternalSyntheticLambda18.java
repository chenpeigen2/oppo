package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ColorSpec2025$$ExternalSyntheticLambda18 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpec2026 f$0;

    public /* synthetic */ ColorSpec2025$$ExternalSyntheticLambda18(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.$r8$classId;
        DynamicScheme.Platform platform2 = DynamicScheme.Platform.PHONE;
        ColorSpec2026 colorSpec2026 = this.f$0;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i) {
            case 0:
                return dynamicScheme.f131platform == platform2 ? colorSpec2026.primary() : colorSpec2026.primaryDim();
            case 1:
                return colorSpec2026.secondaryFixedDim();
            case 2:
                return colorSpec2026.secondaryFixedDim();
            case 3:
                return dynamicScheme.f131platform == platform2 ? colorSpec2026.error() : colorSpec2026.errorDim();
            case 4:
                return colorSpec2026.primaryContainer();
            case 5:
                return colorSpec2026.tertiaryContainer();
            case 6:
                return dynamicScheme.f131platform == platform2 ? colorSpec2026.secondary() : colorSpec2026.secondaryDim();
            case 7:
                return colorSpec2026.tertiaryFixedDim();
            case 8:
                return dynamicScheme.f131platform == platform2 ? colorSpec2026.tertiary() : colorSpec2026.tertiaryDim();
            case 9:
                return colorSpec2026.errorContainer();
            case 10:
                return colorSpec2026.tertiaryFixedDim();
            case 11:
                return colorSpec2026.primaryFixedDim();
            case 12:
                return dynamicScheme.f131platform == platform2 ? dynamicScheme.isDark ? colorSpec2026.surfaceBright() : colorSpec2026.surfaceDim() : colorSpec2026.surfaceContainerHigh();
            case 13:
                return colorSpec2026.secondaryContainer();
            case 14:
                return colorSpec2026.primaryFixedDim();
            default:
                return dynamicScheme.f131platform == platform2 ? dynamicScheme.isDark ? colorSpec2026.surfaceBright() : colorSpec2026.surfaceDim() : colorSpec2026.surfaceContainerHigh();
        }
    }
}
