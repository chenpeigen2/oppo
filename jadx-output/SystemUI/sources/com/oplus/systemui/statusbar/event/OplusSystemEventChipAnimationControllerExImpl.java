package com.oplus.systemui.statusbar.event;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.animation.Animator;
import androidx.core.animation.PathInterpolator;
import androidx.core.animation.ValueAnimator;
import com.android.systemui.R;
import com.android.systemui.privacy.OngoingPrivacyChip;
import com.android.systemui.statusbar.event.OplusSystemEventChipAnimationControllerEx;
import com.android.systemui.statusbar.events.BackgroundAnimatableView;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusSystemEventChipAnimationControllerExImpl extends OplusSystemEventChipAnimationControllerEx {
    public static final Companion Companion = new Companion();
    private static final PathInterpolator PATH_INTERPOLATOR = new PathInterpolator(0.0f, 0.0f, 0.33f, 1.0f);
    private FrameLayout animationWindowView;
    private final Context context;
    private BackgroundAnimatableView currentAnimatedView;
    public boolean initialized;
    private final StatusBarWindowController statusBarWindowController;
    public ContextThemeWrapper themedContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public OplusSystemEventChipAnimationControllerExImpl(Context context, StatusBarWindowController statusBarWindowController) {
        super(context, statusBarWindowController);
        this.context = context;
        this.statusBarWindowController = statusBarWindowController;
    }

    @Override // com.android.systemui.statusbar.event.OplusSystemEventChipAnimationControllerEx, com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public void announceForAccessibility(String str) {
        View view;
        BackgroundAnimatableView backgroundAnimatableView = this.currentAnimatedView;
        if (backgroundAnimatableView == null || (view = backgroundAnimatableView.getView()) == null) {
            return;
        }
        view.setStateDescription(str);
    }

    @Override // com.android.systemui.statusbar.event.OplusSystemEventChipAnimationControllerEx
    public final void init() {
        this.initialized = true;
        this.themedContext = new ContextThemeWrapper(this.context, R.style.Theme_SystemUI_QuickSettings);
        StatusBarWindowController statusBarWindowController = this.statusBarWindowController;
        if (statusBarWindowController != null) {
            this.animationWindowView = (FrameLayout) ((StatusBarWindowControllerImpl) statusBarWindowController).getStatusBarWindowView().findViewById(R.id.privacy_chip_window);
        }
    }

    @Override // com.android.systemui.statusbar.event.OplusSystemEventChipAnimationControllerEx, com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public /* bridge */ /* synthetic */ Animator onHidePersistentDot() {
        return super.onHidePersistentDot();
    }

    @Override // com.android.systemui.statusbar.event.OplusSystemEventChipAnimationControllerEx, com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public Animator onSystemEventAnimationBegin() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(333L);
        valueAnimatorOfFloat.setInterpolator(PATH_INTERPOLATOR);
        OplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationBegin$1$1 oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationBegin$1$1 = new OplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationBegin$1$1();
        oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationBegin$1$1.this$0 = this;
        oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationBegin$1$1.$this_apply = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationBegin$1$1);
        return valueAnimatorOfFloat;
    }

    @Override // com.android.systemui.statusbar.event.OplusSystemEventChipAnimationControllerEx, com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public Animator onSystemEventAnimationFinish(boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(333L);
        valueAnimatorOfFloat.setInterpolator(PATH_INTERPOLATOR);
        BackgroundAnimatableView backgroundAnimatableView = this.currentAnimatedView;
        View view = null;
        View view2 = backgroundAnimatableView != null ? backgroundAnimatableView.getView() : null;
        View childAt = view2 instanceof OngoingPrivacyChip ? (OngoingPrivacyChip) view2 : null;
        if (childAt != null) {
            while (true) {
                if (!(childAt instanceof ViewGroup)) {
                    break;
                }
                ViewGroup viewGroup = (ViewGroup) childAt;
                if (viewGroup.getChildCount() == 0) {
                    break;
                }
                childAt = viewGroup.getChildAt(0);
                if (childAt instanceof ImageView) {
                    view = childAt;
                    break;
                }
                childAt.getClass();
            }
        }
        int width = view != null ? view.getWidth() : 0;
        int height = view != null ? view.getHeight() : 0;
        OplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$1$1 oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$1$1 = new OplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$1$1();
        oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$1$1.$this_apply = valueAnimatorOfFloat;
        oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$1$1.this$0 = this;
        oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$1$1.$actualAnimatedView = view;
        oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$1$1.$startWidth = width;
        oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$1$1.$startHeight = height;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$1$1);
        OplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$lambda$7$$inlined$doOnEnd$1 oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$lambda$7$$inlined$doOnEnd$1 = new OplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$lambda$7$$inlined$doOnEnd$1();
        oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$lambda$7$$inlined$doOnEnd$1.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addListener(oplusSystemEventChipAnimationControllerExImpl$onSystemEventAnimationFinish$lambda$7$$inlined$doOnEnd$1);
        return valueAnimatorOfFloat;
    }

    @Override // com.android.systemui.statusbar.event.OplusSystemEventChipAnimationControllerEx, com.android.systemui.statusbar.events.SystemEventChipAnimationController, com.android.systemui.statusbar.events.SystemStatusAnimationCallback
    public /* bridge */ /* synthetic */ Animator onSystemStatusAnimationTransitionToPersistentDot(String str, List list) {
        return super.onSystemStatusAnimationTransitionToPersistentDot(str, list);
    }

    @Override // com.android.systemui.statusbar.event.OplusSystemEventChipAnimationControllerEx, com.android.systemui.statusbar.events.SystemEventChipAnimationController
    public void prepareChipAnimation(Function1 function1) {
        if (!this.initialized) {
            init();
        }
        ContextThemeWrapper contextThemeWrapper = this.themedContext;
        if (contextThemeWrapper == null) {
            contextThemeWrapper = null;
        }
        BackgroundAnimatableView backgroundAnimatableView = (BackgroundAnimatableView) function1.invoke(contextThemeWrapper);
        FrameLayout frameLayout = this.animationWindowView;
        if (frameLayout != null) {
            View view = backgroundAnimatableView.getView();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388629;
            frameLayout.addView(view, layoutParams);
            backgroundAnimatableView.getView().setAlpha(0.0f);
        }
        this.currentAnimatedView = backgroundAnimatableView;
    }
}
