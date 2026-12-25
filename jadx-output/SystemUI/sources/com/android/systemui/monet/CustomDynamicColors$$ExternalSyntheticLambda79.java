package com.android.systemui.monet;

import com.google.ux.material.libmonet.dynamiccolor.ContrastCurve;
import com.google.ux.material.libmonet.dynamiccolor.DynamicScheme;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class CustomDynamicColors$$ExternalSyntheticLambda79 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (this.$r8$classId) {
            case 0:
                return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
            case 1:
                return dynamicScheme.isDark ? new ContrastCurve(10.0d, 10.0d, 12.0d, 13.0d) : new ContrastCurve(6.0d, 6.0d, 9.0d, 12.0d);
            case 2:
                return dynamicScheme.neutralVariantPalette;
            case 3:
                return new ContrastCurve(4.5d, 4.5d, 7.0d, 11.0d);
            case 4:
                return dynamicScheme.secondaryPalette;
            case 5:
                return Double.valueOf(dynamicScheme.isDark ? 20.0d : 80.0d);
            case 6:
                return dynamicScheme.neutralPalette;
            case 7:
                return Double.valueOf(4.0d);
            case 8:
                return new ContrastCurve(1.0d, 1.0d, 1.0d, 1.0d);
            case 9:
                return dynamicScheme.primaryPalette;
            case 10:
                return Double.valueOf(dynamicScheme.isDark ? 80.0d : 30.0d);
            case 11:
                return new ContrastCurve(7.0d, 7.0d, 11.0d, 21.0d);
            case 12:
                return dynamicScheme.neutralVariantPalette;
            case 13:
                return Double.valueOf(80.0d);
            default:
                return new ContrastCurve(4.5d, 4.5d, 7.0d, 11.0d);
        }
    }
}
