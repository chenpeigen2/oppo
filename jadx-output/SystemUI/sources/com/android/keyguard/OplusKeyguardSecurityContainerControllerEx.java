package com.android.keyguard;

import android.view.MotionEvent;
import com.android.keyguard.KeyguardSecurityModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusKeyguardSecurityContainerControllerEx {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public void checkDueLifecycleMotionEvent(MotionEvent motionEvent, String str) {
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent, KeyguardSecurityModel.SecurityMode securityMode, KeyguardInputViewController keyguardInputViewController) {
        return false;
    }

    public boolean isLifecycleMotionEventAlive(MotionEvent motionEvent) {
        return false;
    }

    public boolean isSystemFbeMode() {
        return false;
    }

    public MotionEvent obtainLifecycleMotionEvent(MotionEvent motionEvent) {
        return motionEvent.copy();
    }

    public void onResume() {
    }

    public void onTouchEvent(MotionEvent motionEvent, KeyguardSecurityModel.SecurityMode securityMode, KeyguardInputViewController keyguardInputViewController) {
    }

    public void releaseLifecycleMotionEvent(MotionEvent motionEvent) {
    }

    public void setHasDismissAction(boolean z, KeyguardInputViewController keyguardInputViewController) {
    }

    public void updateBouncerState(int i, boolean z) {
    }

    public void updateSecurityContainerViewAndClick(KeyguardSecurityContainer keyguardSecurityContainer) {
    }

    public void updateSecurityMode(KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback) {
    }
}
