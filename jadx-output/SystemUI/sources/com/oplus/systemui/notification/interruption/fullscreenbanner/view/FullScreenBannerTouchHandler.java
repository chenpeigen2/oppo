package com.oplus.systemui.notification.interruption.fullscreenbanner.view;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.oplus.systemui.notification.headsup.windowframe.CouiMotionForwarder;
import com.oplus.systemui.notification.headsup.windowframe.HeadsUpCOUItouchMotionAnimator$couiMotionForwarder$1;
import com.oplus.systemui.notification.interruption.fullscreenbanner.FullScreenBannerHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FullScreenBannerTouchHandler implements Gefingerpoken {
    public FullScreenBanner mAnimView;
    public boolean mBannerPullDownRebound;
    public CouiMotionForwarder mCouiMotionForwarder;
    public float mDensityScale;
    public NotificationEntry mEntry;
    public FlingAnimationUtils mFlingAnimationUtils;
    public boolean mFloatWindowTriggered;
    public FullScreenBannerHelper mFullscreenBannerHelper;
    public float mInitialTranslationY;
    public boolean mScrollWantsIt;
    public float mStartPosX;
    public float mStartPosY;
    public boolean mSwipeWantsIt;
    public Callback mTouchCallback;
    public VelocityTracker mVelocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
    }

    private int getDirection() {
        if (this.mSwipeWantsIt) {
            return 1;
        }
        return this.mScrollWantsIt ? 2 : 0;
    }

    private float getMaxVelocity() {
        return this.mDensityScale * 4000.0f;
    }

    public float getEscapeVelocity() {
        return this.mDensityScale * 500.0f;
    }

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        float x = motionEvent.getX();
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            CouiMotionForwarder couiMotionForwarder = this.mCouiMotionForwarder;
            if (couiMotionForwarder != null) {
                ((HeadsUpCOUItouchMotionAnimator$couiMotionForwarder$1) couiMotionForwarder).forwardCancel();
            }
            this.mSwipeWantsIt = false;
            this.mScrollWantsIt = false;
            this.mStartPosY = y;
            this.mStartPosX = x;
            this.mVelocityTracker.clear();
            this.mVelocityTracker.addMovement(motionEvent);
            return false;
        }
        if (action != 2) {
            return false;
        }
        float f = x - this.mStartPosX;
        float f2 = y - this.mStartPosY;
        if (!this.mSwipeWantsIt && !this.mScrollWantsIt && (Math.abs(f) > 25.0f || Math.abs(f2) > 25.0f)) {
            z = true;
        }
        this.mVelocityTracker.addMovement(motionEvent);
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010a  */
    @Override // com.android.systemui.Gefingerpoken
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.interruption.fullscreenbanner.view.FullScreenBannerTouchHandler.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setAnimView(FullScreenBanner fullScreenBanner) {
        this.mAnimView = fullScreenBanner;
        this.mDensityScale = fullScreenBanner.getResources().getDisplayMetrics().density;
        this.mFlingAnimationUtils = new FlingAnimationUtils(this.mAnimView.getResources().getDisplayMetrics(), 0.4f);
    }

    public void setCallback(Callback callback) {
        this.mTouchCallback = callback;
    }

    public void setCouiMotionForwarder(CouiMotionForwarder couiMotionForwarder) {
        this.mCouiMotionForwarder = couiMotionForwarder;
    }

    public void setEntry(NotificationEntry notificationEntry) {
        this.mEntry = notificationEntry;
    }

    public void setFullscreenBannerHelper(FullScreenBannerHelper fullScreenBannerHelper) {
        this.mFullscreenBannerHelper = fullScreenBannerHelper;
    }

    public final boolean swipedFastEnough$1() {
        if (this.mSwipeWantsIt) {
            float xVelocity = this.mVelocityTracker.getXVelocity();
            float translationX = this.mAnimView.getTranslationX();
            if (Math.abs(xVelocity) > getEscapeVelocity()) {
                if ((xVelocity > 0.0f) == (translationX > 0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }
}
