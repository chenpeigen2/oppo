package com.oplus.systemui.keyguard.anim.transition;

import com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusKgdTransitionAnimationControllerImpl$OplusRemoteAppOpenAnimationController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppOpenAnimationController f$0;
    public /* synthetic */ OplusKgdTransitionAnimationControllerImpl f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppOpenAnimationController oplusRemoteAppOpenAnimationController = this.f$0;
        OplusKgdTransitionAnimationControllerImpl oplusKgdTransitionAnimationControllerImpl = this.f$1;
        int i = OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppOpenAnimationController.$r8$clinit;
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1 = new OplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1(2);
        oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1.this$0 = oplusKgdTransitionAnimationControllerImpl;
        VarHandle.storeStoreFence();
        companion.postOnMainThreadImmediately(oplusKgdTransitionAnimationControllerImpl$restoreImmersiveIfExitNotComing$1);
        oplusRemoteAppOpenAnimationController.endAnimation();
        return Unit.INSTANCE;
    }
}
