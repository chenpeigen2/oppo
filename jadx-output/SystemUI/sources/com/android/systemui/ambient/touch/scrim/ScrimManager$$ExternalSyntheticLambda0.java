package com.android.systemui.ambient.touch.scrim;

import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler;
import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$scrimManagerCallback$1;
import com.android.systemui.ambient.touch.scrim.ScrimManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScrimManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrimManager f$0;
    public /* synthetic */ ScrimManager.Callback f$1;

    public /* synthetic */ ScrimManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ScrimManager scrimManager = this.f$0;
                ScrimManager.Callback callback = this.f$1;
                if (scrimManager.mCallbacks.isEmpty()) {
                    KeyguardStateController keyguardStateController = scrimManager.mKeyguardStateController;
                    ScrimManager.AnonymousClass1 anonymousClass1 = scrimManager.mKeyguardStateCallback;
                    KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
                    keyguardStateControllerImpl.getClass();
                    keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass1);
                    scrimManager.updateController();
                }
                scrimManager.mCallbacks.add(callback);
                ScrimController scrimController = scrimManager.mCurrentController;
                BouncerSwipeTouchHandler bouncerSwipeTouchHandler = ((BouncerSwipeTouchHandler$scrimManagerCallback$1) callback).this$0;
                ScrimController scrimController2 = bouncerSwipeTouchHandler.currentScrimController;
                if (scrimController2 != null) {
                    scrimController2.reset();
                }
                bouncerSwipeTouchHandler.currentScrimController = scrimController;
                break;
            default:
                ScrimManager scrimManager2 = this.f$0;
                scrimManager2.mCallbacks.remove(this.f$1);
                if (scrimManager2.mCallbacks.isEmpty()) {
                    ((KeyguardStateControllerImpl) scrimManager2.mKeyguardStateController).removeCallback(scrimManager2.mKeyguardStateCallback);
                    scrimManager2.mCurrentController = null;
                    break;
                }
                break;
        }
    }
}
