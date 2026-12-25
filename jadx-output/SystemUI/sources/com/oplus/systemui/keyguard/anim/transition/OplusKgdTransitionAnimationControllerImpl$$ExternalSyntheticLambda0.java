package com.oplus.systemui.keyguard.anim.transition;

import com.oplus.systemui.keyguard.anim.transition.OplusKgdTransitionAnimationControllerImpl;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusKgdTransitionAnimationControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return OplusKgdTransitionAnimationControllerImpl.$r8$lambda$zKzzNFYEikw6dTBcDj8uKHwvdtI((OplusKgdTransitionAnimationControllerImpl) obj);
            default:
                OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController oplusRemoteAppExitAnimationController = (OplusKgdTransitionAnimationControllerImpl.OplusRemoteAppExitAnimationController) obj;
                if (oplusRemoteAppExitAnimationController.isOriginAnimationRunning) {
                    KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
                    OplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1 oplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1 = new OplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1(1);
                    oplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1.this$0 = oplusRemoteAppExitAnimationController;
                    VarHandle.storeStoreFence();
                    companion.postOnMainThreadImmediately(oplusKgdTransitionAnimationControllerImpl$OplusKgdTransitionAnimationControllerWrapper$endAnimation$1);
                }
                return Unit.INSTANCE;
        }
    }
}
