package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.service.notification.StatusBarNotification;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import android.view.View;
import com.android.systemui.Dependency;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.NaturalScrollingSettingObserver;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.LockscreenShadeKeyguardTransitionController;
import com.android.systemui.statusbar.LockscreenShadeQsTransitionController;
import com.android.systemui.statusbar.SingleShadeLockScreenOverScroller;
import com.android.systemui.statusbar.SplitShadeLockScreenOverScroller;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.wm.shell.shared.animation.Interpolators;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockscreenShadeTransitionController implements Dumpable {
    private final ActivityStarter activityStarter;
    private final AmbientState ambientState;
    private Function1 animationHandlerOnKeyguardDismiss;
    private final List<Callback> callbacks;
    public CentralSurfaces centralSurfaces;
    private final Context context;
    private final NotificationShadeDepthController depthController;
    public int depthControllerTransitionDistance;
    private final DeviceEntryInteractor deviceEntryInteractor;
    public float dragDownAmount;
    private ValueAnimator dragDownAnimator;
    private NotificationEntry draggedDownEntry;
    private final FalsingCollector falsingCollector;
    public boolean forceApplyAmount;
    public float fractionToShade;
    public int fullTransitionDistance;
    public int fullTransitionDistanceByTap;
    public boolean isWakingToShadeLocked;
    private final KeyguardBypassController keyguardBypassController;
    private final KeyguardMediaController keyguardMediaController;
    private final Lazy keyguardTransitionController$delegate;
    private final LockscreenShadeKeyguardTransitionController.Factory keyguardTransitionControllerFactory;
    private final NotificationLockscreenUserManager lockScreenUserManager;
    private final OplusLockscreenShadeTransitionControllerEx lockscreenShadeTransitionControllerEx;
    private final LSShadeTransitionLogger logger;
    private final MediaHierarchyManager mediaHierarchyManager;
    public boolean nextHideKeyguardNeedsNoAnimation;
    public int notificationShelfTransitionDistance;
    public NotificationStackScrollLayoutController nsslController;
    private final Lazy phoneShadeOverScroller$delegate;
    private final PulseExpansionHandlerExt pulseExpansionHandlerExt;
    public float pulseHeight;
    private ValueAnimator pulseHeightAnimator;
    private QS qS;
    private final LockscreenShadeQsTransitionController qsTransitionController;
    private final LockscreenShadeScrimTransitionController scrimTransitionController;
    private final ShadeInteractor shadeInteractor;
    private final dagger.Lazy shadeLockscreenInteractorLazy;
    private final ShadeModeInteractor shadeModeInteractor;
    private final ShadeRepository shadeRepository;
    private final SingleShadeLockScreenOverScroller.Factory singleShadeOverScrollerFactory;
    private final Lazy splitShadeOverScroller$delegate;
    private final SplitShadeLockScreenOverScroller.Factory splitShadeOverScrollerFactory;
    private final SplitShadeStateController splitShadeStateController;
    private final SysuiStatusBarStateController statusBarStateController;
    public int statusBarTransitionDistance;
    private final DragDownHelper touchHelper;
    public int udfpsTransitionDistance;
    public boolean useSplitShadeLegacy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.LockscreenShadeTransitionController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ LockscreenShadeTransitionController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            LockscreenShadeTransitionController lockscreenShadeTransitionController = this.this$0;
            lockscreenShadeTransitionController.updateResources$9();
            lockscreenShadeTransitionController.getTouchHelper().updateResources(lockscreenShadeTransitionController.context);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.LockscreenShadeTransitionController$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements StatusBarStateController.StateListener {
        public /* synthetic */ LockscreenShadeTransitionController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onExpandedChanged(boolean z) {
            ValueAnimator dragDownAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
            LockscreenShadeTransitionController lockscreenShadeTransitionController = this.this$0;
            if (z) {
                return;
            }
            if (lockscreenShadeTransitionController.getDragDownAmount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() != 0.0f && ((dragDownAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = lockscreenShadeTransitionController.getDragDownAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()) == null || !dragDownAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.isRunning())) {
                lockscreenShadeTransitionController.logger.logDragDownAmountResetWhenFullyCollapsed();
                lockscreenShadeTransitionController.setDragDownAmount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(0.0f);
            }
            if (lockscreenShadeTransitionController.pulseHeight == 0.0f) {
                return;
            }
            ValueAnimator pulseHeightAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = lockscreenShadeTransitionController.getPulseHeightAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
            if (pulseHeightAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core == null || !pulseHeightAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core.isRunning()) {
                lockscreenShadeTransitionController.logger.logPulseHeightNotResetWhenFullyCollapsed();
                lockscreenShadeTransitionController.setPulseHeight(0.0f, false);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.LockscreenShadeTransitionController$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ LockscreenShadeTransitionController this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onPostFinishedWakingUp() {
            this.this$0.isWakingToShadeLocked = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Callback {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.LockscreenShadeTransitionController$setPulseHeight$1, reason: invalid class name and case insensitive filesystem */
    public final class C16221 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LockscreenShadeTransitionController this$0;

        public /* synthetic */ C16221(int i) {
            this.$r8$classId = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.setPulseHeight(((Float) valueAnimator.getAnimatedValue()).floatValue(), false);
                    break;
                default:
                    this.this$0.setDragDownAmount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    break;
            }
        }
    }

    /* renamed from: $r8$lambda$EViUahG87lJG3a-D9XfzNHH3nd0, reason: not valid java name */
    public static SingleShadeLockScreenOverScroller m6703$r8$lambda$EViUahG87lJG3aD9XfzNHH3nd0(LockscreenShadeTransitionController lockscreenShadeTransitionController) {
        SingleShadeLockScreenOverScroller.Factory factory = lockscreenShadeTransitionController.singleShadeOverScrollerFactory;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = lockscreenShadeTransitionController.nsslController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        return factory.create(notificationStackScrollLayoutController);
    }

    public static Unit $r8$lambda$QyDIlFPwHQCaUrRAE2jMZNnkeSM(LockscreenShadeTransitionController lockscreenShadeTransitionController, long j) {
        ((ShadeLockscreenInteractor) lockscreenShadeTransitionController.shadeLockscreenInteractorLazy.get()).transitionToExpandedShade(j);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$mKMkJfEYXC7n0nZLPv1iK-6kuh0, reason: not valid java name */
    public static SplitShadeLockScreenOverScroller m6704$r8$lambda$mKMkJfEYXC7n0nZLPv1iK6kuh0(LockscreenShadeTransitionController lockscreenShadeTransitionController) {
        SplitShadeLockScreenOverScroller.Factory factory = lockscreenShadeTransitionController.splitShadeOverScrollerFactory;
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda0 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(5);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda0.f$0 = lockscreenShadeTransitionController;
        VarHandle.storeStoreFence();
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda02 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(6);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda02.f$0 = lockscreenShadeTransitionController;
        VarHandle.storeStoreFence();
        return factory.create(lockscreenShadeTransitionController$$ExternalSyntheticLambda0, lockscreenShadeTransitionController$$ExternalSyntheticLambda02);
    }

    public static Unit $r8$lambda$tEF_RXyUONJm8atV0tSiTsSEPaY(LockscreenShadeTransitionController lockscreenShadeTransitionController) {
        lockscreenShadeTransitionController.logger.logDragDownAmountReset();
        lockscreenShadeTransitionController.setDragDownAmount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(0.0f);
        lockscreenShadeTransitionController.forceApplyAmount = false;
        return Unit.INSTANCE;
    }

    public LockscreenShadeTransitionController(SysuiStatusBarStateController sysuiStatusBarStateController, LSShadeTransitionLogger lSShadeTransitionLogger, KeyguardBypassController keyguardBypassController, NotificationLockscreenUserManager notificationLockscreenUserManager, FalsingCollector falsingCollector, AmbientState ambientState, MediaHierarchyManager mediaHierarchyManager, KeyguardMediaController keyguardMediaController, LockscreenShadeScrimTransitionController lockscreenShadeScrimTransitionController, LockscreenShadeKeyguardTransitionController.Factory factory, NotificationShadeDepthController notificationShadeDepthController, Context context, SplitShadeLockScreenOverScroller.Factory factory2, SingleShadeLockScreenOverScroller.Factory factory3, ActivityStarter activityStarter, WakefulnessLifecycle wakefulnessLifecycle, ConfigurationController configurationController, FalsingManager falsingManager, DumpManager dumpManager, LockscreenShadeQsTransitionController.Factory factory4, ShadeRepository shadeRepository, ShadeInteractor shadeInteractor, SplitShadeStateController splitShadeStateController, ShadeModeInteractor shadeModeInteractor, dagger.Lazy lazy, DeviceEntryInteractor deviceEntryInteractor, NaturalScrollingSettingObserver naturalScrollingSettingObserver, PulseExpansionHandlerExt pulseExpansionHandlerExt, OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx) {
        this.statusBarStateController = sysuiStatusBarStateController;
        this.logger = lSShadeTransitionLogger;
        this.keyguardBypassController = keyguardBypassController;
        this.lockScreenUserManager = notificationLockscreenUserManager;
        this.falsingCollector = falsingCollector;
        this.ambientState = ambientState;
        this.mediaHierarchyManager = mediaHierarchyManager;
        this.keyguardMediaController = keyguardMediaController;
        this.scrimTransitionController = lockscreenShadeScrimTransitionController;
        this.keyguardTransitionControllerFactory = factory;
        this.depthController = notificationShadeDepthController;
        this.context = context;
        this.splitShadeOverScrollerFactory = factory2;
        this.singleShadeOverScrollerFactory = factory3;
        this.activityStarter = activityStarter;
        this.shadeRepository = shadeRepository;
        this.shadeInteractor = shadeInteractor;
        this.splitShadeStateController = splitShadeStateController;
        this.shadeModeInteractor = shadeModeInteractor;
        this.shadeLockscreenInteractorLazy = lazy;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.pulseExpansionHandlerExt = pulseExpansionHandlerExt;
        this.lockscreenShadeTransitionControllerEx = oplusLockscreenShadeTransitionControllerEx;
        this.touchHelper = new DragDownHelper(falsingManager, this, naturalScrollingSettingObserver, shadeRepository, context);
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda0 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(1);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.splitShadeOverScroller$delegate = LazyKt__LazyJVMKt.lazy(lockscreenShadeTransitionController$$ExternalSyntheticLambda0);
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda02 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(2);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.phoneShadeOverScroller$delegate = LazyKt__LazyJVMKt.lazy(lockscreenShadeTransitionController$$ExternalSyntheticLambda02);
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda03 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(3);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardTransitionController$delegate = LazyKt__LazyJVMKt.lazy(lockscreenShadeTransitionController$$ExternalSyntheticLambda03);
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda04 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(4);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.qsTransitionController = factory4.create(lockscreenShadeTransitionController$$ExternalSyntheticLambda04);
        this.callbacks = new ArrayList();
        updateResources$9();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        dumpManager.registerDumpable(this);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        sysuiStatusBarStateController.addCallback(anonymousClass2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        wakefulnessLifecycle.mObservers.add(anonymousClass3);
    }

    public static /* synthetic */ void getDragDownAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    private final LockscreenShadeKeyguardTransitionController getKeyguardTransitionController() {
        return (LockscreenShadeKeyguardTransitionController) this.keyguardTransitionController$delegate.getValue();
    }

    private final SingleShadeLockScreenOverScroller getPhoneShadeOverScroller() {
        return (SingleShadeLockScreenOverScroller) this.phoneShadeOverScroller$delegate.getValue();
    }

    public static /* synthetic */ void getPulseHeightAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    private final LockScreenShadeOverScroller getShadeOverScroller() {
        return getUseSplitShade() ? getSplitShadeOverScroller() : getPhoneShadeOverScroller();
    }

    private final SplitShadeLockScreenOverScroller getSplitShadeOverScroller() {
        return (SplitShadeLockScreenOverScroller) this.splitShadeOverScroller$delegate.getValue();
    }

    private final boolean getUseSplitShade() {
        return this.useSplitShadeLegacy;
    }

    public final void addCallback(Callback callback) {
        if (this.callbacks.contains(callback)) {
            return;
        }
        this.callbacks.add(callback);
    }

    public final boolean canDragDown$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(View view) {
        if (this.statusBarStateController.getState() != 1) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
            if (notificationStackScrollLayoutController == null) {
                notificationStackScrollLayoutController = null;
            }
            if (!notificationStackScrollLayoutController.isInLockedDownShade()) {
                return false;
            }
        }
        QS qs = this.qS;
        return ((qs != null ? qs.isFullyCollapsed() : true) || getUseSplitShade()) && !this.pulseExpansionHandlerExt.isDisableDragSbWhenInKg();
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("LSShadeTransitionController:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("pulseHeight: " + this.pulseHeight);
        ExpandHelper$$ExternalSyntheticOutline0.m("useSplitShade: ", getUseSplitShade(), indentingPrintWriter);
        indentingPrintWriter.println("dragDownAmount: " + this.dragDownAmount);
        indentingPrintWriter.println("isDragDownAnywhereEnabled: " + isDragDownAnywhereEnabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core());
        ExpandHelper$$ExternalSyntheticOutline0.m("isFalsingCheckNeeded: ", isFalsingCheckNeeded$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), indentingPrintWriter);
        ExpandHelper$$ExternalSyntheticOutline0.m("isWakingToShadeLocked: ", this.isWakingToShadeLocked, indentingPrintWriter);
        ExpandHelper$$ExternalSyntheticOutline0.m("hasPendingHandlerOnKeyguardDismiss: ", this.animationHandlerOnKeyguardDismiss != null, indentingPrintWriter);
    }

    public final void finishPulseAnimation(boolean z) {
        this.logger.logPulseExpansionFinished(z);
        if (z) {
            setPulseHeight(0.0f, true);
            return;
        }
        Iterator<T> it = this.callbacks.iterator();
        while (it.hasNext()) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = ((QuickSettingsControllerImpl.LockscreenShadeTransitionCallback) ((Callback) it.next())).this$0;
            quickSettingsControllerImpl.mAnimateNextNotificationBounds = true;
            quickSettingsControllerImpl.mNotificationBoundsAnimationDuration = 448L;
            quickSettingsControllerImpl.mIsPulseExpansionResettingAnimator = true;
        }
        setPulseHeight(0.0f, false);
    }

    public final CentralSurfaces getCentralSurfaces() {
        CentralSurfaces centralSurfaces = this.centralSurfaces;
        if (centralSurfaces != null) {
            return centralSurfaces;
        }
        return null;
    }

    public final Context getContext() {
        return this.context;
    }

    public final int getDistanceUntilShowingPulsingNotifications() {
        return this.fullTransitionDistance;
    }

    public final float getDragDownAmount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.dragDownAmount;
    }

    public final ValueAnimator getDragDownAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.dragDownAnimator;
    }

    public final float getFractionToShade() {
        return this.fractionToShade;
    }

    public final OplusLockscreenShadeTransitionControllerEx getLockscreenShadeTransitionControllerEx() {
        return this.lockscreenShadeTransitionControllerEx;
    }

    public final ValueAnimator getPulseHeightAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.pulseHeightAnimator;
    }

    public final QS getQS() {
        return this.qS;
    }

    public final float getQSDragProgress() {
        return this.qsTransitionController.getQsTransitionFraction();
    }

    public final float getQsSquishTransitionFraction() {
        return this.qsTransitionController.getQsSquishTransitionFraction();
    }

    public final DragDownHelper getTouchHelper() {
        return this.touchHelper;
    }

    public final void goToLockedShade(View view, boolean z) {
        LockscreenShadeTransitionController$$ExternalSyntheticLambda5 lockscreenShadeTransitionController$$ExternalSyntheticLambda5;
        boolean z2;
        LockscreenShadeTransitionController$goToLockedShadeInternal$2 lockscreenShadeTransitionController$goToLockedShadeInternal$2;
        int i = 1;
        boolean z3 = this.statusBarStateController.getState() == 1;
        this.logger.logTryGoToLockedShade(z3);
        if (z3) {
            if (z || getUseSplitShade()) {
                lockscreenShadeTransitionController$$ExternalSyntheticLambda5 = null;
            } else {
                lockscreenShadeTransitionController$$ExternalSyntheticLambda5 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda5();
                lockscreenShadeTransitionController$$ExternalSyntheticLambda5.f$0 = this;
                VarHandle.storeStoreFence();
            }
            if (!((Boolean) this.shadeInteractor.isShadeEnabled().getValue()).booleanValue()) {
                this.logger.logShadeDisabledOnGoToLockedShade();
                return;
            }
            int currentUserId = this.lockScreenUserManager.getCurrentUserId();
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                expandableNotificationRow.setUserExpanded(true, true);
                expandableNotificationRow.setGroupExpansionChanging(true);
                StatusBarNotification sbn = expandableNotificationRow.getEntryAdapter().getSbn();
                if (sbn != null) {
                    currentUserId = sbn.getUserId();
                }
            }
            if (((NotificationLockscreenUserManagerImpl) this.lockScreenUserManager).mShowLockscreenNotifications) {
                this.falsingCollector.getClass();
                z2 = false;
            } else {
                z2 = true;
            }
            if (this.keyguardBypassController.getBypassEnabled()) {
                z2 = false;
            }
            if (!((NotificationLockscreenUserManagerImpl) this.lockScreenUserManager).isLockscreenPublicMode(currentUserId) || !z2) {
                this.logger.logGoingToLockedShade(lockscreenShadeTransitionController$$ExternalSyntheticLambda5 != null);
                if (this.statusBarStateController.isDozing()) {
                    this.isWakingToShadeLocked = true;
                }
                this.statusBarStateController.setState(2);
                QS qs = this.qS;
                if (qs != null) {
                    qs.setListening(true);
                }
                if (lockscreenShadeTransitionController$$ExternalSyntheticLambda5 != null) {
                    lockscreenShadeTransitionController$$ExternalSyntheticLambda5.invoke(0L);
                    return;
                } else {
                    performDefaultGoToFullShadeAnimation(0L);
                    return;
                }
            }
            this.statusBarStateController.setLeaveOpenOnKeyguardHide(true);
            if (lockscreenShadeTransitionController$$ExternalSyntheticLambda5 != null) {
                lockscreenShadeTransitionController$goToLockedShadeInternal$2 = new LockscreenShadeTransitionController$goToLockedShadeInternal$2();
                lockscreenShadeTransitionController$goToLockedShadeInternal$2.this$0 = this;
                lockscreenShadeTransitionController$goToLockedShadeInternal$2.$animationHandler = lockscreenShadeTransitionController$$ExternalSyntheticLambda5;
                VarHandle.storeStoreFence();
            } else {
                lockscreenShadeTransitionController$goToLockedShadeInternal$2 = null;
            }
            LockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1 lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1 = new LockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1(i);
            lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1.this$0 = this;
            VarHandle.storeStoreFence();
            this.logger.logShowBouncerOnGoToLockedShade();
            CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) getCentralSurfaces();
            int i2 = centralSurfacesImpl.mState;
            if ((i2 == 1 || i2 == 2) && !centralSurfacesImpl.mKeyguardViewMediator.mHiding) {
                centralSurfacesImpl.mStatusBarKeyguardViewManager.dismissWithAction(lockscreenShadeTransitionController$goToLockedShadeInternal$2, lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1, false, null);
            } else {
                lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1.run();
            }
            this.draggedDownEntry = null;
        }
    }

    public final boolean isDragDownAnywhereEnabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        if (this.statusBarStateController.getState() != 1 || this.keyguardBypassController.getBypassEnabled()) {
            return false;
        }
        QS qs = this.qS;
        return (qs != null ? qs.isFullyCollapsed() : true) || getUseSplitShade();
    }

    public final boolean isDragDownEnabledForView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ExpandableView expandableView) {
        if (isDragDownAnywhereEnabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()) {
            return true;
        }
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        return notificationStackScrollLayoutController.isInLockedDownShade() && expandableView == null;
    }

    public final boolean isFalsingCheckNeeded$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.statusBarStateController.getState() == 1;
    }

    public final void onDragDownReset$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        this.logger.logDragDownAborted();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        notificationStackScrollLayoutController.mView.resetScrollPosition();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.nsslController;
        if (notificationStackScrollLayoutController2 == null) {
            notificationStackScrollLayoutController2 = null;
        }
        notificationStackScrollLayoutController2.mView.setCheckForLeaveBehind(true);
        setDragDownAmountAnimated(0.0f, 0L, null);
    }

    public final void onDragDownStarted$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ExpandableView expandableView) {
        this.logger.logDragDownStarted(expandableView);
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        notificationStackScrollLayoutController.mView.cancelLongPress();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = this.nsslController;
        (notificationStackScrollLayoutController2 != null ? notificationStackScrollLayoutController2 : null).checkSnoozeLeavebehind();
        ValueAnimator valueAnimator = this.dragDownAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.logger.logAnimationCancelled(false);
        valueAnimator.cancel();
    }

    public final void onDraggedDown$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(View view, int i) {
        if (!canDragDown$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(view)) {
            this.logger.logUnSuccessfulDragDown(view);
            setDragDownAmountAnimated(0.0f, 0L, null);
            return;
        }
        LockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1 lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1 = new LockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1(0);
        lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
        if (notificationStackScrollLayoutController == null) {
            notificationStackScrollLayoutController = null;
        }
        if (!notificationStackScrollLayoutController.isInLockedDownShade()) {
            this.logger.logDraggedDown(view, i);
            if (this.ambientState.mDozing && view == null) {
                return;
            }
            setDragDownAmountAnimated(0.0f, 0L, null);
            return;
        }
        if (view == null) {
            KgdLogUtil.w("LockscreenShadeTransitionController", "startingChild is null but isInLockedDownShade");
            return;
        }
        this.logger.logDraggedDownLockDownShade(view);
        this.statusBarStateController.setLeaveOpenOnKeyguardHide(true);
        ActivityStarter activityStarter = this.activityStarter;
        LockscreenShadeTransitionController$onDraggedDown$1 lockscreenShadeTransitionController$onDraggedDown$1 = new LockscreenShadeTransitionController$onDraggedDown$1();
        lockscreenShadeTransitionController$onDraggedDown$1.this$0 = this;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(lockscreenShadeTransitionController$onDraggedDown$1, lockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1, false);
    }

    public final void onHideKeyguard(long j) {
        this.logger.logOnHideKeyguard();
        Function1 function1 = this.animationHandlerOnKeyguardDismiss;
        if (function1 != null) {
            function1.invoke(Long.valueOf(j));
            this.animationHandlerOnKeyguardDismiss = null;
        } else if (this.nextHideKeyguardNeedsNoAnimation) {
            this.nextHideKeyguardNeedsNoAnimation = false;
        } else {
            performDefaultGoToFullShadeAnimation(j);
        }
        NotificationEntry notificationEntry = this.draggedDownEntry;
        if (notificationEntry != null) {
            notificationEntry.setUserSwipingToExpandRow(false);
            this.draggedDownEntry = null;
        }
    }

    public final void onPulseExpansionStarted() {
        this.logger.logPulseExpansionStarted();
        ValueAnimator valueAnimator = this.pulseHeightAnimator;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.logger.logAnimationCancelled(true);
        valueAnimator.cancel();
    }

    public final void performDefaultGoToFullShadeAnimation(long j) {
        this.logger.logDefaultGoToFullShadeAnimation(j);
        ((ShadeLockscreenInteractor) this.shadeLockscreenInteractorLazy.get()).transitionToExpandedShade(j);
        this.forceApplyAmount = true;
        setDragDownAmount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(1.0f);
        float f = this.fullTransitionDistanceByTap;
        LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda0 = new LockscreenShadeTransitionController$$ExternalSyntheticLambda0(0);
        lockscreenShadeTransitionController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        setDragDownAmountAnimated(f, j, lockscreenShadeTransitionController$$ExternalSyntheticLambda0);
    }

    public final void setBlockClockDragFlag(boolean z) {
        ((ShadeLockscreenInteractor) this.shadeLockscreenInteractorLazy.get()).setBlockClockDragFlag(z);
    }

    public final void setCentralSurfaces(CentralSurfaces centralSurfaces) {
        this.centralSurfaces = centralSurfaces;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setDragDownAmount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(float r10) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.LockscreenShadeTransitionController.setDragDownAmount$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(float):void");
    }

    public final void setDragDownAmountAnimated(float f, long j, final LockscreenShadeTransitionController$$ExternalSyntheticLambda0 lockscreenShadeTransitionController$$ExternalSyntheticLambda0) {
        int wakefulness;
        this.logger.logDragDownAnimation(f);
        if (this.dragDownAmount == f && ((wakefulness = ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).getWakefulness()) == 0 || wakefulness == 3)) {
            ValueAnimator valueAnimator = this.dragDownAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (lockscreenShadeTransitionController$$ExternalSyntheticLambda0 != null) {
                lockscreenShadeTransitionController$$ExternalSyntheticLambda0.invoke();
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.dragDownAmount, f);
        valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfFloat.setDuration(375L);
        C16221 c16221 = new C16221(1);
        c16221.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(c16221);
        if (j > 0) {
            valueAnimatorOfFloat.setStartDelay(j);
        }
        if (lockscreenShadeTransitionController$$ExternalSyntheticLambda0 != null) {
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.LockscreenShadeTransitionController.setDragDownAmountAnimated.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    lockscreenShadeTransitionController$$ExternalSyntheticLambda0.invoke();
                }
            });
        }
        valueAnimatorOfFloat.start();
        this.dragDownAnimator = valueAnimatorOfFloat;
    }

    public final void setDragDownAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ValueAnimator valueAnimator) {
        this.dragDownAnimator = valueAnimator;
    }

    public final void setPulseHeight(float f, boolean z) {
        if (!z) {
            this.pulseHeight = f;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.nsslController;
            if (notificationStackScrollLayoutController == null) {
                notificationStackScrollLayoutController = null;
            }
            ((ShadeLockscreenInteractor) this.shadeLockscreenInteractorLazy.get()).setOverStretchAmount(notificationStackScrollLayoutController.setPulseHeight(f));
            if (!this.keyguardBypassController.getBypassEnabled()) {
                f = 0.0f;
            }
            transitionToShadeAmountCommon(f);
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.pulseHeight, f);
        valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfFloat.setDuration(375L);
        C16221 c16221 = new C16221(0);
        c16221.this$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(c16221);
        valueAnimatorOfFloat.start();
        this.pulseHeightAnimator = valueAnimatorOfFloat;
    }

    public final void setPulseHeightAnimator$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(ValueAnimator valueAnimator) {
        this.pulseHeightAnimator = valueAnimator;
    }

    public final void setQS(QS qs) {
        this.qS = qs;
    }

    public final void setStackScroller(NotificationStackScrollLayoutController notificationStackScrollLayoutController) {
        this.nsslController = notificationStackScrollLayoutController;
        this.touchHelper.setExpandCallback(notificationStackScrollLayoutController.getExpandHelperCallback());
    }

    public final void transitionToShadeAmountCommon(float f) {
        int i = this.depthControllerTransitionDistance;
        if (i == 0) {
            this.depthController.setTransitionToFullShadeProgress(0.0f);
        } else {
            this.depthController.setTransitionToFullShadeProgress(MathUtils.saturate(f / i));
        }
        this.shadeRepository.setUdfpsTransitionToFullShadeProgress(MathUtils.saturate(f / this.udfpsTransitionDistance));
        getCentralSurfaces().setTransitionToFullShadeProgress(MathUtils.saturate(f / this.statusBarTransitionDistance));
    }

    public final void updateResources$9() {
        this.fullTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_full_transition_distance);
        this.fullTransitionDistanceByTap = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_transition_by_tap_distance);
        this.notificationShelfTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_notif_shelf_transition_distance);
        this.depthControllerTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_depth_controller_transition_distance);
        this.udfpsTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_udfps_keyguard_transition_distance);
        this.statusBarTransitionDistance = this.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_status_bar_transition_distance);
        this.useSplitShadeLegacy = this.splitShadeStateController.shouldUseSplitNotificationShade(this.context.getResources());
    }

    public final void goToLockedShade(View view) {
        goToLockedShade(view, true);
    }
}
