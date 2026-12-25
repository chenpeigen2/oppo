package com.android.systemui.monet;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda4 implements Predicate {
    public /* synthetic */ Map f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Map map = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        double dAbs = Math.abs(((Hct) map.get(Integer.valueOf(i))).getHue() - ((Hct) map.get((Integer) obj)).getHue());
        if (dAbs > 180.0d) {
            dAbs = 360.0d - dAbs;
        }
        return dAbs < ((double) i2);
    }
}
