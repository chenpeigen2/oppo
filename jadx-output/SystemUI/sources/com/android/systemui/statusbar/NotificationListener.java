package com.android.systemui.statusbar;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.systemui.plugins.NotificationListenerController;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.statusbar.domain.interactor.SilentNotificationStatusIconsVisibilityInteractor;
import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;
import com.android.systemui.statusbar.phone.NotificationListenerWithPlugins;
import com.android.systemui.statusbar.phone.NotificationListenerWithPlugins$$ExternalSyntheticLambda0;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Executor;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class NotificationListener extends NotificationListenerWithPlugins implements PipelineDumpable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Context mContext;
    public final NotificationListener$$ExternalSyntheticLambda0 mDispatchRankingUpdateRunnable;
    public final Executor mMainExecutor;
    public final List mNotificationHandlers;
    public final NotificationManager mNotificationManager;
    public final Deque mRankingMapQueue;
    public long mSkippingRankingUpdatesSince;
    public final SilentNotificationStatusIconsVisibilityInteractor mStatusIconInteractor;
    public final SystemClock mSystemClock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface NotificationHandler {
        void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i);

        void onNotificationPosted(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap);

        void onNotificationRankingUpdate(NotificationListenerService.RankingMap rankingMap);

        void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap);

        void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i);

        void onNotificationsInitialized();
    }

    public NotificationListener(Context context, NotificationManager notificationManager, SilentNotificationStatusIconsVisibilityInteractor silentNotificationStatusIconsVisibilityInteractor, SystemClock systemClock, Executor executor, PluginManager pluginManager) {
        super(pluginManager);
        this.mNotificationHandlers = new ArrayList();
        this.mRankingMapQueue = new ConcurrentLinkedDeque();
        NotificationListener$$ExternalSyntheticLambda0 notificationListener$$ExternalSyntheticLambda0 = new NotificationListener$$ExternalSyntheticLambda0();
        notificationListener$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDispatchRankingUpdateRunnable = notificationListener$$ExternalSyntheticLambda0;
        this.mSkippingRankingUpdatesSince = -1L;
        this.mContext = context;
        this.mNotificationManager = notificationManager;
        this.mStatusIconInteractor = silentNotificationStatusIconsVisibilityInteractor;
        this.mSystemClock = systemClock;
        this.mMainExecutor = executor;
    }

    public static boolean isKeyInRankingMap(NotificationListenerService.RankingMap rankingMap, String str) {
        Stream stream = Arrays.stream(rankingMap.getOrderedKeys());
        NotificationListener$$ExternalSyntheticLambda5 notificationListener$$ExternalSyntheticLambda5 = new NotificationListener$$ExternalSyntheticLambda5();
        notificationListener$$ExternalSyntheticLambda5.f$0 = str;
        VarHandle.storeStoreFence();
        return stream.filter(notificationListener$$ExternalSyntheticLambda5).count() > 0;
    }

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump("notificationHandlers", this.mNotificationHandlers);
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onListenerConnected() {
        this.mConnected = true;
        ArrayList arrayList = this.mPlugins;
        NotificationListenerWithPlugins$$ExternalSyntheticLambda0 notificationListenerWithPlugins$$ExternalSyntheticLambda0 = new NotificationListenerWithPlugins$$ExternalSyntheticLambda0();
        notificationListenerWithPlugins$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        arrayList.forEach(notificationListenerWithPlugins$$ExternalSyntheticLambda0);
        StatusBarNotification[] activeNotifications = getActiveNotifications();
        if (activeNotifications == null) {
            Log.w("NotificationListener", "onListenerConnected unable to get active notifications.");
            return;
        }
        NotificationListenerService.RankingMap currentRanking = getCurrentRanking();
        Executor executor = this.mMainExecutor;
        NotificationListener$$ExternalSyntheticLambda1 notificationListener$$ExternalSyntheticLambda1 = new NotificationListener$$ExternalSyntheticLambda1(0);
        notificationListener$$ExternalSyntheticLambda1.f$0 = this;
        notificationListener$$ExternalSyntheticLambda1.f$1 = activeNotifications;
        notificationListener$$ExternalSyntheticLambda1.f$2 = currentRanking;
        VarHandle.storeStoreFence();
        executor.execute(notificationListener$$ExternalSyntheticLambda1);
        onSilentStatusBarIconsVisibilityChanged(this.mNotificationManager.shouldHideSilentStatusBarIcons());
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
        ArrayList arrayList = this.mPlugins;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((NotificationListenerController) obj).onNotificationChannelModified(str, userHandle, notificationChannel, i)) {
                return;
            }
        }
        Executor executor = this.mMainExecutor;
        NotificationListener$$ExternalSyntheticLambda4 notificationListener$$ExternalSyntheticLambda4 = new NotificationListener$$ExternalSyntheticLambda4();
        notificationListener$$ExternalSyntheticLambda4.f$0 = this;
        notificationListener$$ExternalSyntheticLambda4.f$1 = str;
        notificationListener$$ExternalSyntheticLambda4.f$2 = userHandle;
        notificationListener$$ExternalSyntheticLambda4.f$3 = notificationChannel;
        notificationListener$$ExternalSyntheticLambda4.f$4 = i;
        VarHandle.storeStoreFence();
        executor.execute(notificationListener$$ExternalSyntheticLambda4);
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationPosted(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
        String key = statusBarNotification.getKey();
        if (!isKeyInRankingMap(rankingMap, key)) {
            Log.wtf("NotificationListener", "Got bad rankingMap in onNotificationPosted for " + key);
        }
        ArrayList arrayList = this.mPlugins;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((NotificationListenerController) obj).onNotificationPosted(statusBarNotification, rankingMap)) {
                if (isKeyInRankingMap(rankingMap, key)) {
                    Log.wtf("NotificationListener", "Plugin prevented post but left ranking " + key);
                    return;
                }
                return;
            }
        }
        if (!isKeyInRankingMap(rankingMap, key)) {
            Log.wtf("NotificationListener", "Missing ranking after plugins for " + key);
        }
        Executor executor = this.mMainExecutor;
        NotificationListener$$ExternalSyntheticLambda1 notificationListener$$ExternalSyntheticLambda1 = new NotificationListener$$ExternalSyntheticLambda1(1);
        notificationListener$$ExternalSyntheticLambda1.f$0 = this;
        notificationListener$$ExternalSyntheticLambda1.f$1 = statusBarNotification;
        notificationListener$$ExternalSyntheticLambda1.f$2 = rankingMap;
        VarHandle.storeStoreFence();
        executor.execute(notificationListener$$ExternalSyntheticLambda1);
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
        if (rankingMap != null) {
            ArrayList arrayList = this.mPlugins;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                rankingMap = ((NotificationListenerController) obj).getCurrentRanking(rankingMap);
            }
            ((ConcurrentLinkedDeque) this.mRankingMapQueue).addLast(rankingMap);
            this.mMainExecutor.execute(this.mDispatchRankingUpdateRunnable);
        }
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onNotificationRemoved(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i) {
        String key = statusBarNotification.getKey();
        if (isKeyInRankingMap(rankingMap, key)) {
            Log.wtf("NotificationListener", "Got bad rankingMap in onNotificationRemoved for " + key + " reason " + i);
        }
        ArrayList arrayList = this.mPlugins;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((NotificationListenerController) obj).onNotificationRemoved(statusBarNotification, rankingMap)) {
                if (isKeyInRankingMap(rankingMap, key)) {
                    return;
                }
                Log.wtf("NotificationListener", "Plugin prevented removal but removed ranking " + key + " reason " + i);
                return;
            }
        }
        if (isKeyInRankingMap(rankingMap, key)) {
            Log.wtf("NotificationListener", "Extra ranking in removal after plugins for " + key + " reason " + i);
        }
        Executor executor = this.mMainExecutor;
        NotificationListener$$ExternalSyntheticLambda3 notificationListener$$ExternalSyntheticLambda3 = new NotificationListener$$ExternalSyntheticLambda3();
        notificationListener$$ExternalSyntheticLambda3.f$0 = this;
        notificationListener$$ExternalSyntheticLambda3.f$1 = statusBarNotification;
        notificationListener$$ExternalSyntheticLambda3.f$2 = rankingMap;
        notificationListener$$ExternalSyntheticLambda3.f$3 = i;
        VarHandle.storeStoreFence();
        executor.execute(notificationListener$$ExternalSyntheticLambda3);
    }

    @Override // android.service.notification.NotificationListenerService
    public final void onSilentStatusBarIconsVisibilityChanged(boolean z) {
        this.mStatusIconInteractor.setHideSilentStatusIcons(z);
    }

    public final void registerAsSystemService() {
        try {
            registerAsSystemService(this.mContext, new ComponentName(this.mContext.getPackageName(), getClass().getCanonicalName()), -1);
        } catch (RemoteException e) {
            Log.e("NotificationListener", "Unable to register notification listener", e);
        }
    }
}
