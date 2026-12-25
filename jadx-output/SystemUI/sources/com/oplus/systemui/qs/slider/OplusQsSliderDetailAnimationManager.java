package com.oplus.systemui.qs.slider;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.GhostView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.OneShotPreDrawListener;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.android.systemui.animation.LaunchableView;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.qs.base.res.BaseQSResPool;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.springtransition.FadeTransition;
import com.oplus.systemui.qs.base.springtransition.SpringTransition;
import com.oplus.systemui.qs.base.springtransition.SpringTransitionDelayManager;
import com.oplus.systemui.qs.base.springtransition.TranslationXTransition;
import com.oplus.systemui.qs.base.springtransition.TranslationYTransition;
import com.oplus.systemui.qs.base.springtransition.ViewRadiusProperty;
import com.oplus.systemui.qs.slider.OplusQsSliderDetailAnimationManager;
import com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsSliderDetailAnimationManager extends DetailAnimationManager {
    public static final Companion Companion = new Companion();
    private final SpringTransition boundsTransition;
    public float currentGhostAlpha;
    private final SpringTransition delayFadeTransition;
    private OplusQsBaseToggleSliderLayout fromSlider;
    private View ghostView;
    private final Lazy ghostViewMatrix$delegate;
    private final SpringTransition iconFadeTransition;
    public final boolean isGlobalTheme;
    private final SpringTransitionDelayManager manager;
    private final Spring seekbarIconSpringConfig;
    private final Spring seekbarSecondaryBoundsSpringConfig;
    private final Spring seekbarSecondarySpringConfig;
    private final int[] viewLocation;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationViews {
        private final OplusQsBaseToggleSliderLayout detailSlider;
        private final View detailToggle;
        private final OplusQsBaseToggleSliderLayout fromSlider;
        private final View fromToggle;
        private final View hookToggle;
        private final View temporarilyTipsContainer;
        private final View tileContainer;
        private final View titleView;

        public AnimationViews(OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout, View view, OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout2, View view2, View view3, View view4, View view5, View view6) {
            this.fromSlider = oplusQsBaseToggleSliderLayout;
            this.fromToggle = view;
            this.detailSlider = oplusQsBaseToggleSliderLayout2;
            this.detailToggle = view2;
            this.hookToggle = view3;
            this.titleView = view4;
            this.tileContainer = view5;
            this.temporarilyTipsContainer = view6;
        }

        public final OplusQsBaseToggleSliderLayout component1() {
            return this.fromSlider;
        }

        public final View component2() {
            return this.fromToggle;
        }

        public final OplusQsBaseToggleSliderLayout component3() {
            return this.detailSlider;
        }

        public final View component4() {
            return this.detailToggle;
        }

        public final View component5() {
            return this.hookToggle;
        }

        public final View component6() {
            return this.titleView;
        }

        public final View component7() {
            return this.tileContainer;
        }

        public final View component8() {
            return this.temporarilyTipsContainer;
        }

        public final AnimationViews copy(OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout, View view, OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout2, View view2, View view3, View view4, View view5, View view6) {
            return new AnimationViews(oplusQsBaseToggleSliderLayout, view, oplusQsBaseToggleSliderLayout2, view2, view3, view4, view5, view6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AnimationViews)) {
                return false;
            }
            AnimationViews animationViews = (AnimationViews) obj;
            return Intrinsics.areEqual(this.fromSlider, animationViews.fromSlider) && Intrinsics.areEqual(this.fromToggle, animationViews.fromToggle) && Intrinsics.areEqual(this.detailSlider, animationViews.detailSlider) && Intrinsics.areEqual(this.detailToggle, animationViews.detailToggle) && Intrinsics.areEqual(this.hookToggle, animationViews.hookToggle) && Intrinsics.areEqual(this.titleView, animationViews.titleView) && Intrinsics.areEqual(this.tileContainer, animationViews.tileContainer) && Intrinsics.areEqual(this.temporarilyTipsContainer, animationViews.temporarilyTipsContainer);
        }

        public final OplusQsBaseToggleSliderLayout getDetailSlider() {
            return this.detailSlider;
        }

        public final View getDetailToggle() {
            return this.detailToggle;
        }

        public final OplusQsBaseToggleSliderLayout getFromSlider() {
            return this.fromSlider;
        }

        public final View getFromToggle() {
            return this.fromToggle;
        }

        public final View getHookToggle() {
            return this.hookToggle;
        }

        public final View getTemporarilyTipsContainer() {
            return this.temporarilyTipsContainer;
        }

        public final View getTileContainer() {
            return this.tileContainer;
        }

        public final View getTitleView() {
            return this.titleView;
        }

        public final int hashCode() {
            return this.temporarilyTipsContainer.hashCode() + ((this.tileContainer.hashCode() + ((this.titleView.hashCode() + ((this.hookToggle.hashCode() + ((this.detailToggle.hashCode() + ((this.detailSlider.hashCode() + ((this.fromToggle.hashCode() + (this.fromSlider.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "AnimationViews(fromSlider=" + this.fromSlider + ", fromToggle=" + this.fromToggle + ", detailSlider=" + this.detailSlider + ", detailToggle=" + this.detailToggle + ", hookToggle=" + this.hookToggle + ", titleView=" + this.titleView + ", tileContainer=" + this.tileContainer + ", temporarilyTipsContainer=" + this.temporarilyTipsContainer + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusQsSliderDetailAnimationManager(View view) {
        super(view);
        OliveLinkConnector oliveLinkConnector = OliveLinkConnector.INSTANCE;
        final Spring springSafeSpring$default = OliveLinkConnector.safeSpring$default(oliveLinkConnector, OliveLinkConnector.SEP_QS_SERVER_NAME, "seekBar二级弹框", 0.18f, 0.4f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        this.seekbarSecondaryBoundsSpringConfig = springSafeSpring$default;
        final Spring springSafeSpring$default2 = OliveLinkConnector.safeSpring$default(oliveLinkConnector, OliveLinkConnector.SEP_QS_SERVER_NAME, "seekbarSecondarySpringConfig", 0.18f, 0.2f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        this.seekbarSecondarySpringConfig = springSafeSpring$default2;
        final Spring springSafeSpring$default3 = OliveLinkConnector.safeSpring$default(oliveLinkConnector, OliveLinkConnector.SEP_QS_SERVER_NAME, "seekbar icon", 0.2f, 0.4f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);
        this.seekbarIconSpringConfig = springSafeSpring$default3;
        this.manager = new SpringTransitionDelayManager((ViewGroup) view);
        final String str = "bounce";
        this.boundsTransition = new SpringTransition(str) { // from class: com.oplus.systemui.qs.slider.OplusQsSliderDetailAnimationManager$createSpringTransition$1
            @Override // com.oplus.systemui.qs.base.springtransition.SpringTransition
            public final COUISpringAnimation createSpringAnimation() {
                OplusQsSliderDetailAnimationManager.Companion companion = OplusQsSliderDetailAnimationManager.Companion;
                COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                COUISpringForce cOUISpringForce = new COUISpringForce();
                Spring spring = springSafeSpring$default;
                cOUISpringForce.setBounce(spring.bounce());
                cOUISpringForce.setResponse(spring.response());
                cOUISpringAnimation.setMinimumVisibleChange(0.001f);
                cOUISpringAnimation.setSpring(cOUISpringForce);
                cOUISpringAnimation.setStartVelocity(spring.velocity());
                cOUISpringAnimation.setStartValue(0.0f);
                return cOUISpringAnimation;
            }
        };
        final String str2 = "icon_fade";
        this.iconFadeTransition = new SpringTransition(str2) { // from class: com.oplus.systemui.qs.slider.OplusQsSliderDetailAnimationManager$createSpringTransition$1
            @Override // com.oplus.systemui.qs.base.springtransition.SpringTransition
            public final COUISpringAnimation createSpringAnimation() {
                OplusQsSliderDetailAnimationManager.Companion companion = OplusQsSliderDetailAnimationManager.Companion;
                COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                COUISpringForce cOUISpringForce = new COUISpringForce();
                Spring spring = springSafeSpring$default3;
                cOUISpringForce.setBounce(spring.bounce());
                cOUISpringForce.setResponse(spring.response());
                cOUISpringAnimation.setMinimumVisibleChange(0.001f);
                cOUISpringAnimation.setSpring(cOUISpringForce);
                cOUISpringAnimation.setStartVelocity(spring.velocity());
                cOUISpringAnimation.setStartValue(0.0f);
                return cOUISpringAnimation;
            }
        };
        final String str3 = "fade_delay";
        this.delayFadeTransition = new SpringTransition(str3) { // from class: com.oplus.systemui.qs.slider.OplusQsSliderDetailAnimationManager$createSpringTransition$1
            @Override // com.oplus.systemui.qs.base.springtransition.SpringTransition
            public final COUISpringAnimation createSpringAnimation() {
                OplusQsSliderDetailAnimationManager.Companion companion = OplusQsSliderDetailAnimationManager.Companion;
                COUISpringAnimation cOUISpringAnimation = new COUISpringAnimation(new FloatValueHolder());
                COUISpringForce cOUISpringForce = new COUISpringForce();
                Spring spring = springSafeSpring$default2;
                cOUISpringForce.setBounce(spring.bounce());
                cOUISpringForce.setResponse(spring.response());
                cOUISpringAnimation.setMinimumVisibleChange(0.001f);
                cOUISpringAnimation.setSpring(cOUISpringForce);
                cOUISpringAnimation.setStartVelocity(spring.velocity());
                cOUISpringAnimation.setStartValue(0.0f);
                return cOUISpringAnimation;
            }
        };
        this.viewLocation = new int[2];
        this.isGlobalTheme = BaseQSResPool.globalThemeApplied();
        this.ghostViewMatrix$delegate = LazyKt__LazyJVMKt.lazy(new OplusQsSliderDetailAnimationManager$$ExternalSyntheticLambda0());
        this.currentGhostAlpha = 1.0f;
        if (view.isAttachedToWindow()) {
            OplusQsSliderDetailAnimationManager$special$$inlined$doOnDetach$1 oplusQsSliderDetailAnimationManager$special$$inlined$doOnDetach$1 = new OplusQsSliderDetailAnimationManager$special$$inlined$doOnDetach$1();
            oplusQsSliderDetailAnimationManager$special$$inlined$doOnDetach$1.$this_doOnDetach = view;
            oplusQsSliderDetailAnimationManager$special$$inlined$doOnDetach$1.this$0 = this;
            VarHandle.storeStoreFence();
            view.addOnAttachStateChangeListener(oplusQsSliderDetailAnimationManager$special$$inlined$doOnDetach$1);
            return;
        }
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = this.fromSlider;
        if (oplusQsBaseToggleSliderLayout != null) {
            access$removeFromSliderGhost(this, oplusQsBaseToggleSliderLayout, oplusQsBaseToggleSliderLayout.getToggleView());
            access$resetFromSlider(this, oplusQsBaseToggleSliderLayout);
        }
        this.fromSlider = null;
    }

    public static final void access$removeFromSliderGhost(OplusQsSliderDetailAnimationManager oplusQsSliderDetailAnimationManager, View view, View view2) {
        if (oplusQsSliderDetailAnimationManager.ghostView == null) {
            return;
        }
        GhostView.removeGhost(view);
        oplusQsSliderDetailAnimationManager.ghostView = null;
        if (view2 != null) {
            view2.setScaleX(1.0f);
            view2.setScaleY(1.0f);
        }
    }

    public static final void access$resetFromSlider(OplusQsSliderDetailAnimationManager oplusQsSliderDetailAnimationManager, View view) {
        view.setVisibility(0);
        view.setScaleY(1.0f);
        view.setScaleX(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public static final void access$setAnimationViewsEndState(OplusQsSliderDetailAnimationManager oplusQsSliderDetailAnimationManager, AnimationViews animationViews, Rect rect, Rect rect2, Float f) {
        boolean z = oplusQsSliderDetailAnimationManager.isGlobalTheme;
        OplusQsBaseToggleSliderLayout detailSlider = animationViews.getDetailSlider();
        OplusQsBaseToggleSliderLayout fromSlider = animationViews.getFromSlider();
        View detailToggle = animationViews.getDetailToggle();
        if (oplusQsSliderDetailAnimationManager.isLaunching) {
            detailSlider.setTranslationX(0.0f);
            detailSlider.setTranslationY(0.0f);
            if (f != null) {
                detailSlider.setTransitionRadius(f.floatValue());
            }
            detailToggle.setVisibility(4);
        } else {
            detailSlider.setTranslationX(rect2.exactCenterX() - rect.exactCenterX());
            detailSlider.setTranslationY(rect2.exactCenterY() - rect.exactCenterY());
            if (f != null) {
                detailSlider.setTransitionRadius(f.floatValue() / ((detailSlider.getScaleY() + detailSlider.getScaleX()) / 2.0f));
            }
            detailToggle.setVisibility(z ? 4 : 0);
        }
        fromSlider.setVisibility(4);
        detailSlider.setVisibility((z && oplusQsSliderDetailAnimationManager.isLaunching) ? 4 : 0);
        animationViews.getHookToggle().setVisibility(!oplusQsSliderDetailAnimationManager.isLaunching ? 4 : 0);
        animationViews.getTemporarilyTipsContainer().setVisibility(!oplusQsSliderDetailAnimationManager.isLaunching ? 4 : 0);
        animationViews.getTitleView().setVisibility(!oplusQsSliderDetailAnimationManager.isLaunching ? 4 : 0);
        animationViews.getTileContainer().setVisibility(oplusQsSliderDetailAnimationManager.isLaunching ? 0 : 4);
    }

    public static AnimationViews getAnimationViews(View view, Pair pair) {
        View toggleView;
        Object first = pair.getFirst();
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = first instanceof OplusQsBaseToggleSliderLayout ? (OplusQsBaseToggleSliderLayout) first : null;
        if (oplusQsBaseToggleSliderLayout != null && (toggleView = oplusQsBaseToggleSliderLayout.getToggleView()) != null) {
            OplusQsDetailRootView oplusQsDetailRootView = (OplusQsDetailRootView) view;
            OplusQsDetailToggleSliderLayout slider = oplusQsDetailRootView.getSlider();
            View hookToggleView = oplusQsDetailRootView.getHookToggleView();
            TextView titleTextView = oplusQsDetailRootView.getTitleTextView();
            RelativeLayout temporarilyTipsContainer = oplusQsDetailRootView.getTemporarilyTipsContainer();
            View toggleView2 = slider.getToggleView();
            if (toggleView2 != null) {
                return new AnimationViews(oplusQsBaseToggleSliderLayout, toggleView, slider, toggleView2, hookToggleView, titleTextView, oplusQsDetailRootView.getTilesContainer(), temporarilyTipsContainer);
            }
        }
        return null;
    }

    private final Matrix getGhostViewMatrix() {
        return (Matrix) this.ghostViewMatrix$delegate.getValue();
    }

    public final void beginTransition(AnimationViews animationViews, Float f, Float f2, Rect rect, Rect rect2) {
        this.manager.cancelTransition();
        OplusQsBaseToggleSliderLayout detailSlider = animationViews.getDetailSlider();
        this.boundsTransition.addTargetProperty(new TranslationXTransition(detailSlider));
        this.boundsTransition.addTargetProperty(new TranslationYTransition(detailSlider));
        this.boundsTransition.addTargetProperty(new DetailSliderBoundsTransition(rect, rect2, animationViews.getFromSlider(), detailSlider));
        if (f != null && !detailSlider.isFullCornerShape()) {
            detailSlider.setTransitionRadius(f.floatValue() / ((detailSlider.getScaleY() + detailSlider.getScaleX()) / 2.0f));
        }
        if (f2 != null && !detailSlider.isFullCornerShape()) {
            this.boundsTransition.addTargetProperty(new ViewRadiusProperty(detailSlider));
        }
        this.delayFadeTransition.addTargetProperty(new FadeTransition(animationViews.getHookToggle()));
        this.delayFadeTransition.addTargetProperty(new FadeTransition(animationViews.getTitleView()));
        this.delayFadeTransition.addTargetProperty(new FadeTransition(animationViews.getTileContainer()));
        this.delayFadeTransition.addTargetProperty(new FadeTransition(animationViews.getTemporarilyTipsContainer()));
        this.iconFadeTransition.addTargetProperty(new FadeTransition(animationViews.getDetailToggle()));
        this.manager.addTransition(this.boundsTransition);
        this.manager.addTransition(this.iconFadeTransition);
        this.manager.addTransition(this.delayFadeTransition, this.isLaunching ? 84L : 0L);
        getTargetView().invalidate();
        SpringTransitionDelayManager springTransitionDelayManager = this.manager;
        Set<SpringTransition> transitions = springTransitionDelayManager.getTransitions();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(transitions, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj : transitions) {
            linkedHashMap.put(obj, new Pair(Float.valueOf(0.0f), Float.valueOf(1.0f)));
        }
        springTransitionDelayManager.beginDelayedTransition(linkedHashMap);
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager
    public final void cancel() {
        super.cancel();
        this.manager.cancelTransition();
    }

    public final Rect getViewLocation(OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout) {
        Rect rect = new Rect();
        oplusQsBaseToggleSliderLayout.getLocationOnScreen(this.viewLocation);
        int i = this.viewLocation[1];
        float scaleY = (oplusQsBaseToggleSliderLayout.getScaleY() * oplusQsBaseToggleSliderLayout.getHeight()) + i;
        int i2 = this.viewLocation[0];
        rect.set(i2, i, MathKt.roundToInt((oplusQsBaseToggleSliderLayout.getScaleX() * oplusQsBaseToggleSliderLayout.getWidth()) + i2), MathKt.roundToInt(scaleY));
        return rect;
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager, com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager
    public void hideDetailToView(View view, String str, int i) {
        if (ScrimUtil.isLowGaussianLevel(getTargetView().getContext(), false)) {
            super.hideDetailToView(null, str, i);
        } else {
            super.hideDetailToView(view, str, i);
        }
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager
    public final boolean isRunning() {
        return this.manager.isRunning() || this.animation.isRunning();
    }

    public final void setAnimationViewsStartState(AnimationViews animationViews, Rect rect, Rect rect2) {
        OplusQsBaseToggleSliderLayout detailSlider = animationViews.getDetailSlider();
        OplusQsBaseToggleSliderLayout fromSlider = animationViews.getFromSlider();
        detailSlider.setVisibility(this.isLaunching ? 4 : 0);
        animationViews.getHookToggle().setVisibility(this.isLaunching ? 4 : 0);
        animationViews.getTitleView().setVisibility(this.isLaunching ? 4 : 0);
        View detailToggle = animationViews.getDetailToggle();
        boolean z = this.isLaunching;
        boolean z2 = this.isGlobalTheme;
        detailToggle.setVisibility((!z || z2) ? 4 : 0);
        animationViews.getTileContainer().setVisibility(this.isLaunching ? 4 : 0);
        detailSlider.setClickable(false);
        this.fromSlider = fromSlider;
        if (z2 && this.ghostView == null) {
            GhostView ghostViewAddGhost = GhostView.addGhost(fromSlider, (ViewGroup) fromSlider.getRootView());
            ghostViewAddGhost.forceHasOverlappingRendering(false);
            this.ghostView = ghostViewAddGhost;
        }
        if (this.isLaunching) {
            detailSlider.setTranslationX(rect.exactCenterX() - rect2.exactCenterX());
            detailSlider.setTranslationY(rect.exactCenterY() - rect2.exactCenterY());
        }
    }

    public final void setFromSliderGhostLocation(AnimationViews animationViews, Rect rect, Rect rect2, float f) {
        float scaleY;
        float scaleX;
        OplusQsBaseToggleSliderLayout fromSlider = animationViews.getFromSlider();
        View fromToggle = animationViews.getFromToggle();
        OplusQsBaseToggleSliderLayout detailSlider = animationViews.getDetailSlider();
        View view = this.ghostView;
        if (view == null) {
            return;
        }
        if (view.getVisibility() == 4) {
            view.setVisibility(0);
        }
        GhostView.calculateMatrix(fromSlider, (ViewGroup) fromSlider.getRootView(), getGhostViewMatrix());
        float translationX = detailSlider.getTranslationX() + ((rect.left + rect.right) / 2.0f);
        float translationY = detailSlider.getTranslationY() + ((rect.top + rect.bottom) / 2.0f);
        float f2 = (rect2.left + rect2.right) / 2.0f;
        float f3 = (rect2.top + rect2.bottom) / 2.0f;
        float f4 = translationX - f2;
        float f5 = translationY - f3;
        if (detailSlider.getWidth() <= 0 || detailSlider.getHeight() <= 0) {
            scaleY = 1.0f;
            scaleX = 1.0f;
        } else {
            scaleX = (detailSlider.getScaleX() * detailSlider.getWidth()) / (fromSlider.getScaleX() * fromSlider.getWidth());
            scaleY = (detailSlider.getScaleY() * detailSlider.getHeight()) / (fromSlider.getScaleY() * fromSlider.getHeight());
        }
        fromToggle.setScaleX(1.0f / scaleX);
        fromToggle.setScaleY(1.0f / scaleY);
        getGhostViewMatrix().postScale(scaleX, scaleY, f2, f3);
        getGhostViewMatrix().postTranslate(f4, f5);
        view.setAnimationMatrix(getGhostViewMatrix());
        this.currentGhostAlpha = f;
        view.setTransitionAlpha(f);
        view.invalidate();
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager, com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager
    public void showDetailFromView(View view, int i, Function0 function0, ViewDialogAnimationManager.AnimationCallBack animationCallBack) {
        if (ScrimUtil.isLowGaussianLevel(getTargetView().getContext(), false)) {
            super.showDetailFromView(null, i, function0, animationCallBack);
            return;
        }
        super.showDetailFromView(view, i, function0, animationCallBack);
        if (getTargetView() instanceof LaunchableView) {
            ((LaunchableView) getTargetView()).setShouldBlockVisibilityChanges(false);
            getTargetView().setTransitionVisibility(0);
        }
    }

    @Override // com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager
    public void startLaunchAnimation(Pair<? extends View, Float> pair, Triple<? extends View, Integer, ? extends Function0> triple) {
        if (getAnimationType(pair.getFirst()) == DetailAnimationManager.AnimationType.MIDDLE_LAUNCH_TYPE) {
            super.startLaunchAnimation(pair, triple);
            return;
        }
        if (this.isLaunching) {
            AnimationViews animationViews = getAnimationViews(getTargetView(), pair);
            if (animationViews == null) {
                return;
            }
            OplusQsBaseToggleSliderLayout fromSlider = animationViews.getFromSlider();
            OplusQsBaseToggleSliderLayout detailSlider = animationViews.getDetailSlider();
            Rect viewLocation = getViewLocation(fromSlider);
            Rect viewLocation2 = getViewLocation(detailSlider);
            Float backgroundRadius = fromSlider.getBackgroundRadius();
            Float backgroundRadius2 = detailSlider.getBackgroundRadius();
            setAnimationViewsStartState(animationViews, viewLocation, viewLocation2);
            View targetView = getTargetView();
            OplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1 oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1 = new OplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1(1);
            oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1.this$0 = this;
            oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1.$animaViews$inlined = animationViews;
            oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1.$targetRect$inlined = viewLocation;
            oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1.$fromRect$inlined = viewLocation2;
            oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1.$endRadius$inlined = backgroundRadius2;
            VarHandle.storeStoreFence();
            OneShotPreDrawListener.add(targetView, oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1);
            beginTransition(animationViews, backgroundRadius, backgroundRadius2, viewLocation, viewLocation2);
            OplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1 oplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1 = new OplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1();
            oplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1.this$0 = this;
            oplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1.$animViews = animationViews;
            oplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1.$targetRect = viewLocation2;
            oplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1.$fromRect = viewLocation;
            oplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1.$detailSlider = detailSlider;
            VarHandle.storeStoreFence();
            OplusQsSliderDetailAnimationManager$doStartAnimation$endListener$1 oplusQsSliderDetailAnimationManager$doStartAnimation$endListener$1 = new OplusQsSliderDetailAnimationManager$doStartAnimation$endListener$1();
            oplusQsSliderDetailAnimationManager$doStartAnimation$endListener$1.$detailSlider = detailSlider;
            oplusQsSliderDetailAnimationManager$doStartAnimation$endListener$1.$fromSlider = fromSlider;
            oplusQsSliderDetailAnimationManager$doStartAnimation$endListener$1.this$0 = this;
            oplusQsSliderDetailAnimationManager$doStartAnimation$endListener$1.$animViews = animationViews;
            oplusQsSliderDetailAnimationManager$doStartAnimation$endListener$1.$updateListener = oplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1;
            VarHandle.storeStoreFence();
            this.boundsTransition.addUpdateListener(oplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1);
            this.manager.setAnimationListener(oplusQsSliderDetailAnimationManager$doStartAnimation$endListener$1);
            return;
        }
        AnimationViews animationViews2 = getAnimationViews(getTargetView(), pair);
        if (animationViews2 == null) {
            return;
        }
        OplusQsBaseToggleSliderLayout fromSlider2 = animationViews2.getFromSlider();
        OplusQsBaseToggleSliderLayout detailSlider2 = animationViews2.getDetailSlider();
        Rect viewLocation3 = getViewLocation(fromSlider2);
        Rect viewLocation4 = getViewLocation(detailSlider2);
        viewLocation4.left -= MathKt.roundToInt(detailSlider2.getTranslationX());
        viewLocation4.top -= MathKt.roundToInt(detailSlider2.getTranslationY());
        viewLocation4.right -= MathKt.roundToInt(detailSlider2.getTranslationX());
        viewLocation4.bottom -= MathKt.roundToInt(detailSlider2.getTranslationY());
        Float backgroundRadius3 = fromSlider2.getBackgroundRadius();
        setAnimationViewsStartState(animationViews2, viewLocation4, viewLocation3);
        if (this.isGlobalTheme) {
            setFromSliderGhostLocation(animationViews2, viewLocation4, viewLocation3, this.currentGhostAlpha);
        }
        View targetView2 = getTargetView();
        OplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1 oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$12 = new OplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$1(0);
        oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$12.this$0 = this;
        oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$12.$animaViews$inlined = animationViews2;
        oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$12.$targetRect$inlined = viewLocation4;
        oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$12.$fromRect$inlined = viewLocation3;
        oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$12.$endRadius$inlined = backgroundRadius3;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(targetView2, oplusQsSliderDetailAnimationManager$doHideAnimation$$inlined$doOnPreDraw$12);
        beginTransition(animationViews2, null, backgroundRadius3, viewLocation4, viewLocation3);
        ViewDialogAnimationManager.AnimationCallBack animationCallBack = getAnimationCallBack();
        if (animationCallBack != null) {
            animationCallBack.onAnimationStart(this.isLaunching);
        }
        OplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1 oplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1 = new OplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1();
        oplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1.this$0 = this;
        oplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1.$detailSlider = detailSlider2;
        oplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1.$animaViews = animationViews2;
        oplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1.$targetRect = viewLocation4;
        oplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1.$fromRect = viewLocation3;
        oplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1.$fromSlider = fromSlider2;
        VarHandle.storeStoreFence();
        OplusQsSliderDetailAnimationManager$doHideAnimation$endListener$1 oplusQsSliderDetailAnimationManager$doHideAnimation$endListener$1 = new OplusQsSliderDetailAnimationManager$doHideAnimation$endListener$1();
        oplusQsSliderDetailAnimationManager$doHideAnimation$endListener$1.this$0 = this;
        oplusQsSliderDetailAnimationManager$doHideAnimation$endListener$1.$fromSlider = fromSlider2;
        oplusQsSliderDetailAnimationManager$doHideAnimation$endListener$1.$animaViews = animationViews2;
        oplusQsSliderDetailAnimationManager$doHideAnimation$endListener$1.$updateListener = oplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1;
        VarHandle.storeStoreFence();
        this.boundsTransition.addUpdateListener(oplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1);
        this.manager.setAnimationListener(oplusQsSliderDetailAnimationManager$doHideAnimation$endListener$1);
    }
}
