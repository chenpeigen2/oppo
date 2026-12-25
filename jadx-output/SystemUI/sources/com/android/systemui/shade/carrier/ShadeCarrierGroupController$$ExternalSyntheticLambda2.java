package com.android.systemui.shade.carrier;

import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeCarrierGroupController$$ExternalSyntheticLambda2 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = ((ShadeCarrierGroupController.IconData) obj).slotIndex;
        return i < 3 && i != -1;
    }
}
