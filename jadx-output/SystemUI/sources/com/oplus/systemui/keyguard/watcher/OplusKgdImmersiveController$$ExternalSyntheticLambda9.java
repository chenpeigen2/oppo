package com.oplus.systemui.keyguard.watcher;

import android.view.View;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusKgdImmersiveController$$ExternalSyntheticLambda9 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ OplusKgdImmersiveController f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        View view = this.f$1;
        OplusKgdImmersiveController oplusKgdImmersiveController = this.f$2;
        if (!z || view == null) {
            if (view != null) {
                view.setAlpha(1.0f);
            }
            oplusKgdImmersiveController.onMusicLockEnterAnimationFinished();
        } else {
            OplusKgdImmersiveController$$ExternalSyntheticLambda11 oplusKgdImmersiveController$$ExternalSyntheticLambda11 = new OplusKgdImmersiveController$$ExternalSyntheticLambda11();
            oplusKgdImmersiveController$$ExternalSyntheticLambda11.f$0 = view;
            VarHandle.storeStoreFence();
            oplusKgdImmersiveController.startLockEnterContentFade(new OplusKgdImmersiveController$startMusicOpaqueLockEnterContent$2$2(0, oplusKgdImmersiveController, OplusKgdImmersiveController.class, "onMusicLockEnterAnimationFinished", "onMusicLockEnterAnimationFinished()V", 0), oplusKgdImmersiveController$$ExternalSyntheticLambda11);
        }
        return Unit.INSTANCE;
    }
}
