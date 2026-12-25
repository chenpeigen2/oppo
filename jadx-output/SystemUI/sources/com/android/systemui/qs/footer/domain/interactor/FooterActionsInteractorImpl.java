package com.android.systemui.qs.footer.domain.interactor;

import android.app.admin.DevicePolicyEventLogger;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Handler;
import android.os.UserHandle;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import com.android.systemui.globalactions.shared.model.GlobalActionsEvent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.FgsManagerController;
import com.android.systemui.qs.QSSecurityFooterUtils;
import com.android.systemui.qs.QSSecurityFooterUtils$$ExternalSyntheticLambda28;
import com.android.systemui.qs.footer.data.repository.ForegroundServicesRepository;
import com.android.systemui.security.data.repository.SecurityRepository;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.supervision.data.repository.SupervisionRepository;
import com.android.systemui.user.data.repository.UserSwitcherRepository;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FooterActionsInteractorImpl implements FooterActionsInteractor {
    private final ActivityStarter activityStarter;
    private final Context context;
    private final Flow deviceMonitoringDialogRequests;
    private final DeviceProvisionedController deviceProvisionedController;
    private final FgsManagerController fgsManagerController;
    private final Flow foregroundServicesCount;
    private final Flow hasNewForegroundServices;
    private final MetricsLogger metricsLogger;
    private final QSSecurityFooterUtils qsSecurityFooterUtils;
    private final Flow securityButtonConfig;
    private final UiEventLogger uiEventLogger;
    private final UserSwitcherInteractor userSwitcherInteractor;
    private final Flow userSwitcherStatus;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractorImpl$showSettings$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    public FooterActionsInteractorImpl(ActivityStarter activityStarter, MetricsLogger metricsLogger, UiEventLogger uiEventLogger, DeviceProvisionedController deviceProvisionedController, QSSecurityFooterUtils qSSecurityFooterUtils, FgsManagerController fgsManagerController, UserSwitcherInteractor userSwitcherInteractor, SecurityRepository securityRepository, SupervisionRepository supervisionRepository, ForegroundServicesRepository foregroundServicesRepository, UserSwitcherRepository userSwitcherRepository, BroadcastDispatcher broadcastDispatcher, CoroutineDispatcher coroutineDispatcher, Context context) {
        this.activityStarter = activityStarter;
        this.metricsLogger = metricsLogger;
        this.uiEventLogger = uiEventLogger;
        this.deviceProvisionedController = deviceProvisionedController;
        this.qsSecurityFooterUtils = qSSecurityFooterUtils;
        this.fgsManagerController = fgsManagerController;
        this.userSwitcherInteractor = userSwitcherInteractor;
        this.context = context;
        this.securityButtonConfig = FlowKt.flowCombine(securityRepository.getSecurity(), supervisionRepository.getSupervision(), new FooterActionsInteractorImpl$securityButtonConfig$1(coroutineDispatcher, this, null));
        this.foregroundServicesCount = foregroundServicesRepository.getForegroundServicesCount();
        this.hasNewForegroundServices = foregroundServicesRepository.getHasNewChanges();
        this.userSwitcherStatus = userSwitcherRepository.getUserSwitcherStatus();
        this.deviceMonitoringDialogRequests = broadcastDispatcher.broadcastFlow(new IntentFilter("android.app.action.SHOW_DEVICE_MONITORING_DIALOG"), UserHandle.ALL, 2, (String) null);
    }

    @Override // com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor
    public Flow getDeviceMonitoringDialogRequests() {
        return this.deviceMonitoringDialogRequests;
    }

    @Override // com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor
    public Flow getForegroundServicesCount() {
        return this.foregroundServicesCount;
    }

    @Override // com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor
    public Flow getHasNewForegroundServices() {
        return this.hasNewForegroundServices;
    }

    @Override // com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor
    public Flow getSecurityButtonConfig() {
        return this.securityButtonConfig;
    }

    @Override // com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor
    public Flow getUserSwitcherStatus() {
        return this.userSwitcherStatus;
    }

    @Override // com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor
    public void showDeviceMonitoringDialog(Context context, Expandable expandable) {
        QSSecurityFooterUtils qSSecurityFooterUtils = this.qsSecurityFooterUtils;
        qSSecurityFooterUtils.mShouldUseSettingsButton.set(false);
        Handler handler = qSSecurityFooterUtils.mBgHandler;
        QSSecurityFooterUtils$$ExternalSyntheticLambda28 qSSecurityFooterUtils$$ExternalSyntheticLambda28 = new QSSecurityFooterUtils$$ExternalSyntheticLambda28();
        qSSecurityFooterUtils$$ExternalSyntheticLambda28.f$0 = qSSecurityFooterUtils;
        qSSecurityFooterUtils$$ExternalSyntheticLambda28.f$1 = context;
        qSSecurityFooterUtils$$ExternalSyntheticLambda28.f$2 = expandable;
        VarHandle.storeStoreFence();
        handler.post(qSSecurityFooterUtils$$ExternalSyntheticLambda28);
        if (expandable != null) {
            DevicePolicyEventLogger.createEvent(57).write();
        }
    }

    @Override // com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor
    public void showForegroundServicesDialog(Expandable expandable) {
        this.fgsManagerController.showDialog(expandable);
    }

    @Override // com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor
    public void showPowerMenuDialog(GlobalActionsDialogLite globalActionsDialogLite, Expandable expandable) throws Resources.NotFoundException {
        this.uiEventLogger.log(GlobalActionsEvent.GA_OPEN_QS);
        globalActionsDialogLite.showOrHideDialog(expandable, this.context.getDisplayId());
    }

    @Override // com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor
    public void showSettings(Expandable expandable) {
        if (!((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isCurrentUserSetup()) {
            this.activityStarter.postQSRunnableDismissingKeyguard(AnonymousClass1.INSTANCE);
        } else {
            this.metricsLogger.action(406);
            this.activityStarter.startActivity(new Intent("android.settings.SETTINGS"), true, expandable.activityTransitionController(33));
        }
    }

    @Override // com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor
    public void showUserSwitcher(Expandable expandable) {
        UserSwitcherInteractor.showUserSwitcher$default(this.userSwitcherInteractor, expandable, null, 6);
    }
}
