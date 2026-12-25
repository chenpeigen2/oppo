package com.google.ux.material.libmonet.temperature;

import com.google.ux.material.libmonet.hct.Hct;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class TemperatureCache$$ExternalSyntheticLambda0 implements Function {
    public /* synthetic */ TemperatureCache f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return this.f$0.getTempsByHct().get((Hct) obj);
    }
}
