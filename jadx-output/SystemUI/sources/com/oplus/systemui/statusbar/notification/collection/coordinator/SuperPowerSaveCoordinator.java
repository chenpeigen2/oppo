package com.oplus.systemui.statusbar.notification.collection.coordinator;

import android.util.ArraySet;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.coordinator.Coordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon;
import com.oplus.systemui.statusbar.notification.helper.SuperPowerNotificationHelper;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SuperPowerSaveCoordinator implements Coordinator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SuperPowerSaveCoordinator";
    private final NotificationDependOnCommon notificationDependOnCommon;
    private final SuperPowerSaveCoordinator$superPowerSaveNotifFilter$1 superPowerSaveNotifFilter = new NotifFilter() { // from class: com.oplus.systemui.statusbar.notification.collection.coordinator.SuperPowerSaveCoordinator$superPowerSaveNotifFilter$1
        {
            super("SuperPowerSaveCoordinatorSuperPowerSave");
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
        
            if (com.oplusos.systemui.common.util.LogUtil.getNormalDebug() == false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
        
            com.oplusos.systemui.common.util.LogUtil.d(com.oplusos.systemui.common.util.LogUtil.TAG_COMMON, "SuperPowerMode", "this notification can be showed" + r8);
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
        
            r9 = false;
         */
        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean shouldFilterOut(com.android.systemui.statusbar.notification.collection.NotificationEntry r7, long r8) throws org.json.JSONException {
            /*
                r6 = this;
                com.oplus.systemui.statusbar.notification.collection.coordinator.SuperPowerSaveCoordinator r6 = r6.this$0
                com.oplus.systemui.statusbar.notification.dependence.NotificationDependOnCommon r6 = com.oplus.systemui.statusbar.notification.collection.coordinator.SuperPowerSaveCoordinator.access$getNotificationDependOnCommon$p(r6)
                android.content.Context r6 = r6.getApplicationContext()
                com.oplus.systemui.statusbar.notification.helper.SuperPowerNotificationHelper r6 = com.oplus.systemui.statusbar.notification.helper.SuperPowerNotificationHelper.getInstance(r6)
                android.service.notification.StatusBarNotification r8 = r7.getSbn()
                java.lang.String r8 = r8.getPackageName()
                android.service.notification.StatusBarNotification r7 = r7.getSbn()
                int r7 = r7.getUserId()
                r6.getClass()
                com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver r9 = com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver.getInstance()
                boolean r9 = r9.isSuperPowerSaveState
                r0 = 0
                if (r9 == 0) goto Laa
                android.content.Context r9 = r6.mContext
                com.oplusos.systemui.common.feature.NotificationFeatureOption r1 = com.oplusos.systemui.common.feature.NotificationFeatureOption.INSTANCE
                boolean r9 = r1.isSuperPowerModeDisabled(r9)
                if (r9 != 0) goto Laa
                r9 = 1
                org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Exception -> L84
                java.lang.String r2 = r6.mSuperPowerListString     // Catch: java.lang.Exception -> L84
                r1.<init>(r2)     // Catch: java.lang.Exception -> L84
                r2 = r0
            L3d:
                int r3 = r1.length()     // Catch: java.lang.Exception -> L84
                if (r2 >= r3) goto L87
                org.json.JSONObject r3 = r1.getJSONObject(r2)     // Catch: java.lang.Exception -> L84
                java.lang.String r4 = "packageName"
                java.lang.String r4 = r3.optString(r4)     // Catch: java.lang.Exception -> L84
                java.lang.String r5 = "user"
                int r3 = r3.optInt(r5)     // Catch: java.lang.Exception -> L84
                boolean r4 = r8.equals(r4)     // Catch: java.lang.Exception -> L84
                if (r4 == 0) goto L81
                if (r3 != r7) goto L81
                boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()     // Catch: java.lang.Exception -> L7d
                if (r7 == 0) goto L7f
                java.lang.String r7 = "Common"
                java.lang.String r9 = "SuperPowerMode"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7d
                r1.<init>()     // Catch: java.lang.Exception -> L7d
                java.lang.String r2 = "this notification can be showed"
                r1.append(r2)     // Catch: java.lang.Exception -> L7d
                r1.append(r8)     // Catch: java.lang.Exception -> L7d
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L7d
                com.oplusos.systemui.common.util.LogUtil.d(r7, r9, r1)     // Catch: java.lang.Exception -> L7d
                goto L7f
            L7d:
                r6 = move-exception
                goto L91
            L7f:
                r9 = r0
                goto L87
            L81:
                int r2 = r2 + 1
                goto L3d
            L84:
                r6 = move-exception
                r0 = r9
                goto L91
            L87:
                java.util.List r6 = r6.mSuperPowerWhiteList     // Catch: java.lang.Exception -> L84
                boolean r6 = r6.contains(r8)     // Catch: java.lang.Exception -> L84
                if (r6 == 0) goto L90
                goto Laa
            L90:
                return r9
            L91:
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r8 = "isNeedToBlockInSuperPowerMode: "
                r7.<init>(r8)
                java.lang.String r6 = r6.getLocalizedMessage()
                r7.append(r6)
                java.lang.String r6 = r7.toString()
                java.lang.String r7 = "Notification"
                java.lang.String r8 = "SuperPowerNotificationHelper"
                com.oplusos.systemui.common.util.LogUtil.e(r7, r8, r6)
            Laa:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.notification.collection.coordinator.SuperPowerSaveCoordinator$superPowerSaveNotifFilter$1.shouldFilterOut(com.android.systemui.statusbar.notification.collection.NotificationEntry, long):boolean");
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.notification.collection.coordinator.SuperPowerSaveCoordinator$attach$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SuperPowerSaveCoordinator this$0;

        @Override // java.lang.Runnable
        public final void run() {
            invalidateList(getName());
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.oplus.systemui.statusbar.notification.collection.coordinator.SuperPowerSaveCoordinator$superPowerSaveNotifFilter$1] */
    public SuperPowerSaveCoordinator(NotificationDependOnCommon notificationDependOnCommon) {
        this.notificationDependOnCommon = notificationDependOnCommon;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public void attach(NotifPipeline notifPipeline) {
        SuperPowerNotificationHelper superPowerNotificationHelper = SuperPowerNotificationHelper.getInstance(this.notificationDependOnCommon.getApplicationContext());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ((ArraySet) superPowerNotificationHelper.mAppEncryptListeners).add(anonymousClass1);
        notifPipeline.addPreGroupFilter(this.superPowerSaveNotifFilter);
    }
}
