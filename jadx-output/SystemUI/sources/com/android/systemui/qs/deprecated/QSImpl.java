package com.android.systemui.qs.deprecated;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Bundle;
import android.util.IndentingPrintWriter;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.app.animation.Interpolators;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.panelanimation.qs.QSPanelOverScrollAnimationEx;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.IQSContainerImpl;
import com.android.systemui.qs.IQSContainerImplController;
import com.android.systemui.qs.ISysUiCustom;
import com.android.systemui.qs.QSDisableFlagsLogger;
import com.android.systemui.qs.animator.IQSAnimator;
import com.android.systemui.qs.brightness.MirrorController;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.android.systemui.qs.deprecated.dagger.QSComponent;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.shade.transition.LargeScreenShadeInterpolator;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.disableflags.DisableFlagsLogger;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisabler;
import com.android.systemui.util.ViewController;
import com.oplus.systemui.qs.OplusQSAnimator;
import com.oplus.systemui.qs.OplusQSContainerImpl;
import com.oplus.systemui.qs.OplusQSContainerImplController;
import com.oplus.systemui.qs.OplusQSFooterViewController;
import com.oplus.systemui.qs.customize.OplusQSCustomizer;
import com.oplus.systemui.qs.customize.OplusQSCustomizerController;
import com.oplus.systemui.statusbar.notification.stack.OplusAmbientStateExImpl;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class QSImpl implements QS, CommandQueue.Callbacks, StatusBarStateController.StateListener, Dumpable {
    public AmbientState mAmbientState;
    public final KeyguardBypassController mBypassController;
    public final CommandQueue mCommandQueue;
    public IQSContainerImpl mContainer;
    public final DumpManager mDumpManager;
    public OplusQSFooterViewController mFooter;
    public BaseQuickStatusBarHeader mHeader;
    public boolean mHeaderAnimating;
    public boolean mInSplitShade;
    public boolean mIsSmallScreen;
    public float mLastHeaderTranslation;
    public boolean mLastKeyguardAndExpanded;
    public float mLastPanelFraction;
    public int mLastViewHeight;
    public int mLayoutDirection;
    public boolean mListening;
    public final ListeningAndVisibilityLifecycleOwner mListeningAndVisibilityLifecycleOwner;
    public float mLockscreenToShadeProgress;
    public final QSLogger mLogger;
    public final AnonymousClass1 mOnLayoutChangeListener;
    public final QSPanelOverScrollAnimationEx mOverScrollAnimationEx;
    public boolean mOverScrolling;
    public final PanelAnimationEx mPanelAnimationEx;
    public QS.HeightListener mPanelView;
    public IQSAnimator mQSAnimator;
    public IQSContainerImplController mQSContainerImplController;
    public IQSCustomizerController mQSCustomizerController;
    public QSPanelController mQSPanelController;
    public NonInterceptingScrollView mQSPanelScrollView;
    public final MediaHost mQqsMediaHost;
    public final QSDisableFlagsLogger mQsDisableFlagsLogger;
    public boolean mQsDisabled;
    public boolean mQsExpanded;
    public final MediaHost mQsMediaHost;
    public boolean mQsVisible;
    public QuickQSPanelController mQuickQSPanelController;
    public final RemoteInputQuickSettingsDisabler mRemoteInputQuickSettingsDisabler;
    public View mRootView;
    public QS.ScrollListener mScrollListener;
    public boolean mShouldUpdateMediaSquishiness;
    public boolean mShowCollapsedOnKeyguard;
    public boolean mStackScrollerOverscrolling;
    public final SysuiStatusBarStateController mStatusBarStateController;
    public ISysUiCustom mSySUiCustom;
    public boolean mTransitioningToFullShade;
    public final Rect mQsBounds = new Rect();
    public float mLastQSExpansion = -1.0f;
    public float mSquishinessFraction = 1.0f;
    public final int[] mLocationTemp = new int[2];
    public int mStatusBarState = -1;
    public final int[] mTmpLocation = new int[2];
    public int mOverScrollingAmount = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.deprecated.QSImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ QSImpl this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (i6 - i8 != i2 - i4) {
                QSImpl qSImpl = this.this$0;
                qSImpl.setQsExpansion(qSImpl.mLastQSExpansion, qSImpl.mLastPanelFraction, qSImpl.mLastHeaderTranslation, qSImpl.mSquishinessFraction);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    protected class ListeningAndVisibilityLifecycleOwner implements LifecycleOwner {
        public boolean mDestroyed;
        public LifecycleRegistry mLifecycleRegistry;
        public /* synthetic */ QSImpl this$0;

        @Override // androidx.lifecycle.LifecycleOwner, androidx.savedstate.SavedStateRegistryOwner, androidx.activity.OnBackPressedDispatcherOwner
        public Lifecycle getLifecycle() {
            return this.mLifecycleRegistry;
        }

        public final void updateStateInternal() {
            LifecycleRegistry lifecycleRegistry = this.mLifecycleRegistry;
            if (this.mDestroyed) {
                lifecycleRegistry.setCurrentState(Lifecycle.State.DESTROYED);
                return;
            }
            QSImpl qSImpl = this.this$0;
            if (!qSImpl.mListening) {
                lifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
            } else if (qSImpl.mQsVisible) {
                lifecycleRegistry.setCurrentState(Lifecycle.State.RESUMED);
            } else {
                lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
            }
        }
    }

    public QSImpl(RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler, SysuiStatusBarStateController sysuiStatusBarStateController, CommandQueue commandQueue, MediaHost mediaHost, MediaHost mediaHost2, KeyguardBypassController keyguardBypassController, QSDisableFlagsLogger qSDisableFlagsLogger, DumpManager dumpManager, QSLogger qSLogger, LargeScreenShadeInterpolator largeScreenShadeInterpolator, PanelAnimationEx panelAnimationEx, QSPanelOverScrollAnimationEx qSPanelOverScrollAnimationEx) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnLayoutChangeListener = anonymousClass1;
        this.mRemoteInputQuickSettingsDisabler = remoteInputQuickSettingsDisabler;
        this.mQsMediaHost = mediaHost;
        this.mQqsMediaHost = mediaHost2;
        this.mQsDisableFlagsLogger = qSDisableFlagsLogger;
        this.mLogger = qSLogger;
        this.mCommandQueue = commandQueue;
        this.mBypassController = keyguardBypassController;
        this.mStatusBarStateController = sysuiStatusBarStateController;
        this.mDumpManager = dumpManager;
        ListeningAndVisibilityLifecycleOwner listeningAndVisibilityLifecycleOwner = new ListeningAndVisibilityLifecycleOwner();
        listeningAndVisibilityLifecycleOwner.this$0 = this;
        listeningAndVisibilityLifecycleOwner.mLifecycleRegistry = new LifecycleRegistry(listeningAndVisibilityLifecycleOwner);
        listeningAndVisibilityLifecycleOwner.mDestroyed = false;
        listeningAndVisibilityLifecycleOwner.updateStateInternal();
        VarHandle.storeStoreFence();
        this.mListeningAndVisibilityLifecycleOwner = listeningAndVisibilityLifecycleOwner;
        this.mPanelAnimationEx = panelAnimationEx;
        this.mOverScrollAnimationEx = qSPanelOverScrollAnimationEx;
    }

    private int getQsMinExpansionHeightForSplitShade() {
        getView().getLocationOnScreen(this.mLocationTemp);
        return getView().getHeight() + ((int) (r1[1] - getView().getTranslationY()));
    }

    private Resources getResources() {
        return getContext().getResources();
    }

    private void setAlphaAnimationProgress(float f) {
        if (this.mQsDisabled) {
            return;
        }
        View view = getView();
        QSLogger qSLogger = this.mLogger;
        if (f == 0.0f && view.getVisibility() != 4) {
            qSLogger.logVisibility("QS fragment", 4);
            view.setVisibility(4);
        } else if (f > 0.0f && view.getVisibility() != 0) {
            qSLogger.logVisibility("QS fragment", 0);
            view.setVisibility(0);
        }
        view.setAlpha(1.0f);
    }

    private void setKeyguardShowing(boolean z) {
        this.mLastQSExpansion = -1.0f;
        IQSAnimator iQSAnimator = this.mQSAnimator;
        if (iQSAnimator != null) {
            iQSAnimator.setOnKeyguard(z);
        }
        setKeyguardShowingInner(z);
        this.mFooter.setKeyguardShowing(z);
        updateQsState();
        this.mOverScrollAnimationEx.updateQSState(z, this.mShowCollapsedOnKeyguard);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void animateHeaderSlidingOut() {
        if (getView().getY() == (-this.mHeader.getHeight())) {
            return;
        }
        this.mHeaderAnimating = true;
        getView().animate().y(-this.mHeader.getHeight()).setStartDelay(0L).setDuration(360L).setInterpolator(Interpolators.FAST_OUT_SLOW_IN).setListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.qs.deprecated.QSImpl.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                if (QSImpl.this.getView() != null) {
                    QSImpl.this.getView().animate().setListener(null);
                }
                QSImpl qSImpl = QSImpl.this;
                qSImpl.mHeaderAnimating = false;
                qSImpl.updateQsState();
            }
        }).start();
    }

    public final float calculateAlphaProgress(float f) {
        if (this.mIsSmallScreen) {
            return 1.0f;
        }
        boolean z = this.mInSplitShade;
        boolean z2 = this.mTransitioningToFullShade;
        if (z) {
            if (z2 || this.mStatusBarStateController.getCurrentOrUpcomingState() == 1) {
                return this.mLockscreenToShadeProgress;
            }
        } else if (z2) {
            return this.mLockscreenToShadeProgress;
        }
        return f;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeCustomizer() {
        ((OplusQSCustomizerController) this.mQSCustomizerController).hideCustomizer();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeDetail() {
        OplusQSCustomizerController oplusQSCustomizerController = (OplusQSCustomizerController) ((QSPanelControllerBase) this.mQSPanelController).mQsCustomizerController;
        if (((OplusQSCustomizer) oplusQSCustomizerController.mView).mIsShown) {
            oplusQSCustomizerController.hide(false);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) throws Resources.NotFoundException {
        if (i != getContext().getDisplayId()) {
            return;
        }
        int iAdjustDisableFlags = this.mRemoteInputQuickSettingsDisabler.adjustDisableFlags(i3);
        this.mQsDisableFlagsLogger.logDisableFlagChange(new DisableFlagsLogger.DisableState(i2, i3), new DisableFlagsLogger.DisableState(i2, iAdjustDisableFlags));
        int i4 = iAdjustDisableFlags & 1;
        boolean z2 = i4 != 0;
        if (z2 == this.mQsDisabled) {
            return;
        }
        this.mQsDisabled = z2;
        OplusQSContainerImpl oplusQSContainerImpl = (OplusQSContainerImpl) this.mContainer;
        oplusQSContainerImpl.getClass();
        boolean z3 = i4 != 0;
        if (z3 != oplusQSContainerImpl.mQsDisabled) {
            oplusQSContainerImpl.mQsDisabled = z3;
            oplusQSContainerImpl.updateResources$8();
            oplusQSContainerImpl.mBackground.setVisibility(oplusQSContainerImpl.mQsDisabled ? 8 : 0);
        }
        this.mHeader.getClass();
        updateQsState();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("QSImpl:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("mQsBounds: " + this.mQsBounds);
        indentingPrintWriter.println("mQsExpanded: " + this.mQsExpanded);
        indentingPrintWriter.println("mHeaderAnimating: " + this.mHeaderAnimating);
        indentingPrintWriter.println("mStackScrollerOverscrolling: " + this.mStackScrollerOverscrolling);
        indentingPrintWriter.println("mListening: " + this.mListening);
        indentingPrintWriter.println("mQsVisible: " + this.mQsVisible);
        indentingPrintWriter.println("mLayoutDirection: " + this.mLayoutDirection);
        indentingPrintWriter.println("mLastQSExpansion: " + this.mLastQSExpansion);
        indentingPrintWriter.println("mLastPanelFraction: " + this.mLastPanelFraction);
        indentingPrintWriter.println("mSquishinessFraction: " + this.mSquishinessFraction);
        indentingPrintWriter.println("mQsDisabled: " + this.mQsDisabled);
        indentingPrintWriter.println("mTemp: " + Arrays.toString(this.mLocationTemp));
        indentingPrintWriter.println("mShowCollapsedOnKeyguard: " + this.mShowCollapsedOnKeyguard);
        indentingPrintWriter.println("mLastKeyguardAndExpanded: " + this.mLastKeyguardAndExpanded);
        indentingPrintWriter.println("mStatusBarState: ".concat(StatusBarState.toString(this.mStatusBarState)));
        indentingPrintWriter.println("mTmpLocation: " + Arrays.toString(this.mTmpLocation));
        indentingPrintWriter.println("mLastViewHeight: " + this.mLastViewHeight);
        indentingPrintWriter.println("mLastHeaderTranslation: " + this.mLastHeaderTranslation);
        indentingPrintWriter.println("mInSplitShade: " + this.mInSplitShade);
        indentingPrintWriter.println("mTransitioningToFullShade: " + this.mTransitioningToFullShade);
        indentingPrintWriter.println("mLockscreenToShadeProgress: " + this.mLockscreenToShadeProgress);
        indentingPrintWriter.println("mOverScrolling: " + this.mOverScrolling);
        indentingPrintWriter.println("mShouldUpdateMediaSquishiness: " + this.mShouldUpdateMediaSquishiness);
        indentingPrintWriter.println("isCustomizing: " + ((OplusQSCustomizerController) this.mQSCustomizerController).isCustomizing());
        View view = getView();
        if (view != null) {
            indentingPrintWriter.println("top: " + view.getTop());
            indentingPrintWriter.println("y: " + view.getY());
            indentingPrintWriter.println("translationY: " + view.getTranslationY());
            indentingPrintWriter.println("alpha: " + view.getAlpha());
            indentingPrintWriter.println("height: " + view.getHeight());
            indentingPrintWriter.println("measuredHeight: " + view.getMeasuredHeight());
            indentingPrintWriter.println("clipBounds: " + view.getClipBounds());
        } else {
            indentingPrintWriter.println("getView(): null");
        }
        BaseQuickStatusBarHeader baseQuickStatusBarHeader = this.mHeader;
        if (baseQuickStatusBarHeader != null) {
            indentingPrintWriter.println("headerHeight: " + baseQuickStatusBarHeader.getHeight());
            int visibility = baseQuickStatusBarHeader.getVisibility();
            indentingPrintWriter.println("Header visibility: ".concat(visibility == 0 ? "VISIBLE" : visibility == 4 ? "INVISIBLE" : "GONE"));
        } else {
            indentingPrintWriter.println("mHeader: null");
        }
        IQSContainerImplController iQSContainerImplController = this.mQSContainerImplController;
        if (iQSContainerImplController != null) {
            iQSContainerImplController.dump(printWriter, strArr);
        }
        IQSAnimator iQSAnimator = this.mQSAnimator;
        if (iQSAnimator != null) {
            iQSAnimator.dump(printWriter, strArr);
        }
    }

    public Boolean forbidQsExpansion() {
        return Boolean.FALSE;
    }

    @Override // com.android.systemui.plugins.FragmentBase
    public Context getContext() {
        return this.mRootView.getContext();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getDesiredHeight() {
        return ((OplusQSCustomizerController) this.mQSCustomizerController).isCustomizing() ? getView().getHeight() : getView().getMeasuredHeight();
    }

    public View getHeader() {
        return this.mHeader;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderBottom() {
        return this.mHeader.getBottom();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void getHeaderBoundsOnScreen(Rect rect) {
        this.mHeader.getBoundsOnScreen(rect);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderLeft() {
        return this.mHeader.getLeft();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getHeaderTop() {
        return this.mHeader.getTop();
    }

    public int getHeightDiff() {
        return this.mHeader.getPaddingBottom() + (this.mQSPanelScrollView.getBottom() - this.mHeader.getBottom());
    }

    public ListeningAndVisibilityLifecycleOwner getListeningAndVisibilityLifecycleOwner() {
        return this.mListeningAndVisibilityLifecycleOwner;
    }

    public int getQQSHeight() {
        return this.mContainer.getQqsHeight();
    }

    public int getQSHeight() {
        return this.mContainer.getQsHeight();
    }

    public QSPanelController getQSPanelController() {
        return this.mQSPanelController;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public int getQsMinExpansionHeight() {
        return this.mInSplitShade ? getQsMinExpansionHeightForSplitShade() : this.mHeader.getHeight();
    }

    public int getSquishedQqsHeight() {
        return this.mContainer.getSquishedQqsHeight();
    }

    public int getSquishedQsHeight() {
        return this.mContainer.getSquishedQsHeight();
    }

    public int getStatusBarState() {
        return this.mStatusBarState;
    }

    @Override // com.android.systemui.plugins.FragmentBase
    public View getView() {
        return this.mRootView;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void hideImmediately() {
        getView().animate().cancel();
        getView().setY(-getQsMinExpansionHeight());
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isCustomizing() {
        return ((OplusQSCustomizerController) this.mQSCustomizerController).isCustomizing();
    }

    public boolean isExpanded() {
        return this.mQsExpanded;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isFullyCollapsed() {
        float f = this.mLastQSExpansion;
        return f == 0.0f || f == -1.0f;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isHeaderShown() {
        return this.mHeader.isShown();
    }

    public final boolean isKeyguardState() {
        return this.mStatusBarStateController.getCurrentOrUpcomingState() == 1;
    }

    public boolean isListening() {
        return this.mListening;
    }

    public boolean isQsVisible() {
        return this.mQsVisible;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isShowingDetail() {
        return ((OplusQSCustomizerController) this.mQSCustomizerController).isCustomizing();
    }

    public void notifyCustomizeChanged() {
        this.mContainer.getClass();
        boolean zIsCustomizing = isCustomizing();
        this.mQSPanelScrollView.setVisibility(!zIsCustomizing ? 0 : 4);
        this.mFooter.setVisibility(!zIsCustomizing ? 0 : 4);
        this.mHeader.setVisibility(zIsCustomizing ? 4 : 0);
        QS.HeightListener heightListener = this.mPanelView;
        if (heightListener != null) {
            heightListener.onQsHeightChanged();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onComponentCreated(QSComponent qSComponent, Bundle bundle) {
        this.mRootView = qSComponent.getRootView();
        this.mQSPanelController = qSComponent.getQSPanelController();
        this.mQuickQSPanelController = qSComponent.getQuickQSPanelController();
        this.mQSPanelController.init();
        this.mQuickQSPanelController.init();
        ISysUiCustom iSysUiCustom = this.mSySUiCustom;
        if (iSysUiCustom == null || !iSysUiCustom.usingSysUiCustom()) {
            NonInterceptingScrollView nonInterceptingScrollView = (NonInterceptingScrollView) this.mRootView.findViewById(R.id.expanded_qs_scroll_view);
            this.mQSPanelScrollView = nonInterceptingScrollView;
            QSImpl$$ExternalSyntheticLambda0 qSImpl$$ExternalSyntheticLambda0 = new QSImpl$$ExternalSyntheticLambda0();
            qSImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            nonInterceptingScrollView.addOnLayoutChangeListener(qSImpl$$ExternalSyntheticLambda0);
            NonInterceptingScrollView nonInterceptingScrollView2 = this.mQSPanelScrollView;
            QSImpl$$ExternalSyntheticLambda1 qSImpl$$ExternalSyntheticLambda1 = new QSImpl$$ExternalSyntheticLambda1();
            qSImpl$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            nonInterceptingScrollView2.setOnScrollChangeListener(qSImpl$$ExternalSyntheticLambda1);
        }
        this.mHeader = (BaseQuickStatusBarHeader) this.mRootView.findViewById(R.id.header);
        OplusQSFooterViewController qSFooter = qSComponent.getQSFooter();
        this.mFooter = qSFooter;
        qSFooter.init();
        IQSContainerImplController iQSContainerImplController = qSComponent.getIQSContainerImplController();
        this.mQSContainerImplController = iQSContainerImplController;
        ((OplusQSContainerImplController) iQSContainerImplController).init();
        IQSContainerImpl view = this.mQSContainerImplController.getView();
        this.mContainer = view;
        this.mDumpManager.registerDumpable(view.getClass().getSimpleName(), this.mContainer);
        this.mQSAnimator = qSComponent.getIQSAnimator();
        IQSCustomizerController iQSCustomizerController = qSComponent.getIQSCustomizerController();
        this.mQSCustomizerController = iQSCustomizerController;
        ((ViewController) iQSCustomizerController).init();
        this.mQSCustomizerController.setQs(this);
        this.mStatusBarStateController.addCallback(this);
        this.mRootView.addOnLayoutChangeListener(this.mOnLayoutChangeListener);
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
    }

    public void onConfigurationChanged(Configuration configuration) {
        setEditLocation(getView());
        if (configuration.getLayoutDirection() != this.mLayoutDirection) {
            this.mLayoutDirection = configuration.getLayoutDirection();
            IQSAnimator iQSAnimator = this.mQSAnimator;
            if (iQSAnimator != null) {
                ((OplusQSAnimator) iQSAnimator).updateAnimators();
            }
        }
        updateQsState();
    }

    public void onDestroy() {
        this.mCommandQueue.removeCallback((CommandQueue.Callbacks) this);
        this.mStatusBarStateController.removeCallback(this);
        this.mQSPanelController.destroy();
        this.mQuickQSPanelController.destroy();
        setListening(false);
        IQSCustomizerController iQSCustomizerController = this.mQSCustomizerController;
        if (iQSCustomizerController != null) {
            iQSCustomizerController.setQs(null);
            this.mQSCustomizerController.setContainerController(null);
        }
        this.mScrollListener = null;
        IQSContainerImpl iQSContainerImpl = this.mContainer;
        DumpManager dumpManager = this.mDumpManager;
        if (iQSContainerImpl != null) {
            dumpManager.unregisterDumpable(iQSContainerImpl.getClass().getSimpleName());
        }
        dumpManager.unregisterDumpable(getClass().getSimpleName());
        ListeningAndVisibilityLifecycleOwner listeningAndVisibilityLifecycleOwner = this.mListeningAndVisibilityLifecycleOwner;
        listeningAndVisibilityLifecycleOwner.mDestroyed = true;
        listeningAndVisibilityLifecycleOwner.updateStateInternal();
        ViewGroup viewGroup = (ViewGroup) getView().getParent();
        if (viewGroup != null) {
            viewGroup.removeView(getView());
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        if (i == this.mStatusBarState) {
            return;
        }
        this.mStatusBarState = i;
        setKeyguardShowing(i == 1);
        updateShowCollapsedOnKeyguard();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onUpcomingStateChanged(int i) {
        if (i == 1) {
            onStateChanged(i);
        }
    }

    public void resetSpringBack() {
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    public void setBrightnessMirrorController(MirrorController mirrorController) {
        this.mQSPanelController.setBrightnessMirror(mirrorController);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setCollapseExpandAction(Runnable runnable) {
        this.mQSPanelController.setCollapseExpandAction(runnable);
        this.mQuickQSPanelController.setCollapseExpandAction(runnable);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setCollapsedMediaVisibilityChangedListener(Consumer<Boolean> consumer) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setContainerController(QSContainerController qSContainerController) {
        this.mQSCustomizerController.setContainerController(qSContainerController);
    }

    public void setEditLocation(View view) {
        View viewFindViewById = view.findViewById(android.R.id.edit);
        int[] locationOnScreen = viewFindViewById.getLocationOnScreen();
        int i = locationOnScreen[0];
        viewFindViewById.getWidth();
        int i2 = locationOnScreen[1];
        viewFindViewById.getHeight();
        ((OplusQSCustomizer) ((OplusQSCustomizerController) this.mQSCustomizerController).mView).getClass();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setExpanded(boolean z) {
        this.mQsExpanded = z;
        ISysUiCustom iSysUiCustom = this.mSySUiCustom;
        if (iSysUiCustom != null && iSysUiCustom.usingSysUiCustom()) {
            this.mQSContainerImplController.setExpanded(z);
        }
        if (this.mInSplitShade && this.mQsExpanded) {
            setListening(true);
        } else {
            updateQsPanelControllerListening();
        }
        updateQsState();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setFancyClipping(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        IQSCustomizerController iQSCustomizerController;
        if (!CustomizeFeatureOption.sIsSupportWorTileAnime || (iQSCustomizerController = this.mQSCustomizerController) == null) {
            return;
        }
        iQSCustomizerController.showWorkTileAnime(i2, this.mQsVisible, this.mQSPanelController, this.mQuickQSPanelController);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setHeaderClickable(boolean z) {
    }

    public void setHeaderListening(boolean z) {
        this.mQSContainerImplController.setListening(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setHeightOverride(int i) {
        this.mContainer.setHeightOverride(i);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setInSplitShade(boolean z) {
        this.mInSplitShade = z;
        updateShowCollapsedOnKeyguard();
        updateQsState();
        this.mQSPanelController.onSplitShadeChanged(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setIsNotificationPanelFullWidth(boolean z) {
        this.mIsSmallScreen = z;
    }

    public void setKeyguardShowingInner(boolean z) {
    }

    public void setLastQSExpansion(Float f) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setListening(boolean z) {
        this.mListening = z;
        boolean z2 = false;
        this.mQSContainerImplController.setListening(z && this.mQsVisible);
        ISysUiCustom iSysUiCustom = this.mSySUiCustom;
        if (iSysUiCustom != null && iSysUiCustom.usingSysUiCustom()) {
            QuickQSPanelController quickQSPanelController = this.mQuickQSPanelController;
            if (z && this.mQsVisible) {
                z2 = true;
            }
            quickQSPanelController.setListening(z2);
        }
        this.mListeningAndVisibilityLifecycleOwner.updateStateInternal();
        updateQsPanelControllerListening();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setOverScrollAmount(int i) {
        this.mOverScrolling = i != 0;
        this.mOverScrollingAmount = i;
        View view = getView();
        if (view != null) {
            if (this.mInSplitShade || ((OplusAmbientStateExImpl) this.mAmbientState.getExt()).mIsSpringBackAnimation) {
                float f = i;
                view.setTranslationY(f);
                if (f >= -800.0f || isKeyguardState() || this.mLastQSExpansion < 1.0f) {
                    return;
                }
                LogUtil.w(LogUtil.TAG_QS, "QS", "setOverScrollAmount: overScrollAmount=" + i);
            }
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setOverscrolling(boolean z) {
        this.mStackScrollerOverscrolling = z;
        updateQsState();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setPanelView(QS.HeightListener heightListener) {
        this.mPanelView = heightListener;
    }

    public void setQsDeviceExpansion(float f) {
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019a  */
    @Override // com.android.systemui.plugins.qs.QS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setQsExpansion(float r18, float r19, float r20, float r21) {
        /*
            Method dump skipped, instructions count: 867
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.deprecated.QSImpl.setQsExpansion(float, float, float, float):void");
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setQsVisible(boolean z) {
        if (this.mQsVisible == z) {
            return;
        }
        this.mQsVisible = z;
        setListening(this.mListening);
        this.mListeningAndVisibilityLifecycleOwner.updateStateInternal();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setScrollListener(QS.ScrollListener scrollListener) {
        this.mScrollListener = scrollListener;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public void setShouldUpdateSquishinessOnMedia(boolean z) {
        this.mShouldUpdateMediaSquishiness = z;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setTransitionToFullShadeProgress(boolean z, float f, float f2) {
        if (z != this.mTransitioningToFullShade) {
            this.mTransitioningToFullShade = z;
            updateShowCollapsedOnKeyguard();
        }
        this.mLockscreenToShadeProgress = f;
        float f3 = this.mLastQSExpansion;
        float f4 = this.mLastPanelFraction;
        float f5 = this.mLastHeaderTranslation;
        if (!z) {
            f2 = this.mSquishinessFraction;
        }
        setQsExpansion(f3, f4, f5, f2);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    public void updateQsBounds() {
        if (this.mLastQSExpansion == 1.0f) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_tiles_page_horizontal_margin) * 2;
            this.mQsBounds.set(-dimensionPixelSize, 0, this.mQSPanelScrollView.getWidth() + dimensionPixelSize, this.mQSPanelScrollView.getHeight());
        }
        this.mQSPanelScrollView.setClipBounds(this.mQsBounds);
        NonInterceptingScrollView nonInterceptingScrollView = this.mQSPanelScrollView;
        int[] iArr = this.mLocationTemp;
        nonInterceptingScrollView.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        this.mQsMediaHost.getCurrentClipping().set(i, i2, getView().getMeasuredWidth() + i, (this.mQSPanelScrollView.getMeasuredHeight() + i2) - this.mQSPanelController.getPaddingBottom());
    }

    public final void updateQsPanelControllerListening() {
        if (this.mInSplitShade && this.mQsVisible) {
            this.mQSPanelController.setListening(true);
            return;
        }
        QSPanelController qSPanelController = this.mQSPanelController;
        boolean z = this.mListening && this.mQsVisible;
        boolean z2 = this.mQsExpanded;
        qSPanelController.getClass();
        qSPanelController.setListening(z && z2);
    }

    public void updateQsState() {
        boolean z = this.mQsExpanded;
        boolean z2 = true;
        boolean z3 = z || this.mStackScrollerOverscrolling || this.mHeaderAnimating;
        this.mQSPanelController.setExpanded(z);
        boolean zIsKeyguardState = isKeyguardState();
        this.mHeader.setVisibility((this.mQsExpanded || !zIsKeyguardState || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard) ? 0 : 4);
        this.mHeader.setExpanded(!(!zIsKeyguardState || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard) || (this.mQsExpanded && !this.mStackScrollerOverscrolling), this.mQuickQSPanelController);
        boolean z4 = !this.mQsDisabled && z3;
        this.mFooter.setVisibility(z4 && (this.mQsExpanded || !zIsKeyguardState || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard) ? 0 : 4);
        OplusQSFooterViewController oplusQSFooterViewController = this.mFooter;
        if ((!zIsKeyguardState || this.mHeaderAnimating || this.mShowCollapsedOnKeyguard) && (!this.mQsExpanded || this.mStackScrollerOverscrolling)) {
            z2 = false;
        }
        oplusQSFooterViewController.setExpanded(z2);
        this.mQSPanelController.setVisibility(z4 ? 0 : 4);
    }

    public final void updateShowCollapsedOnKeyguard() {
        boolean z = this.mBypassController.getBypassEnabled() || (this.mTransitioningToFullShade && !this.mInSplitShade);
        if (z != this.mShowCollapsedOnKeyguard) {
            this.mShowCollapsedOnKeyguard = z;
            updateQsState();
            this.mOverScrollAnimationEx.updateQSState(isKeyguardState(), this.mShowCollapsedOnKeyguard);
            IQSAnimator iQSAnimator = this.mQSAnimator;
            if (iQSAnimator != null) {
                iQSAnimator.setShowCollapsedOnKeyguard(z);
            }
            if (z || !isKeyguardState()) {
                return;
            }
            setQsExpansion(this.mLastQSExpansion, this.mLastPanelFraction, 0.0f, this.mSquishinessFraction);
        }
    }
}
