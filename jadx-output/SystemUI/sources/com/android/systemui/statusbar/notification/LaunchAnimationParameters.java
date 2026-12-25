package com.android.systemui.statusbar.notification;

import android.util.MathUtils;
import android.view.animation.PathInterpolator;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LaunchAnimationParameters extends TransitionAnimator.State {
    public float linearProgress;
    public int notificationParentTop;
    public int parentStartClipTopAmount;
    public int parentStartRoundedTopClipping;
    public float progress;
    public int startClipTopAmount;
    public int startNotificationTop;
    public int startRoundedTopClipping;
    public float startTranslationZ;

    public LaunchAnimationParameters(float f, int i, int i2, float f2, int i3, int i4) {
        super(i, i2, i3, i4, f, f2, 0.0f, 64);
    }

    public final float getLinearProgress() {
        return this.linearProgress;
    }

    public final int getNotificationParentTop() {
        return this.notificationParentTop;
    }

    public final int getParentStartClipTopAmount() {
        return this.parentStartClipTopAmount;
    }

    public final int getParentStartRoundedTopClipping() {
        return this.parentStartRoundedTopClipping;
    }

    public final float getProgress(long j) {
        return TransitionAnimator.Companion.getProgress(ActivityTransitionAnimator.TIMINGS, this.linearProgress, 0L, j);
    }

    public final int getStartClipTopAmount() {
        return this.startClipTopAmount;
    }

    public final int getStartNotificationTop() {
        return this.startNotificationTop;
    }

    public final int getStartRoundedTopClipping() {
        return this.startRoundedTopClipping;
    }

    public final float getStartTranslationZ() {
        return this.startTranslationZ;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.State
    public int getTopChange() {
        int iLerp;
        int i = this.startClipTopAmount;
        if (i == 0.0f) {
            iLerp = 0;
        } else {
            iLerp = (int) MathUtils.lerp(0.0f, i, ((PathInterpolator) Interpolators.FAST_OUT_SLOW_IN).getInterpolation(this.linearProgress));
        }
        return Math.min(super.getTopChange() - iLerp, 0);
    }

    public final void setLinearProgress(float f) {
        this.linearProgress = f;
    }

    public final void setNotificationParentTop(int i) {
        this.notificationParentTop = i;
    }

    public final void setParentStartClipTopAmount(int i) {
        this.parentStartClipTopAmount = i;
    }

    public final void setParentStartRoundedTopClipping(int i) {
        this.parentStartRoundedTopClipping = i;
    }

    public final void setProgress(float f) {
        this.progress = f;
    }

    public final void setStartClipTopAmount(int i) {
        this.startClipTopAmount = i;
    }

    public final void setStartNotificationTop(int i) {
        this.startNotificationTop = i;
    }

    public final void setStartRoundedTopClipping(int i) {
        this.startRoundedTopClipping = i;
    }

    public final void setStartTranslationZ(float f) {
        this.startTranslationZ = f;
    }

    public String toString() {
        String string = super.toString();
        int left = getLeft();
        int top = getTop();
        int right = getRight();
        int bottom = getBottom();
        float topCornerRadius = getTopCornerRadius();
        float bottomCornerRadius = getBottomCornerRadius();
        float f = this.progress;
        float f2 = this.linearProgress;
        StringBuilder sb = new StringBuilder();
        sb.append(string);
        sb.append("--left=");
        sb.append(left);
        sb.append(",top=");
        sb.append(top);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(right, bottom, ",right=", ",bottom=", sb);
        sb.append(",topCornerRadius=");
        sb.append(topCornerRadius);
        sb.append(",bottomCornerRadius=");
        sb.append(bottomCornerRadius);
        sb.append(",progress=");
        sb.append(f);
        sb.append(",linearProgress=");
        sb.append(f2);
        return sb.toString();
    }

    @VisibleForTesting
    public LaunchAnimationParameters() {
        this(0.0f, 0, 0, 0.0f, 0, 0);
    }

    public final float getProgress() {
        return this.progress;
    }
}
