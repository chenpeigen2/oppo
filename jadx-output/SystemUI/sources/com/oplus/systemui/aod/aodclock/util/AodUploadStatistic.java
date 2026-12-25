package com.oplus.systemui.aod.aodclock.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.service.notification.StatusBarNotification;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.common.NotificationManager;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AodUploadStatistic {
    public static final boolean ENABLE_ZX_AOD_TRACKING_DATA;
    public static AodUploadStatistic sInstance;
    public static volatile int sSignatureMarqueeStatus;
    public Context mContext;
    public boolean mInited;
    public AnonymousClass1 mNotificationListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.util.AodUploadStatistic$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements NotificationManager.NotificationListener {
        public /* synthetic */ AodUploadStatistic this$0;

        @Override // com.oplus.systemui.aod.common.NotificationManager.NotificationListener
        public final void onReceiveNotification(StatusBarNotification[] statusBarNotificationArr, StatusBarNotification statusBarNotification, boolean z) {
            int i;
            int i2;
            if (statusBarNotification == null) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_AOD, "AodUploadStatistic", "onHasActiveNotifications receivedNotification == null");
                    return;
                }
                return;
            }
            String packageName = statusBarNotification.getPackageName();
            packageName.hashCode();
            i = 2;
            i2 = 1;
            switch (packageName) {
                case "com.tencent.mm":
                    AodUploadStatistic$$ExternalSyntheticLambda1 aodUploadStatistic$$ExternalSyntheticLambda1 = new AodUploadStatistic$$ExternalSyntheticLambda1(i);
                    aodUploadStatistic$$ExternalSyntheticLambda1.f$0 = this;
                    VarHandle.storeStoreFence();
                    AodThreadUtil.runOnWorkThread(aodUploadStatistic$$ExternalSyntheticLambda1);
                    break;
                case "com.android.contacts":
                    AodUploadStatistic$$ExternalSyntheticLambda1 aodUploadStatistic$$ExternalSyntheticLambda12 = new AodUploadStatistic$$ExternalSyntheticLambda1(i2);
                    aodUploadStatistic$$ExternalSyntheticLambda12.f$0 = this;
                    VarHandle.storeStoreFence();
                    AodThreadUtil.runOnWorkThread(aodUploadStatistic$$ExternalSyntheticLambda12);
                    break;
                case "com.android.mms":
                    AodUploadStatistic$$ExternalSyntheticLambda1 aodUploadStatistic$$ExternalSyntheticLambda13 = new AodUploadStatistic$$ExternalSyntheticLambda1(3);
                    aodUploadStatistic$$ExternalSyntheticLambda13.f$0 = this;
                    VarHandle.storeStoreFence();
                    AodThreadUtil.runOnWorkThread(aodUploadStatistic$$ExternalSyntheticLambda13);
                    break;
            }
        }

        @Override // com.oplus.systemui.aod.common.NotificationManager.NotificationListener
        public final void onRemoveNotification(StatusBarNotification[] statusBarNotificationArr, StatusBarNotification statusBarNotification) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.aodclock.util.AodUploadStatistic$2, reason: invalid class name */
    public final class AnonymousClass2 implements ScreenLifecycle.Observer {
        public /* synthetic */ AodUploadStatistic this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOff() {
            AodUploadStatistic aodUploadStatistic = this.this$0;
            NotificationManager notificationManager = NotificationManager.getInstance(aodUploadStatistic.mContext);
            notificationManager.init();
            notificationManager.addNotificationListener(aodUploadStatistic.mNotificationListener);
            notificationManager.registerNotification();
            AodData.getInstance(aodUploadStatistic.mContext).updateScreenOnDuration(false);
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOn() {
            AodUploadStatistic aodUploadStatistic = this.this$0;
            NotificationManager notificationManager = NotificationManager.getInstance(aodUploadStatistic.mContext);
            notificationManager.init();
            notificationManager.removeNotificationListener(aodUploadStatistic.mNotificationListener);
            AodData.getInstance(aodUploadStatistic.mContext).updateScreenOnDuration(true);
        }
    }

    static {
        FeatureOption.INSTANCE.getClass();
        ENABLE_ZX_AOD_TRACKING_DATA = FeatureOption.isFoldDevice() && FeatureOption.isFoldRemapDisabled();
        sSignatureMarqueeStatus = -1;
    }

    public static void writeEventTrackingData(Context context, String str, boolean z) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("user_data_aod_collection_info", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        long j = sharedPreferences.getLong(str, 0L);
        if (z) {
            editorEdit.putLong(str, j + 1);
        } else {
            editorEdit.putLong(str, 0L);
        }
        editorEdit.apply();
    }
}
