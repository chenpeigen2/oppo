package com.oplus.systemui.keyguard.data.quickaffordance;

import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusPictorailQuickAffordanceConfig$pictorialStateModeFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusPictorailQuickAffordanceConfig$pictorialStateModeFlow$1$mPictorialStateWatcher$1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PictorialStateWatcher.getInstance().removeCallback((PictorialStateWatcher.Observer) this.f$0);
        return Unit.INSTANCE;
    }
}
