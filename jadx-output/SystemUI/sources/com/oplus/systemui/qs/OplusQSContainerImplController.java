package com.oplus.systemui.qs;

import android.content.res.Resources;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.TransCalculator;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.panelanimation.LevelPositionAlgorithm;
import com.android.systemui.panelanimation.PanelAnimationEx;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.ExpandableNode;
import com.android.systemui.qs.IQSContainerImpl;
import com.android.systemui.qs.IQSContainerImplController;
import com.android.systemui.qs.OplusQsColorManagerEx;
import com.android.systemui.qs.QSNode;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.LargeScreenUtils;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.concurrency.RepeatableExecutor;
import com.android.systemui.util.time.SystemClock;
import com.oplus.systemui.blur.OplusQsColorManager;
import com.oplus.systemui.panelanimation.LevelPositionAlgorithmImpl;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import com.oplus.systemui.qs.fake.OplusQSFakeStatusController;
import com.oplus.systemui.qs.media.OplusQsMediaControllerExImpl;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManager;
import com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda1;
import com.oplus.systemui.shade.NotificationPanelChildAppearAnimationManagerImpl;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSContainerImplController extends ViewController implements ExpandableNode.OnStateListener, Dumpable, IQSContainerImplController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusQSContainerImplController";
    private final NotificationPanelChildAppearAnimationManager appearAnimationManager;
    private final OplusQSContainerImplController$elementShowStateChangeListener$1 elementShowStateChangeListener;
    private final FalsingManager falsingManager;
    public final boolean isLowGaussianLevel;
    private final RepeatableExecutor mBgExecutor;
    private ConfigurationController mConfigurationController;
    private final ConfigurationController.ConfigurationListener mConfigurationListener;
    private final DialogTransitionAnimator mDialogLaunchAnimator;
    public float mExpansion;
    private FalsingManager mFalsingManager;
    private final OplusQSTileMediaContainerController mMediaQSTileMediaContainerController;
    private final CopyOnWriteArrayList<QSNode> mNodes;
    private final IObserverListener mObserverListener;
    private final PanelAnimationEx mPanelAnimationEx;
    public float mPanelExpandedFraction;
    public float mPanelHeight;
    private final PanelAnimationEx.PanelTranslationYChangeListener mPanelTranslationYChangeListener;
    private final OplusQsColorManagerEx.QsColorStateObserver mQsColorStateObserver;
    private OplusQSPanelContainerController mQsPanelContainerController;
    private QSPanelController mQsPanelController;
    private OplusQuickStatusBarHeaderController mQuickStatusBarHeaderController;
    private final SystemClock mSystemClock;
    private final OplusQSFakeStatusController oplusQSFakeStatusController;
    private final OplusQsColorManager oplusQsColorManager;
    private final OplusQsMediaControllerExImpl oplusQsMediaControllerEx;
    private final PanelAnimationEx.ExpandedFractionChangeListener panelExpandFractionListener;
    private final SysuiStatusBarStateController statusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSContainerImplController$dump$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ String[] $args;
        public /* synthetic */ PrintWriter $pw;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((QSNode) obj).dump(this.$pw, this.$args);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSContainerImplController$onViewAttached$1, reason: invalid class name and case insensitive filesystem */
    public final class C21991 implements OplusQsMediaControllerExImpl.IMediaModeChangeListener {
        public /* synthetic */ OplusQSContainerImplController this$0;

        public final void onChanged(boolean z) throws Resources.NotFoundException {
            OplusNotificationLogger.logMediaPanel(OplusQSContainerImplController.TAG, "setQsMediaPanelShowState: onChanged isMediaMode=" + z);
            OplusQSContainerImplController oplusQSContainerImplController = this.this$0;
            ((OplusQSContainerImpl) oplusQSContainerImplController.mView).setQsMediaPanelShown(z);
            oplusQSContainerImplController.mMediaQSTileMediaContainerController.setQsMediaPanelShown(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSContainerImplController$onViewAttached$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnLayoutChangeListener {
        public /* synthetic */ OplusQSContainerImplController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.this$0.updatePosition$2();
            OplusQSContainerImplController.access$setViewTranslationY(this.this$0);
        }
    }

    public static Unit $r8$lambda$boQAW8Fm_hNmZLMw28rwI8ZFJ0M(OplusQSContainerImplController oplusQSContainerImplController, float f, float f2) {
        Iterator<QSNode> it = oplusQSContainerImplController.mNodes.iterator();
        while (it.hasNext()) {
            QSNode next = it.next();
            if (!(next instanceof OplusQuickStatusBarHeaderController) && !(next instanceof OplusQSFooterViewController) && !next.isRemoved()) {
                oplusQSContainerImplController.updateNodeState(next, f, f2);
            }
        }
        return Unit.INSTANCE;
    }

    public OplusQSContainerImplController(OplusQSContainerImpl oplusQSContainerImpl, QSPanelController qSPanelController, OplusQuickStatusBarHeaderController oplusQuickStatusBarHeaderController, OplusQSFakeStatusController oplusQSFakeStatusController, OplusQSPanelContainerController oplusQSPanelContainerController, ConfigurationController configurationController, FalsingManager falsingManager, DialogTransitionAnimator dialogTransitionAnimator, RepeatableExecutor repeatableExecutor, SystemClock systemClock, OplusQsColorManager oplusQsColorManager, OplusQSTileMediaContainerController oplusQSTileMediaContainerController, OplusQsMediaControllerExImpl oplusQsMediaControllerExImpl, PanelAnimationEx panelAnimationEx, SysuiStatusBarStateController sysuiStatusBarStateController) {
        super(oplusQSContainerImpl);
        this.oplusQSFakeStatusController = oplusQSFakeStatusController;
        this.falsingManager = falsingManager;
        this.mDialogLaunchAnimator = dialogTransitionAnimator;
        this.mBgExecutor = repeatableExecutor;
        this.mSystemClock = systemClock;
        this.oplusQsColorManager = oplusQsColorManager;
        this.mMediaQSTileMediaContainerController = oplusQSTileMediaContainerController;
        this.oplusQsMediaControllerEx = oplusQsMediaControllerExImpl;
        this.mPanelAnimationEx = panelAnimationEx;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.mQsPanelController = qSPanelController;
        this.mQuickStatusBarHeaderController = oplusQuickStatusBarHeaderController;
        this.mQsPanelContainerController = oplusQSPanelContainerController;
        this.mConfigurationController = configurationController;
        this.mFalsingManager = falsingManager;
        this.mNodes = new CopyOnWriteArrayList<>();
        this.appearAnimationManager = NotificationPanelChildAppearAnimationManager.Companion.create(true);
        this.isLowGaussianLevel = ScrimUtil.isLowGaussianLevel(oplusQSContainerImpl.getContext(), false) || ScrimUtil.isClassicAnimLevel();
        OplusQSContainerImplController$mConfigurationListener$1 oplusQSContainerImplController$mConfigurationListener$1 = new OplusQSContainerImplController$mConfigurationListener$1();
        oplusQSContainerImplController$mConfigurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = oplusQSContainerImplController$mConfigurationListener$1;
        OplusQSContainerImplController$mPanelTranslationYChangeListener$1 oplusQSContainerImplController$mPanelTranslationYChangeListener$1 = new OplusQSContainerImplController$mPanelTranslationYChangeListener$1();
        oplusQSContainerImplController$mPanelTranslationYChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPanelTranslationYChangeListener = oplusQSContainerImplController$mPanelTranslationYChangeListener$1;
        OplusQSContainerImplController$mQsColorStateObserver$1 oplusQSContainerImplController$mQsColorStateObserver$1 = new OplusQSContainerImplController$mQsColorStateObserver$1();
        oplusQSContainerImplController$mQsColorStateObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mQsColorStateObserver = oplusQSContainerImplController$mQsColorStateObserver$1;
        OplusQSContainerImplController$elementShowStateChangeListener$1 oplusQSContainerImplController$elementShowStateChangeListener$1 = new OplusQSContainerImplController$elementShowStateChangeListener$1();
        oplusQSContainerImplController$elementShowStateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.elementShowStateChangeListener = oplusQSContainerImplController$elementShowStateChangeListener$1;
        OplusQSContainerImplController$panelExpandFractionListener$1 oplusQSContainerImplController$panelExpandFractionListener$1 = new OplusQSContainerImplController$panelExpandFractionListener$1();
        oplusQSContainerImplController$panelExpandFractionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.panelExpandFractionListener = oplusQSContainerImplController$panelExpandFractionListener$1;
        oplusQSContainerImpl.setController(this);
        TemporarilyInfoManager companion = TemporarilyInfoManager.Companion.getInstance();
        companion.setQsRootView(oplusQSContainerImpl);
        companion.setStatusBarContainerView((ViewGroup) oplusQSContainerImpl.requireViewById(R.id.header));
        companion.setQsQuickEntranceContainerView((ViewGroup) oplusQSContainerImpl.requireViewById(R.id.qs_footer));
        companion.setStarted(false);
        if (panelAnimationEx.getUseLayeredAnimation()) {
            companion.setStarted(1.0f == panelAnimationEx.getPanelExpandFraction().getRawFraction());
        } else {
            companion.setStarted(true);
        }
        companion.clearViewPool();
        oplusQSFakeStatusController.init();
        OplusQSContainerImplController$mObserverListener$1 oplusQSContainerImplController$mObserverListener$1 = new OplusQSContainerImplController$mObserverListener$1();
        oplusQSContainerImplController$mObserverListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mObserverListener = oplusQSContainerImplController$mObserverListener$1;
    }

    public static final void access$setViewTranslationY(OplusQSContainerImplController oplusQSContainerImplController) {
        if (oplusQSContainerImplController.statusBarStateController.getCurrentOrUpcomingState() == 2 || LargeScreenUtils.shouldUseSplitNotificationShade(oplusQSContainerImplController.getResources())) {
            if (((OplusQSContainerImpl) oplusQSContainerImplController.mView).getTranslationY() != 0.0f && oplusQSContainerImplController.mPanelAnimationEx.getTranslationYValue().getTranslationYValue() == 0.0f) {
                ((OplusQSContainerImpl) oplusQSContainerImplController.mView).setTranslationY(0.0f);
                return;
            }
            return;
        }
        float thresholdForTranslationY = oplusQSContainerImplController.mPanelAnimationEx.getThresholdForTranslationY();
        View view = oplusQSContainerImplController.mView;
        if (thresholdForTranslationY <= 0.0f) {
            ((OplusQSContainerImpl) view).setTranslationY(-oplusQSContainerImplController.mPanelAnimationEx.getThresholdForTranslationY());
        } else {
            ((OplusQSContainerImpl) view).setTranslationY(oplusQSContainerImplController.mPanelAnimationEx.getTranslationYValue().getTranslationYValue());
            oplusQSContainerImplController.oplusQSFakeStatusController.reverseTranslationY(oplusQSContainerImplController.mPanelAnimationEx.getTranslationYValue().getTranslationYValue());
        }
    }

    @Override // com.android.systemui.qs.IQSContainerImplController
    public void attchQsNode(QSNode qSNode) {
        this.mNodes.add(qSNode);
        qSNode.setContainer(this);
    }

    public final int calcExpandMeasureHeightExceptQsPanel() {
        float bottomGap;
        Iterator<QSNode> it = this.mNodes.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            QSNode next = it.next();
            View view = next.getView();
            if (view.getVisibility() != 8) {
                if (view.equals(this.mQsPanelContainerController.getView())) {
                    bottomGap = next.getBottomGap() + next.getTopGap(1.0f);
                } else if (!next.shouldHideInSplitMode() || !LargeScreenUtils.shouldUseSplitNotificationShade(getResources())) {
                    bottomGap = next.getBottomGap() + next.getTopGap(1.0f) + view.getMeasuredHeight();
                }
                f += bottomGap;
            }
        }
        return (int) f;
    }

    public final float calcExpansionHeight(float f) {
        Iterator<QSNode> it = this.mNodes.iterator();
        float bottomGap = 0.0f;
        while (it.hasNext()) {
            QSNode next = it.next();
            if (!next.isRemoved()) {
                bottomGap += next.getBottomGap() + next.getTopGap(f) + ((int) MathUtils.lerp(next.getCollapseHeight(), next.getExpandHeight(), f));
            }
        }
        return bottomGap;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("OplusQSContainerImplController: ");
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("    mExpansion: ", this.mExpansion, printWriter);
        CopyOnWriteArrayList<QSNode> copyOnWriteArrayList = this.mNodes;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$pw = printWriter;
        anonymousClass1.$args = strArr;
        VarHandle.storeStoreFence();
        copyOnWriteArrayList.forEach(anonymousClass1);
    }

    @Override // com.android.systemui.qs.IQSContainerImplController
    public IQSContainerImpl getView() {
        return (IQSContainerImpl) this.mView;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() throws Resources.NotFoundException {
        this.mPanelAnimationEx.getPanelExpandFraction().addCallback(this.panelExpandFractionListener);
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        this.mPanelAnimationEx.getTranslationYValue().addCallback(this.mPanelTranslationYChangeListener);
        this.oplusQsColorManager.addQsColorStateObserver(this.mQsColorStateObserver);
        this.mPanelAnimationEx.getElementShowState().addCallback(this.elementShowStateChangeListener);
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isMediaShowSupport) {
            OplusNotificationLogger.logMediaPanel(TAG, "onViewAttached isMediaShowSupport");
            ((OplusQSContainerImpl) this.mView).setQsMediaPanelShown(true);
            this.mMediaQSTileMediaContainerController.setQsMediaPanelShown(true);
        } else {
            OplusQsMediaControllerExImpl oplusQsMediaControllerExImpl = this.oplusQsMediaControllerEx;
            C21991 c21991 = new C21991();
            c21991.this$0 = this;
            VarHandle.storeStoreFence();
            oplusQsMediaControllerExImpl.setMediaModeChangeListener(c21991);
        }
        SuperPowerSaveSettingsObserver.Companion.getInstance().addListener(this.mObserverListener);
        OplusQSContainerImpl oplusQSContainerImpl = (OplusQSContainerImpl) this.mView;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        oplusQSContainerImpl.addOnLayoutChangeListener(anonymousClass2);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mPanelAnimationEx.getPanelExpandFraction().removeCallback(this.panelExpandFractionListener);
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        this.mPanelAnimationEx.getTranslationYValue().removeCallback(this.mPanelTranslationYChangeListener);
        this.oplusQsColorManager.removeQsColorStateObserver(this.mQsColorStateObserver);
        this.mPanelAnimationEx.getElementShowState().removeCallback(this.elementShowStateChangeListener);
        QSFeatureOption.INSTANCE.getClass();
        if (!QSFeatureOption.isMediaShowSupport) {
            this.oplusQsMediaControllerEx.setMediaModeChangeListener(null);
        }
        SuperPowerSaveSettingsObserver.Companion.getInstance().removeListener(this.mObserverListener);
    }

    public final void runAnimation(QSNode qSNode, boolean z, boolean z2, long j, boolean z3, Function2 function2) {
        View animatorView = qSNode.getAnimatorView();
        if (animatorView == null) {
            animatorView = qSNode.getView();
        }
        View view = animatorView;
        NotificationPanelChildAppearAnimationManager notificationPanelChildAppearAnimationManager = this.appearAnimationManager;
        PanelAnimationEx panelAnimationEx = this.mPanelAnimationEx;
        if (z) {
            ((NotificationPanelChildAppearAnimationManagerImpl) notificationPanelChildAppearAnimationManager).show(view, z2, j, 0, (120 & 16) != 0 ? false : z3, (120 & 32) != 0 ? 0.0f : panelAnimationEx.getEndMotionVel(), new NotificationPanelChildAppearAnimationManager$$ExternalSyntheticLambda1(), function2);
        } else {
            NotificationPanelChildAppearAnimationManager.hide$default(notificationPanelChildAppearAnimationManager, view, z2, 0, panelAnimationEx.getEndMotionVel(), function2, 44);
        }
    }

    @Override // com.android.systemui.qs.IQSContainerImplController
    public void setCustomizing(boolean z) {
        Iterator<QSNode> it = this.mNodes.iterator();
        while (it.hasNext()) {
            it.next().setCustomizing(z);
        }
    }

    @Override // com.android.systemui.qs.IQSContainerImplController
    public void setExpanded(boolean z) {
        Iterator<QSNode> it = this.mNodes.iterator();
        while (it.hasNext()) {
            it.next().setExpanded(z);
        }
    }

    @Override // com.android.systemui.qs.IQSContainerImplController
    public void setExpansion(float f) {
        this.mExpansion = f;
        Iterator<QSNode> it = this.mNodes.iterator();
        while (it.hasNext()) {
            it.next().setExpansion(f);
        }
        updatePosition$2();
    }

    @Override // com.android.systemui.qs.IQSContainerImplController
    public void setListening(boolean z) {
        Iterator<QSNode> it = this.mNodes.iterator();
        while (it.hasNext()) {
            it.next().setListening(z);
        }
    }

    public final void updateNodeState(QSNode qSNode, float f, float f2) {
        qSNode.updateViewState(f, f2);
        if ((qSNode instanceof OplusQSPanelContainerController ? (OplusQSPanelContainerController) qSNode : null) != null) {
            this.oplusQSFakeStatusController.updateViewState(f, f2);
        }
    }

    public final void updatePanelExpansion(float f, boolean z) {
        Object next;
        this.mPanelExpandedFraction = f;
        boolean z2 = (this.mPanelAnimationEx.isElementShowing() && f > 0.0f) || z;
        boolean z3 = f > 0.0f;
        Iterator<QSNode> it = this.mNodes.iterator();
        int floorCount = 0;
        while (it.hasNext()) {
            QSNode next2 = it.next();
            if (!next2.isRemoved()) {
                floorCount += next2.getFloorCount();
            }
        }
        if (f == 0.0f) {
            ((LevelPositionAlgorithmImpl) ((LevelPositionAlgorithm) DependencyEx.sDependency.getDependency(LevelPositionAlgorithm.class))).qsViewsSize = floorCount;
        }
        if (this.isLowGaussianLevel) {
            Iterator<T> it2 = this.mNodes.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                QSNode qSNode = (QSNode) next;
                if (!(qSNode instanceof OplusQuickStatusBarHeaderController) && !(qSNode instanceof OplusQSFooterViewController) && !qSNode.isRemoved()) {
                    break;
                }
            }
            QSNode qSNode2 = (QSNode) next;
            if (qSNode2 != null) {
                OplusQSContainerImplController$$ExternalSyntheticLambda0 oplusQSContainerImplController$$ExternalSyntheticLambda0 = new OplusQSContainerImplController$$ExternalSyntheticLambda0();
                oplusQSContainerImplController$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                runAnimation(qSNode2, z2, z3, 0L, true, oplusQSContainerImplController$$ExternalSyntheticLambda0);
                return;
            }
        }
        Iterator<QSNode> it3 = this.mNodes.iterator();
        boolean z4 = true;
        int i = 0;
        while (it3.hasNext()) {
            QSNode next3 = it3.next();
            if ((next3 instanceof OplusQuickStatusBarHeaderController) || (next3 instanceof OplusQSFooterViewController)) {
                i++;
            } else if (!next3.isRemoved()) {
                OplusQSContainerImplController$$ExternalSyntheticLambda1 oplusQSContainerImplController$$ExternalSyntheticLambda1 = new OplusQSContainerImplController$$ExternalSyntheticLambda1();
                oplusQSContainerImplController$$ExternalSyntheticLambda1.f$0 = this;
                oplusQSContainerImplController$$ExternalSyntheticLambda1.f$1 = next3;
                VarHandle.storeStoreFence();
                runAnimation(next3, z2, z3, 16 * i, z4, oplusQSContainerImplController$$ExternalSyntheticLambda1);
                i++;
                z4 = false;
            }
        }
    }

    public final void updatePosition$2() {
        float space;
        float paddingWithIndex;
        boolean zShouldUseSplitNotificationShade = LargeScreenUtils.shouldUseSplitNotificationShade(getResources());
        Iterator<QSNode> it = this.mNodes.iterator();
        float bottomGap = 0.0f;
        int floorCount = 0;
        while (it.hasNext()) {
            QSNode next = it.next();
            if (next.isRemoved()) {
                next.getView().setTranslationY(0.0f);
            } else {
                float topGap = next.getTopGap(this.mExpansion) + bottomGap;
                if (zShouldUseSplitNotificationShade) {
                    space = 0.0f;
                    paddingWithIndex = 0.0f;
                } else {
                    TransCalculator transCalculator = TransCalculator.INSTANCE;
                    float f = this.mPanelHeight;
                    transCalculator.getClass();
                    space = TransCalculator.getSpace(f, floorCount);
                    paddingWithIndex = ((LevelPositionAlgorithm) DependencyEx.sDependency.getDependency(LevelPositionAlgorithm.class)).getPaddingWithIndex(floorCount, 0, null);
                }
                float f2 = topGap + space + paddingWithIndex;
                OplusQSContainerImplController$$ExternalSyntheticLambda2 oplusQSContainerImplController$$ExternalSyntheticLambda2 = new OplusQSContainerImplController$$ExternalSyntheticLambda2();
                oplusQSContainerImplController$$ExternalSyntheticLambda2.f$0 = zShouldUseSplitNotificationShade;
                oplusQSContainerImplController$$ExternalSyntheticLambda2.f$1 = this;
                VarHandle.storeStoreFence();
                float translationY = next.setTranslationY(f2, floorCount, oplusQSContainerImplController$$ExternalSyntheticLambda2);
                if (next instanceof OplusQuickStatusBarHeaderController) {
                    this.oplusQSFakeStatusController.setTranslationY(f2, floorCount, null);
                }
                if (next instanceof OplusQSFooterViewController) {
                    this.oplusQSFakeStatusController.setLeftTranslationY(f2, this.mExpansion);
                }
                floorCount += next.getFloorCount();
                bottomGap = next.getBottomGap() + ((int) MathUtils.lerp(next.getCollapseHeight(), next.getExpandHeight(), this.mExpansion)) + space + translationY + paddingWithIndex + topGap;
            }
        }
    }
}
