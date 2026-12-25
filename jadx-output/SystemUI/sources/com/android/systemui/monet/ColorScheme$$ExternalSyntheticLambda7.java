package com.android.systemui.monet;

import java.util.Map;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ColorScheme$$ExternalSyntheticLambda7 implements Function {
    public /* synthetic */ double f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Double.valueOf(((Integer) ((Map.Entry) obj).getValue()).doubleValue() / this.f$0);
    }
}
