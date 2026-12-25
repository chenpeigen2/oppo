package com.android.systemui.statusbar;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.util.kotlin.UtilsKt;
import com.oplus.systemui.notification.lockscreen.stack.OplusLockscreenShadeTransitionControllerExImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockscreenNotificationCenterAnimBreakerExImpl extends LockscreenNotificationCenterAnimBreakerEx {
    public static final Companion Companion = new Companion();
    public static final String TAG = "LockscreenNotificationAnimBreakerEx";
    private final Context context;
    public float initDownY;
    private final LogBuffer logBuffer;
    private final OplusLockscreenShadeTransitionControllerExImpl oplusLockscreenShadeTransitionController;
    private VelocityTracker velocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public LockscreenNotificationCenterAnimBreakerExImpl(Context context, OplusLockscreenShadeTransitionControllerExImpl oplusLockscreenShadeTransitionControllerExImpl, LogBuffer logBuffer) {
        this.context = context;
        this.oplusLockscreenShadeTransitionController = oplusLockscreenShadeTransitionControllerExImpl;
        this.logBuffer = logBuffer;
    }

    public final void addMovement(MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    @Override // com.android.systemui.statusbar.LockscreenNotificationCenterAnimBreakerEx
    public void onTouchEvent(MotionEvent motionEvent, String str) throws Throwable {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (this.velocityTracker == null) {
                this.velocityTracker = VelocityTracker.obtain();
            }
            this.initDownY = motionEvent.getRawY();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "LockscreenNotificationAnimBreakerEx-->", "SystemUi--Notification", NormalizedTouchData$$ExternalSyntheticOutline0.m(this.initDownY, motionEvent.getActionMasked(), "onTouchEvent ", " initDownY ", ", from "));
            }
            addMovement(motionEvent);
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.initDownY == 0.0f) {
                    return;
                }
                float rawY = motionEvent.getRawY() - this.initDownY;
                addMovement(motionEvent);
                if (!this.oplusLockscreenShadeTransitionController.isAnimRunning()) {
                    this.initDownY = motionEvent.getRawY();
                    return;
                }
                if (rawY > UtilsKt.toPx(20, this.context) && this.oplusLockscreenShadeTransitionController.getAnimFinalPosition() == 1.0f) {
                    OplusLockscreenShadeTransitionControllerExImpl oplusLockscreenShadeTransitionControllerExImpl = this.oplusLockscreenShadeTransitionController;
                    VelocityTracker velocityTracker = this.velocityTracker;
                    oplusLockscreenShadeTransitionControllerExImpl.notifyBreakAnim(str, velocityTracker != null ? velocityTracker.getYVelocity() : 0.0f);
                }
                if (rawY >= (-r9) || this.oplusLockscreenShadeTransitionController.getAnimFinalPosition() != 0.0f) {
                    return;
                }
                OplusLockscreenShadeTransitionControllerExImpl oplusLockscreenShadeTransitionControllerExImpl2 = this.oplusLockscreenShadeTransitionController;
                VelocityTracker velocityTracker2 = this.velocityTracker;
                oplusLockscreenShadeTransitionControllerExImpl2.notifyBreakAnim(str, velocityTracker2 != null ? velocityTracker2.getYVelocity() : 0.0f);
                return;
            }
            if (actionMasked != 3) {
                return;
            }
        }
        this.initDownY = 0.0f;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "LockscreenNotificationAnimBreakerEx-->".concat("onTouchEvent " + motionEvent.getActionMasked() + ", from " + str));
        }
        VelocityTracker velocityTracker3 = this.velocityTracker;
        if (velocityTracker3 != null) {
            velocityTracker3.clear();
        }
        VelocityTracker velocityTracker4 = this.velocityTracker;
        if (velocityTracker4 != null) {
            velocityTracker4.recycle();
        }
        this.velocityTracker = null;
    }
}
