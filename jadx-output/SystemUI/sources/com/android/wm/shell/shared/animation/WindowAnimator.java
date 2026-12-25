package com.android.wm.shell.shared.animation;

import android.animation.PointFEvaluator;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.animation.Interpolator;
import android.window.TransitionInfo;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WindowAnimator {
    public static final WindowAnimator INSTANCE = new WindowAnimator();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BoundsAnimationParams.AnimationBounds.values().length];
            try {
                iArr[BoundsAnimationParams.AnimationBounds.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BoundsAnimationParams.AnimationBounds.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private WindowAnimator() {
    }

    private final PointF getPosition(DisplayMetrics displayMetrics, Rect rect, float f, float f2) {
        PointF pointF = new PointF(rect.left, rect.top);
        if (0.0f > f || f > 1.0f) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        float f3 = 1.0f - f;
        pointF.offset((rect.width() * f3) / 2.0f, (rect.height() * f3) / 2.0f);
        pointF.offset(0.0f, (int) TypedValue.applyDimension(1, f2, displayMetrics));
        return pointF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float interpolate(float f, float f2, float f3) {
        if (0.0f <= f3 && f3 <= 1.0f) {
            return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(f2, f, f3, f);
        }
        Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
        return 0.0f;
    }

    public final ValueAnimator createBoundsAnimator(DisplayMetrics displayMetrics, final BoundsAnimationParams boundsAnimationParams, TransitionInfo.Change change, final SurfaceControl.Transaction transaction) {
        Rect startAbsBounds;
        int i = WhenMappings.$EnumSwitchMapping$0[boundsAnimationParams.getAnimBounds().ordinal()];
        if (i == 1) {
            startAbsBounds = change.getStartAbsBounds();
        } else {
            if (i != 2) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            startAbsBounds = change.getEndAbsBounds();
        }
        startAbsBounds.getClass();
        PointF position = getPosition(displayMetrics, startAbsBounds, boundsAnimationParams.getStartScale(), boundsAnimationParams.getStartOffsetYDp());
        final SurfaceControl leash = change.getLeash();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new PointFEvaluator(), position, getPosition(displayMetrics, startAbsBounds, boundsAnimationParams.getEndScale(), boundsAnimationParams.getEndOffsetYDp()));
        valueAnimatorOfObject.setDuration(boundsAnimationParams.getDurationMs());
        valueAnimatorOfObject.setInterpolator(boundsAnimationParams.getInterpolator());
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.shared.animation.WindowAnimator$createBoundsAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PointF pointF = (PointF) valueAnimator.getAnimatedValue();
                float fInterpolate = WindowAnimator.INSTANCE.interpolate(boundsAnimationParams.getStartScale(), boundsAnimationParams.getEndScale(), valueAnimator.getAnimatedFraction());
                transaction.setPosition(leash, pointF.x, pointF.y).setScale(leash, fInterpolate, fInterpolate).setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
            }
        });
        return valueAnimatorOfObject;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BoundsAnimationParams {
        private final AnimationBounds animBounds;
        private final long durationMs;
        private final float endOffsetYDp;
        private final float endScale;
        private final Interpolator interpolator;
        private final float startOffsetYDp;
        private final float startScale;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class AnimationBounds {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ AnimationBounds[] $VALUES;
            public static final AnimationBounds START = new AnimationBounds("START", 0);
            public static final AnimationBounds END = new AnimationBounds("END", 1);

            private static final /* synthetic */ AnimationBounds[] $values() {
                return new AnimationBounds[]{START, END};
            }

            static {
                AnimationBounds[] animationBoundsArr$values = $values();
                $VALUES = animationBoundsArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(animationBoundsArr$values);
            }

            private AnimationBounds(String str, int i) {
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static AnimationBounds valueOf(String str) {
                return (AnimationBounds) Enum.valueOf(AnimationBounds.class, str);
            }

            public static AnimationBounds[] values() {
                return (AnimationBounds[]) $VALUES.clone();
            }
        }

        public /* synthetic */ BoundsAnimationParams(long j, float f, float f2, float f3, float f4, Interpolator interpolator, AnimationBounds animationBounds, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, (i & 2) != 0 ? 0.0f : f, (i & 4) != 0 ? 0.0f : f2, (i & 8) != 0 ? 1.0f : f3, (i & 16) != 0 ? 1.0f : f4, interpolator, (i & 64) != 0 ? AnimationBounds.END : animationBounds);
        }

        public static /* synthetic */ BoundsAnimationParams copy$default(BoundsAnimationParams boundsAnimationParams, long j, float f, float f2, float f3, float f4, Interpolator interpolator, AnimationBounds animationBounds, int i, Object obj) {
            if ((i & 1) != 0) {
                j = boundsAnimationParams.durationMs;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                f = boundsAnimationParams.startOffsetYDp;
            }
            float f5 = f;
            if ((i & 4) != 0) {
                f2 = boundsAnimationParams.endOffsetYDp;
            }
            float f6 = f2;
            if ((i & 8) != 0) {
                f3 = boundsAnimationParams.startScale;
            }
            float f7 = f3;
            if ((i & 16) != 0) {
                f4 = boundsAnimationParams.endScale;
            }
            return boundsAnimationParams.copy(j2, f5, f6, f7, f4, (i & 32) != 0 ? boundsAnimationParams.interpolator : interpolator, (i & 64) != 0 ? boundsAnimationParams.animBounds : animationBounds);
        }

        public final long component1() {
            return this.durationMs;
        }

        public final float component2() {
            return this.startOffsetYDp;
        }

        public final float component3() {
            return this.endOffsetYDp;
        }

        public final float component4() {
            return this.startScale;
        }

        public final float component5() {
            return this.endScale;
        }

        public final Interpolator component6() {
            return this.interpolator;
        }

        public final AnimationBounds component7() {
            return this.animBounds;
        }

        public final BoundsAnimationParams copy(long j, float f, float f2, float f3, float f4, Interpolator interpolator, AnimationBounds animationBounds) {
            return new BoundsAnimationParams(j, f, f2, f3, f4, interpolator, animationBounds);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BoundsAnimationParams)) {
                return false;
            }
            BoundsAnimationParams boundsAnimationParams = (BoundsAnimationParams) obj;
            return this.durationMs == boundsAnimationParams.durationMs && Float.compare(this.startOffsetYDp, boundsAnimationParams.startOffsetYDp) == 0 && Float.compare(this.endOffsetYDp, boundsAnimationParams.endOffsetYDp) == 0 && Float.compare(this.startScale, boundsAnimationParams.startScale) == 0 && Float.compare(this.endScale, boundsAnimationParams.endScale) == 0 && Intrinsics.areEqual(this.interpolator, boundsAnimationParams.interpolator) && this.animBounds == boundsAnimationParams.animBounds;
        }

        public final AnimationBounds getAnimBounds() {
            return this.animBounds;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final float getEndOffsetYDp() {
            return this.endOffsetYDp;
        }

        public final float getEndScale() {
            return this.endScale;
        }

        public final Interpolator getInterpolator() {
            return this.interpolator;
        }

        public final float getStartOffsetYDp() {
            return this.startOffsetYDp;
        }

        public final float getStartScale() {
            return this.startScale;
        }

        public int hashCode() {
            return this.animBounds.hashCode() + ((this.interpolator.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.endScale, ChangeSize$$ExternalSyntheticOutline0.m(this.startScale, ChangeSize$$ExternalSyntheticOutline0.m(this.endOffsetYDp, ChangeSize$$ExternalSyntheticOutline0.m(this.startOffsetYDp, Long.hashCode(this.durationMs) * 31, 31), 31), 31), 31)) * 31);
        }

        public String toString() {
            return "BoundsAnimationParams(durationMs=" + this.durationMs + ", startOffsetYDp=" + this.startOffsetYDp + ", endOffsetYDp=" + this.endOffsetYDp + ", startScale=" + this.startScale + ", endScale=" + this.endScale + ", interpolator=" + this.interpolator + ", animBounds=" + this.animBounds + ")";
        }

        public BoundsAnimationParams(long j, float f, float f2, float f3, float f4, Interpolator interpolator, AnimationBounds animationBounds) {
            this.durationMs = j;
            this.startOffsetYDp = f;
            this.endOffsetYDp = f2;
            this.startScale = f3;
            this.endScale = f4;
            this.interpolator = interpolator;
            this.animBounds = animationBounds;
        }
    }
}
