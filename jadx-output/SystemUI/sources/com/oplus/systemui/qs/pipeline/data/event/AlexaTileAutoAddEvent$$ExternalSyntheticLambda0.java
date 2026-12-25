package com.oplus.systemui.qs.pipeline.data.event;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AlexaTileAutoAddEvent$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.getSharedPreferences("custom_alexa_key", 0);
    }
}
