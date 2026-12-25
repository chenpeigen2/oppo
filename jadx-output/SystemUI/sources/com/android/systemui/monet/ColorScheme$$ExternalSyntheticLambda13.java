package com.android.systemui.monet;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda13 implements Function {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f$0;
        Integer num = (Integer) obj;
        Hct hct = new Hct(num.intValue());
        int iIntValue = -14979341;
        if (num.intValue() != 0 && (i == 6 || hct.getChroma() >= 5.0d)) {
            iIntValue = num.intValue();
        }
        return new Hct(iIntValue);
    }
}
