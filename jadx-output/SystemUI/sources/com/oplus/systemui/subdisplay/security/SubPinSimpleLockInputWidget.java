package com.oplus.systemui.subdisplay.security;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import com.oplus.keyguard.security.view.WrongAnimationType;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SubPinSimpleLockInputWidget extends SubCOUISimpleLock {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SubPinSimpleLockInputWidget";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public SubPinSimpleLockInputWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void clearAllInput(boolean z) {
        if (getFailedAnimator().isStarted()) {
            KgdLogUtil.w(TAG, "clearAllInput(), failedAnimator running.");
            return;
        }
        if (!z) {
            setClearAll(true);
            return;
        }
        ValueAnimator valueAnimator = this.mDeleteAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mDeleteAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.mAddAnimator;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.mAddAnimator.cancel();
        }
        Animator animator = this.mFailedAnimator;
        if (animator != null && animator.isRunning()) {
            this.mFailedAnimator.cancel();
        }
        this.mCodeNumber = -1;
        this.animationMode = 0;
        this.mNumberStrList.clear();
        this.mDrawFailedAnimation = false;
        invalidate();
    }

    public final void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType) {
        if (!z) {
            clearAllInput(true);
            return;
        }
        setFingerprintRecognition(true);
        getFailedAnimator().addListener(new SubPinSimpleLockInputWidget$startWrongAnimator$1());
        int iOrdinal = wrongAnimationType.ordinal();
        if (iOrdinal == 0) {
            getFailedAnimator().start();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            setAllCode(true);
            setFailed(true);
        }
    }
}
