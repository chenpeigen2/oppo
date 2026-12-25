package com.android.systemui.shade;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Trace;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.animation.Interpolators;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.ChipVisibilityListener;
import com.android.systemui.qs.HeaderPrivacyIconsController;
import com.android.systemui.shade.carrier.ShadeCarrierGroup;
import com.android.systemui.shade.carrier.ShadeCarrierGroupController;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepository;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.phone.OplusSplitShadeHeaderControllerEx;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.StatusOverlayHoverListenerFactory;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.NextAlarmController;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import com.android.systemui.statusbar.policy.VariableDateViewController;
import com.android.systemui.util.ViewController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeHeaderController extends ViewController implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final Intent DEFAULT_CLOCK_INTENT = new Intent("android.intent.action.SHOW_ALARMS");
    public static final String TRACK_NAME = "ShadeHeaderController";
    private final ActivityStarter activityStarter;
    public List carrierIconSlots;
    private final ChipVisibilityListener chipVisibilityListener;
    private final CombinedShadeHeadersConstraintManager combinedShadeHeadersConstraintManager;
    private final ConfigurationController configurationController;
    private final ShadeHeaderController$configurationControllerListener$1 configurationControllerListener;
    private final Context context;
    public boolean customizing;
    private DisplayCutout cutout;
    private final DemoModeController demoModeController;
    private final DumpManager dumpManager;
    private final View header;
    private final StatusIconContainer iconContainer;
    public TintedIconManager iconManager;
    private final View.OnApplyWindowInsetsListener insetListener;
    public boolean largeScreenActive;
    private WindowInsets lastInsets;
    private final ShadeCarrierGroup mShadeCarrierGroup;
    public ShadeCarrierGroupController mShadeCarrierGroupController;
    private final NextAlarmController.NextAlarmChangeCallback nextAlarmCallback;
    private final NextAlarmController nextAlarmController;
    private PendingIntent nextAlarmIntent;
    private final PerDisplayRepository perDisplaySubcomponentRepo;
    private final HeaderPrivacyIconsController privacyIconsController;
    private final QsBatteryModeController qsBatteryModeController;
    public boolean qsDisabled;
    public float qsExpandedFraction;
    public int qsScrollY;
    public boolean qsVisible;
    private final ShadeCarrierGroupController.Builder shadeCarrierGroupControllerBuilder;
    private Runnable shadeCollapseAction;
    private final Lazy shadeDisplaysRepositoryLazy;
    public float shadeExpandedFraction;
    private final MutableStateFlow showBatteryEstimate;
    public boolean singleCarrier;
    private final OplusSplitShadeHeaderControllerEx splitShadeHeaderControllerEx;
    private final StatusBarIconController statusBarIconController;
    private final StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory;
    private final TintedIconManager.Factory tintedIconManagerFactory;
    private final BatteryViewModel.AlwaysShowPercent.Factory unifiedBatteryViewModelFactory;
    private final VariableDateViewController.Factory variableDateViewControllerFactory;
    public boolean visible;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static /* synthetic */ void getDEFAULT_CLOCK_INTENT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }

        public static /* synthetic */ void getHEADER_TRANSITION_ID$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }

        public static /* synthetic */ void getLARGE_SCREEN_HEADER_CONSTRAINT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }

        public static /* synthetic */ void getLARGE_SCREEN_HEADER_TRANSITION_ID$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }

        public static /* synthetic */ void getQQS_HEADER_CONSTRAINT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }

        public static /* synthetic */ void getQS_HEADER_CONSTRAINT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }

        public final Intent getDEFAULT_CLOCK_INTENT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            return ShadeHeaderController.DEFAULT_CLOCK_INTENT;
        }

        public final int getHEADER_TRANSITION_ID$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            Companion companion = ShadeHeaderController.Companion;
            return R.id.header_transition;
        }

        public final int getLARGE_SCREEN_HEADER_CONSTRAINT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            Companion companion = ShadeHeaderController.Companion;
            return R.id.large_screen_header_constraint;
        }

        public final int getLARGE_SCREEN_HEADER_TRANSITION_ID$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            Companion companion = ShadeHeaderController.Companion;
            return R.id.large_screen_header_transition;
        }

        public final int getQQS_HEADER_CONSTRAINT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            Companion companion = ShadeHeaderController.Companion;
            return R.id.qqs_header_constraint;
        }

        public final int getQS_HEADER_CONSTRAINT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            Companion companion = ShadeHeaderController.Companion;
            return R.id.qs_header_constraint;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class CustomizerAnimationListener extends AnimatorListenerAdapter {
        public final boolean enteringCustomizing;

        public CustomizerAnimationListener(boolean z) {
            this.enteringCustomizing = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ShadeHeaderController.this.header.animate().setListener(null);
            if (this.enteringCustomizing) {
                ShadeHeaderController.this.setCustomizing(true);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            if (this.enteringCustomizing) {
                return;
            }
            ShadeHeaderController.this.setCustomizing(false);
        }
    }

    public ShadeHeaderController(View view, StatusBarIconController statusBarIconController, TintedIconManager.Factory factory, HeaderPrivacyIconsController headerPrivacyIconsController, PerDisplayRepository perDisplayRepository, ConfigurationController configurationController, Context context, Lazy lazy, VariableDateViewController.Factory factory2, BatteryViewModel.AlwaysShowPercent.Factory factory3, DumpManager dumpManager, ShadeCarrierGroupController.Builder builder, CombinedShadeHeadersConstraintManager combinedShadeHeadersConstraintManager, DemoModeController demoModeController, QsBatteryModeController qsBatteryModeController, NextAlarmController nextAlarmController, ActivityStarter activityStarter, StatusOverlayHoverListenerFactory statusOverlayHoverListenerFactory, OplusSplitShadeHeaderControllerEx oplusSplitShadeHeaderControllerEx) {
        super(view);
        this.header = view;
        this.statusBarIconController = statusBarIconController;
        this.tintedIconManagerFactory = factory;
        this.privacyIconsController = headerPrivacyIconsController;
        this.perDisplaySubcomponentRepo = perDisplayRepository;
        this.configurationController = configurationController;
        this.context = context;
        this.shadeDisplaysRepositoryLazy = lazy;
        this.variableDateViewControllerFactory = factory2;
        this.unifiedBatteryViewModelFactory = factory3;
        this.dumpManager = dumpManager;
        this.shadeCarrierGroupControllerBuilder = builder;
        this.combinedShadeHeadersConstraintManager = combinedShadeHeadersConstraintManager;
        this.demoModeController = demoModeController;
        this.qsBatteryModeController = qsBatteryModeController;
        this.nextAlarmController = nextAlarmController;
        this.activityStarter = activityStarter;
        this.statusOverlayHoverListenerFactory = statusOverlayHoverListenerFactory;
        this.splitShadeHeaderControllerEx = oplusSplitShadeHeaderControllerEx;
        this.iconContainer = (StatusIconContainer) view.requireViewById(R.id.statusIcons);
        this.mShadeCarrierGroup = (ShadeCarrierGroup) view.requireViewById(R.id.carrier_group);
        this.showBatteryEstimate = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.shadeExpandedFraction = -1.0f;
        this.qsExpandedFraction = -1.0f;
        ShadeHeaderController$insetListener$1 shadeHeaderController$insetListener$1 = new ShadeHeaderController$insetListener$1();
        shadeHeaderController$insetListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.insetListener = shadeHeaderController$insetListener$1;
        ShadeHeaderController$updateListeners$1 shadeHeaderController$updateListeners$1 = new ShadeHeaderController$updateListeners$1();
        shadeHeaderController$updateListeners$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.chipVisibilityListener = shadeHeaderController$updateListeners$1;
        ShadeHeaderController$configurationControllerListener$1 shadeHeaderController$configurationControllerListener$1 = new ShadeHeaderController$configurationControllerListener$1();
        shadeHeaderController$configurationControllerListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationControllerListener = shadeHeaderController$configurationControllerListener$1;
        ShadeHeaderController$nextAlarmCallback$1 shadeHeaderController$nextAlarmCallback$1 = new ShadeHeaderController$nextAlarmCallback$1();
        shadeHeaderController$nextAlarmCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.nextAlarmCallback = shadeHeaderController$nextAlarmCallback$1;
    }

    private final int getBgColor() {
        return this.header.getContext().getColor(R.color.shade_header_text_color_bg);
    }

    private final int getFgColor() {
        return this.header.getContext().getColor(R.color.shade_header_text_color);
    }

    private final StatusBarContentInsetsProvider getStatusBarContentInsetsProvider() {
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.perDisplaySubcomponentRepo.get(((Number) ((ShadeDisplaysRepository) this.shadeDisplaysRepositoryLazy.get()).getPendingDisplayId().getValue()).intValue());
        if (systemUIDisplaySubcomponent != null) {
            return systemUIDisplaySubcomponent.getStatusBarContentInsetsProvider();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCustomizing(boolean z) {
        if (this.customizing != z) {
            this.customizing = z;
            updateVisibility$8();
        }
    }

    private final void setVisible(boolean z) {
        if (this.visible == z) {
            return;
        }
        this.visible = z;
        ShadeCarrierGroupController shadeCarrierGroupController = this.mShadeCarrierGroupController;
        if (shadeCarrierGroupController == null) {
            shadeCarrierGroupController = null;
        }
        shadeCarrierGroupController.setListening(z);
        boolean z2 = this.visible;
        ShadeCarrierGroupController shadeCarrierGroupController2 = this.mShadeCarrierGroupController;
        if (!z2) {
            if (shadeCarrierGroupController2 == null) {
                shadeCarrierGroupController2 = null;
            }
            shadeCarrierGroupController2.setOnSingleCarrierChangedListener(null);
            return;
        }
        if (shadeCarrierGroupController2 == null) {
            shadeCarrierGroupController2 = null;
        }
        this.singleCarrier = shadeCarrierGroupController2.mIsSingleCarrier;
        updateIgnoredSlots();
        ShadeCarrierGroupController shadeCarrierGroupController3 = this.mShadeCarrierGroupController;
        ShadeCarrierGroupController shadeCarrierGroupController4 = shadeCarrierGroupController3 != null ? shadeCarrierGroupController3 : null;
        ShadeHeaderController$updateListeners$1 shadeHeaderController$updateListeners$1 = new ShadeHeaderController$updateListeners$1();
        shadeHeaderController$updateListeners$1.this$0 = this;
        VarHandle.storeStoreFence();
        shadeCarrierGroupController4.setOnSingleCarrierChangedListener(shadeHeaderController$updateListeners$1);
    }

    public static void updateAllConstraints(MotionLayout motionLayout, ConstraintsChanges constraintsChanges) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (constraintsChanges.getQqsConstraintsChanges() != null) {
            Function1 qqsConstraintsChanges = constraintsChanges.getQqsConstraintsChanges();
            MotionScene motionScene = motionLayout.mScene;
            ConstraintSet constraintSet = motionScene == null ? null : motionScene.getConstraintSet(R.id.qqs_header_constraint);
            constraintSet.getClass();
            qqsConstraintsChanges.invoke(constraintSet);
            motionLayout.updateState(constraintSet, R.id.qqs_header_constraint);
        }
        if (constraintsChanges.getQsConstraintsChanges() != null) {
            Function1 qsConstraintsChanges = constraintsChanges.getQsConstraintsChanges();
            MotionScene motionScene2 = motionLayout.mScene;
            ConstraintSet constraintSet2 = motionScene2 == null ? null : motionScene2.getConstraintSet(R.id.qs_header_constraint);
            constraintSet2.getClass();
            qsConstraintsChanges.invoke(constraintSet2);
            motionLayout.updateState(constraintSet2, R.id.qs_header_constraint);
        }
        if (constraintsChanges.getLargeScreenConstraintsChanges() != null) {
            Function1 largeScreenConstraintsChanges = constraintsChanges.getLargeScreenConstraintsChanges();
            MotionScene motionScene3 = motionLayout.mScene;
            ConstraintSet constraintSet3 = motionScene3 != null ? motionScene3.getConstraintSet(R.id.large_screen_header_constraint) : null;
            constraintSet3.getClass();
            largeScreenConstraintsChanges.invoke(constraintSet3);
            motionLayout.updateState(constraintSet3, R.id.large_screen_header_constraint);
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "visible: ", this.visible);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "shadeExpanded: ", this.qsVisible);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("shadeExpandedFraction: ", this.shadeExpandedFraction, printWriter);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "active: ", this.largeScreenActive);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("qsExpandedFraction: ", this.qsExpandedFraction, printWriter);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("qsScrollY: ", this.qsScrollY, printWriter);
        View view = this.header;
        if (view instanceof MotionLayout) {
            Companion companion = Companion;
            int currentState = ((MotionLayout) view).getCurrentState();
            printWriter.println("currentState: ".concat(currentState == companion.getQQS_HEADER_CONSTRAINT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() ? "QQS Header" : currentState == companion.getQS_HEADER_CONSTRAINT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() ? "QS Header" : currentState == companion.getLARGE_SCREEN_HEADER_CONSTRAINT$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() ? "Large Screen Header" : ListPopupWindow$$ExternalSyntheticOutline0.m(currentState, "Unknown state ")));
        }
    }

    public final boolean getLargeScreenActive() {
        return this.largeScreenActive;
    }

    public final float getQsExpandedFraction() {
        return this.qsExpandedFraction;
    }

    public final int getQsScrollY() {
        return this.qsScrollY;
    }

    public final boolean getQsVisible() {
        return this.qsVisible;
    }

    public final Runnable getShadeCollapseAction() {
        return this.shadeCollapseAction;
    }

    public final float getShadeExpandedFraction() {
        return this.shadeExpandedFraction;
    }

    public final void launchClockActivity$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        PendingIntent pendingIntent = this.nextAlarmIntent;
        ActivityStarter activityStarter = this.activityStarter;
        if (pendingIntent != null) {
            activityStarter.postStartActivityDismissingKeyguard(pendingIntent);
        } else {
            activityStarter.postStartActivityDismissingKeyguard(DEFAULT_CLOCK_INTENT, 0);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.iconManager = this.tintedIconManagerFactory.create(this.iconContainer, StatusBarLocation.QS);
        this.splitShadeHeaderControllerEx.init((ViewGroup) this.header);
        OplusSplitShadeHeaderControllerEx oplusSplitShadeHeaderControllerEx = this.splitShadeHeaderControllerEx;
        TintedIconManager tintedIconManager = this.iconManager;
        if (tintedIconManager == null) {
            tintedIconManager = null;
        }
        oplusSplitShadeHeaderControllerEx.applyDarkness(tintedIconManager, ((ViewGroup) this.header).getContext());
        this.carrierIconSlots = CollectionsKt__CollectionsKt.emptyList();
        this.mShadeCarrierGroupController = this.shadeCarrierGroupControllerBuilder.setShadeCarrierGroup(this.mShadeCarrierGroup).build();
        if (this.header instanceof MotionLayout) {
            this.privacyIconsController.onParentVisible();
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        this.privacyIconsController.setChipVisibilityListener(this.chipVisibilityListener);
        updateVisibility$8();
        updateTransition();
        View view = this.header;
        if (view instanceof MotionLayout) {
            view.setOnApplyWindowInsetsListener(this.insetListener);
        }
        this.dumpManager.registerDumpable(this);
        this.configurationController.addCallback(this.configurationControllerListener);
        StatusBarIconController statusBarIconController = this.statusBarIconController;
        TintedIconManager tintedIconManager = this.iconManager;
        if (tintedIconManager == null) {
            tintedIconManager = null;
        }
        ((StatusBarIconControllerImpl) statusBarIconController).addIconGroup(tintedIconManager);
        ((NextAlarmControllerImpl) this.nextAlarmController).addCallback(this.nextAlarmCallback);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.privacyIconsController.setChipVisibilityListener(null);
        this.dumpManager.unregisterDumpable(TRACK_NAME);
        this.configurationController.removeCallback(this.configurationControllerListener);
        StatusBarIconController statusBarIconController = this.statusBarIconController;
        TintedIconManager tintedIconManager = this.iconManager;
        ((StatusBarIconControllerImpl) statusBarIconController).removeIconGroup(tintedIconManager != null ? tintedIconManager : null);
        ((NextAlarmControllerImpl) this.nextAlarmController).removeCallback(this.nextAlarmCallback);
    }

    public final void setHeaderTranslationY(float f) {
        View view = this.header;
        if (!this.largeScreenActive) {
            f = 0.0f;
        }
        view.setTranslationY(f);
    }

    public final void setLargeScreenActive(boolean z) {
        if (this.largeScreenActive == z) {
            return;
        }
        this.largeScreenActive = z;
        if (z || (this.header instanceof MotionLayout)) {
            this.privacyIconsController.onParentVisible();
            if (this.qsVisible) {
                this.privacyIconsController.startListening();
            }
        } else {
            this.privacyIconsController.onParentInvisible();
            this.privacyIconsController.stopListening();
        }
        updateVisibility$8();
        updateTransition();
    }

    public final void setQsExpandedFraction(float f) {
        if (!this.visible || this.qsExpandedFraction == f) {
            return;
        }
        this.qsExpandedFraction = f;
        this.iconContainer.setQsExpansionTransitioning(f > 0.0f && f < 1.0f);
        updatePosition$1();
        updateIgnoredSlots();
    }

    public final void setQsScrollY(int i) {
        if (this.qsScrollY != i) {
            this.qsScrollY = i;
            if (this.largeScreenActive) {
                return;
            }
            View view = this.header;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setScrollY(i);
            }
        }
    }

    public final void setQsVisible(boolean z) {
        if (this.qsVisible == z) {
            return;
        }
        this.qsVisible = z;
        if (this.largeScreenActive || (this.header instanceof MotionLayout)) {
            this.privacyIconsController.startListening();
        } else {
            this.privacyIconsController.stopListening();
        }
        updateVisibility$8();
        updatePosition$1();
    }

    public final void setShadeCollapseAction(Runnable runnable) {
        this.shadeCollapseAction = runnable;
    }

    public final void setShadeExpandedFraction(float f) {
        if (!this.qsVisible || this.shadeExpandedFraction == f) {
            return;
        }
        this.shadeExpandedFraction = f;
        updateIgnoredSlots();
    }

    public final void simulateViewDetached$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        onViewDetached();
    }

    public final void startCustomizingAnimation(long j, boolean z) {
        this.header.animate().setDuration(j).alpha(z ? 0.0f : 1.0f).setInterpolator(z ? Interpolators.ALPHA_OUT : Interpolators.ALPHA_IN).setListener(new CustomizerAnimationListener(z)).start();
    }

    public final void updateConstraintsForInsets(MotionLayout motionLayout, WindowInsets windowInsets) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        ConstraintsChanges constraintsChangesPlus;
        StatusBarContentInsetsProvider statusBarContentInsetsProvider = getStatusBarContentInsetsProvider();
        if (statusBarContentInsetsProvider == null) {
            return;
        }
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        this.cutout = displayCutout;
        Insets statusBarContentInsetsForCurrentRotation = statusBarContentInsetsProvider.getStatusBarContentInsetsForCurrentRotation();
        int i = statusBarContentInsetsForCurrentRotation.left;
        int i2 = statusBarContentInsetsForCurrentRotation.right;
        boolean zCurrentRotationHasCornerCutout = ((StatusBarContentInsetsProviderImpl) statusBarContentInsetsProvider).currentRotationHasCornerCutout();
        CombinedShadeHeadersConstraintManager combinedShadeHeadersConstraintManager = this.combinedShadeHeadersConstraintManager;
        int i3 = motionLayout.isLayoutRtl() ? i2 : i;
        int paddingStart = this.header.getPaddingStart();
        if (!motionLayout.isLayoutRtl()) {
            i = i2;
        }
        ConstraintsChanges constraintsChangesEdgesGuidelinesConstraints = ((CombinedShadeHeadersConstraintManagerImpl) combinedShadeHeadersConstraintManager).edgesGuidelinesConstraints(i3, paddingStart, i, this.header.getPaddingEnd());
        if (displayCutout != null) {
            Rect boundingRectTop = displayCutout.getBoundingRectTop();
            constraintsChangesPlus = (boundingRectTop.isEmpty() || zCurrentRotationHasCornerCutout) ? constraintsChangesEdgesGuidelinesConstraints.plus(((CombinedShadeHeadersConstraintManagerImpl) this.combinedShadeHeadersConstraintManager).emptyCutoutConstraints()) : constraintsChangesEdgesGuidelinesConstraints.plus(((CombinedShadeHeadersConstraintManagerImpl) this.combinedShadeHeadersConstraintManager).centerCutoutConstraints(motionLayout.isLayoutRtl(), (((motionLayout.getWidth() - motionLayout.getPaddingLeft()) - motionLayout.getPaddingRight()) - boundingRectTop.width()) / 2));
        } else {
            constraintsChangesPlus = constraintsChangesEdgesGuidelinesConstraints.plus(((CombinedShadeHeadersConstraintManagerImpl) this.combinedShadeHeadersConstraintManager).emptyCutoutConstraints());
        }
        motionLayout.setPadding(motionLayout.getPaddingLeft(), statusBarContentInsetsForCurrentRotation.top, motionLayout.getPaddingRight(), motionLayout.getPaddingBottom());
        updateAllConstraints(motionLayout, constraintsChangesPlus);
    }

    public final void updateIgnoredSlots() {
        if (this.singleCarrier || (!this.largeScreenActive && this.qsExpandedFraction < 0.5d)) {
            StatusIconContainer statusIconContainer = this.iconContainer;
            List list = this.carrierIconSlots;
            statusIconContainer.removeIgnoredSlots(list != null ? list : null);
        } else {
            StatusIconContainer statusIconContainer2 = this.iconContainer;
            List list2 = this.carrierIconSlots;
            statusIconContainer2.addIgnoredSlots(list2 != null ? list2 : null);
        }
    }

    public final void updatePosition$1() {
        if ((this.header instanceof MotionLayout) && !this.largeScreenActive && this.visible) {
            Trace.instantForTrack(4096L, "LargeScreenHeaderController", "updatePosition: " + this.qsExpandedFraction);
            ((MotionLayout) this.header).setProgress(this.qsExpandedFraction);
        }
    }

    public final void updateTransition() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (this.header instanceof MotionLayout) {
            if (this.largeScreenActive) {
                Trace.instantForTrack(4096L, "LargeScreenHeaderController", "Large screen constraints set");
                ((MotionLayout) this.header).setTransition(R.id.large_screen_header_transition);
            } else {
                Trace.instantForTrack(4096L, "LargeScreenHeaderController", "Small screen constraints set");
                ((MotionLayout) this.header).setTransition(R.id.header_transition);
            }
            WindowInsets windowInsets = this.lastInsets;
            if (windowInsets != null) {
                updateConstraintsForInsets((MotionLayout) this.header, windowInsets);
            }
            MotionLayout motionLayout = (MotionLayout) this.header;
            motionLayout.jumpToState(motionLayout.getStartState());
            updatePosition$1();
            if (this.largeScreenActive) {
                return;
            }
            View view = this.header;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setScrollY(this.qsScrollY);
            }
        }
    }

    public final void updateVisibility$8() {
        int i = (this.qsDisabled || !(this.largeScreenActive || (this.header instanceof MotionLayout))) ? 8 : (!this.qsVisible || this.customizing) ? 4 : 0;
        if (this.header.getVisibility() != i) {
            this.header.setVisibility(i);
            setVisible(i == 0);
        }
    }
}
