package com.android.systemui.statusbar.chips.notification.domain.interactor;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.activity.data.model.AppVisibilityModel;
import com.android.systemui.activity.data.repository.ActivityManagerRepository;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel;
import com.android.systemui.statusbar.notification.promoted.shared.model.PromotedNotificationContentModels;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SingleNotificationChipInteractor {
    private final MutableStateFlow _notificationModel;
    private final ActivityManagerRepository activityManagerRepository;
    private final Flow appVisibility;
    public final long creationTime;
    private final String extraLogTag;
    private final String key;
    private final LogBuffer logBuffer;
    private final Logger logger;
    private final Flow notificationChip;
    public final int uid;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        SingleNotificationChipInteractor create(ActiveNotificationModel activeNotificationModel, long j);
    }

    public SingleNotificationChipInteractor(ActiveNotificationModel activeNotificationModel, long j, ActivityManagerRepository activityManagerRepository, LogBuffer logBuffer) {
        this.creationTime = j;
        this.activityManagerRepository = activityManagerRepository;
        this.logBuffer = logBuffer;
        String key = activeNotificationModel.getKey();
        this.key = key;
        int uid = activeNotificationModel.getUid();
        this.uid = uid;
        Logger logger = new Logger(logBuffer, StatusBarChipLogTags.INSTANCE.pad("Notif"));
        this.logger = logger;
        String strM = ConstraintSet$$ExternalSyntheticOutline0.m(hashCode(), "SingleNotifChipInteractor[key=", key, "][id=", "]");
        this.extraLogTag = strM;
        if (activeNotificationModel.getPromotedContent() == null) {
            SingleNotificationChipInteractor$$ExternalSyntheticLambda0 singleNotificationChipInteractor$$ExternalSyntheticLambda0 = new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(0);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, singleNotificationChipInteractor$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(strM);
            logger.getBuffer().commit(logMessageObtain);
        }
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(activeNotificationModel);
        this._notificationModel = MutableStateFlow;
        Flow flowCreateAppVisibilityFlow = activityManagerRepository.createAppVisibilityFlow(uid, logger, strM);
        this.appVisibility = flowCreateAppVisibilityFlow;
        this.notificationChip = FlowKt.combine(MutableStateFlow, flowCreateAppVisibilityFlow, new SingleNotificationChipInteractor$notificationChip$1(this, null));
    }

    public static final NotificationChipModel access$toNotificationChipModel(SingleNotificationChipInteractor singleNotificationChipInteractor, ActiveNotificationModel activeNotificationModel, AppVisibilityModel appVisibilityModel) {
        Intent intent;
        singleNotificationChipInteractor.getClass();
        PromotedNotificationContentModels promotedContent = activeNotificationModel.getPromotedContent();
        ComponentName component = null;
        if (promotedContent == null) {
            Logger logger = singleNotificationChipInteractor.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(4), null);
            logMessageObtain.setStr1(singleNotificationChipInteractor.extraLogTag);
            logger.getBuffer().commit(logMessageObtain);
            return null;
        }
        StatusBarIconView statusBarChipIconView = activeNotificationModel.getStatusBarChipIconView();
        String key = activeNotificationModel.getKey();
        String appName = activeNotificationModel.getAppName();
        String packageName = activeNotificationModel.getPackageName();
        PendingIntent contentIntent = activeNotificationModel.getContentIntent();
        if (contentIntent != null && (intent = contentIntent.getIntent()) != null) {
            component = intent.getComponent();
        }
        return new NotificationChipModel(key, appName, packageName, component, statusBarChipIconView, promotedContent, singleNotificationChipInteractor.creationTime, appVisibilityModel.isAppCurrentlyVisible, appVisibilityModel.getLastAppVisibleTime(), activeNotificationModel.getInstanceId(), activeNotificationModel.isScreenShareNotification);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setNotification$lambda$2(LogMessage logMessage) {
        return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": received model for different key ", logMessage.getStr2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setNotification$lambda$4(LogMessage logMessage) {
        return Bundler$$ExternalSyntheticOutline0.m(logMessage.getStr1(), ": received model with promotedContent=null, which shouldn't happen");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setNotification$lambda$6(LogMessage logMessage) {
        return logMessage.getStr1() + ": received model with different uid, which shouldn't happen. Original UID: " + logMessage.getInt1() + ", New UID: " + logMessage.getInt2() + ". Proceeding as usual, but app visibility changes will be for *old* UID.";
    }

    public final long getCreationTime() {
        return this.creationTime;
    }

    public final Flow getNotificationChip() {
        return this.notificationChip;
    }

    public final void setNotification(ActiveNotificationModel activeNotificationModel) {
        if (!Intrinsics.areEqual(activeNotificationModel.getKey(), this.key)) {
            Logger logger = this.logger;
            SingleNotificationChipInteractor$$ExternalSyntheticLambda0 singleNotificationChipInteractor$$ExternalSyntheticLambda0 = new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(1);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, singleNotificationChipInteractor$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(this.extraLogTag);
            logMessageObtain.setStr2(activeNotificationModel.getKey());
            logger.getBuffer().commit(logMessageObtain);
            return;
        }
        if (activeNotificationModel.getPromotedContent() == null) {
            Logger logger2 = this.logger;
            SingleNotificationChipInteractor$$ExternalSyntheticLambda0 singleNotificationChipInteractor$$ExternalSyntheticLambda02 = new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(2);
            LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.ERROR, singleNotificationChipInteractor$$ExternalSyntheticLambda02, null);
            logMessageObtain2.setStr1(this.extraLogTag);
            logger2.getBuffer().commit(logMessageObtain2);
            return;
        }
        int uid = activeNotificationModel.getUid();
        int i = this.uid;
        if (uid != i) {
            Logger logger3 = this.logger;
            SingleNotificationChipInteractor$$ExternalSyntheticLambda0 singleNotificationChipInteractor$$ExternalSyntheticLambda03 = new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(3);
            LogMessage logMessageObtain3 = logger3.getBuffer().obtain(logger3.getTag(), LogLevel.ERROR, singleNotificationChipInteractor$$ExternalSyntheticLambda03, null);
            logMessageObtain3.setStr1(this.extraLogTag);
            logMessageObtain3.setInt1(i);
            logMessageObtain3.setInt2(activeNotificationModel.getUid());
            logger3.getBuffer().commit(logMessageObtain3);
        }
        this._notificationModel.setValue(activeNotificationModel);
    }
}
