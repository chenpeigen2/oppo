package com.oplus.systemui.aod.common;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.oplus.dispatch.OCDHandler;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic;
import com.oplus.systemui.aod.common.AodNotificationListenerService;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationManager {
    public static NotificationManager sNotificationManager;
    public Context mContext;
    public boolean mIsNeedShowNotification;
    public boolean mIsNeedShowSurface;
    public boolean mIsNeedUpdateStatistic;
    public boolean mIsRegister;
    public ArrayList mListeners;
    public AodNotificationListenerService mNotificationService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface NotificationListener {
        void onReceiveNotification(StatusBarNotification[] statusBarNotificationArr, StatusBarNotification statusBarNotification, boolean z);

        void onRemoveNotification(StatusBarNotification[] statusBarNotificationArr, StatusBarNotification statusBarNotification);
    }

    public static NotificationManager getInstance(Context context) {
        if (sNotificationManager == null) {
            NotificationManager notificationManager = new NotificationManager();
            notificationManager.mListeners = new ArrayList();
            notificationManager.mContext = context.getApplicationContext();
            AodNotificationListenerService aodNotificationListenerService = new AodNotificationListenerService();
            aodNotificationListenerService.mHandler = new Handler(Looper.getMainLooper());
            aodNotificationListenerService.mTurns = 0;
            AodNotificationListenerService.AnonymousClass1 anonymousClass1 = new AodNotificationListenerService.AnonymousClass1();
            anonymousClass1.this$0 = aodNotificationListenerService;
            VarHandle.storeStoreFence();
            aodNotificationListenerService.aodNotificationObserver = anonymousClass1;
            aodNotificationListenerService.mListeners = new ArrayList();
            VarHandle.storeStoreFence();
            notificationManager.mNotificationService = aodNotificationListenerService;
            sNotificationManager = notificationManager;
        }
        return sNotificationManager;
    }

    public final void addNotificationListener(NotificationListener notificationListener) {
        if (this.mListeners.contains(notificationListener)) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "NotificationManager", "addNotificationListener: " + notificationListener + ", notification manager " + this + ", size: " + this.mListeners.size());
        }
        this.mListeners.add(notificationListener);
    }

    public ArrayList<NotificationEntry> getActiveNotificationEntries() {
        return this.mNotificationService.getActiveNotificationEntries();
    }

    public StatusBarNotification[] getActiveNotifications() {
        return this.mNotificationService.getActiveNotifications();
    }

    public final void init() {
        AodFeatureOption.INSTANCE.getClass();
        this.mIsNeedShowNotification = AodFeatureOption.isSupportAod() && AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable();
        this.mIsNeedShowSurface = AodFeatureOption.isSupportCurvedDisplay();
        this.mIsNeedUpdateStatistic = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
        if (this.mIsNeedShowNotification && AodFeatureOption.isSupportRamLessAod()) {
            this.mIsNeedShowNotification = AbsSettingsValueProxy.getSecureIntValue(this.mContext, "Setting_AodEnableClockOnly", 0) == 0;
        }
    }

    public final void registerNotification() {
        OCDHandler oCDHandler = AodThreadUtil.getsWorkHandler();
        NotificationManager$$ExternalSyntheticLambda0 notificationManager$$ExternalSyntheticLambda0 = new NotificationManager$$ExternalSyntheticLambda0();
        notificationManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        oCDHandler.post(notificationManager$$ExternalSyntheticLambda0);
    }

    public final void removeNotificationListener(NotificationListener notificationListener) {
        if (this.mListeners.contains(notificationListener)) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "NotificationManager", "removeNotificationListener: " + notificationListener);
            }
            this.mListeners.remove(notificationListener);
        }
    }
}
