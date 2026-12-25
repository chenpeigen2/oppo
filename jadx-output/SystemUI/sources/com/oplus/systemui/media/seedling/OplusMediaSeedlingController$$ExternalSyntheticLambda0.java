package com.oplus.systemui.media.seedling;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusMediaSeedlingController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusMediaSeedlingController f$0;

    public /* synthetic */ OplusMediaSeedlingController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OplusMediaSeedlingController oplusMediaSeedlingController = this.f$0;
        switch (i) {
            case 0:
                return HandlerDispatcherKt.from(oplusMediaSeedlingController.bgHandler, MediaSeedlingBgThread.INSTANCE.getThreadName());
            default:
                return CoroutineScopeKt.CoroutineScope(oplusMediaSeedlingController.getSeedlingBgDispatcher());
        }
    }
}
