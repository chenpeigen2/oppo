package com.oplus.systemui.keyguard.frontcamera.view;

import android.os.SystemClock;
import android.widget.LinearLayout;
import com.oplus.systemui.keyguard.frontcamera.animator.AsyncValueAnimatorManager;
import com.oplus.systemui.keyguard.frontcamera.view.BaseFrontCameraAnimView;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class BaseFrontCameraAnimView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BaseFrontCameraAnimView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                BaseFrontCameraAnimView baseFrontCameraAnimView = (BaseFrontCameraAnimView) obj;
                int i2 = BaseFrontCameraAnimView.$r8$clinit;
                try {
                    LinearLayout linearLayout = baseFrontCameraAnimView.mWrapLayout;
                    if (linearLayout != null && linearLayout.getParent() != null) {
                        baseFrontCameraAnimView.mWindowManager.updateViewLayout(baseFrontCameraAnimView.mWrapLayout, baseFrontCameraAnimView.mWindowLayoutParams);
                    }
                } catch (Exception unused) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("BaseFrontCameraAnimView", "update fails");
                    }
                }
                synchronized (baseFrontCameraAnimView) {
                    try {
                        if (!baseFrontCameraAnimView.mIsFadingOut) {
                            baseFrontCameraAnimView.drawFrame();
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                BaseFrontCameraAnimView baseFrontCameraAnimView2 = (BaseFrontCameraAnimView) obj;
                int i3 = BaseFrontCameraAnimView.$r8$clinit;
                synchronized (baseFrontCameraAnimView2) {
                    try {
                        if (baseFrontCameraAnimView2.mRunning.get()) {
                            AsyncValueAnimatorManager asyncValueAnimatorManager = baseFrontCameraAnimView2.mAnimatorManager;
                            asyncValueAnimatorManager.getClass();
                            asyncValueAnimatorManager.mCurrentTime = SystemClock.elapsedRealtime();
                            baseFrontCameraAnimView2.drawFrame();
                            AsyncValueAnimatorManager asyncValueAnimatorManager2 = baseFrontCameraAnimView2.mAnimatorManager;
                            if (asyncValueAnimatorManager2.mCurrentTime <= asyncValueAnimatorManager2.mEndTime) {
                                baseFrontCameraAnimView2.mWorkHandler.postDelayed(baseFrontCameraAnimView2.mUpdateRunnable, Math.max(0L, 16 - Math.abs(SystemClock.elapsedRealtime() - baseFrontCameraAnimView2.mAnimatorManager.getCurrentTime())));
                            } else {
                                baseFrontCameraAnimView2.stopAnimation(false);
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 2:
                BaseFrontCameraAnimView baseFrontCameraAnimView3 = (BaseFrontCameraAnimView) obj;
                int i4 = BaseFrontCameraAnimView.$r8$clinit;
                baseFrontCameraAnimView3.getClass();
                try {
                    baseFrontCameraAnimView3.unregisterDisplayRotationListener();
                    LinearLayout linearLayout2 = baseFrontCameraAnimView3.mWrapLayout;
                    if (linearLayout2 != null && linearLayout2.getParent() != null) {
                        baseFrontCameraAnimView3.mWindowManager.removeViewImmediate(baseFrontCameraAnimView3.mWrapLayout);
                        baseFrontCameraAnimView3.mWrapLayout = null;
                    }
                } catch (Exception e) {
                    KgdLogUtil.e("BaseFrontCameraAnimView", "removeViewImmediate fails, exception: " + e);
                }
                baseFrontCameraAnimView3.mRequestRemove = true;
                return;
            case 3:
                BaseFrontCameraAnimView baseFrontCameraAnimView4 = (BaseFrontCameraAnimView) obj;
                int i5 = BaseFrontCameraAnimView.$r8$clinit;
                baseFrontCameraAnimView4.unregisterDisplayRotationListener();
                LinearLayout linearLayout3 = baseFrontCameraAnimView4.mWrapLayout;
                if (linearLayout3 == null || linearLayout3.getParent() == null) {
                    return;
                }
                baseFrontCameraAnimView4.mWindowManager.removeViewImmediate(baseFrontCameraAnimView4.mWrapLayout);
                baseFrontCameraAnimView4.mWrapLayout = null;
                return;
            case 4:
                BaseFrontCameraAnimView.$r8$lambda$cIXGClOrbKoZJ45EPkbLHxnCNpI((BaseFrontCameraAnimView) obj);
                return;
            case 5:
                BaseFrontCameraAnimView baseFrontCameraAnimView5 = (BaseFrontCameraAnimView) obj;
                int i6 = BaseFrontCameraAnimView.$r8$clinit;
                try {
                    LinearLayout linearLayout4 = baseFrontCameraAnimView5.mWrapLayout;
                    if (linearLayout4 == null || linearLayout4.getParent() == null) {
                        return;
                    }
                    baseFrontCameraAnimView5.mWindowManager.updateViewLayout(baseFrontCameraAnimView5.mWrapLayout, baseFrontCameraAnimView5.mWindowLayoutParams);
                    return;
                } catch (Exception unused2) {
                    if (LogUtil.getNormalDebug()) {
                        KgdLogUtil.d("BaseFrontCameraAnimView", "update fails");
                        return;
                    }
                    return;
                }
            default:
                ((BaseFrontCameraAnimView.AnonymousClass2) obj).this$0.stopAnimation(false);
                return;
        }
    }
}
