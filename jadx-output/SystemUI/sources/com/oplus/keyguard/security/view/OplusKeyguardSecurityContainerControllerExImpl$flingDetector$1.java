package com.oplus.keyguard.security.view;

import android.view.MotionEvent;
import com.oplus.keyguard.security.KeyguardFlingDetectorListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardSecurityContainerControllerExImpl$flingDetector$1 implements KeyguardFlingDetectorListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKeyguardSecurityContainerControllerExImpl this$0;

    public /* synthetic */ OplusKeyguardSecurityContainerControllerExImpl$flingDetector$1(int i) {
        this.$r8$classId = i;
    }

    private final void onClickEventDetector$com$oplus$keyguard$security$view$OplusKeyguardSecurityContainerControllerExImpl$dispatchFlingDetector$1(MotionEvent motionEvent) {
    }

    private final void onDoubleClickEventDetector$com$oplus$keyguard$security$view$OplusKeyguardSecurityContainerControllerExImpl$dispatchFlingDetector$1(MotionEvent motionEvent) {
    }

    private final void onFlingDetector$com$oplus$keyguard$security$view$OplusKeyguardSecurityContainerControllerExImpl$flingDetector$1(float f, float f2, MotionEvent motionEvent) {
    }

    @Override // com.oplus.keyguard.security.KeyguardFlingDetectorListener
    public final void onClickEventDetector(MotionEvent motionEvent) {
        switch (this.$r8$classId) {
            case 0:
                OplusKeyguardSecurityContainerControllerExImpl.access$onClickEvent(this.this$0, motionEvent);
                break;
        }
    }

    @Override // com.oplus.keyguard.security.KeyguardFlingDetectorListener
    public final void onDoubleClickEventDetector(MotionEvent motionEvent) {
        switch (this.$r8$classId) {
            case 0:
                OplusKeyguardSecurityContainerControllerExImpl.access$onClickEvent(this.this$0, motionEvent);
                break;
        }
    }

    @Override // com.oplus.keyguard.security.KeyguardFlingDetectorListener
    public final void onFlingDetector(float f, float f2, MotionEvent motionEvent) {
        boolean zAreEqual;
        switch (this.$r8$classId) {
            case 0:
                break;
            default:
                OplusKeyguardSecurityContainerControllerExImpl oplusKeyguardSecurityContainerControllerExImpl = this.this$0;
                if (motionEvent != null) {
                    OplusKeyguardInputViewController oplusKeyguardInputViewController = oplusKeyguardSecurityContainerControllerExImpl.controller;
                    zAreEqual = Intrinsics.areEqual(oplusKeyguardInputViewController != null ? Boolean.valueOf(oplusKeyguardInputViewController.disallowInterceptTouch(motionEvent)) : null, Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                if (!zAreEqual) {
                    OplusKeyguardSecurityContainerControllerExImpl.access$onFling(oplusKeyguardSecurityContainerControllerExImpl, f, f2);
                    break;
                }
                break;
        }
    }
}
