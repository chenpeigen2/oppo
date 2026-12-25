package com.oplus.keyguard.security.widget;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import com.coui.appcompat.lockview.COUISimpleLock;
import com.oplus.keyguard.security.view.WrongAnimationType;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PinSimpleLockInputWidget extends COUISimpleLock {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PinSimpleLockInputWidget";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PinSimpleLockInputWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void resetPasswordText(boolean z, boolean z2, WrongAnimationType wrongAnimationType) {
        if (!z) {
            if (getFailedAnimator().isStarted()) {
                KgdLogUtil.w(TAG, "clearAllInput(), failedAnimator running.");
                return;
            } else {
                reset();
                return;
            }
        }
        setFingerprintRecognition(true);
        getFailedAnimator().addListener(new PinSimpleLockInputWidget$startWrongAnimator$1());
        KgdLogUtil.i(TAG, "startWrongAnimator, type : " + wrongAnimationType);
        int iOrdinal = wrongAnimationType.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                return;
            }
            setAllCode(true);
            setFailed(true);
            return;
        }
        setFailed(true);
        setAllCode(true);
        Animator animatorCreateFailedAnimator = createFailedAnimator();
        if (animatorCreateFailedAnimator != null) {
            animatorCreateFailedAnimator.start();
        }
    }
}
