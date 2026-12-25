package com.android.systemui.bouncer.domain.interactor;

import android.R;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.telecom.TelecomManager;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.util.EmergencyAffordanceManager;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.data.repository.EmergencyServicesRepository;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractorModule;
import com.android.systemui.bouncer.shared.model.BouncerActionButtonModel;
import com.android.systemui.doze.DozeLogger;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.telephony.domain.interactor.TelephonyInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerActionButtonInteractor {
    private final Flow actionButton;
    private final ActivityTaskManager activityTaskManager;
    private final Context applicationContext;
    private final AuthenticationInteractor authenticationInteractor;
    private final CoroutineDispatcher backgroundDispatcher;
    private final DozeLogger dozeLogger;
    private final EmergencyAffordanceManager emergencyAffordanceManager;
    private final EmergencyDialerIntentFactory emergencyDialerIntentFactory;
    private final MetricsLogger metricsLogger;
    private final MobileConnectionsRepository mobileConnectionsRepository;
    private final EmergencyServicesRepository repository;
    private final Lazy sceneInteractor;
    private final Flow secureLockDeviceActionButton;
    private final SecureLockDeviceInteractor secureLockDeviceInteractor;
    private final SelectedUserInteractor selectedUserInteractor;
    private final TelecomManager telecomManager;
    private final TelephonyInteractor telephonyInteractor;

    public BouncerActionButtonInteractor(Context context, CoroutineDispatcher coroutineDispatcher, EmergencyServicesRepository emergencyServicesRepository, MobileConnectionsRepository mobileConnectionsRepository, TelephonyInteractor telephonyInteractor, AuthenticationInteractor authenticationInteractor, SelectedUserInteractor selectedUserInteractor, SecureLockDeviceInteractor secureLockDeviceInteractor, ActivityTaskManager activityTaskManager, TelecomManager telecomManager, EmergencyAffordanceManager emergencyAffordanceManager, EmergencyDialerIntentFactory emergencyDialerIntentFactory, MetricsLogger metricsLogger, DozeLogger dozeLogger, Lazy lazy) {
        Flow flowFlowOf;
        this.applicationContext = context;
        this.backgroundDispatcher = coroutineDispatcher;
        this.repository = emergencyServicesRepository;
        this.mobileConnectionsRepository = mobileConnectionsRepository;
        this.telephonyInteractor = telephonyInteractor;
        this.authenticationInteractor = authenticationInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.secureLockDeviceInteractor = secureLockDeviceInteractor;
        this.activityTaskManager = activityTaskManager;
        this.telecomManager = telecomManager;
        this.emergencyAffordanceManager = emergencyAffordanceManager;
        this.emergencyDialerIntentFactory = emergencyDialerIntentFactory;
        this.metricsLogger = metricsLogger;
        this.dozeLogger = dozeLogger;
        this.sceneInteractor = lazy;
        if (telecomManager == null || !telephonyInteractor.getHasTelephonyRadio()) {
            flowFlowOf = FlowKt.flowOf((Object) null);
        } else {
            Flow flowMerge = FlowKt.merge(getAsUnitFlow(telephonyInteractor.isInCall()), getAsUnitFlow(mobileConnectionsRepository.isAnySimSecure()), getAsUnitFlow(authenticationInteractor.getAuthenticationMethod()), getAsUnitFlow(emergencyServicesRepository.m5495getEnableEmergencyCallWhileSimLocked()));
            BouncerActionButtonInteractor$special$$inlined$map$1 bouncerActionButtonInteractor$special$$inlined$map$1 = new BouncerActionButtonInteractor$special$$inlined$map$1(0);
            bouncerActionButtonInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowMerge;
            bouncerActionButtonInteractor$special$$inlined$map$1.this$0 = this;
            VarHandle.storeStoreFence();
            flowFlowOf = FlowKt.distinctUntilChanged(bouncerActionButtonInteractor$special$$inlined$map$1);
        }
        this.actionButton = flowFlowOf;
        Flow flowMerge2 = FlowKt.merge(getAsUnitFlow(secureLockDeviceInteractor.getShowConfirmBiometricAuthButton()), getAsUnitFlow(secureLockDeviceInteractor.getShowTryAgainButton()));
        BouncerActionButtonInteractor$special$$inlined$map$1 bouncerActionButtonInteractor$special$$inlined$map$12 = new BouncerActionButtonInteractor$special$$inlined$map$1(1);
        bouncerActionButtonInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowMerge2;
        bouncerActionButtonInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.secureLockDeviceActionButton = FlowKt.distinctUntilChanged(bouncerActionButtonInteractor$special$$inlined$map$12);
    }

    public static BouncerActionButtonInteractor$special$$inlined$map$3 getAsUnitFlow(Flow flow) {
        BouncerActionButtonInteractor$special$$inlined$map$3 bouncerActionButtonInteractor$special$$inlined$map$3 = new BouncerActionButtonInteractor$special$$inlined$map$3();
        bouncerActionButtonInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return bouncerActionButtonInteractor$special$$inlined$map$3;
    }

    public final Flow getActionButton() {
        return this.actionButton;
    }

    public final BouncerActionButtonModel getCurrentActionButton() {
        if (this.telecomManager == null || !this.telephonyInteractor.getHasTelephonyRadio()) {
            return null;
        }
        if (isReturnToCallButton()) {
            return new BouncerActionButtonModel.ReturnToCallButtonModel(R.string.next_button_label);
        }
        if (isEmergencyCallButton()) {
            return new BouncerActionButtonModel.EmergencyButtonModel(R.string.month_day_year);
        }
        return null;
    }

    public final Flow getSecureLockDeviceActionButton() {
        return this.secureLockDeviceActionButton;
    }

    public final boolean isEmergencyCallButton() {
        return this.mobileConnectionsRepository.getIsAnySimSecure() ? ((Boolean) this.repository.m5495getEnableEmergencyCallWhileSimLocked().getValue()).booleanValue() : ((AuthenticationMethodModel) this.authenticationInteractor.getAuthenticationMethod().getValue()).isSecure;
    }

    public final boolean isReturnToCallButton() {
        return ((Boolean) this.telephonyInteractor.isInCall().getValue()).booleanValue();
    }

    public final void onEmergencyButtonClicked() {
        this.metricsLogger.action(200);
        this.activityTaskManager.stopSystemLockTaskMode();
        this.dozeLogger.logEmergencyCall();
        Intent intentInvoke = ((BouncerInteractorModule.AnonymousClass1) this.emergencyDialerIntentFactory).invoke();
        if (intentInvoke != null) {
            intentInvoke.setFlags(343932928);
            intentInvoke.putExtra("com.android.phone.EmergencyDialer.extra.ENTRY_TYPE", 1);
            Context context = this.applicationContext;
            context.startActivityAsUser(intentInvoke, ActivityOptions.makeCustomAnimation(context, 0, 0).toBundle(), new UserHandle(this.selectedUserInteractor.getSelectedUserId()));
        }
    }

    public final void onEmergencyButtonLongClicked() {
        if (this.emergencyAffordanceManager.needsEmergencyAffordance()) {
            this.metricsLogger.action(200);
            this.activityTaskManager.stopSystemLockTaskMode();
            this.emergencyAffordanceManager.performEmergencyCall();
        }
    }

    public final void onReturnToCallButtonClicked() {
        this.metricsLogger.action(200);
        this.activityTaskManager.stopSystemLockTaskMode();
        TelecomManager telecomManager = this.telecomManager;
        if (telecomManager != null) {
            telecomManager.showInCallScreen(false);
        }
    }
}
