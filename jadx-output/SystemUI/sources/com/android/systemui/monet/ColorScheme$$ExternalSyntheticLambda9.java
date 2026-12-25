package com.android.systemui.monet;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda9 implements Function {
    public /* synthetic */ Map f$0;
    public /* synthetic */ List f$1;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Map map = this.f$0;
        List list = this.f$1;
        int iRound = (int) Math.round(((Hct) map.get(((Map.Entry) obj).getKey())).getHue());
        int i = iRound - 15;
        double dDoubleValue = 0.0d;
        while (i <= iRound + 15) {
            dDoubleValue += ((Double) ((ArrayList) list).get(i < 0 ? (i % 360) + 360 : i >= 360 ? i % 360 : i)).doubleValue();
            i++;
        }
        return Double.valueOf(dDoubleValue);
    }
}
