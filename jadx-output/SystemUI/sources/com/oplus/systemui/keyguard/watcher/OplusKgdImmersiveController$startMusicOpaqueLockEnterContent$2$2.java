package com.oplus.systemui.keyguard.watcher;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final /* synthetic */ class OplusKgdImmersiveController$startMusicOpaqueLockEnterContent$2$2 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((OplusKgdImmersiveController) this.receiver).onMusicLockEnterAnimationFinished();
        return Unit.INSTANCE;
    }
}
