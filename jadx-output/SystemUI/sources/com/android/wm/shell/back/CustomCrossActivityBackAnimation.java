package com.android.wm.shell.back;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Handler;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.window.BackMotionEvent;
import android.window.BackNavigationInfo;
import com.android.internal.policy.TransitionAnimation;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.back.CrossActivityBackAnimation;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.util.Optional;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CustomCrossActivityBackAnimation extends CrossActivityBackAnimation {
    public static final Companion Companion = new Companion(null);
    private static final long MAX_POST_COMMIT_ANIM_DURATION = 2000;
    private static final float PRE_COMMIT_MAX_PROGRESS = 0.2f;
    private final boolean allowEnteringYShift;
    private Animation closeAnimation;
    private final CustomAnimationLoader customAnimationLoader;
    private Animation enterAnimation;
    private final Transformation transformation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class AnimationLoadResult {
        private int backgroundColor;
        private Animation closeAnimation;
        private Animation enterAnimation;

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final Animation getCloseAnimation() {
            return this.closeAnimation;
        }

        public final Animation getEnterAnimation() {
            return this.enterAnimation;
        }

        public final void setBackgroundColor(int i) {
            this.backgroundColor = i;
        }

        public final void setCloseAnimation(Animation animation) {
            this.closeAnimation = animation;
        }

        public final void setEnterAnimation(Animation animation) {
            this.enterAnimation = animation;
        }
    }

    public CustomCrossActivityBackAnimation(Context context, BackAnimationBackground backAnimationBackground, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @ShellMainThread Handler handler, Optional<BubbleController> optional) {
        this(context, backAnimationBackground, rootTaskDisplayAreaOrganizer, new SurfaceControl.Transaction(), new CustomAnimationLoader(new TransitionAnimation(context, false, "CustomCrossActivityBackAnimation")), handler, optional);
    }

    private final void applyTransform(SurfaceControl surfaceControl, RectF rectF, float f, Animation animation, CrossActivityBackAnimation.FlingMode flingMode) {
        this.transformation.clear();
        animation.getTransformationAt(f, this.transformation);
        applyTransform(surfaceControl, rectF, this.transformation.getAlpha(), this.transformation, flingMode);
    }

    private final float getPostCommitProgress(Animation animation, float f) {
        if (animation.getDuration() == 0) {
            return 1.0f;
        }
        return Math.min(1.0f, (getPostCommitAnimationDuration() / Math.min(MAX_POST_COMMIT_ANIM_DURATION, animation.getDuration())) * f);
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public void finishAnimation() {
        Animation animation = this.closeAnimation;
        if (animation != null) {
            animation.reset();
        }
        this.closeAnimation = null;
        Animation animation2 = this.enterAnimation;
        if (animation2 != null) {
            animation2.reset();
        }
        this.enterAnimation = null;
        this.transformation.clear();
        super.finishAnimation();
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public boolean getAllowEnteringYShift() {
        return this.allowEnteringYShift;
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public long getPostCommitAnimationDuration() {
        Animation animation = this.closeAnimation;
        animation.getClass();
        long duration = animation.getDuration();
        Animation animation2 = this.enterAnimation;
        animation2.getClass();
        return Math.min(MAX_POST_COMMIT_ANIM_DURATION, Math.max(duration, animation2.getDuration()));
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public Transformation getPreCommitEnteringBaseTransformation(float f) {
        this.transformation.clear();
        Animation animation = this.enterAnimation;
        animation.getClass();
        animation.getTransformationAt(f * 0.2f, this.transformation);
        return this.transformation;
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public void onPostCommitProgress(float f) {
        super.onPostCommitProgress(f);
        if (getClosingTarget() == null || getEnteringTarget() == null) {
            return;
        }
        CrossBackAnimationExt backAnimationExt = getBackAnimationExt();
        RemoteAnimationTarget closingTarget = getClosingTarget();
        SurfaceControl surfaceControl = closingTarget != null ? closingTarget.leash : null;
        RemoteAnimationTarget enteringTarget = getEnteringTarget();
        backAnimationExt.onGestureCommitted(surfaceControl, enteringTarget != null ? enteringTarget.leash : null, f);
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation, com.android.wm.shell.back.ShellBackAnimation
    public boolean prepareNextAnimation(BackNavigationInfo.CustomAnimationInfo customAnimationInfo, int i) {
        AnimationLoadResult animationLoadResultLoadAll;
        super.prepareNextAnimation(customAnimationInfo, i);
        if (customAnimationInfo == null || (animationLoadResultLoadAll = this.customAnimationLoader.loadAll(customAnimationInfo)) == null) {
            return false;
        }
        this.closeAnimation = animationLoadResultLoadAll.getCloseAnimation();
        this.enterAnimation = animationLoadResultLoadAll.getEnterAnimation();
        setCustomizedBackgroundColor(animationLoadResultLoadAll.getBackgroundColor());
        return true;
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public void preparePreCommitClosingRectMovement(int i) {
        getStartClosingRect().set(getBackAnimRect());
        getTargetClosingRect().set(getStartClosingRect());
        CrossActivityBackAnimationKt.scaleCentered$default(getTargetClosingRect(), 0.85f, 0.0f, 0.0f, 6, null);
        getTargetClosingRect().offset(i != 1 ? (getStartClosingRect().right - getTargetClosingRect().right) - getDisplayBoundsMargin() : (-getTargetClosingRect().left) + getDisplayBoundsMargin(), 0.0f);
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public void preparePreCommitEnteringRectMovement() {
        getStartEnteringRect().set(getStartClosingRect());
        getTargetEnteringRect().set(getStartClosingRect());
    }

    @Override // com.android.wm.shell.back.CrossActivityBackAnimation
    public void startBackAnimation(BackMotionEvent backMotionEvent) throws Resources.NotFoundException {
        super.startBackAnimation(backMotionEvent);
        if (this.closeAnimation == null || this.enterAnimation == null || getClosingTarget() == null || getEnteringTarget() == null) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, "Enter animation or close animation is null.", new Object[0]);
            return;
        }
        Animation animation = this.closeAnimation;
        animation.getClass();
        RemoteAnimationTarget closingTarget = getClosingTarget();
        closingTarget.getClass();
        CustomCrossActivityBackAnimationKt.initializeAnimation(animation, closingTarget.localBounds);
        Animation animation2 = this.enterAnimation;
        animation2.getClass();
        RemoteAnimationTarget enteringTarget = getEnteringTarget();
        enteringTarget.getClass();
        CustomCrossActivityBackAnimationKt.initializeAnimation(animation2, enteringTarget.localBounds);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CustomCrossActivityBackAnimation(Context context, BackAnimationBackground backAnimationBackground, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, SurfaceControl.Transaction transaction, CustomAnimationLoader customAnimationLoader, @ShellMainThread Handler handler, Optional<BubbleController> optional) {
        super(context, backAnimationBackground, rootTaskDisplayAreaOrganizer, transaction, handler, optional);
        this.customAnimationLoader = customAnimationLoader;
        this.transformation = new Transformation();
    }
}
