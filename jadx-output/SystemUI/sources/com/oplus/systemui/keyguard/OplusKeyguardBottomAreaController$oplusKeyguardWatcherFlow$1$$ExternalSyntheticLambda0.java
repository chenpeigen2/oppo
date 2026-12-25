package com.oplus.systemui.keyguard;

import com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusKeyguardBottomAreaController$oplusKeyguardWatcherFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusKeyguardBottomAreaController$oplusKeyguardWatcherFlow$1$callback$1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusKeyguardWatcher.Companion.getInstance().removeCallback((OplusKeyguardWatcher.Observer) this.f$0);
        return Unit.INSTANCE;
    }
}
