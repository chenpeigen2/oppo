package com.android.compose.animation;

import android.content.ComponentName;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewRootImpl;
import android.window.WindowAnimationState;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.TransitionSource;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransitionDelegate {
    private final View androidView;
    private final View composeViewRoot;
    private final Density density;
    private final Function0 isComposed;
    private final LayoutDirection layoutDirection;
    private final MutableTransitionState mutableTransitionState;
    private final Shape shape;
    private final Lazy transitionSource$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MutableTransitionState {
        ActivityTransitionAnimator.Controller getActivityControllerForDisposal();

        TransitionAnimator.State getAnimatorState();

        Rect getBoundsInComposeViewRoot();

        View getCurrentComposeViewInOverlay();

        DrawModifierNode getCurrentNodeInOverlay();

        ViewGroupOverlay getOverlay();

        void setActivityControllerForDisposal(ActivityTransitionAnimator.Controller controller);

        void setAnimatorState(TransitionAnimator.State state);

        void setBoundsInComposeViewRoot(Rect rect);

        void setCurrentComposeViewInOverlay(View view);

        void setCurrentNodeInOverlay(DrawModifierNode drawModifierNode);

        void setDialogShowing(boolean z);

        void setOverlay(ViewGroupOverlay viewGroupOverlay);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.TransitionDelegate$dialogController$1, reason: invalid class name and case insensitive filesystem */
    public final class C11481 implements DialogTransitionAnimator.Controller {
        public /* synthetic */ DialogCuj $cuj;
        public DialogCuj cuj;
        public TransitionDelegate dialogIdentity;
        public /* synthetic */ TransitionDelegate this$0;
        public ViewRootImpl viewRoot;

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final TransitionAnimator.Controller createExitController() {
            TransitionDelegate transitionDelegate = this.this$0;
            C11491 c11491TransitionController = transitionDelegate.transitionController();
            TransitionDelegate$dialogController$1$createExitController$1 transitionDelegate$dialogController$1$createExitController$1 = new TransitionDelegate$dialogController$1$createExitController$1();
            transitionDelegate$dialogController$1$createExitController$1.$delegate = c11491TransitionController;
            transitionDelegate$dialogController$1$createExitController$1.this$0 = transitionDelegate;
            transitionDelegate$dialogController$1$createExitController$1.$$delegate_0 = c11491TransitionController;
            VarHandle.storeStoreFence();
            return transitionDelegate$dialogController$1$createExitController$1;
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final TransitionAnimator.Controller createTransitionController() {
            TransitionDelegate transitionDelegate = this.this$0;
            C11491 c11491TransitionController = transitionDelegate.transitionController();
            TransitionDelegate$dialogController$1$createTransitionController$1 transitionDelegate$dialogController$1$createTransitionController$1 = new TransitionDelegate$dialogController$1$createTransitionController$1();
            transitionDelegate$dialogController$1$createTransitionController$1.$delegate = c11491TransitionController;
            transitionDelegate$dialogController$1$createTransitionController$1.this$0 = transitionDelegate;
            transitionDelegate$dialogController$1$createTransitionController$1.$$delegate_0 = c11491TransitionController;
            VarHandle.storeStoreFence();
            return transitionDelegate$dialogController$1$createTransitionController$1;
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public DialogCuj getCuj() {
            return this.cuj;
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public Object getDialogIdentity() {
            return this.dialogIdentity;
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public ViewRootImpl getViewRoot() {
            return this.viewRoot;
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final InteractionJankMonitor.Configuration.Builder jankConfigurationBuilder() {
            DialogCuj dialogCuj = this.$cuj;
            if (dialogCuj != null) {
                return InteractionJankMonitor.Configuration.Builder.withView(dialogCuj.getCujType(), this.this$0.composeViewRoot);
            }
            return null;
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final void onExitAnimationCancelled() {
            this.this$0.mutableTransitionState.setDialogShowing(false);
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final boolean shouldAnimateExit() {
            TransitionDelegate transitionDelegate = this.this$0;
            return ((Boolean) transitionDelegate.isComposed.invoke()).booleanValue() && transitionDelegate.composeViewRoot.isAttachedToWindow() && transitionDelegate.composeViewRoot.isShown();
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final void startDrawingInOverlayOf(ViewGroup viewGroup) {
            ViewGroupOverlay overlay = viewGroup.getOverlay();
            TransitionDelegate transitionDelegate = this.this$0;
            if (Intrinsics.areEqual(overlay, transitionDelegate.mutableTransitionState.getOverlay())) {
                return;
            }
            transitionDelegate.mutableTransitionState.setOverlay(overlay);
        }

        @Override // com.android.systemui.animation.DialogTransitionAnimator.Controller
        public final void stopDrawingInOverlay() {
            TransitionDelegate transitionDelegate = this.this$0;
            if (transitionDelegate.mutableTransitionState.getOverlay() != null) {
                transitionDelegate.mutableTransitionState.setOverlay(null);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.TransitionDelegate$transitionController$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    public final class C11491 implements TransitionAnimator.Controller {
        public boolean isLaunching;
        public int[] rootLocationOnScreen;
        public /* synthetic */ TransitionDelegate this$0;
        public ViewGroup transitionContainer;

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final TransitionAnimator.State createAnimatorState() {
            char c;
            Pair pair;
            Float fValueOf = Float.valueOf(0.0f);
            TransitionDelegate transitionDelegate = this.this$0;
            Rect boundsInComposeViewRoot = transitionDelegate.mutableTransitionState.getBoundsInComposeViewRoot();
            Shape shape = transitionDelegate.shape;
            float right = boundsInComposeViewRoot.getRight() - boundsInComposeViewRoot.getLeft();
            Outline outlineMo170createOutlinePq9zytI = shape.mo170createOutlinePq9zytI((Float.floatToRawIntBits(boundsInComposeViewRoot.getBottom() - boundsInComposeViewRoot.getTop()) & 4294967295L) | (Float.floatToRawIntBits(right) << 32), transitionDelegate.layoutDirection, transitionDelegate.density);
            if (outlineMo170createOutlinePq9zytI instanceof Outline.Rectangle) {
                pair = TuplesKt.to(fValueOf, fValueOf);
                c = 1;
            } else {
                if (!(outlineMo170createOutlinePq9zytI instanceof Outline.Rounded)) {
                    Path$$ExternalSyntheticBUOutline0.m$1("ExpandableState only supports (rounded) rectangles at the moment.");
                    return null;
                }
                RoundRect roundRect = ((Outline.Rounded) outlineMo170createOutlinePq9zytI).getRoundRect();
                float fMaxOf = ComparisonsKt___ComparisonsJvmKt.maxOf(Float.intBitsToFloat((int) (roundRect.m2865getTopLeftCornerRadiuskKHJgLs() >> 32)), Float.intBitsToFloat((int) (roundRect.m2865getTopLeftCornerRadiuskKHJgLs() & 4294967295L)), Float.intBitsToFloat((int) (roundRect.m2866getTopRightCornerRadiuskKHJgLs() >> 32)), Float.intBitsToFloat((int) (roundRect.m2866getTopRightCornerRadiuskKHJgLs() & 4294967295L)));
                float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() & 4294967295L));
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (roundRect.m2864getBottomRightCornerRadiuskKHJgLs() >> 32));
                long jM2864getBottomRightCornerRadiuskKHJgLs = roundRect.m2864getBottomRightCornerRadiuskKHJgLs();
                c = 1;
                pair = TuplesKt.to(Float.valueOf(fMaxOf), Float.valueOf(ComparisonsKt___ComparisonsJvmKt.maxOf(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, Float.intBitsToFloat((int) (jM2864getBottomRightCornerRadiuskKHJgLs & 4294967295L)))));
            }
            float fFloatValue = ((Number) pair.component1()).floatValue();
            float fFloatValue2 = ((Number) pair.component2()).floatValue();
            transitionDelegate.composeViewRoot.getLocationOnScreen(this.rootLocationOnScreen);
            float left = transitionDelegate.mutableTransitionState.getBoundsInComposeViewRoot().getLeft() + r0[0];
            long jFloatToRawIntBits = (Float.floatToRawIntBits(r2.getTop() + r0[c]) & 4294967295L) | (Float.floatToRawIntBits(left) << 32);
            int i = (int) (jFloatToRawIntBits & 4294967295L);
            int i2 = (int) (jFloatToRawIntBits >> 32);
            return new TransitionAnimator.State(MathKt.roundToInt(Float.intBitsToFloat(i)), MathKt.roundToInt((boundsInComposeViewRoot.getBottom() - boundsInComposeViewRoot.getTop()) + Float.intBitsToFloat(i)), MathKt.roundToInt(Float.intBitsToFloat(i2)), MathKt.roundToInt((boundsInComposeViewRoot.getRight() - boundsInComposeViewRoot.getLeft()) + Float.intBitsToFloat(i2)), fFloatValue, fFloatValue2, 0.0f, 64);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ float[] getCouiSpringConfig() {
            return super.getCouiSpringConfig();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getManagesLaunchWindowLayerLocally() {
            return super.getManagesLaunchWindowLayerLocally();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ View getOpeningWindowSyncView() {
            return super.getOpeningWindowSyncView();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ SurfaceControl getShadeSurfaceControl() {
            return super.getShadeSurfaceControl();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public ViewGroup getTransitionContainer() {
            return this.transitionContainer;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ WindowAnimationState getWindowAnimatorState() {
            return super.getWindowAnimatorState();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getWindowFadeInAfterDrawable() {
            return super.getWindowFadeInAfterDrawable();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return this.isLaunching;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            return super.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            TransitionDelegate transitionDelegate = this.this$0;
            transitionDelegate.mutableTransitionState.setAnimatorState(null);
            DrawModifierNode currentNodeInOverlay = transitionDelegate.mutableTransitionState.getCurrentNodeInOverlay();
            if (currentNodeInOverlay != null) {
                DrawModifierNodeKt.invalidateDraw(currentNodeInOverlay);
            }
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            TransitionDelegate transitionDelegate = this.this$0;
            MutableTransitionState mutableTransitionState = transitionDelegate.mutableTransitionState;
            TransitionAnimator.State state2 = new TransitionAnimator.State(state.getTop(), state.getBottom(), state.getLeft(), state.getRight(), state.getTopCornerRadius(), state.getBottomCornerRadius(), 0.0f, 64);
            state2.setVisible(state.getVisible());
            mutableTransitionState.setAnimatorState(state2);
            View currentComposeViewInOverlay = transitionDelegate.mutableTransitionState.getCurrentComposeViewInOverlay();
            if (currentComposeViewInOverlay != null) {
                ExpandableKt.measureAndLayoutComposeViewInOverlay(currentComposeViewInOverlay, state);
            }
            DrawModifierNode currentNodeInOverlay = transitionDelegate.mutableTransitionState.getCurrentNodeInOverlay();
            if (currentNodeInOverlay != null) {
                DrawModifierNodeKt.invalidateDraw(currentNodeInOverlay);
            }
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
            super.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public void setTransitionContainer(ViewGroup viewGroup) {
            this.transitionContainer = viewGroup;
        }
    }

    public TransitionDelegate(Shape shape, View view, Density density, LayoutDirection layoutDirection, Function0 function0, MutableTransitionState mutableTransitionState) {
        this.shape = shape;
        this.composeViewRoot = view;
        this.density = density;
        this.layoutDirection = layoutDirection;
        this.isComposed = function0;
        this.mutableTransitionState = mutableTransitionState;
        TransitionDelegate$$ExternalSyntheticLambda0 transitionDelegate$$ExternalSyntheticLambda0 = new TransitionDelegate$$ExternalSyntheticLambda0();
        transitionDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.transitionSource$delegate = LazyKt__LazyJVMKt.lazy(transitionDelegate$$ExternalSyntheticLambda0);
        this.androidView = view;
    }

    private final TransitionSource getTransitionSource() {
        return (TransitionSource) this.transitionSource$delegate.getValue();
    }

    public final ActivityTransitionAnimator.Controller activityController(Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, Integer num2) {
        C11491 c11491TransitionController = transitionController();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$delegate = c11491TransitionController;
        anonymousClass1.$launchCujType = num;
        anonymousClass1.$returnCujType = num2;
        anonymousClass1.this$0 = this;
        anonymousClass1.$$delegate_0 = c11491TransitionController;
        anonymousClass1.transitionCookie = transitionCookie;
        anonymousClass1.component = componentName;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final DialogTransitionAnimator.Controller dialogController(DialogCuj dialogCuj) {
        C11481 c11481 = new C11481();
        c11481.this$0 = this;
        c11481.$cuj = dialogCuj;
        c11481.viewRoot = this.composeViewRoot.getViewRootImpl();
        c11481.dialogIdentity = this;
        c11481.cuj = dialogCuj;
        VarHandle.storeStoreFence();
        return c11481;
    }

    public final void disposeController() {
        ActivityTransitionAnimator.Controller activityControllerForDisposal = this.mutableTransitionState.getActivityControllerForDisposal();
        if (activityControllerForDisposal != null) {
            activityControllerForDisposal.onDispose();
        }
        this.mutableTransitionState.setActivityControllerForDisposal(null);
    }

    public final View getAndroidView() {
        return this.androidView;
    }

    public final TransitionSource getSource$vendor__oplus__packages__apps__systemui__compose__core__android_common__PlatformComposeCore() {
        return getTransitionSource();
    }

    public final C11491 transitionController() {
        C11491 c11491 = new C11491();
        c11491.this$0 = this;
        c11491.rootLocationOnScreen = new int[]{0, 0};
        c11491.transitionContainer = (ViewGroup) this.composeViewRoot.getRootView();
        c11491.isLaunching = true;
        VarHandle.storeStoreFence();
        return c11491;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.TransitionDelegate$activityController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ActivityTransitionAnimator.Controller, TransitionAnimator.Controller {
        public /* synthetic */ C11491 $$delegate_0;
        public /* synthetic */ C11491 $delegate;
        public /* synthetic */ Integer $launchCujType;
        public /* synthetic */ Integer $returnCujType;
        public ComponentName component;
        public /* synthetic */ TransitionDelegate this$0;
        public ActivityTransitionAnimator.TransitionCookie transitionCookie;

        private final Integer getCujType() {
            return this.$$delegate_0.isLaunching ? this.$launchCujType : this.$returnCujType;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final TransitionAnimator.State createAnimatorState() {
            return this.$$delegate_0.createAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean customApplyStateToWindow(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f, SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier, Matrix matrix, View view) {
            return super.customApplyStateToWindow(animatedSurface, state, f, syncRtSurfaceTransactionApplier, matrix, view);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public ComponentName getComponent() {
            return this.component;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCouiInterpolators() {
            return super.getCouiInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public float[] getCouiSpringConfig() {
            return this.$$delegate_0.getCouiSpringConfig();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Interpolators getCustomInterpolators() {
            return super.getCustomInterpolators();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.SpringParams getCustomSpringParams() {
            return super.getCustomSpringParams();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.SpringTimings getCustomSpringTimings() {
            return super.getCustomSpringTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ TransitionAnimator.Timings getCustomTimings() {
            return super.getCustomTimings();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getForceDrawHole() {
            return super.getForceDrawHole();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getForceUseWindowCorner() {
            return super.getForceUseWindowCorner();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean getManagesLaunchWindowLayerLocally() {
            return this.$$delegate_0.getManagesLaunchWindowLayerLocally();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public View getOpeningWindowSyncView() {
            return this.$$delegate_0.getOpeningWindowSyncView();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public SurfaceControl getShadeSurfaceControl() {
            return this.$$delegate_0.getShadeSurfaceControl();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ boolean getSkipAppWindowFadeIn() {
            return super.getSkipAppWindowFadeIn();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ PointF getStartVelocity() {
            return super.getStartVelocity();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public ViewGroup getTransitionContainer() {
            return this.$$delegate_0.getTransitionContainer();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
            return this.transitionCookie;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public WindowAnimationState getWindowAnimatorState() {
            return this.$$delegate_0.getWindowAnimatorState();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public boolean getWindowFadeInAfterDrawable() {
            return this.$$delegate_0.getWindowFadeInAfterDrawable();
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ Bundle getZoomBundle() {
            return super.getZoomBundle();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isCancelAnimator() {
            return false;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ Boolean isFlingToZoomAnimator() {
            return super.isFlingToZoomAnimator();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return this.$$delegate_0.isLaunching;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isMoreSettingAnimator() {
            return false;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isOplusKgdAnimator() {
            return false;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isQsLaunchingAnimator() {
            return false;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isReparentLayer() {
            return false;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isSpruceOpenAnimator() {
            return false;
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isWidgetAnimator() {
            return false;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ SurfaceControl.Transaction mergeCustomTransactionToWindowApplied(AnimatedSurface animatedSurface, TransitionAnimator.State state, float f) {
            return super.mergeCustomTransactionToWindowApplied(animatedSurface, state, f);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean onCustomStateToWindowBackgroundLayer(GradientDrawable gradientDrawable, TransitionAnimator.State state, float f, View view, Function0 function0, boolean z, boolean z2, boolean z3) {
            return this.$$delegate_0.onCustomStateToWindowBackgroundLayer(gradientDrawable, state, f, view, function0, z, z2, z3);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationCancelled(Boolean bool) {
            super.onTransitionAnimationCancelled(bool);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            Integer cujType = getCujType();
            if (cujType != null) {
                InteractionJankMonitor.getInstance().end(cujType.intValue());
            }
            this.$delegate.onTransitionAnimationEnd(z);
            this.this$0.mutableTransitionState.setOverlay(null);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationEndStateCustom(TransitionAnimator.State state) {
            super.onTransitionAnimationEndStateCustom(state);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
            this.$$delegate_0.onTransitionAnimationProgress(state, f, f2);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationProgressStateCustomOverlay(float f, TransitionAnimator.Interpolators interpolators, TransitionAnimator.State state, TransitionAnimator.State state2, TransitionAnimator.State state3) {
            this.$$delegate_0.onTransitionAnimationProgressStateCustomOverlay(f, interpolators, state, state2, state3);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationStart(boolean z) {
            TransitionDelegate transitionDelegate = this.this$0;
            transitionDelegate.mutableTransitionState.setOverlay(getTransitionContainer().getOverlay());
            Integer cujType = getCujType();
            if (cujType != null) {
                InteractionJankMonitor.getInstance().begin(transitionDelegate.composeViewRoot, cujType.intValue());
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationStartQs(boolean z, AnimatedSurface animatedSurface, Function1 function1) {
            super.onTransitionAnimationStartQs(z, animatedSurface, function1);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void onTransitionAnimationStartWithWindow(boolean z, AnimatedSurface animatedSurface) {
            super.onTransitionAnimationStartWithWindow(z, animatedSurface);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public /* bridge */ /* synthetic */ void setFlingToZoomAnimator(Boolean bool) {
            super.setFlingToZoomAnimator(bool);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller, com.android.systemui.animation.TransitionAnimator.Controller
        public void setTransitionContainer(ViewGroup viewGroup) {
            this.$$delegate_0.setTransitionContainer(viewGroup);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z, boolean z2) {
            this.$$delegate_0.onTransitionAnimationEnd(z);
        }
    }
}
