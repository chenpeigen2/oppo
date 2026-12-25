package com.oplus.materialsdk.uxcolor.m3color.m3.OriginalAlgorithm;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class MaterialDynamicColors$$ExternalSyntheticLambda2 implements Function {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MaterialDynamicColors f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((DynamicScheme) obj).isDark ? new DynamicColor("surface_bright", new MaterialDynamicColors$$ExternalSyntheticLambda0(3), new MaterialDynamicColors$$ExternalSyntheticLambda0(4), true, null, null, null) : new DynamicColor("surface_dim", new MaterialDynamicColors$$ExternalSyntheticLambda0(7), new MaterialDynamicColors$$ExternalSyntheticLambda0(8), true, null, null, null);
            case 1:
                return new DynamicColor("inverse_surface", new MaterialDynamicColors$$ExternalSyntheticLambda0(12), new MaterialDynamicColors$$ExternalSyntheticLambda0(13), false, null, null, null);
            case 2:
                MaterialDynamicColors materialDynamicColors = this.f$0;
                return new ToneDeltaPair(materialDynamicColors.secondaryContainer(), materialDynamicColors.secondary());
            case 3:
                MaterialDynamicColors materialDynamicColors2 = this.f$0;
                return new ToneDeltaPair(materialDynamicColors2.primaryContainer(), materialDynamicColors2.primary());
            case 4:
                MaterialDynamicColors materialDynamicColors3 = this.f$0;
                return new ToneDeltaPair(materialDynamicColors3.secondaryContainer(), materialDynamicColors3.secondary());
            case 5:
                MaterialDynamicColors materialDynamicColors4 = this.f$0;
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                Variant variant = dynamicScheme.variant;
                if (variant == Variant.FIDELITY || variant == Variant.CONTENT) {
                    return Double.valueOf(DynamicColor.foregroundTone(((Double) materialDynamicColors4.primaryContainer().tone.apply(dynamicScheme)).doubleValue(), 4.5d));
                }
                boolean z = dynamicScheme.isDark;
                if (variant == Variant.MONOCHROME) {
                    return Double.valueOf(z ? 0.0d : 100.0d);
                }
                return Double.valueOf(z ? 90.0d : 10.0d);
            case 6:
                return this.f$0.primaryContainer();
            default:
                MaterialDynamicColors materialDynamicColors5 = this.f$0;
                return new ToneDeltaPair(materialDynamicColors5.primaryContainer(), materialDynamicColors5.primary());
        }
    }
}
