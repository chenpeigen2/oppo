package com.android.keyguard;

import android.view.MotionEvent;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityViewFlipperController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$2$$ExternalSyntheticLambda0 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardSecurityContainerController.AnonymousClass2 f$0;
    public /* synthetic */ MotionEvent f$1;

    public /* synthetic */ KeyguardSecurityContainerController$2$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        switch (this.$r8$classId) {
            case 0:
                KeyguardSecurityContainerController.AnonymousClass2 anonymousClass2 = this.f$0;
                MotionEvent motionEvent = this.f$1;
                KeyguardSecurityContainerController keyguardSecurityContainerController = anonymousClass2.this$0;
                OplusKeyguardSecurityContainerControllerEx oplusKeyguardSecurityContainerControllerEx = keyguardSecurityContainerController.mExt;
                if (oplusKeyguardSecurityContainerControllerEx.isLifecycleMotionEventAlive(motionEvent)) {
                    oplusKeyguardSecurityContainerControllerEx.checkDueLifecycleMotionEvent(motionEvent, "onTouchEvent");
                    oplusKeyguardSecurityContainerControllerEx.onTouchEvent(motionEvent, keyguardSecurityContainerController.getCurrentSecurityMode(), keyguardInputViewController);
                    oplusKeyguardSecurityContainerControllerEx.releaseLifecycleMotionEvent(motionEvent);
                    break;
                }
                break;
            default:
                KeyguardSecurityContainerController.AnonymousClass2 anonymousClass22 = this.f$0;
                MotionEvent motionEvent2 = this.f$1;
                KeyguardSecurityContainerController keyguardSecurityContainerController2 = anonymousClass22.this$0;
                OplusKeyguardSecurityContainerControllerEx oplusKeyguardSecurityContainerControllerEx2 = keyguardSecurityContainerController2.mExt;
                if (oplusKeyguardSecurityContainerControllerEx2.isLifecycleMotionEventAlive(motionEvent2)) {
                    oplusKeyguardSecurityContainerControllerEx2.checkDueLifecycleMotionEvent(motionEvent2, "dispatchTouchEvent");
                    oplusKeyguardSecurityContainerControllerEx2.dispatchTouchEvent(motionEvent2, keyguardSecurityContainerController2.getCurrentSecurityMode(), keyguardInputViewController);
                    oplusKeyguardSecurityContainerControllerEx2.releaseLifecycleMotionEvent(motionEvent2);
                    break;
                }
                break;
        }
    }
}
