package com.android.systemui.statusbar.phone.ongoingcall.domain.interactor;

import com.android.systemui.activity.data.repository.ActivityManagerRepository;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OngoingCallInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OngoingCall";
    private final MutableStateFlow _isChipSwipedAway;
    private final ActivityManagerRepository activityManagerRepository;
    private final StateFlow isChipSwipedAway;
    private final LogBuffer logBuffer;
    private final Logger logger;
    private final StateFlow ongoingCallState;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OngoingCallInteractor(CoroutineScope coroutineScope, ActivityManagerRepository activityManagerRepository, ActiveNotificationsInteractor activeNotificationsInteractor, LogBuffer logBuffer) {
        this.scope = coroutineScope;
        this.activityManagerRepository = activityManagerRepository;
        this.logBuffer = logBuffer;
        this.logger = new Logger(logBuffer, TAG);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isChipSwipedAway = MutableStateFlow;
        this.isChipSwipedAway = FlowKt.asStateFlow(MutableStateFlow);
        this.ongoingCallState = FlowKt.stateIn(FlowKt.transformLatest(activeNotificationsInteractor.getOngoingCallNotification(), new OngoingCallInteractor$special$$inlined$flatMapLatest$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), OngoingCallModel.NoCall.INSTANCE);
    }

    public static final Flow access$createOngoingCallStateFlow(OngoingCallInteractor ongoingCallInteractor, ActiveNotificationModel activeNotificationModel) {
        if (activeNotificationModel == null) {
            Logger.d$default(ongoingCallInteractor.logger, "No active call notification - hiding chip", null, 2, null);
            return FlowKt.flowOf(OngoingCallModel.NoCall.INSTANCE);
        }
        ongoingCallInteractor.getClass();
        return FlowKt.combine(FlowKt.flowOf(activeNotificationModel), ongoingCallInteractor.activityManagerRepository.createIsAppVisibleFlow(activeNotificationModel.getUid(), ongoingCallInteractor.logger, TAG), new OngoingCallInteractor$createOngoingCallStateFlow$1(ongoingCallInteractor, null));
    }

    public static final OngoingCallModel.InCall access$deriveOngoingCallState(OngoingCallInteractor ongoingCallInteractor, ActiveNotificationModel activeNotificationModel, boolean z) {
        Logger logger = ongoingCallInteractor.logger;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new OngoingCallInteractor$$ExternalSyntheticLambda0(), null);
        logMessageObtain.setInt1(activeNotificationModel.getUid());
        logMessageObtain.setLong1(activeNotificationModel.getWhenTime());
        logMessageObtain.setBool1(activeNotificationModel.getStatusBarChipIconView() != null);
        logMessageObtain.setBool2(z);
        logger.getBuffer().commit(logMessageObtain);
        return new OngoingCallModel.InCall(activeNotificationModel.getWhenTime(), activeNotificationModel.getStatusBarChipIconView(), activeNotificationModel.getContentIntent(), activeNotificationModel.getKey(), activeNotificationModel.getAppName(), activeNotificationModel.getRequestedPromotion(), activeNotificationModel.getPromotedContent(), z, activeNotificationModel.getInstanceId(), activeNotificationModel.getPackageName());
    }

    public final StateFlow getOngoingCallState() {
        return this.ongoingCallState;
    }

    public final StateFlow isChipSwipedAway() {
        return this.isChipSwipedAway;
    }
}
