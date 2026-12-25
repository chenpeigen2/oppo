package com.google.ux.material.libmonet.dynamiccolor;

import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MaterialDynamicColors$$ExternalSyntheticLambda6 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MaterialDynamicColors f$0;

    public /* synthetic */ MaterialDynamicColors$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.$r8$classId;
        ColorSpec2026 colorSpec2026 = MaterialDynamicColors.colorSpec;
        switch (i) {
            case 0:
                return colorSpec2026.surfaceContainerHighest();
            case 1:
                return colorSpec2026.onBackground();
            case 2:
                return colorSpec2026.surface();
            case 3:
                return colorSpec2026.surfaceDim();
            case 4:
                return colorSpec2026.onSurface();
            case 5:
                return colorSpec2026.surfaceVariant();
            default:
                return colorSpec2026.onSurfaceVariant();
        }
    }
}
