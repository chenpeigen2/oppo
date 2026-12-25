package com.android.systemui.screenshot.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Log;
import android.util.MathUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.window.DesktopExperienceFlags;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.systemui.R;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotAnimationController {
    public static final Companion Companion = new Companion();
    private static final DesktopExperienceFlags.DesktopExperienceFlag SCREENSHOT_DISMISSAL_SPRING = new DesktopExperienceFlags.DesktopExperienceFlag(ScreenshotAnimationController$Companion$SCREENSHOT_DISMISSAL_SPRING$1.INSTANCE, true, "com.android.systemui.screenshot_dismissal_spring");
    private static final String TAG = "ScreenshotAnimationController";
    private final View actionContainer;
    private Animator animator;
    private SpringAnimation dismissalSpring;
    private final List<View> fadeUI;
    public final Interpolator fastOutSlowIn;
    private final View flashView;
    private final ImageView screenshotPreview;
    private final ImageView scrollTransitionPreview;
    private final ImageView scrollingScrim;
    private final List<View> staticUI;
    private final ScreenshotShelfView view;
    private final ScreenshotViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final DesktopExperienceFlags.DesktopExperienceFlag getSCREENSHOT_DISMISSAL_SPRING() {
            return ScreenshotAnimationController.SCREENSHOT_DISMISSAL_SPRING;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ui.ScreenshotAnimationController$getActionsAnimator$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ScreenshotAnimationController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.actionContainer.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 1:
                    this.this$0.scrollingScrim.setImageTintList(ColorStateList.valueOf(Color.argb(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f, 0.0f, 0.0f)));
                    break;
                case 2:
                    Iterator it = this.this$0.fadeUI.iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                    break;
                case 3:
                    Iterator it2 = this.this$0.staticUI.iterator();
                    while (it2.hasNext()) {
                        ((View) it2.next()).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                    break;
                case 4:
                    this.this$0.screenshotPreview.setY(((Float) valueAnimator.getAnimatedValue()).floatValue() - (this.this$0.screenshotPreview.getHeight() / 2.0f));
                    break;
                case 5:
                    this.this$0.view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    this.this$0.view.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
                    break;
                case 6:
                    this.this$0.view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
                case 7:
                    this.this$0.scrollingScrim.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
                    break;
                default:
                    this.this$0.scrollTransitionPreview.setAlpha(1.0f - valueAnimator.getAnimatedFraction());
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ui.ScreenshotAnimationController$runLongScreenshotTransition$2, reason: invalid class name */
    public final class AnonymousClass2 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ Rect $destRect;
        public /* synthetic */ float $destinationScale;
        public /* synthetic */ float $startX;
        public /* synthetic */ float $startY;
        public /* synthetic */ ScreenshotAnimationController this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float fLerp = MathUtils.lerp(1.0f, this.$destinationScale, animatedFraction);
            this.this$0.scrollTransitionPreview.setScaleX(fLerp);
            this.this$0.scrollTransitionPreview.setScaleY(fLerp);
            this.this$0.scrollTransitionPreview.setX(MathUtils.lerp(this.$startX, this.$destRect.left, animatedFraction));
            this.this$0.scrollTransitionPreview.setY(MathUtils.lerp(this.$startY, this.$destRect.top, animatedFraction));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ui.ScreenshotAnimationController$startDismissal$2, reason: invalid class name and case insensitive filesystem */
    public final class C15792 implements DynamicAnimation.OnAnimationUpdateListener {
        public /* synthetic */ float $maxDistanceFadeout;
        public /* synthetic */ float $startingTranslation;
        public /* synthetic */ ScreenshotAnimationController this$0;

        public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
            this.this$0.view.setAlpha(MathUtils.lerp(1.0f, 0.0f, Math.abs(f - this.$startingTranslation) / this.$maxDistanceFadeout));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screenshot.ui.ScreenshotAnimationController$startDismissal$3, reason: invalid class name */
    public final class AnonymousClass3 implements DynamicAnimation.OnAnimationEndListener {
        public /* synthetic */ Function0 $onEnd;

        public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
            this.$onEnd.invoke();
        }
    }

    public ScreenshotAnimationController(ScreenshotShelfView screenshotShelfView, ScreenshotViewModel screenshotViewModel) {
        this.view = screenshotShelfView;
        this.viewModel = screenshotViewModel;
        this.screenshotPreview = (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_preview);
        this.scrollingScrim = (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_scrolling_scrim);
        this.scrollTransitionPreview = (ImageView) screenshotShelfView.requireViewById(R.id.screenshot_scrollable_preview);
        this.flashView = screenshotShelfView.requireViewById(R.id.screenshot_flash);
        this.actionContainer = screenshotShelfView.requireViewById(R.id.actions_container_background);
        this.fastOutSlowIn = AnimationUtils.loadInterpolator(screenshotShelfView.getContext(), android.R.interpolator.fast_out_slow_in);
        this.staticUI = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{screenshotShelfView.requireViewById(R.id.screenshot_preview_border), screenshotShelfView.requireViewById(R.id.screenshot_badge)});
        this.fadeUI = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{screenshotShelfView.requireViewById(R.id.screenshot_preview_border), screenshotShelfView.requireViewById(R.id.actions_container_background), screenshotShelfView.requireViewById(R.id.screenshot_badge), screenshotShelfView.requireViewById(R.id.screenshot_message_container)});
    }

    private final Animator getActionsAnimator() {
        float height = this.view.getHeight() - this.actionContainer.getTop();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(height, 0.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(this.fastOutSlowIn);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        this.actionContainer.setTranslationY(height);
        return valueAnimatorOfFloat;
    }

    public final void cancel() {
        Animator animator = this.animator;
        if (animator != null) {
            animator.cancel();
        }
        SpringAnimation springAnimation = this.dismissalSpring;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
    }

    public final void fadeForLongScreenshotTransition() {
        this.scrollingScrim.setImageTintBlendMode(BlendMode.SRC_ATOP);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.3f);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        Iterator<View> it = this.fadeUI.iterator();
        while (it.hasNext()) {
            it.next().setAlpha(0.0f);
        }
        this.screenshotPreview.setAlpha(0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.start();
    }

    public final void fadeForSharedTransition() {
        Animator animator = this.animator;
        if (animator != null) {
            animator.cancel();
        }
        SpringAnimation springAnimation = this.dismissalSpring;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        this.animator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final float getAdjustedVelocity(Float f) {
        if (f != null && Math.abs(f.floatValue()) >= 0.005f) {
            return Math.max(1.5f, Math.abs(f.floatValue())) * Math.signum(f.floatValue());
        }
        if (!SCREENSHOT_DISMISSAL_SPRING.isTrue()) {
            return this.view.getResources().getConfiguration().getLayoutDirection() == 0 ? -1.5f : 1.5f;
        }
        Rect rect = new Rect();
        this.view.getBoundsOnScreen(rect);
        return ((float) rect.centerX()) < ((float) this.view.getResources().getDisplayMetrics().widthPixels) / 2.0f ? -1.5f : 1.5f;
    }

    public final Animator getEntranceAnimation(Rect rect, boolean z, Function0 function0) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.view.setAlpha(1.0f);
        this.view.setTranslationX(0.0f);
        Rect rect2 = new Rect();
        this.screenshotPreview.getHitRect(rect2);
        int i = 4;
        int i2 = 0;
        int i3 = 1;
        int i4 = 2;
        if (rect2.width() == 0 || rect2.height() == 0) {
            Log.wtf(TAG, "screenshot preview target rect was empty, skipping animation");
            animatorSet = new AnimatorSet();
            ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(5);
            screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1.this$0 = this;
            VarHandle.storeStoreFence();
            animatorSet.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1);
        } else {
            float fWidth = rect.width() / rect2.width();
            float fHeight = rect.height() / rect2.height();
            PointF pointF = new PointF(rect.exactCenterX(), rect.exactCenterY());
            PointF pointF2 = new PointF(rect2.exactCenterX(), rect2.exactCenterY());
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(pointF.y, pointF2.y);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.setInterpolator(this.fastOutSlowIn);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.setDuration(234L);
            valueAnimatorOfFloat2.setInterpolator(this.fastOutSlowIn);
            ScreenshotAnimationController$getPreviewAnimator$3 screenshotAnimationController$getPreviewAnimator$3 = new ScreenshotAnimationController$getPreviewAnimator$3();
            screenshotAnimationController$getPreviewAnimator$3.this$0 = this;
            screenshotAnimationController$getPreviewAnimator$3.$startXScale = fWidth;
            screenshotAnimationController$getPreviewAnimator$3.$startYScale = fHeight;
            screenshotAnimationController$getPreviewAnimator$3.$startPos = pointF;
            screenshotAnimationController$getPreviewAnimator$3.$endPos = pointF2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(screenshotAnimationController$getPreviewAnimator$3);
            animatorSet = new AnimatorSet();
            animatorSet.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat);
            ScreenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1 screenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1 = new ScreenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1();
            screenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1.this$0 = this;
            screenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1.$endPos$inlined = pointF2;
            VarHandle.storeStoreFence();
            animatorSet.addListener(screenshotAnimationController$getPreviewAnimator$$inlined$doOnEnd$1);
            ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(6);
            screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12.this$0 = this;
            VarHandle.storeStoreFence();
            animatorSet.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12);
        }
        int i5 = 3;
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.flashView, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(133L);
            objectAnimatorOfFloat.setInterpolator(this.fastOutSlowIn);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.flashView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setDuration(217L);
            objectAnimatorOfFloat2.setInterpolator(this.fastOutSlowIn);
            ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$13 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(i4);
            screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$13.this$0 = this;
            VarHandle.storeStoreFence();
            objectAnimatorOfFloat.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$13);
            ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$14 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(i2);
            screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$14.this$0 = this;
            VarHandle.storeStoreFence();
            objectAnimatorOfFloat2.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$14);
            animatorSet2.play(objectAnimatorOfFloat2).after(objectAnimatorOfFloat);
            animatorSet2.play(animatorSet).with(objectAnimatorOfFloat2);
            ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$15 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(i5);
            screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$15.this$0 = this;
            VarHandle.storeStoreFence();
            animatorSet2.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$15);
        }
        Animator actionsAnimator = getActionsAnimator();
        animatorSet2.play(actionsAnimator).with(animatorSet);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f);
        valueAnimatorOfFloat3.setDuration(0L);
        valueAnimatorOfFloat3.setStartDelay(200L);
        ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1 screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1 = new ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1(1);
        screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1.$onTransitionEnd$inlined = function0;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addListener(screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1);
        animatorSet2.play(valueAnimatorOfFloat3).with(actionsAnimator);
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i5);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat4.addUpdateListener(anonymousClass12);
        animatorSet2.play(valueAnimatorOfFloat4).after(animatorSet);
        ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$16 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(i);
        screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$16.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet2.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$16);
        ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$17 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(i3);
        screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$17.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet2.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$17);
        this.animator = animatorSet2;
        return animatorSet2;
    }

    public final Animator getSwipeDismissAnimation(Float f) {
        Animator animator = this.animator;
        if (animator != null) {
            animator.cancel();
        }
        float adjustedVelocity = getAdjustedVelocity(f);
        int i = this.view.getResources().getDisplayMetrics().widthPixels;
        View view = this.actionContainer;
        float right = adjustedVelocity < 0.0f ? view.getRight() * (-1.0f) : i - view.getLeft();
        float translationX = right - this.view.getTranslationX();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.view.getTranslationX(), right);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(5);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        valueAnimatorOfFloat.setDuration((long) Math.abs(translationX / adjustedVelocity));
        ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(8);
        screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1);
        ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1 screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12 = new ScreenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$1(7);
        screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(screenshotAnimationController$getEntranceAnimation$$inlined$doOnEnd$12);
        this.animator = valueAnimatorOfFloat;
        return valueAnimatorOfFloat;
    }

    public final Animator getSwipeReturnAnimation() {
        Animator animator = this.animator;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.view.getTranslationX(), 0.0f);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(6);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        this.animator = valueAnimatorOfFloat;
        return valueAnimatorOfFloat;
    }

    public final void restoreUI() {
        SpringAnimation springAnimation = this.dismissalSpring;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        Animator animator = this.animator;
        if (animator != null) {
            animator.cancel();
        }
        Iterator<View> it = this.fadeUI.iterator();
        while (it.hasNext()) {
            it.next().setAlpha(1.0f);
        }
        this.screenshotPreview.setAlpha(1.0f);
    }

    public final Animator runLongScreenshotTransition(Rect rect, ScrollCaptureController.LongScreenshot longScreenshot, Runnable runnable) {
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(7);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        this.scrollTransitionPreview.setVisibility(0);
        this.scrollTransitionPreview.setImageBitmap(longScreenshot.toBitmap());
        float x = this.scrollTransitionPreview.getX();
        float y = this.scrollTransitionPreview.getY();
        int[] locationOnScreen = this.scrollTransitionPreview.getLocationOnScreen();
        rect.offset(((int) x) - locationOnScreen[0], ((int) y) - locationOnScreen[1]);
        this.scrollTransitionPreview.setPivotX(0.0f);
        this.scrollTransitionPreview.setPivotY(0.0f);
        this.scrollTransitionPreview.setAlpha(1.0f);
        float width = this.scrollTransitionPreview.getWidth() / longScreenshot.getWidth();
        Matrix matrix = new Matrix();
        matrix.setScale(width, width);
        matrix.postTranslate(longScreenshot.getLeft() * width, longScreenshot.getTop() * width);
        this.scrollTransitionPreview.setImageMatrix(matrix);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$destinationScale = rect.width() / this.scrollTransitionPreview.getWidth();
        anonymousClass2.this$0 = this;
        anonymousClass2.$startX = x;
        anonymousClass2.$destRect = rect;
        anonymousClass2.$startY = y;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(anonymousClass2);
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(8);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat3.addUpdateListener(anonymousClass12);
        ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1 screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1 = new ScreenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1(0);
        screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1.$onTransitionEnd$inlined = runnable;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addListener(screenshotAnimationController$runLongScreenshotTransition$$inlined$doOnEnd$1);
        animatorSet.play(valueAnimatorOfFloat2).with(valueAnimatorOfFloat).before(valueAnimatorOfFloat3);
        this.animator = animatorSet;
        return animatorSet;
    }

    public final void startDismissal(Float f, Function0 function0) {
        SpringAnimation springAnimation = this.dismissalSpring;
        if (springAnimation != null) {
            springAnimation.cancel();
        }
        Animator animator = this.animator;
        if (animator != null) {
            animator.cancel();
        }
        float adjustedVelocity = getAdjustedVelocity(f);
        float dimensionPixelOffset = this.view.getResources().getDimensionPixelOffset(R.dimen.dismissal_max_distance_fadeout);
        float translationX = this.view.getTranslationX();
        SpringAnimation springAnimation2 = new SpringAnimation(this.view, DynamicAnimation.TRANSLATION_X, (Math.signum(adjustedVelocity) * dimensionPixelOffset * 1.2f) + translationX);
        springAnimation2.setStartVelocity(adjustedVelocity * 1000.0f);
        springAnimation2.setStartValue(translationX);
        SpringForce spring = springAnimation2.getSpring();
        if (spring != null) {
            spring.setStiffness(200.0f);
        }
        SpringForce spring2 = springAnimation2.getSpring();
        if (spring2 != null) {
            spring2.setDampingRatio(1.0f);
        }
        this.dismissalSpring = springAnimation2;
        C15792 c15792 = new C15792();
        c15792.this$0 = this;
        c15792.$startingTranslation = translationX;
        c15792.$maxDistanceFadeout = dimensionPixelOffset;
        VarHandle.storeStoreFence();
        springAnimation2.addUpdateListener(c15792);
        SpringAnimation springAnimation3 = this.dismissalSpring;
        if (springAnimation3 != null) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.$onEnd = function0;
            VarHandle.storeStoreFence();
            springAnimation3.addEndListener(anonymousClass3);
        }
        SpringAnimation springAnimation4 = this.dismissalSpring;
        if (springAnimation4 != null) {
            springAnimation4.start();
        }
    }
}
