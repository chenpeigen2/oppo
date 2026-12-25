package com.android.systemui.statusbar.events;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.AnimatorSet;
import androidx.core.animation.ValueAnimator;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.R;
import com.android.systemui.statusbar.event.OplusSystemEventChipAnimationControllerEx;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.util.animation.AnimationUtil;
import com.oplus.systemui.statusbar.event.OplusSystemEventChipAnimationControllerExImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SystemEventChipAnimationControllerImpl implements SystemEventChipAnimationController {
    public FrameLayout animationWindowView;
    public final int chipMinWidth;
    private final StatusBarContentInsetsProvider contentInsetsProvider;
    private final Context context;
    private BackgroundAnimatableView currentAnimatedView;
    public final int dotSize;
    public boolean initialized;
    private final Lazy oplusSystemEventChipAnimationControllerEx$delegate;
    private final SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1 statusBarContentInsetsChangedListener;
    private final StatusBarWindowController statusBarWindowController;
    public ContextThemeWrapper themedContext;
    public int animationDirection = 1;
    private Rect chipBounds = new Rect();
    private Rect animRect = new Rect();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.events.SystemEventChipAnimationControllerImpl$onSystemEventAnimationFinish$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            BackgroundAnimatableView backgroundAnimatableView;
            SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl = this.this$0;
            if (systemEventChipAnimationControllerImpl.animationWindowView == null || (backgroundAnimatableView = systemEventChipAnimationControllerImpl.currentAnimatedView) == null) {
                return;
            }
            FrameLayout frameLayout = systemEventChipAnimationControllerImpl.animationWindowView;
            if (frameLayout == null) {
                frameLayout = null;
            }
            frameLayout.removeView(backgroundAnimatableView.getView());
        }
    }

    public SystemEventChipAnimationControllerImpl(Context context, StatusBarWindowController statusBarWindowController, StatusBarContentInsetsProvider statusBarContentInsetsProvider) {
        this.context = context;
        this.statusBarWindowController = statusBarWindowController;
        this.contentInsetsProvider = statusBarContentInsetsProvider;
        this.chipMinWidth = context.getResources().getDimensionPixelSize(R.dimen.ongoing_appops_chip_min_animation_width);
        this.dotSize = context.getResources().getDimensionPixelSize(R.dimen.ongoing_appops_dot_diameter);
        SystemEventChipAnimationControllerImpl$$ExternalSyntheticLambda0 systemEventChipAnimationControllerImpl$$ExternalSyntheticLambda0 = new SystemEventChipAnimationControllerImpl$$ExternalSyntheticLambda0();
        systemEventChipAnimationControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusSystemEventChipAnimationControllerEx$delegate = LazyKt__LazyJVMKt.lazy(systemEventChipAnimationControllerImpl$$ExternalSyntheticLambda0);
        SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1 systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1 = new SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1();
        systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarContentInsetsChangedListener = systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1;
    }

    public static final void access$updateAnimatedBoundsX(SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl, int i) {
        View view;
        BackgroundAnimatableView backgroundAnimatableView = systemEventChipAnimationControllerImpl.currentAnimatedView;
        if (backgroundAnimatableView == null || (view = backgroundAnimatableView.getView()) == null) {
            return;
        }
        view.setTranslationX(i);
    }

    public static final void access$updateAnimatedViewBoundsHeight(SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl, int i, int i2) {
        Rect rect = systemEventChipAnimationControllerImpl.animRect;
        float f = i / 2.0f;
        rect.set(rect.left, i2 - MathKt.roundToInt(f), systemEventChipAnimationControllerImpl.animRect.right, MathKt.roundToInt(f) + i2);
        systemEventChipAnimationControllerImpl.updateCurrentAnimatedView();
    }

    public static final void access$updateAnimatedViewBoundsWidth(SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl, int i) {
        int i2 = systemEventChipAnimationControllerImpl.animationDirection;
        Rect rect = systemEventChipAnimationControllerImpl.animRect;
        if (i2 == 1) {
            rect.set(systemEventChipAnimationControllerImpl.getChipRight() - i, systemEventChipAnimationControllerImpl.animRect.top, systemEventChipAnimationControllerImpl.getChipRight(), systemEventChipAnimationControllerImpl.animRect.bottom);
        } else {
            rect.set(systemEventChipAnimationControllerImpl.getChipLeft(), systemEventChipAnimationControllerImpl.animRect.top, systemEventChipAnimationControllerImpl.getChipLeft() + i, systemEventChipAnimationControllerImpl.animRect.bottom);
        }
        systemEventChipAnimationControllerImpl.updateCurrentAnimatedView();
    }

    @VisibleForTesting
    public static /* synthetic */ void getChipBounds$annotations() {
    }

    private final int getChipLeft() {
        return this.chipBounds.left;
    }

    private final int getChipRight() {
        return this.chipBounds.right;
    }

    private final int getChipWidth() {
        return this.chipBounds.width();
    }

    @VisibleForTesting
    public static /* synthetic */ void getInitialized$annotations() {
    }

    private final OplusSystemEventChipAnimationControllerEx getOplusSystemEventChipAnimationControllerEx() {
        return (OplusSystemEventChipAnimationControllerEx) this.oplusSystemEventChipAnimationControllerEx$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public void announceForAccessibility(String str) {
        View view;
        OplusSystemEventChipAnimationControllerEx oplusSystemEventChipAnimationControllerEx = getOplusSystemEventChipAnimationControllerEx();
        oplusSystemEventChipAnimationControllerEx.getClass();
        if (oplusSystemEventChipAnimationControllerEx instanceof OplusSystemEventChipAnimationControllerExImpl) {
            getOplusSystemEventChipAnimationControllerEx().announceForAccessibility(str);
            return;
        }
        BackgroundAnimatableView backgroundAnimatableView = this.currentAnimatedView;
        if (backgroundAnimatableView == null || (view = backgroundAnimatableView.getView()) == null) {
            return;
        }
        view.setStateDescription(str);
    }

    public final Rect getChipBounds() {
        return this.chipBounds;
    }

    public final boolean getInitialized() {
        return this.initialized;
    }

    public final void measure(View view) {
        FrameLayout frameLayout = this.animationWindowView;
        if (frameLayout == null) {
            frameLayout = null;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(((View) frameLayout.getParent()).getWidth(), Integer.MIN_VALUE);
        FrameLayout frameLayout2 = this.animationWindowView;
        view.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(((View) (frameLayout2 != null ? frameLayout2 : null).getParent()).getHeight(), Integer.MIN_VALUE));
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public /* bridge */ /* synthetic */ Animator onHidePersistentDot() {
        return super.onHidePersistentDot();
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public Animator onSystemEventAnimationBegin() {
        View contentView;
        OplusSystemEventChipAnimationControllerEx oplusSystemEventChipAnimationControllerEx = getOplusSystemEventChipAnimationControllerEx();
        oplusSystemEventChipAnimationControllerEx.getClass();
        if (oplusSystemEventChipAnimationControllerEx instanceof OplusSystemEventChipAnimationControllerExImpl) {
            return getOplusSystemEventChipAnimationControllerEx().onSystemEventAnimationBegin();
        }
        this.animRect.set(this.chipBounds);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        AnimationUtil.Companion.getClass();
        valueAnimatorOfFloat.setStartDelay(AnimationUtil.Companion.getFrames(7));
        valueAnimatorOfFloat.setDuration(AnimationUtil.Companion.getFrames(5));
        valueAnimatorOfFloat.setInterpolator(null);
        SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(7);
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1.this$0 = this;
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1.$this_apply = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1);
        BackgroundAnimatableView backgroundAnimatableView = this.currentAnimatedView;
        if (backgroundAnimatableView != null && (contentView = backgroundAnimatableView.getContentView()) != null) {
            contentView.setAlpha(0.0f);
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setStartDelay(AnimationUtil.Companion.getFrames(10));
        valueAnimatorOfFloat2.setDuration(AnimationUtil.Companion.getFrames(10));
        valueAnimatorOfFloat2.setInterpolator(null);
        SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(8);
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12.this$0 = this;
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12.$this_apply = valueAnimatorOfFloat2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.chipMinWidth, getChipWidth());
        valueAnimatorOfInt.setStartDelay(AnimationUtil.Companion.getFrames(7));
        valueAnimatorOfInt.setDuration(AnimationUtil.Companion.getFrames(23));
        valueAnimatorOfInt.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_BAR_X_MOVE_IN);
        SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(0);
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13.this$0 = this;
        systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13.$this_apply = valueAnimatorOfInt;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfInt);
        return animatorSet;
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public Animator onSystemEventAnimationFinish(boolean z) {
        AnimatorSet animatorSet;
        OplusSystemEventChipAnimationControllerEx oplusSystemEventChipAnimationControllerEx = getOplusSystemEventChipAnimationControllerEx();
        oplusSystemEventChipAnimationControllerEx.getClass();
        if (oplusSystemEventChipAnimationControllerEx instanceof OplusSystemEventChipAnimationControllerExImpl) {
            return getOplusSystemEventChipAnimationControllerEx().onSystemEventAnimationFinish(z);
        }
        this.animRect.set(this.chipBounds);
        int i = 3;
        int i2 = 1;
        int i3 = 5;
        int i4 = 2;
        int i5 = 6;
        int i6 = this.chipMinWidth;
        if (z) {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getChipWidth(), i6);
            AnimationUtil.Companion.getClass();
            valueAnimatorOfInt.setDuration(AnimationUtil.Companion.getFrames(9));
            valueAnimatorOfInt.setInterpolator(SystemStatusAnimationSchedulerKt.getSTATUS_CHIP_WIDTH_TO_DOT_KEYFRAME_1());
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(i3);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1.$this_apply = valueAnimatorOfInt;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1);
            int i7 = this.dotSize;
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i6, i7);
            valueAnimatorOfInt2.setStartDelay(AnimationUtil.Companion.getFrames(9));
            valueAnimatorOfInt2.setDuration(AnimationUtil.Companion.getFrames(20));
            valueAnimatorOfInt2.setInterpolator(SystemStatusAnimationSchedulerKt.getSTATUS_CHIP_WIDTH_TO_DOT_KEYFRAME_2());
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(i5);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12.$this_apply = valueAnimatorOfInt2;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt2.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$12);
            int i8 = i7 * 2;
            Rect rect = this.chipBounds;
            int iHeight = (rect.height() / 2) + rect.top;
            ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(this.chipBounds.height(), i8);
            valueAnimatorOfInt3.setStartDelay(AnimationUtil.Companion.getFrames(8));
            valueAnimatorOfInt3.setDuration(AnimationUtil.Companion.getFrames(6));
            valueAnimatorOfInt3.setInterpolator(SystemStatusAnimationSchedulerKt.getSTATUS_CHIP_HEIGHT_TO_DOT_KEYFRAME_1());
            SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1 systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1 = new SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1(0);
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1.this$0 = this;
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1.$this_apply = valueAnimatorOfInt3;
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1.$chipVerticalCenter = iHeight;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt3.addUpdateListener(systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1);
            ValueAnimator valueAnimatorOfInt4 = ValueAnimator.ofInt(i8, i7);
            valueAnimatorOfInt4.setStartDelay(AnimationUtil.Companion.getFrames(14));
            valueAnimatorOfInt4.setDuration(AnimationUtil.Companion.getFrames(15));
            valueAnimatorOfInt4.setInterpolator(SystemStatusAnimationSchedulerKt.getSTATUS_CHIP_HEIGHT_TO_DOT_KEYFRAME_2());
            SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1 systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$12 = new SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1(i2);
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$12.this$0 = this;
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$12.$this_apply = valueAnimatorOfInt4;
            systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$12.$chipVerticalCenter = iHeight;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt4.addUpdateListener(systemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$12);
            ValueAnimator valueAnimatorOfInt5 = ValueAnimator.ofInt(0, i7);
            valueAnimatorOfInt5.setStartDelay(AnimationUtil.Companion.getFrames(3));
            valueAnimatorOfInt5.setDuration(AnimationUtil.Companion.getFrames(11));
            valueAnimatorOfInt5.setInterpolator(SystemStatusAnimationSchedulerKt.getSTATUS_CHIP_MOVE_TO_DOT());
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(4);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13.$this_apply = valueAnimatorOfInt5;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt5.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$13);
            animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2, valueAnimatorOfInt3, valueAnimatorOfInt4, valueAnimatorOfInt5);
        } else {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            AnimationUtil.Companion.getClass();
            valueAnimatorOfFloat.setStartDelay(AnimationUtil.Companion.getFrames(6));
            valueAnimatorOfFloat.setDuration(AnimationUtil.Companion.getFrames(6));
            valueAnimatorOfFloat.setInterpolator(null);
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$14 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(i2);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$14.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$14.$this_apply = valueAnimatorOfFloat;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$14);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(AnimationUtil.Companion.getFrames(5));
            valueAnimatorOfFloat2.setInterpolator(null);
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$15 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(i4);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$15.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$15.$this_apply = valueAnimatorOfFloat2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$15);
            ValueAnimator valueAnimatorOfInt6 = ValueAnimator.ofInt(getChipWidth(), i6);
            valueAnimatorOfInt6.setDuration(AnimationUtil.Companion.getFrames(23));
            valueAnimatorOfInt6.setInterpolator(SystemStatusAnimationSchedulerKt.STATUS_BAR_X_MOVE_OUT);
            SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$16 = new SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(i);
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$16.this$0 = this;
            systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$16.$this_apply = valueAnimatorOfInt6;
            VarHandle.storeStoreFence();
            valueAnimatorOfInt6.addUpdateListener(systemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$16);
            animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfInt6);
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        animatorSet.addListener(anonymousClass1);
        return animatorSet;
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public /* bridge */ /* synthetic */ Animator onSystemStatusAnimationTransitionToPersistentDot(String str, List list) {
        return super.onSystemStatusAnimationTransitionToPersistentDot(str, list);
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public void prepareChipAnimation(Function1 function1) {
        OplusSystemEventChipAnimationControllerEx oplusSystemEventChipAnimationControllerEx = getOplusSystemEventChipAnimationControllerEx();
        oplusSystemEventChipAnimationControllerEx.getClass();
        if (oplusSystemEventChipAnimationControllerEx instanceof OplusSystemEventChipAnimationControllerExImpl) {
            getOplusSystemEventChipAnimationControllerEx().prepareChipAnimation(function1);
            return;
        }
        if (!this.initialized) {
            OplusSystemEventChipAnimationControllerEx oplusSystemEventChipAnimationControllerEx2 = getOplusSystemEventChipAnimationControllerEx();
            oplusSystemEventChipAnimationControllerEx2.getClass();
            if (oplusSystemEventChipAnimationControllerEx2 instanceof OplusSystemEventChipAnimationControllerExImpl) {
                getOplusSystemEventChipAnimationControllerEx().init();
            } else {
                this.initialized = true;
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.context, R.style.Theme_SystemUI_QuickSettings);
                this.themedContext = contextThemeWrapper;
                this.animationWindowView = (FrameLayout) LayoutInflater.from(contextThemeWrapper).inflate(R.layout.system_event_animation_window, (ViewGroup) null);
                ContextThemeWrapper contextThemeWrapper2 = this.themedContext;
                if (contextThemeWrapper2 == null) {
                    contextThemeWrapper2 = null;
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, contextThemeWrapper2.getResources().getDimensionPixelSize(R.dimen.status_bar_height));
                layoutParams.gravity = 8388661;
                StatusBarWindowController statusBarWindowController = this.statusBarWindowController;
                if (statusBarWindowController != null) {
                    FrameLayout frameLayout = this.animationWindowView;
                    if (frameLayout == null) {
                        frameLayout = null;
                    }
                    ((StatusBarWindowControllerImpl) statusBarWindowController).addViewToWindow(frameLayout, layoutParams);
                }
                FrameLayout frameLayout2 = this.animationWindowView;
                if (frameLayout2 == null) {
                    frameLayout2 = null;
                }
                frameLayout2.setClipToPadding(false);
                FrameLayout frameLayout3 = this.animationWindowView;
                if (frameLayout3 == null) {
                    frameLayout3 = null;
                }
                frameLayout3.setClipChildren(false);
                StatusBarContentInsetsProvider statusBarContentInsetsProvider = this.contentInsetsProvider;
                SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1 systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1 = this.statusBarContentInsetsChangedListener;
                StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider;
                statusBarContentInsetsProviderImpl.getClass();
                statusBarContentInsetsProviderImpl.addCallback((StatusBarContentInsetsChangedListener) systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1);
            }
        }
        FrameLayout frameLayout4 = this.animationWindowView;
        if (frameLayout4 == null) {
            frameLayout4 = null;
        }
        this.animationDirection = frameLayout4.isLayoutRtl() ? 2 : 1;
        Insets statusBarContentInsetsForCurrentRotation = this.contentInsetsProvider.getStatusBarContentInsetsForCurrentRotation();
        ContextThemeWrapper contextThemeWrapper3 = this.themedContext;
        if (contextThemeWrapper3 == null) {
            contextThemeWrapper3 = null;
        }
        BackgroundAnimatableView backgroundAnimatableView = (BackgroundAnimatableView) function1.invoke(contextThemeWrapper3);
        FrameLayout frameLayout5 = this.animationWindowView;
        if (frameLayout5 == null) {
            frameLayout5 = null;
        }
        View view = backgroundAnimatableView.getView();
        FrameLayout frameLayout6 = this.animationWindowView;
        int i = (frameLayout6 != null ? frameLayout6 : null).isLayoutRtl() ? statusBarContentInsetsForCurrentRotation.left : statusBarContentInsetsForCurrentRotation.right;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 8388629;
        layoutParams2.setMarginEnd(i);
        frameLayout5.addView(view, layoutParams2);
        backgroundAnimatableView.getView().setAlpha(0.0f);
        if (backgroundAnimatableView.getView().isAttachedToWindow()) {
            measure(backgroundAnimatableView.getView());
            updateChipBounds(backgroundAnimatableView, this.contentInsetsProvider.getStatusBarContentAreaForCurrentRotation());
        } else {
            View view2 = backgroundAnimatableView.getView();
            SystemEventChipAnimationControllerImpl$prepareChipAnimation$1$1 systemEventChipAnimationControllerImpl$prepareChipAnimation$1$1 = new SystemEventChipAnimationControllerImpl$prepareChipAnimation$1$1();
            systemEventChipAnimationControllerImpl$prepareChipAnimation$1$1.this$0 = this;
            systemEventChipAnimationControllerImpl$prepareChipAnimation$1$1.$it = backgroundAnimatableView;
            VarHandle.storeStoreFence();
            view2.addOnAttachStateChangeListener(systemEventChipAnimationControllerImpl$prepareChipAnimation$1$1);
        }
        this.currentAnimatedView = backgroundAnimatableView;
    }

    public final void setChipBounds(Rect rect) {
        this.chipBounds = rect;
    }

    public final void setInitialized(boolean z) {
        this.initialized = z;
    }

    @Override // com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public final void stop() {
        OplusSystemEventChipAnimationControllerEx oplusSystemEventChipAnimationControllerEx = getOplusSystemEventChipAnimationControllerEx();
        oplusSystemEventChipAnimationControllerEx.getClass();
        if (oplusSystemEventChipAnimationControllerEx instanceof OplusSystemEventChipAnimationControllerExImpl) {
            getOplusSystemEventChipAnimationControllerEx().getClass();
            return;
        }
        StatusBarContentInsetsProvider statusBarContentInsetsProvider = this.contentInsetsProvider;
        SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1 systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1 = this.statusBarContentInsetsChangedListener;
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider;
        statusBarContentInsetsProviderImpl.getClass();
        statusBarContentInsetsProviderImpl.removeCallback((StatusBarContentInsetsChangedListener) systemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1);
    }

    public final void updateChipBounds(BackgroundAnimatableView backgroundAnimatableView, Rect rect) {
        int chipWidth;
        int chipWidth2;
        int iHeight = ((rect.height() - backgroundAnimatableView.getView().getMeasuredHeight()) / 2) + rect.top;
        int measuredHeight = backgroundAnimatableView.getView().getMeasuredHeight() + iHeight;
        if (this.animationDirection == 1) {
            chipWidth = rect.right;
            chipWidth2 = chipWidth - backgroundAnimatableView.getChipWidth();
        } else {
            int i = rect.left;
            chipWidth = backgroundAnimatableView.getChipWidth() + i;
            chipWidth2 = i;
        }
        Rect rect2 = new Rect(chipWidth2, iHeight, chipWidth, measuredHeight);
        this.chipBounds = rect2;
        this.animRect.set(rect2);
    }

    public final void updateCurrentAnimatedView() {
        BackgroundAnimatableView backgroundAnimatableView = this.currentAnimatedView;
        if (backgroundAnimatableView != null) {
            Rect rect = this.animRect;
            backgroundAnimatableView.setBoundsForAnimation(rect.left, rect.top, rect.right, rect.bottom);
        }
    }
}
