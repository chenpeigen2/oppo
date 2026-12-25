package com.android.systemui.shade;

import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.R;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import com.android.systemui.util.SeparateModeHelper;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationsQSContainerController extends ViewController implements QSContainerController {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationsQSContainerController";
    private final CoroutineScope backgroundScope;
    public int bottomCutoutInsets;
    public int bottomStableInsets;
    private final DelayableExecutor delayableExecutor;
    private final NotificationsQSContainerController$delayedInsetSetter$1 delayedInsetSetter;
    private final NotificationPanelViewControllerEx ext;
    public int footerActionsOffset;
    private final FragmentService fragmentService;
    public boolean isGestureNavigation;
    public boolean isQSCustomizing;
    public boolean isQSDetailShowing;
    private final Lazy largeScreenHeaderHelperLazy;
    public boolean largeScreenShadeHeaderActive;
    public int largeScreenShadeHeaderHeight;
    private final LauncherProxyService launcherProxyService;
    private final NavigationModeController navigationModeController;
    private final NotificationStackScrollLayoutController notificationStackScrollLayoutController;
    public int notificationsBottomMargin;
    public int panelMarginHorizontal;
    public int scrimShadeBottomMargin;
    private final ShadeHeaderController shadeHeaderController;
    public int shadeHeaderHeight;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;
    public boolean splitShadeEnabled;
    private final SplitShadeStateController splitShadeStateController;
    private final LauncherProxyService.LauncherProxyListener taskbarVisibilityListener;
    public boolean taskbarVisible;
    public int topMargin;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationsQSContainerController$onInit$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.shade.NotificationsQSContainerController$onInit$1$1, reason: invalid class name and collision with other inner class name */
        final class C04241 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ NotificationsQSContainerController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.shade.NotificationsQSContainerController$onInit$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C04251 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ NotificationsQSContainerController this$0;

                public /* synthetic */ C04251(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) throws Resources.NotFoundException {
                    switch (this.$r8$classId) {
                        case 0:
                            ((Boolean) obj).booleanValue();
                            ((NotificationsQuickSettingsContainer) this.this$0.mView).invalidate();
                            break;
                        default:
                            NotificationsQSContainerController notificationsQSContainerController = this.this$0;
                            notificationsQSContainerController.splitShadeEnabled = ((ShadeMode) obj) instanceof ShadeMode.Split;
                            notificationsQSContainerController.updateHeaderMarginsAndConstraints();
                            notificationsQSContainerController.dimensionsChanged();
                            notificationsQSContainerController.updateBottomSpacing$1();
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04241(NotificationsQSContainerController notificationsQSContainerController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = notificationsQSContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04241(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C04241) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow stateFlowIsQsExpanded = this.this$0.shadeInteractor.isQsExpanded();
                    NotificationsQSContainerController notificationsQSContainerController = this.this$0;
                    C04251 c04251 = new C04251(0);
                    c04251.this$0 = notificationsQSContainerController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (stateFlowIsQsExpanded.collect(c04251, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = NotificationsQSContainerController.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new C04241(NotificationsQSContainerController.this, null), 3);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.NotificationsQSContainerController$onViewAttached$1, reason: invalid class name and case insensitive filesystem */
    public final class C15851 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationsQSContainerController this$0;

        public /* synthetic */ C15851(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) throws Resources.NotFoundException {
            switch (this.$r8$classId) {
                case 0:
                    ((QS) obj).setContainerController(this.this$0);
                    break;
                default:
                    LogUtil.i$default(LogUtil.TAG_NOTIFICATION, NotificationsQSContainerController.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("onWindowConfigurationChange: splitShadeEnabled=", this.this$0.splitShadeEnabled), null, 8);
                    this.this$0.updateResources();
                    break;
            }
        }
    }

    public NotificationsQSContainerController(NotificationsQuickSettingsContainer notificationsQuickSettingsContainer, NavigationModeController navigationModeController, LauncherProxyService launcherProxyService, ShadeHeaderController shadeHeaderController, ShadeInteractor shadeInteractor, FragmentService fragmentService, DelayableExecutor delayableExecutor, NotificationStackScrollLayoutController notificationStackScrollLayoutController, SplitShadeStateController splitShadeStateController, ShadeModeInteractor shadeModeInteractor, Lazy lazy, NotificationPanelViewControllerEx notificationPanelViewControllerEx, CoroutineScope coroutineScope) {
        super(notificationsQuickSettingsContainer);
        this.navigationModeController = navigationModeController;
        this.launcherProxyService = launcherProxyService;
        this.shadeHeaderController = shadeHeaderController;
        this.shadeInteractor = shadeInteractor;
        this.fragmentService = fragmentService;
        this.delayableExecutor = delayableExecutor;
        this.notificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.splitShadeStateController = splitShadeStateController;
        this.shadeModeInteractor = shadeModeInteractor;
        this.largeScreenHeaderHelperLazy = lazy;
        this.ext = notificationPanelViewControllerEx;
        this.backgroundScope = coroutineScope;
        this.isGestureNavigation = true;
        NotificationsQSContainerController$taskbarVisibilityListener$1 notificationsQSContainerController$taskbarVisibilityListener$1 = new NotificationsQSContainerController$taskbarVisibilityListener$1();
        notificationsQSContainerController$taskbarVisibilityListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.taskbarVisibilityListener = notificationsQSContainerController$taskbarVisibilityListener$1;
        NotificationsQSContainerController$delayedInsetSetter$1 notificationsQSContainerController$delayedInsetSetter$1 = new NotificationsQSContainerController$delayedInsetSetter$1();
        notificationsQSContainerController$delayedInsetSetter$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.delayedInsetSetter = notificationsQSContainerController$delayedInsetSetter$1;
    }

    private final void setLargeScreenShadeHeaderConstraints(ConstraintSet constraintSet) {
        if (this.largeScreenShadeHeaderActive) {
            constraintSet.constrainHeight(R.id.split_shade_status_bar, this.largeScreenShadeHeaderHeight);
        } else {
            constraintSet.constrainHeight(R.id.split_shade_status_bar, this.shadeHeaderHeight);
        }
    }

    private final void setQsConstraints(ConstraintSet constraintSet) {
        constraintSet.connect(R.id.qs_frame, 7, this.splitShadeEnabled ? R.id.qs_edge_guideline : 0, 7);
        this.ext.setQsMargin(constraintSet, R.id.qs_frame, this.splitShadeEnabled, this.panelMarginHorizontal);
        constraintSet.setMargin(R.id.qs_frame, 7, this.splitShadeEnabled ? 0 : this.panelMarginHorizontal);
        constraintSet.setMargin(R.id.qs_frame, 3, this.topMargin);
        if (this.splitShadeEnabled) {
            constraintSet.getConstraint(R.id.qs_frame).layout.mWidth = 0;
        } else {
            constraintSet.getConstraint(R.id.qs_frame).layout.mWidth = SeparateModeHelper.INSTANCE.getSeparateMode() ? this.ext.getPanelWidth(getContext()) : getResources().getDimensionPixelSize(R.dimen.qs_frame_width);
        }
    }

    public final Paddings calculateBottomSpacing() {
        int iCalculateStackScrollBottomMargin;
        int i;
        if (!this.splitShadeEnabled && (this.isQSCustomizing || this.isQSDetailShowing)) {
            i = 0;
            iCalculateStackScrollBottomMargin = 0;
        } else if (this.isGestureNavigation) {
            i = this.bottomCutoutInsets;
            iCalculateStackScrollBottomMargin = this.ext.calculateStackScrollBottomMargin(this.notificationsBottomMargin, true);
        } else {
            iCalculateStackScrollBottomMargin = this.ext.calculateStackScrollBottomMargin(this.bottomStableInsets + this.notificationsBottomMargin, false);
            i = 0;
        }
        int i2 = this.isQSDetailShowing ? 0 : this.splitShadeEnabled ? (iCalculateStackScrollBottomMargin - this.scrimShadeBottomMargin) - this.footerActionsOffset : this.bottomStableInsets;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", NotificationPanelViewController$$ExternalSyntheticOutline0.m(iCalculateStackScrollBottomMargin, i2, " qsContainerPadding=", "NotificationsQSContainerController-->", OplusLockIconView$$ExternalSyntheticOutline0.m("calculateBottomSpacing:isGestureNavigation=", i, " containerPadding=", " stackScrollMargin=", this.isGestureNavigation)));
        }
        return new Paddings(i, iCalculateStackScrollBottomMargin, i2);
    }

    public final boolean dimensionsChanged() throws Resources.NotFoundException {
        NotificationsQSContainerController$dimensionsChanged$scrimMarginChanged$1 notificationsQSContainerController$dimensionsChanged$scrimMarginChanged$1 = new NotificationsQSContainerController$dimensionsChanged$scrimMarginChanged$1(this, NotificationsQSContainerController.class, "scrimShadeBottomMargin", "getScrimShadeBottomMargin()I", 0);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.split_shade_notifications_scrim_margin_bottom);
        int iIntValue = ((Number) notificationsQSContainerController$dimensionsChanged$scrimMarginChanged$1.get()).intValue();
        notificationsQSContainerController$dimensionsChanged$scrimMarginChanged$1.set(Integer.valueOf(dimensionPixelSize));
        boolean z = iIntValue != dimensionPixelSize;
        NotificationsQSContainerController$dimensionsChanged$footerOffsetChanged$1 notificationsQSContainerController$dimensionsChanged$footerOffsetChanged$1 = new NotificationsQSContainerController$dimensionsChanged$footerOffsetChanged$1(this, NotificationsQSContainerController.class, "footerActionsOffset", "getFooterActionsOffset()I", 0);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.qs_footer_actions_bottom_padding) + getResources().getDimensionPixelSize(R.dimen.qs_footer_action_inset);
        int iIntValue2 = ((Number) notificationsQSContainerController$dimensionsChanged$footerOffsetChanged$1.get()).intValue();
        notificationsQSContainerController$dimensionsChanged$footerOffsetChanged$1.set(Integer.valueOf(dimensionPixelSize2));
        return z || (iIntValue2 != dimensionPixelSize2);
    }

    public final ViewGroup getQsFrame() {
        return (ViewGroup) ((NotificationsQuickSettingsContainer) this.mView).requireViewById(R.id.qs_frame);
    }

    public final void observeSplitShadeState$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new NotificationsQSContainerController$observeSplitShadeState$1(this, null), 3);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.mView, null, new AnonymousClass1(null), 3);
        NavigationModeController navigationModeController = this.navigationModeController;
        NotificationsQSContainerController$onInit$currentMode$1 notificationsQSContainerController$onInit$currentMode$1 = new NotificationsQSContainerController$onInit$currentMode$1();
        notificationsQSContainerController$onInit$currentMode$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isGestureNavigation = QuickStepContract.isGesturalMode(navigationModeController.addListener(notificationsQSContainerController$onInit$currentMode$1));
        ((NotificationsQuickSettingsContainer) this.mView).setStackScroller(this.notificationStackScrollLayoutController.getView());
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() throws Resources.NotFoundException {
        updateResources();
        this.launcherProxyService.addCallback(this.taskbarVisibilityListener);
        ((NotificationsQuickSettingsContainer) this.mView).setInsetsChangedListener(this.delayedInsetSetter);
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer = (NotificationsQuickSettingsContainer) this.mView;
        C15851 c15851 = new C15851(0);
        c15851.this$0 = this;
        VarHandle.storeStoreFence();
        notificationsQuickSettingsContainer.setQSFragmentAttachedListener(c15851);
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer2 = (NotificationsQuickSettingsContainer) this.mView;
        C15851 c158512 = new C15851(1);
        c158512.this$0 = this;
        VarHandle.storeStoreFence();
        notificationsQuickSettingsContainer2.setConfigurationChangedListener(c158512);
        this.fragmentService.getFragmentHostManager(this.mView).addTagListener((FragmentHostManager.FragmentListener) this.mView);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.launcherProxyService.removeCallback(this.taskbarVisibilityListener);
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer = (NotificationsQuickSettingsContainer) this.mView;
        notificationsQuickSettingsContainer.getClass();
        notificationsQuickSettingsContainer.mInsetsChangedListener = new NotificationsQuickSettingsContainer$$ExternalSyntheticLambda0(0);
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer2 = (NotificationsQuickSettingsContainer) this.mView;
        notificationsQuickSettingsContainer2.getClass();
        notificationsQuickSettingsContainer2.mQSFragmentAttachedListener = new NotificationsQuickSettingsContainer$$ExternalSyntheticLambda0(1);
        ((NotificationsQuickSettingsContainer) this.mView).setConfigurationChangedListener(null);
        this.fragmentService.getFragmentHostManager(this.mView).removeTagListener((FragmentHostManager.FragmentListener) this.mView);
    }

    @Override // com.android.systemui.plugins.qs.QSContainerController
    public final void setCustomizerShowing(boolean z, long j) {
        if (z != this.isQSCustomizing) {
            this.isQSCustomizing = z;
            this.shadeHeaderController.startCustomizingAnimation(j, z);
            updateBottomSpacing$1();
            this.ext.customizerShowChange(z);
        }
    }

    @Override // com.android.systemui.plugins.qs.QSContainerController
    public void setDetailShowing(boolean z) {
        this.isQSDetailShowing = z;
        updateBottomSpacing$1();
    }

    public final void updateBottomSpacing$1() {
        Paddings paddingsCalculateBottomSpacing = calculateBottomSpacing();
        int i = paddingsCalculateBottomSpacing.containerPadding;
        int i2 = paddingsCalculateBottomSpacing.notificationsMargin;
        int i3 = paddingsCalculateBottomSpacing.qsContainerPadding;
        ((NotificationsQuickSettingsContainer) this.mView).setPadding(0, 0, 0, i);
        ((NotificationsQuickSettingsContainer) this.mView).setNotificationsMarginBottom(i2);
        ((NotificationsQuickSettingsContainer) this.mView).setQSContainerPaddingBottom(i3);
        this.ext.updateClearAllButtonLayoutParams(i2);
        if (this.isQSCustomizing) {
            return;
        }
        ((NotificationsQuickSettingsContainer) this.mView).setQSNegativeMarginBottom(i);
    }

    public final void updateHeaderMarginsAndConstraints() throws Resources.NotFoundException {
        this.largeScreenShadeHeaderActive = this.splitShadeStateController.shouldUseSplitNotificationShade(getResources());
        this.notificationsBottomMargin = getResources().getDimensionPixelSize(R.dimen.notification_panel_margin_bottom);
        this.largeScreenShadeHeaderHeight = this.ext.getSplitStatusBarHeight(this.splitShadeEnabled, getResources());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.qs_header_height);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.new_qs_header_non_clickable_element_height) + (getResources().getDimensionPixelSize(R.dimen.large_screen_shade_header_min_height) * 2);
        if (dimensionPixelSize2 >= dimensionPixelSize) {
            dimensionPixelSize = dimensionPixelSize2;
        }
        this.shadeHeaderHeight = dimensionPixelSize;
        this.panelMarginHorizontal = getResources().getDimensionPixelSize(R.dimen.notification_panel_margin_horizontal);
        this.topMargin = this.largeScreenShadeHeaderActive ? this.largeScreenShadeHeaderHeight : getResources().getDimensionPixelSize(R.dimen.notification_panel_margin_top);
        ViewGroup viewGroup = (ViewGroup) this.mView;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getId() == -1) {
                childAt.setId(View.generateViewId());
            }
        }
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone((ConstraintLayout) this.mView);
        setQsConstraints(constraintSet);
        this.ext.setNotificationsConstraints(constraintSet, this.splitShadeEnabled, this.panelMarginHorizontal, this.topMargin, this.isGestureNavigation);
        setLargeScreenShadeHeaderConstraints(constraintSet);
        NotificationsQuickSettingsContainer notificationsQuickSettingsContainer = (NotificationsQuickSettingsContainer) this.mView;
        notificationsQuickSettingsContainer.getClass();
        constraintSet.applyTo(notificationsQuickSettingsContainer);
    }

    public final void updateResources() throws Resources.NotFoundException {
        boolean zShouldUseSplitNotificationShade = this.splitShadeStateController.shouldUseSplitNotificationShade(getResources());
        boolean z = this.splitShadeEnabled;
        boolean z2 = zShouldUseSplitNotificationShade != z;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("updateResources: splitShadeEnabled=", ", newSplitShadeEnabled=", z, zShouldUseSplitNotificationShade), null, 8);
        this.splitShadeEnabled = zShouldUseSplitNotificationShade;
        updateHeaderMarginsAndConstraints();
        if (!this.ext.isOplusLogic()) {
            if (dimensionsChanged() || z2) {
                updateBottomSpacing$1();
                return;
            }
            return;
        }
        boolean zIsUpdateBottomSpacing = this.ext.isUpdateBottomSpacing(this.splitShadeEnabled, this.isQSCustomizing, this.isQSDetailShowing, this.taskbarVisible);
        if (dimensionsChanged() || z2 || zIsUpdateBottomSpacing) {
            updateBottomSpacing$1();
        }
    }
}
