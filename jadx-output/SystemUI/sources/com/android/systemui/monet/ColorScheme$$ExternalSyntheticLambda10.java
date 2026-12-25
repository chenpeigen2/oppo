package com.android.systemui.monet;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda10 implements Predicate {
    public /* synthetic */ Map f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        return ((Hct) entry.getValue()).getChroma() >= 5.0d && ((Double) this.f$0.get(entry.getKey())).doubleValue() > 0.01d;
    }
}
