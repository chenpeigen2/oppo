package com.oplus.systemui.keyguard.watcher;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusKgdImmersiveController$$ExternalSyntheticLambda11 implements Function1 {
    public /* synthetic */ View f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.setAlpha(((Float) obj).floatValue());
        return Unit.INSTANCE;
    }
}
