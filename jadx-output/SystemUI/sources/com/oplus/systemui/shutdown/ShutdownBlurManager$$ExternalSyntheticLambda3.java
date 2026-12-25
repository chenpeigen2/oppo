package com.oplus.systemui.shutdown;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ShutdownBlurManager$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        ShutdownBlurManager.INSTANCE.getClass();
        return ShutdownBlurManager.getBackgroundByResource(context);
    }
}
