package com.oplus.systemui.keyguard.watcher;

import com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusKgdImmersiveController$$ExternalSyntheticLambda12 implements Function0 {
    public /* synthetic */ OplusKgdImmersiveController f$1;
    public /* synthetic */ OplusKgdImmersiveMaskView f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusKgdImmersiveController oplusKgdImmersiveController = this.f$1;
        this.f$2.setImmersiveContentAlpha(1.0f);
        oplusKgdImmersiveController.onMusicLockEnterAnimationFinished();
        return Unit.INSTANCE;
    }
}
