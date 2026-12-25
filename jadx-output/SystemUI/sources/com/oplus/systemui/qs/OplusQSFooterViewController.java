package com.oplus.systemui.qs;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.os.UserManager;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayController$$ExternalSyntheticLambda12;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.ExpandableNode;
import com.android.systemui.qs.QSNode;
import com.android.systemui.qs.deprecated.QSPanelController;
import com.android.systemui.qs.deprecated.customize.IQSCustomizerController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.ShadeControllerImpl;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.UserInfoController;
import com.android.systemui.statusbar.policy.UserInfoControllerImpl;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.android.systemui.util.ViewController;
import com.android.wm.shell.common.SchedUtil;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.base.temporarilyinfo.TemporarilyInfoManager;
import com.oplus.systemui.qs.customize.OplusQSCustomizerController;
import com.oplus.systemui.qs.widget.MoreButtonPopupWindow;
import com.oplus.systemui.qs.widget.OplusFgsManagerController;
import com.oplus.systemui.qs.widget.OplusQSClock;
import com.oplus.systemui.qs.widget.OplusQSDateView;
import com.oplus.systemui.separate.OplusSeparateNotificationAndQSState;
import com.oplus.systemui.statusbar.clock.ui.ClockSecondsViewBinder;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon;
import com.oplus.systemui.statusbar.util.StatusbarDetector;
import com.oplusos.systemui.common.receiver.DragStateReceiver;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusQSFooterViewController extends ViewController implements QSNode {
    public final ActivityStarter mActivityStarter;
    public final ClockSecondsViewBinder mClockSecondsViewBinder;
    public int mCollapseHeight;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass1 mConfigurationListener;
    public MoreButtonPopupWindow mCouiPopup;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final OplusQSFooterViewController$$ExternalSyntheticLambda0 mDragStateReceiver;
    public int mExpandHeight;
    public boolean mExpanded;
    public float mExpansion;
    public int mFgsNumPkg;
    public final OplusQSFooterViewController$$ExternalSyntheticLambda1 mFgsNumberListener;
    public float mGapTop;
    public boolean mIsLastLand;
    public boolean mIsQsSettingsHasOpenState;
    public boolean mListening;
    public final MetricsLogger mMetricsLogger;
    public final NotificationDependOnCommon mNotificationDependOnCommon;
    public final AnonymousClass2 mOnUserInfoChangedListener;
    public final OplusFgsManagerController mOplusFgsManagerController;
    public final OplusQSActivityStarter mOplusQSActivityStarter;
    public final QSPanelController mQsPanelController;
    public final AnonymousClass4 mQsSettingsHasOpenObserver;
    public final OplusSeparateNotificationAndQSState mSeparateNotificationAndQSState;
    public final AnonymousClass3 mSettingsOnClickListener;
    public final ShadeViewController mShadeViewController;
    public boolean mShowFgs;
    public final UserInfoController mUserInfoController;
    public final UserSwitcherInteractor mUserInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSFooterViewController$1, reason: invalid class name */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ OplusQSFooterViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            IQSCustomizerController iQSCustomizerController;
            OplusQSFooterViewController oplusQSFooterViewController = this.this$0;
            boolean z = configuration.orientation == 2;
            if (!oplusQSFooterViewController.mIsLastLand && z && (iQSCustomizerController = oplusQSFooterViewController.mQsPanelController.mQsCustomizerController) != null) {
                ((OplusQSCustomizerController) iQSCustomizerController).hideCustomizer();
            }
            oplusQSFooterViewController.mIsLastLand = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSFooterViewController$2, reason: invalid class name */
    public final class AnonymousClass2 implements UserInfoController.OnUserInfoChangedListener {
        public /* synthetic */ OplusQSFooterViewController this$0;

        @Override // com.android.systemui.statusbar.policy.UserInfoController.OnUserInfoChangedListener
        public final void onUserInfoChanged(String str, Drawable drawable, String str2) {
            ((OplusQSFooterImpl) this.this$0.mView).onUserInfoChanged(drawable);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSFooterViewController$3, reason: invalid class name */
    public final class AnonymousClass3 implements View.OnClickListener {
        public /* synthetic */ OplusQSFooterViewController this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean zIsCurrentUserSetup = ((DeviceProvisionedControllerImpl) this.this$0.mDeviceProvisionedController).isCurrentUserSetup();
            OplusQSFooterViewController oplusQSFooterViewController = this.this$0;
            if (!zIsCurrentUserSetup) {
                oplusQSFooterViewController.mActivityStarter.postQSRunnableDismissingKeyguard(new ClipboardOverlayController$$ExternalSyntheticLambda12());
                return;
            }
            oplusQSFooterViewController.mMetricsLogger.action(oplusQSFooterViewController.mExpanded ? 406 : SchedUtil.EVENT_WMSHELL_ANIM_UAH);
            View viewFindViewById = ((OplusQSFooterImpl) this.this$0.mView).findViewById(R.id.settings_button_icon);
            if (viewFindViewById != null && viewFindViewById.isAttachedToWindow()) {
                view = viewFindViewById;
            }
            this.this$0.mOplusQSActivityStarter.onAnimationButtonClicked(view, new Intent("android.settings.SETTINGS"), OplusQSActivityStarter.QSTransitionAnimator.SETTINGS);
            QsStatisticUtil.collectShortcutsCenterEvent(this.this$0.getContext(), "settings_click");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSFooterViewController$4, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass4 extends ContentObserver {
        public AnonymousClass4(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            super.onChange(z);
            Handler workHandler = SystemUIThreadUtil.getWorkHandler();
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(1);
            anonymousClass5.this$0 = this;
            VarHandle.storeStoreFence();
            workHandler.post(anonymousClass5);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSFooterViewController$5, reason: invalid class name */
    public final class AnonymousClass5 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    OplusQSFooterViewController oplusQSFooterViewController = (OplusQSFooterViewController) this.this$0;
                    oplusQSFooterViewController.mIsQsSettingsHasOpenState = oplusQSFooterViewController.getQSSettingsState();
                    break;
                default:
                    OplusQSFooterViewController oplusQSFooterViewController2 = OplusQSFooterViewController.this;
                    oplusQSFooterViewController2.mIsQsSettingsHasOpenState = oplusQSFooterViewController2.getQSSettingsState();
                    break;
            }
        }
    }

    public OplusQSFooterViewController(OplusQSFooterImpl oplusQSFooterImpl, UserManager userManager, UserInfoController userInfoController, ActivityStarter activityStarter, DeviceProvisionedController deviceProvisionedController, UserTracker userTracker, QSPanelController qSPanelController, TunerService tunerService, MetricsLogger metricsLogger, ConfigurationController configurationController, OplusFgsManagerController oplusFgsManagerController, ShadeViewController shadeViewController, UserSwitcherInteractor userSwitcherInteractor, OplusSeparateNotificationAndQSState oplusSeparateNotificationAndQSState, NotificationDependOnCommon notificationDependOnCommon, OplusQSActivityStarter oplusQSActivityStarter, ShadeControllerImpl shadeControllerImpl, ShadeInteractor shadeInteractor, ClockSecondsViewBinder clockSecondsViewBinder) {
        super(oplusQSFooterImpl);
        this.mFgsNumPkg = 0;
        this.mIsQsSettingsHasOpenState = false;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnUserInfoChangedListener = anonymousClass2;
        OplusQSFooterViewController$$ExternalSyntheticLambda0 oplusQSFooterViewController$$ExternalSyntheticLambda0 = new OplusQSFooterViewController$$ExternalSyntheticLambda0();
        oplusQSFooterViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDragStateReceiver = oplusQSFooterViewController$$ExternalSyntheticLambda0;
        OplusQSFooterViewController$$ExternalSyntheticLambda1 oplusQSFooterViewController$$ExternalSyntheticLambda1 = new OplusQSFooterViewController$$ExternalSyntheticLambda1();
        oplusQSFooterViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFgsNumberListener = oplusQSFooterViewController$$ExternalSyntheticLambda1;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSettingsOnClickListener = anonymousClass3;
        this.mQsSettingsHasOpenObserver = new AnonymousClass4(new Handler());
        this.mUserInfoController = userInfoController;
        this.mActivityStarter = activityStarter;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mQsPanelController = qSPanelController;
        this.mMetricsLogger = metricsLogger;
        this.mConfigurationController = configurationController;
        this.mOplusFgsManagerController = oplusFgsManagerController;
        this.mUserInteractor = userSwitcherInteractor;
        this.mShadeViewController = shadeViewController;
        this.mOplusQSActivityStarter = oplusQSActivityStarter;
        this.mSeparateNotificationAndQSState = oplusSeparateNotificationAndQSState;
        this.mNotificationDependOnCommon = notificationDependOnCommon;
        this.mClockSecondsViewBinder = clockSecondsViewBinder;
        this.mIsLastLand = oplusQSFooterImpl.getContext().getResources().getConfiguration().orientation == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getQSSettingsState() {
        return "true".equals(Settings.Secure.getStringForUser(getContext().getContentResolver(), "qs_settings_has_open", -2));
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void setupQsClockLongPress(OplusQSClock oplusQSClock) {
        oplusQSClock.setLongClickable(false);
        oplusQSClock.setOnLongClickListener(null);
        Context context = oplusQSClock.getContext();
        OplusQSFooterViewController$$ExternalSyntheticLambda5 oplusQSFooterViewController$$ExternalSyntheticLambda5 = new OplusQSFooterViewController$$ExternalSyntheticLambda5();
        oplusQSFooterViewController$$ExternalSyntheticLambda5.f$0 = this;
        oplusQSFooterViewController$$ExternalSyntheticLambda5.f$1 = oplusQSClock;
        VarHandle.storeStoreFence();
        StatusbarDetector statusbarDetector = new StatusbarDetector(context, oplusQSFooterViewController$$ExternalSyntheticLambda5, new Handler(Looper.getMainLooper()));
        OplusQSFooterViewController$$ExternalSyntheticLambda6 oplusQSFooterViewController$$ExternalSyntheticLambda6 = new OplusQSFooterViewController$$ExternalSyntheticLambda6();
        oplusQSFooterViewController$$ExternalSyntheticLambda6.f$0 = statusbarDetector;
        VarHandle.storeStoreFence();
        oplusQSClock.setOnTouchListener(oplusQSFooterViewController$$ExternalSyntheticLambda6);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("QSFooterController: ", "    mListening: ", printWriter), this.mListening, printWriter, "    mCollapseHeight: "), this.mCollapseHeight, printWriter, "    mExpandHeight: "), this.mExpandHeight, printWriter, "    mExpandHeight: ");
        sbM.append(this.mGapTop);
        printWriter.println(sbM.toString());
        if (this.mView != null) {
            printWriter.println("    translationY: " + ((OplusQSFooterImpl) this.mView).getTranslationY());
            OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("    couiCurrY: "), ((OplusQSFooterImpl) this.mView).getSpringOverScroller() == null ? 0 : ((OplusQSFooterImpl) this.mView).getSpringOverScroller().getCOUICurrY(), printWriter);
            ((OplusQSFooterImpl) this.mView).dump(printWriter, strArr);
        }
    }

    @Override // com.android.systemui.qs.QSNode
    public View getAnimatorView() {
        return getClockView();
    }

    public View getClockView() {
        return ((OplusQSFooterImpl) this.mView).findViewById(R.id.qs_footer_clock);
    }

    @Override // com.android.systemui.qs.QSNode, com.android.systemui.qs.ExpandableNode
    public int getCollapseHeight() {
        return this.mCollapseHeight;
    }

    public View getDateView() {
        return ((OplusQSFooterImpl) this.mView).findViewById(R.id.oplus_date);
    }

    @Override // com.android.systemui.qs.QSNode, com.android.systemui.qs.ExpandableNode
    public int getExpandHeight() {
        return this.mExpandHeight;
    }

    public boolean getExpanded() {
        return this.mExpanded && this.mExpansion > 0.0f;
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ int getFloorCount() {
        return super.getFloorCount();
    }

    public View getSettingView() {
        return ((OplusQSFooterImpl) this.mView).findViewById(R.id.settings_button);
    }

    @Override // com.android.systemui.qs.ExpandableNode
    public final float getTopGap(float f) {
        return this.mGapTop;
    }

    @Override // com.android.systemui.qs.QSNode
    public View getView() {
        return this.mView;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        OplusQSFooterImpl oplusQSFooterImpl = (OplusQSFooterImpl) this.mView;
        OplusFgsManagerController oplusFgsManagerController = this.mOplusFgsManagerController;
        oplusQSFooterImpl.setOplusFgsManagerController(oplusFgsManagerController);
        ((OplusQSFooterImpl) this.mView).setUserInterator(this.mUserInteractor);
        oplusFgsManagerController.init();
        Resources resources = ((OplusQSFooterImpl) this.mView).getResources();
        this.mCollapseHeight = resources.getDimensionPixelSize(R.dimen.qs_footer_collapse_height);
        this.mExpandHeight = resources.getDimensionPixelSize(R.dimen.qs_footer_expand_height);
        this.mGapTop = resources.getDimensionPixelSize(R.dimen.qs_footer_gap_top);
        OplusQSFooterImpl oplusQSFooterImpl2 = (OplusQSFooterImpl) this.mView;
        OplusQSFooterViewController$$ExternalSyntheticLambda7 oplusQSFooterViewController$$ExternalSyntheticLambda7 = new OplusQSFooterViewController$$ExternalSyntheticLambda7();
        oplusQSFooterViewController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        oplusQSFooterImpl2.setConfigurationChangeListener(oplusQSFooterViewController$$ExternalSyntheticLambda7);
    }

    @Override // com.android.systemui.qs.QSNode
    public final void onQsColorStateChanged(int i) {
        LogUtil.i(LogUtil.TAG_QS, "OplusQSFooterViewController", "onQsColorStateChanged updateTextColor qsColorState: " + i);
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        OplusQSFooterViewController$$ExternalSyntheticLambda8 oplusQSFooterViewController$$ExternalSyntheticLambda8 = new OplusQSFooterViewController$$ExternalSyntheticLambda8();
        oplusQSFooterViewController$$ExternalSyntheticLambda8.f$0 = this;
        oplusQSFooterViewController$$ExternalSyntheticLambda8.f$1 = i;
        VarHandle.storeStoreFence();
        mainHandler.post(oplusQSFooterViewController$$ExternalSyntheticLambda8);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        Trace.traceBegin(8L, "OplusQSFooterViewController onViewAttached");
        Context context = getContext();
        OplusQSClock oplusQSClock = (OplusQSClock) ((OplusQSFooterImpl) this.mView).findViewById(R.id.qs_footer_clock);
        this.mClockSecondsViewBinder.bindQsClock(oplusQSClock);
        setupQsClockLongPress(oplusQSClock);
        int i = 0;
        OplusQSFooterViewController$$ExternalSyntheticLambda2 oplusQSFooterViewController$$ExternalSyntheticLambda2 = new OplusQSFooterViewController$$ExternalSyntheticLambda2(i);
        oplusQSFooterViewController$$ExternalSyntheticLambda2.f$0 = this;
        oplusQSFooterViewController$$ExternalSyntheticLambda2.f$1 = context;
        VarHandle.storeStoreFence();
        oplusQSClock.setOnClickListener(oplusQSFooterViewController$$ExternalSyntheticLambda2);
        OplusQSDateView oplusQSDateView = (OplusQSDateView) ((OplusQSFooterImpl) this.mView).findViewById(R.id.oplus_date);
        OplusQSFooterViewController$$ExternalSyntheticLambda2 oplusQSFooterViewController$$ExternalSyntheticLambda22 = new OplusQSFooterViewController$$ExternalSyntheticLambda2(1);
        oplusQSFooterViewController$$ExternalSyntheticLambda22.f$0 = this;
        oplusQSFooterViewController$$ExternalSyntheticLambda22.f$1 = context;
        VarHandle.storeStoreFence();
        oplusQSDateView.setOnClickListener(oplusQSFooterViewController$$ExternalSyntheticLambda22);
        ((OplusQSFooterImpl) this.mView).findViewById(R.id.settings_button).setOnClickListener(this.mSettingsOnClickListener);
        context.getResources();
        View viewFindViewById = ((OplusQSFooterImpl) this.mView).findViewById(R.id.more_button);
        OplusQSFooterViewController$$ExternalSyntheticLambda4 oplusQSFooterViewController$$ExternalSyntheticLambda4 = new OplusQSFooterViewController$$ExternalSyntheticLambda4();
        oplusQSFooterViewController$$ExternalSyntheticLambda4.f$0 = this;
        oplusQSFooterViewController$$ExternalSyntheticLambda4.f$1 = context;
        oplusQSFooterViewController$$ExternalSyntheticLambda4.f$2 = viewFindViewById;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnClickListener(oplusQSFooterViewController$$ExternalSyntheticLambda4);
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        setListening(true);
        this.mOplusFgsManagerController.addOnNumberOfPackagesChangedListener(this.mFgsNumberListener);
        context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("qs_settings_has_open"), false, this.mQsSettingsHasOpenObserver);
        Handler workHandler = SystemUIThreadUtil.getWorkHandler();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(i);
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        workHandler.post(anonymousClass5);
        Trace.traceEnd(8L);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        Context context = getContext();
        setListening(false);
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        this.mOplusFgsManagerController.removeOnNumberOfPackagesChangedListener(this.mFgsNumberListener);
        context.getContentResolver().unregisterContentObserver(this.mQsSettingsHasOpenObserver);
    }

    public void setClockBaseline(int i) {
        ((OplusQSFooterImpl) this.mView).setClockBaseline(i);
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ void setContainer(ExpandableNode.OnStateListener onStateListener) {
        super.setContainer(onStateListener);
    }

    @Override // com.android.systemui.qs.QSNode
    public void setCustomizing(boolean z) {
        setVisibility(z ? 4 : 0);
    }

    @Override // com.android.systemui.qs.QSNode
    public void setExpanded(boolean z) {
        if (this.mExpanded == z) {
            return;
        }
        this.mExpanded = z;
        ((OplusQSFooterImpl) this.mView).setExpanded(z);
    }

    @Override // com.android.systemui.qs.QSNode
    public void setExpansion(float f) {
        this.mExpansion = f;
        ((OplusQSFooterImpl) this.mView).setExpansion(f);
    }

    public void setKeyguardShowing(boolean z) {
        OplusQSFooterImpl oplusQSFooterImpl = (OplusQSFooterImpl) this.mView;
        oplusQSFooterImpl.setExpansion(oplusQSFooterImpl.mExpansionAmount);
    }

    @Override // com.android.systemui.qs.QSNode
    public void setListening(boolean z) {
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        OplusQSFooterViewController$$ExternalSyntheticLambda0 oplusQSFooterViewController$$ExternalSyntheticLambda0 = this.mDragStateReceiver;
        AnonymousClass2 anonymousClass2 = this.mOnUserInfoChangedListener;
        UserInfoController userInfoController = this.mUserInfoController;
        if (z) {
            ((UserInfoControllerImpl) userInfoController).addCallback(anonymousClass2);
            DragStateReceiver.getInstance().addListener(oplusQSFooterViewController$$ExternalSyntheticLambda0);
        } else {
            ((UserInfoControllerImpl) userInfoController).removeCallback(anonymousClass2);
            DragStateReceiver.getInstance().removeListener(oplusQSFooterViewController$$ExternalSyntheticLambda0);
        }
        ((OplusQSFooterImpl) this.mView).setListening(z);
    }

    @Override // com.android.systemui.qs.QSNode
    public /* bridge */ /* synthetic */ float setTranslationY(float f, int i, Function1 function1) {
        return super.setTranslationY(f, i, function1);
    }

    public void setVisibility(int i) {
        ((OplusQSFooterImpl) this.mView).setVisibility(i);
    }

    @Override // com.android.systemui.qs.QSNode
    public final void updateViewState(float f, float f2) {
        ViewGroup viewGroup;
        if (TemporarilyInfoManager.Companion.getInstance().isShowing || (viewGroup = (ViewGroup) ((OplusQSFooterImpl) this.mView).findViewById(R.id.settings_button_container)) == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            viewGroup.getChildAt(i).setTransitionAlpha(f);
        }
    }
}
