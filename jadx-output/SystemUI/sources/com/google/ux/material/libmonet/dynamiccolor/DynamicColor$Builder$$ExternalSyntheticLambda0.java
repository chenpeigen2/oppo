package com.google.ux.material.libmonet.dynamiccolor;

import com.google.ux.material.libmonet.dynamiccolor.ColorSpec;
import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import com.google.ux.material.libmonet.palettes.TonalPalette;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DynamicColor$Builder$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DynamicColor.Builder f$0;
    public /* synthetic */ ColorSpec.SpecVersion f$1;
    public /* synthetic */ DynamicColor f$2;

    public /* synthetic */ DynamicColor$Builder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                Function function = dynamicScheme.specVersion.compareTo(this.f$1) >= 0 ? this.f$2.palette : this.f$0.palette;
                if (function != null) {
                    return (TonalPalette) function.apply(dynamicScheme);
                }
                return null;
            case 1:
                DynamicScheme dynamicScheme2 = (DynamicScheme) obj;
                Function function2 = dynamicScheme2.specVersion.compareTo(this.f$1) >= 0 ? this.f$2.tone : this.f$0.tone;
                if (function2 != null) {
                    return (Double) function2.apply(dynamicScheme2);
                }
                return null;
            case 2:
                DynamicScheme dynamicScheme3 = (DynamicScheme) obj;
                Function function3 = dynamicScheme3.specVersion.compareTo(this.f$1) >= 0 ? this.f$2.chromaMultiplier : this.f$0.chromaMultiplier;
                return Double.valueOf(function3 != null ? ((Double) function3.apply(dynamicScheme3)).doubleValue() : 1.0d);
            case 3:
                DynamicScheme dynamicScheme4 = (DynamicScheme) obj;
                Function function4 = dynamicScheme4.specVersion.compareTo(this.f$1) >= 0 ? this.f$2.background : this.f$0.background;
                if (function4 != null) {
                    return (DynamicColor) function4.apply(dynamicScheme4);
                }
                return null;
            case 4:
                DynamicScheme dynamicScheme5 = (DynamicScheme) obj;
                Function function5 = dynamicScheme5.specVersion.compareTo(this.f$1) >= 0 ? this.f$2.secondBackground : this.f$0.secondBackground;
                if (function5 != null) {
                    return (DynamicColor) function5.apply(dynamicScheme5);
                }
                return null;
            case 5:
                DynamicScheme dynamicScheme6 = (DynamicScheme) obj;
                Function function6 = dynamicScheme6.specVersion.compareTo(this.f$1) >= 0 ? this.f$2.contrastCurve : this.f$0.contrastCurve;
                if (function6 != null) {
                    return (ContrastCurve) function6.apply(dynamicScheme6);
                }
                return null;
            case 6:
                DynamicScheme dynamicScheme7 = (DynamicScheme) obj;
                Function function7 = dynamicScheme7.specVersion.compareTo(this.f$1) >= 0 ? this.f$2.toneDeltaPair : this.f$0.toneDeltaPair;
                if (function7 != null) {
                    return (ToneDeltaPair) function7.apply(dynamicScheme7);
                }
                return null;
            default:
                DynamicScheme dynamicScheme8 = (DynamicScheme) obj;
                Function function8 = dynamicScheme8.specVersion.compareTo(this.f$1) >= 0 ? this.f$2.opacity : this.f$0.opacity;
                if (function8 != null) {
                    return (Double) function8.apply(dynamicScheme8);
                }
                return null;
        }
    }
}
