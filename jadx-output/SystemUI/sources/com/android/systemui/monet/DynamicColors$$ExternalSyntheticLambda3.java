package com.android.systemui.monet;

import com.google.ux.material.libmonet.dynamiccolor.DynamicColor;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DynamicColors$$ExternalSyntheticLambda3 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Supplier supplier = (Supplier) obj;
        switch (this.$r8$classId) {
            case 0:
                return !((DynamicColor) supplier.get()).name.contains("fixed");
            default:
                return ((DynamicColor) supplier.get()).name.contains("fixed");
        }
    }
}
