package com.android.wm.shell.splitscreen;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.animation.SizeChangeAnimation;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.animation.Interpolators;
import java.util.function.Consumer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitTransitionAnimations {
    public static final Companion Companion = new Companion(null);
    private static final long SIZE_CHANGE_ANIMATION_DURATION = 500;

    private final Animator buildSizeChangeAnimation(TransitionInfo.Change change, SurfaceControl.Transaction transaction, Rect rect, Rect rect2, Consumer<Animator> consumer) {
        SizeChangeAnimation sizeChangeAnimation = new SizeChangeAnimation(rect, rect2);
        sizeChangeAnimation.initialize(change.getLeash(), change.getSnapshot(), transaction);
        ValueAnimator valueAnimatorBuildAnimator = sizeChangeAnimation.buildAnimator(change.getLeash(), change.getSnapshot(), consumer);
        valueAnimatorBuildAnimator.setDuration(500L);
        valueAnimatorBuildAnimator.setInterpolator(Interpolators.EMPHASIZED);
        return valueAnimatorBuildAnimator;
    }

    public final Animator buildDismissAnimation(TransitionInfo.Change change, SurfaceControl.Transaction transaction, Rect rect, Rect rect2, float f, Consumer<Animator> consumer) {
        boolean z = change.getMode() == 6 && change.getSnapshot() != null;
        boolean zIsClosingMode = TransitionUtil.isClosingMode(change.getMode());
        if (!z && !zIsClosingMode) {
            return null;
        }
        transaction.setCornerRadius(change.getLeash(), f);
        if (!zIsClosingMode) {
            return buildSizeChangeAnimation(change, transaction, change.getStartAbsBounds(), change.getEndAbsBounds(), consumer);
        }
        if (Intrinsics.areEqual(change.getStartAbsBounds(), rect)) {
            rect = rect2;
        }
        return buildSizeChangeAnimation(change, transaction, change.getStartAbsBounds(), calculateExitBounds(change.getStartAbsBounds(), rect, change.getEndAbsBounds()), consumer);
    }

    public final Rect calculateExitBounds(Rect rect, Rect rect2, Rect rect3) {
        Rect rect4 = new Rect(rect);
        int i = rect3.left;
        int i2 = rect2.left;
        if (i < i2) {
            rect4.right = rect4.left;
            rect4.offset(rect.right - i2, 0);
        } else {
            int i3 = rect3.right;
            int i4 = rect2.right;
            if (i3 > i4) {
                rect4.left = rect4.right;
                rect4.offset(rect.left - i4, 0);
            }
        }
        int i5 = rect3.top;
        int i6 = rect2.top;
        if (i5 < i6) {
            rect4.bottom = rect4.top;
            rect4.offset(0, rect.bottom - i6);
            return rect4;
        }
        int i7 = rect3.bottom;
        int i8 = rect2.bottom;
        if (i7 > i8) {
            rect4.top = rect4.bottom;
            rect4.offset(0, rect.top - i8);
        }
        return rect4;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
