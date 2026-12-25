package com.android.systemui.dreams;

import android.animation.Animator;
import android.app.DreamManager;
import android.content.res.Resources;
import android.graphics.Region;
import android.os.Handler;
import android.util.MathUtils;
import android.view.AttachedSurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.android.app.animation.Interpolators;
import com.android.compose.animation.scene.OverlayKey;
import com.android.dream.lowlight.LowLightTransitionCoordinator;
import com.android.keyguard.BouncerPanelExpansionCalculator;
import com.android.systemui.R;
import com.android.systemui.ambient.statusbar.ui.AmbientStatusBarViewController;
import com.android.systemui.ambient.touch.scrim.BouncerlessScrimController;
import com.android.systemui.ambient.touch.scrim.BouncerlessScrimController$$ExternalSyntheticLambda2;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.complication.ComplicationHostViewController;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.BlurUtils;
import com.android.systemui.touch.TouchInsetManager;
import com.android.systemui.touch.TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DreamOverlayContainerViewController extends ViewController implements LowLightTransitionCoordinator.LowLightEnterListener {
    public boolean mAnyBouncerShowing;
    public final CoroutineDispatcher mBackgroundDispatcher;
    public boolean mBouncerAnimating;
    public final AnonymousClass2 mBouncerExpansionCallback;
    public final AnonymousClass1 mBouncerlessExpansionCallback;
    public final BouncerlessScrimController mBouncerlessScrimController;
    public final long mBurnInProtectionUpdateInterval;
    public final CommunalInteractor mCommunalInteractor;
    public final ComplicationHostViewController mComplicationHostViewController;
    public final DreamManager mDreamManager;
    public final DreamOverlayAnimationsController mDreamOverlayAnimationsController;
    public final int mDreamOverlayMaxTranslationY;
    public final DreamOverlayStateController.Callback mDreamOverlayStateCallback;
    public boolean mExitingLowLight;
    public DisposableHandle mFlowHandle;
    public final Handler mHandler;
    public long mJitterStartTimeMillis;
    public final KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public final LowLightTransitionCoordinator mLowLightTransitionCoordinator;
    public final int mMaxBurnInOffset;
    public final long mMillisUntilFullJitter;
    public final PrimaryBouncerCallbackInteractor mPrimaryBouncerCallbackInteractor;
    public final ShadeInteractor mShadeInteractor;
    public final DreamOverlayStateController mStateController;
    public final AmbientStatusBarViewController mStatusBarViewController;
    public final TouchInsetManager.TouchInsetSession mTouchInsetSession;
    public boolean mWakingUpFromSwipe;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayContainerViewController$1, reason: invalid class name */
    public final class AnonymousClass1 {
        public /* synthetic */ DreamOverlayContainerViewController this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayContainerViewController$2, reason: invalid class name */
    public final class AnonymousClass2 implements PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback {
        public /* synthetic */ DreamOverlayContainerViewController this$0;

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onExpansionChanged(float f) {
            DreamOverlayContainerViewController dreamOverlayContainerViewController = this.this$0;
            if (dreamOverlayContainerViewController.mBouncerAnimating) {
                DreamOverlayContainerViewController.m5735$$Nest$mupdateTransitionState(dreamOverlayContainerViewController, f);
            }
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onFullyHidden() {
            this.this$0.mBouncerAnimating = false;
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onFullyShown() {
            this.this$0.mBouncerAnimating = false;
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onStartingToHide() {
            this.this$0.mBouncerAnimating = true;
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onStartingToShow() {
            this.this$0.mBouncerAnimating = true;
        }

        @Override // com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback
        public final void onVisibilityChanged(boolean z) {
            if (z) {
                return;
            }
            DreamOverlayContainerViewController.m5735$$Nest$mupdateTransitionState(this.this$0, 1.0f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.DreamOverlayContainerViewController$3, reason: invalid class name */
    public final class AnonymousClass3 implements DreamOverlayStateController.Callback {
        public /* synthetic */ DreamOverlayContainerViewController this$0;

        @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
        public final void onExitLowLight() {
            this.this$0.mExitingLowLight = true;
        }
    }

    /* renamed from: -$$Nest$mupdateTransitionState, reason: not valid java name */
    public static void m5735$$Nest$mupdateTransitionState(DreamOverlayContainerViewController dreamOverlayContainerViewController, float f) {
        Iterator it = Arrays.asList(1, 2).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            float fAboutToShowBouncerProgress = 1.0f;
            PathInterpolator pathInterpolator = (PathInterpolator) Interpolators.LINEAR_OUT_SLOW_IN;
            float interpolation = pathInterpolator.getInterpolation(iIntValue == 1 ? MathUtils.constrain((f - 0.94f) / 0.06f, 0.0f, 1.0f) : BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(f + 0.03f));
            if (iIntValue != 1) {
                fAboutToShowBouncerProgress = BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(0.03f + f);
            } else if (f < 0.98f) {
                fAboutToShowBouncerProgress = ((double) f) < 0.93d ? 0.0f : (f - 0.93f) / 0.05f;
            }
            float fLerp = MathUtils.lerp(-dreamOverlayContainerViewController.mDreamOverlayMaxTranslationY, 0, pathInterpolator.getInterpolation(fAboutToShowBouncerProgress));
            List viewsAtPosition = dreamOverlayContainerViewController.mComplicationHostViewController.getViewsAtPosition(iIntValue);
            DreamOverlayContainerViewController$$ExternalSyntheticLambda3 dreamOverlayContainerViewController$$ExternalSyntheticLambda3 = new DreamOverlayContainerViewController$$ExternalSyntheticLambda3();
            dreamOverlayContainerViewController$$ExternalSyntheticLambda3.f$0 = interpolation;
            dreamOverlayContainerViewController$$ExternalSyntheticLambda3.f$1 = fLerp;
            VarHandle.storeStoreFence();
            viewsAtPosition.forEach(dreamOverlayContainerViewController$$ExternalSyntheticLambda3);
        }
    }

    public DreamOverlayContainerViewController(DreamOverlayContainerView dreamOverlayContainerView, ComplicationHostViewController complicationHostViewController, ViewGroup viewGroup, AmbientStatusBarViewController ambientStatusBarViewController, LowLightTransitionCoordinator lowLightTransitionCoordinator, TouchInsetManager.TouchInsetSession touchInsetSession, BlurUtils blurUtils, Handler handler, CoroutineDispatcher coroutineDispatcher, Resources resources, int i, long j, long j2, PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor, DreamOverlayAnimationsController dreamOverlayAnimationsController, DreamOverlayStateController dreamOverlayStateController, BouncerlessScrimController bouncerlessScrimController, KeyguardTransitionInteractor keyguardTransitionInteractor, ShadeInteractor shadeInteractor, CommunalInteractor communalInteractor, DreamManager dreamManager) {
        super(dreamOverlayContainerView);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBouncerlessExpansionCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBouncerExpansionCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDreamOverlayStateCallback = anonymousClass3;
        this.mStatusBarViewController = ambientStatusBarViewController;
        this.mTouchInsetSession = touchInsetSession;
        this.mDreamOverlayAnimationsController = dreamOverlayAnimationsController;
        this.mStateController = dreamOverlayStateController;
        this.mCommunalInteractor = communalInteractor;
        this.mLowLightTransitionCoordinator = lowLightTransitionCoordinator;
        this.mBouncerlessScrimController = bouncerlessScrimController;
        this.mKeyguardTransitionInteractor = keyguardTransitionInteractor;
        this.mShadeInteractor = shadeInteractor;
        this.mComplicationHostViewController = complicationHostViewController;
        this.mDreamOverlayMaxTranslationY = resources.getDimensionPixelSize(R.dimen.dream_overlay_y_offset);
        viewGroup.addView(complicationHostViewController.getView(), new ViewGroup.LayoutParams(-1, -1));
        this.mHandler = handler;
        this.mBackgroundDispatcher = coroutineDispatcher;
        this.mMaxBurnInOffset = i;
        this.mBurnInProtectionUpdateInterval = j;
        this.mMillisUntilFullJitter = j2;
        this.mPrimaryBouncerCallbackInteractor = primaryBouncerCallbackInteractor;
        this.mDreamManager = dreamManager;
    }

    @Override // com.android.systemui.util.ViewController
    public final void destroy() {
        this.mStateController.removeCallback(this.mDreamOverlayStateCallback);
        this.mStatusBarViewController.destroy();
        this.mComplicationHostViewController.destroy();
        this.mDreamOverlayAnimationsController.destroy();
        this.mLowLightTransitionCoordinator.setLowLightEnterListener(null);
        super.destroy();
    }

    public View getContainerView() {
        return this.mView;
    }

    @Override // com.android.dream.lowlight.LowLightTransitionCoordinator.LowLightEnterListener
    public final Animator onBeforeEnterLowLight() {
        return this.mDreamOverlayAnimationsController.startExitAnimations();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.mStateController.addCallback(this.mDreamOverlayStateCallback);
        this.mStatusBarViewController.init();
        this.mComplicationHostViewController.init();
        this.mDreamOverlayAnimationsController.init(this.mView);
        this.mLowLightTransitionCoordinator.setLowLightEnterListener(this);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mWakingUpFromSwipe = false;
        this.mJitterStartTimeMillis = System.currentTimeMillis();
        DreamOverlayContainerViewController$$ExternalSyntheticLambda0 dreamOverlayContainerViewController$$ExternalSyntheticLambda0 = new DreamOverlayContainerViewController$$ExternalSyntheticLambda0();
        dreamOverlayContainerViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHandler.postDelayed(dreamOverlayContainerViewController$$ExternalSyntheticLambda0, this.mBurnInProtectionUpdateInterval);
        this.mPrimaryBouncerCallbackInteractor.addBouncerExpansionCallback(this.mBouncerExpansionCallback);
        BouncerlessScrimController bouncerlessScrimController = this.mBouncerlessScrimController;
        Executor executor = bouncerlessScrimController.mExecutor;
        BouncerlessScrimController$$ExternalSyntheticLambda2 bouncerlessScrimController$$ExternalSyntheticLambda2 = new BouncerlessScrimController$$ExternalSyntheticLambda2(1);
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$0 = bouncerlessScrimController;
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$1 = this.mBouncerlessExpansionCallback;
        VarHandle.storeStoreFence();
        executor.execute(bouncerlessScrimController$$ExternalSyntheticLambda2);
        Region regionObtain = Region.obtain();
        AttachedSurfaceControl rootSurfaceControl = ((DreamOverlayContainerView) this.mView).getRootSurfaceControl();
        if (rootSurfaceControl != null) {
            rootSurfaceControl.setTouchableRegion(regionObtain);
        }
        regionObtain.recycle();
        View view = this.mView;
        OverlayKey overlayKey = Overlays.Bouncer;
        KeyguardState keyguardState = KeyguardState.PRIMARY_BOUNCER;
        KeyguardTransitionInteractor keyguardTransitionInteractor = this.mKeyguardTransitionInteractor;
        Flow flowIsFinishedIn = keyguardTransitionInteractor.isFinishedIn(overlayKey, keyguardState);
        Flow flowIsFinishedIn2 = keyguardTransitionInteractor.isFinishedIn(KeyguardState.ALTERNATE_BOUNCER);
        StateFlow stateFlowIsAnyExpanded = this.mShadeInteractor.isAnyExpanded();
        Flow flowIsCommunalShowing = this.mCommunalInteractor.isCommunalShowing();
        DreamOverlayContainerViewController$$ExternalSyntheticLambda1 dreamOverlayContainerViewController$$ExternalSyntheticLambda1 = new DreamOverlayContainerViewController$$ExternalSyntheticLambda1();
        dreamOverlayContainerViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(JavaAdapterKt.combineFlows(flowIsFinishedIn, flowIsFinishedIn2, stateFlowIsAnyExpanded, flowIsCommunalShowing, dreamOverlayContainerViewController$$ExternalSyntheticLambda1));
        DreamManager dreamManager = this.mDreamManager;
        Objects.requireNonNull(dreamManager);
        DreamOverlayContainerViewController$$ExternalSyntheticLambda2 dreamOverlayContainerViewController$$ExternalSyntheticLambda2 = new DreamOverlayContainerViewController$$ExternalSyntheticLambda2();
        dreamOverlayContainerViewController$$ExternalSyntheticLambda2.f$0 = dreamManager;
        VarHandle.storeStoreFence();
        this.mFlowHandle = JavaAdapterKt.collectFlow(view, flowDistinctUntilChanged, dreamOverlayContainerViewController$$ExternalSyntheticLambda2, this.mBackgroundDispatcher);
        if (this.mStateController.containsState(2)) {
            return;
        }
        this.mDreamOverlayAnimationsController.startEntryAnimations(this.mExitingLowLight, new DreamOverlayAnimationsController$$ExternalSyntheticLambda0(1));
        this.mExitingLowLight = false;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        DisposableHandle disposableHandle = this.mFlowHandle;
        if (disposableHandle != null) {
            disposableHandle.dispose();
            this.mFlowHandle = null;
        }
        this.mHandler.removeCallbacksAndMessages(null);
        this.mPrimaryBouncerCallbackInteractor.removeBouncerExpansionCallback(this.mBouncerExpansionCallback);
        BouncerlessScrimController bouncerlessScrimController = this.mBouncerlessScrimController;
        Executor executor = bouncerlessScrimController.mExecutor;
        BouncerlessScrimController$$ExternalSyntheticLambda2 bouncerlessScrimController$$ExternalSyntheticLambda2 = new BouncerlessScrimController$$ExternalSyntheticLambda2(0);
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$0 = bouncerlessScrimController;
        bouncerlessScrimController$$ExternalSyntheticLambda2.f$1 = this.mBouncerlessExpansionCallback;
        VarHandle.storeStoreFence();
        executor.execute(bouncerlessScrimController$$ExternalSyntheticLambda2);
        TouchInsetManager.TouchInsetSession touchInsetSession = this.mTouchInsetSession;
        Executor executor2 = touchInsetSession.mExecutor;
        TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1 touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1 = new TouchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1(0);
        touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1.f$0 = touchInsetSession;
        VarHandle.storeStoreFence();
        executor2.execute(touchInsetManager$TouchInsetSession$$ExternalSyntheticLambda1);
        this.mDreamOverlayAnimationsController.cancelAnimations();
    }
}
