package com.oplus.systemui.keyguard.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusKgdImmersiveLockMaskView extends OplusKgdImmersiveMaskView {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKgdImmersiveLockMaskView";
    public boolean isShowLockMaskView;
    public boolean screenshotOverlayActive;
    private ValueAnimator screenshotOverlayFadeAnimator;
    public int screenshotOverlayFadeToken;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public /* synthetic */ OplusKgdImmersiveLockMaskView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void dismissScreenshotOverlay(boolean z, Function0 function0) {
        ValueAnimator valueAnimator = this.screenshotOverlayFadeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.screenshotOverlayFadeAnimator = null;
        this.screenshotOverlayActive = false;
        if (z) {
            setAlpha(0.0f);
            setImageBitmap(null);
            makeImmersiveImageViewVisible(false);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void fadeOutScreenshotOverlay(long j, final Function0 function0) {
        ValueAnimator valueAnimator = this.screenshotOverlayFadeAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            ValueAnimator valueAnimator2 = this.screenshotOverlayFadeAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.screenshotOverlayFadeAnimator = null;
            if (!this.screenshotOverlayActive) {
                dismissScreenshotOverlay(true, function0);
                return;
            }
            float fCoerceIn = RangesKt___RangesKt.coerceIn(getAlpha(), 0.0f, 1.0f);
            if (fCoerceIn <= 0.001f) {
                dismissScreenshotOverlay(true, function0);
                return;
            }
            int i = this.screenshotOverlayFadeToken;
            final int i2 = i >= 2147483646 ? 0 : i + 1;
            this.screenshotOverlayFadeToken = i2;
            KgdLogUtil.i(getLogTag(), "fadeOutScreenshotOverlay startAlpha=" + fCoerceIn);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fCoerceIn, 0.0f);
            valueAnimatorOfFloat.setDuration(j);
            valueAnimatorOfFloat.setInterpolator(new COUIEaseInterpolator());
            OplusKgdImmersiveLockMaskView$fadeOutScreenshotOverlay$1$1 oplusKgdImmersiveLockMaskView$fadeOutScreenshotOverlay$1$1 = new OplusKgdImmersiveLockMaskView$fadeOutScreenshotOverlay$1$1();
            oplusKgdImmersiveLockMaskView$fadeOutScreenshotOverlay$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(oplusKgdImmersiveLockMaskView$fadeOutScreenshotOverlay$1$1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.keyguard.view.OplusKgdImmersiveLockMaskView$fadeOutScreenshotOverlay$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    int i3 = i2;
                    OplusKgdImmersiveLockMaskView oplusKgdImmersiveLockMaskView = this;
                    if (i3 != oplusKgdImmersiveLockMaskView.screenshotOverlayFadeToken) {
                        return;
                    }
                    oplusKgdImmersiveLockMaskView.screenshotOverlayFadeAnimator = null;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    int i3 = i2;
                    OplusKgdImmersiveLockMaskView oplusKgdImmersiveLockMaskView = this;
                    if (i3 != oplusKgdImmersiveLockMaskView.screenshotOverlayFadeToken) {
                        return;
                    }
                    oplusKgdImmersiveLockMaskView.screenshotOverlayFadeAnimator = null;
                    this.dismissScreenshotOverlay(true, function0);
                }
            });
            this.screenshotOverlayFadeAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    @Override // com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView
    public String getLogTag() {
        return TAG;
    }

    @Override // com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView
    public final boolean isShowLockMaskView() {
        return this.isShowLockMaskView;
    }

    @Override // com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.screenshotOverlayFadeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.screenshotOverlayFadeAnimator = null;
        super.onDetachedFromWindow();
    }

    @Override // com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView
    public void setShowLockMaskView(boolean z) {
        this.isShowLockMaskView = z;
    }

    public final void showScreenshotOverlay(Bitmap bitmap) {
        ValueAnimator valueAnimator = this.screenshotOverlayFadeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.screenshotOverlayFadeAnimator = null;
        makeImmersiveImageViewVisible(true);
        setAlpha(1.0f);
        setImageBitmap(bitmap);
        this.screenshotOverlayActive = true;
        KgdLogUtil.i(getLogTag(), "showScreenshotOverlay bitmap=" + bitmap);
    }

    @Override // com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView
    public void startImmersiveChangeTransition(Bitmap bitmap, Bitmap bitmap2) {
        makeImmersiveImageViewVisible(true);
        super.startImmersiveChangeTransition(bitmap, bitmap2);
    }

    public OplusKgdImmersiveLockMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public OplusKgdImmersiveLockMaskView(Context context) {
        this(context, null, 0, 6, null);
    }

    public OplusKgdImmersiveLockMaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isShowLockMaskView = true;
    }
}
