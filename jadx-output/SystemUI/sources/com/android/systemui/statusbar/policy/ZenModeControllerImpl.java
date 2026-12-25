package com.android.systemui.statusbar.policy;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Trace;
import android.os.UserHandle;
import android.provider.Settings;
import android.service.notification.ZenModeConfig;
import android.text.format.DateFormat;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.util.settings.GlobalSettings;
import com.oplus.systemui.qs.OplusNoDisturbListener;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class ZenModeControllerImpl implements ZenModeController, Dumpable {
    public final AlarmManager mAlarmManager;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final ArrayList mCallbacks = new ArrayList();
    public final Object mCallbacksLock = new Object();
    public ZenModeConfig mConfig;
    public NotificationManager.Policy mConsolidatedNotificationPolicy;
    public final Context mContext;
    public final GlobalSettings mGlobalSettings;
    public final NotificationManager mNoMan;
    public final AnonymousClass4 mReceiver;
    public boolean mRegistered;
    public final SetupObserver mSetupObserver;
    public final UserTracker.Callback mUserChangedCallback;
    public int mUserId;
    public final UserTracker mUserTracker;
    public volatile int mZenMode;
    public final ZenModeControllerEx mZenModeControllerEx;
    public long mZenUpdateTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SetupObserver extends ContentObserver {
        public boolean mRegistered;
        public final ContentResolver mResolver;

        public SetupObserver(Handler handler) {
            super(handler);
            this.mResolver = ZenModeControllerImpl.this.mContext.getContentResolver();
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            if (Settings.Global.getUriFor("device_provisioned").equals(uri) || Settings.Secure.getUriFor("user_setup_complete").equals(uri)) {
                ZenModeControllerImpl zenModeControllerImpl = ZenModeControllerImpl.this;
                boolean zIsZenAvailable = zenModeControllerImpl.isZenAvailable();
                ZenModeControllerImpl$$ExternalSyntheticLambda2 zenModeControllerImpl$$ExternalSyntheticLambda2 = new ZenModeControllerImpl$$ExternalSyntheticLambda2();
                zenModeControllerImpl$$ExternalSyntheticLambda2.f$0 = zIsZenAvailable;
                VarHandle.storeStoreFence();
                zenModeControllerImpl.fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda2);
            }
        }

        public final void register() {
            if (this.mRegistered) {
                this.mResolver.unregisterContentObserver(this);
            }
            this.mResolver.registerContentObserver(Settings.Global.getUriFor("device_provisioned"), false, this);
            this.mResolver.registerContentObserver(Settings.Secure.getUriFor("user_setup_complete"), false, this, ZenModeControllerImpl.this.mUserId);
            this.mRegistered = true;
            ZenModeControllerImpl zenModeControllerImpl = ZenModeControllerImpl.this;
            boolean zIsZenAvailable = zenModeControllerImpl.isZenAvailable();
            ZenModeControllerImpl$$ExternalSyntheticLambda2 zenModeControllerImpl$$ExternalSyntheticLambda2 = new ZenModeControllerImpl$$ExternalSyntheticLambda2();
            zenModeControllerImpl$$ExternalSyntheticLambda2.f$0 = zIsZenAvailable;
            VarHandle.storeStoreFence();
            zenModeControllerImpl.fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.systemui.statusbar.policy.ZenModeControllerImpl$4] */
    public ZenModeControllerImpl(final Context context, Handler handler, BroadcastDispatcher broadcastDispatcher, DumpManager dumpManager, GlobalSettings globalSettings, UserTracker userTracker, ZenModeControllerEx zenModeControllerEx) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        this.mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.policy.ZenModeControllerImpl.4
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("android.app.action.NEXT_ALARM_CLOCK_CHANGED".equals(intent.getAction())) {
                    ZenModeControllerImpl.this.fireSafeChange(new ZenModeControllerImpl$$ExternalSyntheticLambda3());
                }
            }
        };
        this.mContext = context;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mUserTracker = userTracker;
        this.mGlobalSettings = globalSettings;
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.policy.ZenModeControllerImpl.2
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                int modeSettingValueFromProvider = ZenModeControllerImpl.this.getModeSettingValueFromProvider();
                ExifInterface$$ExternalSyntheticOutline1.m(modeSettingValueFromProvider, "Zen mode setting changed to ", "ZenModeController");
                ZenModeControllerImpl.this.updateZenMode(modeSettingValueFromProvider);
                ZenModeControllerImpl zenModeControllerImpl = ZenModeControllerImpl.this;
                ZenModeControllerImpl$$ExternalSyntheticLambda4 zenModeControllerImpl$$ExternalSyntheticLambda4 = new ZenModeControllerImpl$$ExternalSyntheticLambda4();
                zenModeControllerImpl$$ExternalSyntheticLambda4.f$0 = modeSettingValueFromProvider;
                VarHandle.storeStoreFence();
                zenModeControllerImpl.fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda4);
            }
        };
        ContentObserver contentObserver2 = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.policy.ZenModeControllerImpl.3
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                ZenModeControllerImpl.this.mZenModeControllerEx.updateZenModeMedia();
                try {
                    Trace.beginSection("updateZenModeConfig");
                    ZenModeControllerImpl.this.updateZenModeConfig();
                    Trace.endSection();
                    ZenModeControllerImpl.this.mZenModeControllerEx.sendLauncherBroadcast(context, null);
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
        };
        this.mNoMan = (NotificationManager) context.getSystemService("notification");
        globalSettings.registerContentObserverAsync(OplusNoDisturbListener.ZEN_MODE_SETTING, contentObserver);
        globalSettings.registerContentObserverAsync("zen_mode_config_etag", contentObserver2);
        updateZenMode(getModeSettingValueFromProvider());
        updateZenModeConfig();
        updateConsolidatedNotificationPolicy();
        this.mAlarmManager = (AlarmManager) context.getSystemService("alarm");
        SetupObserver setupObserver = new SetupObserver(handler);
        this.mSetupObserver = setupObserver;
        setupObserver.register();
        userTracker.addCallback(anonymousClass1, new HandlerExecutor(handler));
        anonymousClass1.onUserChanged(getCurrentUser(), context);
        this.mZenModeControllerEx = zenModeControllerEx;
        zenModeControllerEx.register();
        zenModeControllerEx.updateZenModeMedia();
        dumpManager.registerDumpable(getClass().getSimpleName(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getModeSettingValueFromProvider() {
        return this.mGlobalSettings.getInt(OplusNoDisturbListener.ZEN_MODE_SETTING, 0);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        ZenModeController.Callback callback = (ZenModeController.Callback) obj;
        synchronized (this.mCallbacksLock) {
            Log.d("ZenModeController", "Added callback " + callback.getClass());
            this.mCallbacks.add(callback);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("ZenModeControllerImpl:", "  mZenMode=", printWriter), this.mZenMode, printWriter, "  mConfig=");
        sbM.append(this.mConfig);
        printWriter.println(sbM.toString());
        printWriter.println("  mConsolidatedNotificationPolicy=" + this.mConsolidatedNotificationPolicy);
        printWriter.println("  mZenUpdateTime=" + ((Object) DateFormat.format("MM-dd HH:mm:ss", this.mZenUpdateTime)));
    }

    @VisibleForTesting
    public void fireConfigChanged(ZenModeConfig zenModeConfig) {
        ZenModeControllerImpl$$ExternalSyntheticLambda0 zenModeControllerImpl$$ExternalSyntheticLambda0 = new ZenModeControllerImpl$$ExternalSyntheticLambda0(0);
        zenModeControllerImpl$$ExternalSyntheticLambda0.f$0 = zenModeConfig;
        VarHandle.storeStoreFence();
        fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda0);
    }

    public final void fireSafeChange(Consumer consumer) {
        ArrayList arrayList;
        synchronized (this.mCallbacksLock) {
            arrayList = new ArrayList(this.mCallbacks);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            consumer.accept((ZenModeController.Callback) arrayList.get(i));
        }
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController
    public ZenModeConfig getConfig() {
        return this.mConfig;
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController
    public NotificationManager.Policy getConsolidatedPolicy() {
        return this.mConsolidatedNotificationPolicy;
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController
    public int getCurrentUser() {
        return this.mUserTracker.getUserId();
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController
    public long getNextAlarm() {
        AlarmManager.AlarmClockInfo nextAlarmClock = this.mAlarmManager.getNextAlarmClock(this.mUserId);
        if (nextAlarmClock != null) {
            return nextAlarmClock.getTriggerTime();
        }
        return 0L;
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController
    public int getZen() {
        return this.mZenMode;
    }

    public final boolean isZenAvailable() {
        SetupObserver setupObserver = this.mSetupObserver;
        return (Settings.Global.getInt(setupObserver.mResolver, "device_provisioned", 0) == 0 || Settings.Secure.getIntForUser(setupObserver.mResolver, "user_setup_complete", 0, ZenModeControllerImpl.this.mUserId) == 0) ? false : true;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        ZenModeController.Callback callback = (ZenModeController.Callback) obj;
        synchronized (this.mCallbacksLock) {
            Log.d("ZenModeController", "Removed callback " + callback.getClass());
            this.mCallbacks.remove(callback);
        }
    }

    public final void setZen(String str, Uri uri, int i) {
        this.mNoMan.setZenMode(i, uri, str, true);
    }

    @VisibleForTesting
    public void updateConsolidatedNotificationPolicy() {
        NotificationManager.Policy consolidatedNotificationPolicy = this.mNoMan.getConsolidatedNotificationPolicy();
        if (Objects.equals(consolidatedNotificationPolicy, this.mConsolidatedNotificationPolicy)) {
            return;
        }
        this.mConsolidatedNotificationPolicy = consolidatedNotificationPolicy;
        ZenModeControllerImpl$$ExternalSyntheticLambda0 zenModeControllerImpl$$ExternalSyntheticLambda0 = new ZenModeControllerImpl$$ExternalSyntheticLambda0(1);
        zenModeControllerImpl$$ExternalSyntheticLambda0.f$0 = consolidatedNotificationPolicy;
        VarHandle.storeStoreFence();
        fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda0);
    }

    @VisibleForTesting
    public void updateZenMode(int i) {
        this.mZenMode = i;
        this.mZenUpdateTime = System.currentTimeMillis();
    }

    @VisibleForTesting
    public void updateZenModeConfig() {
        ZenModeConfig zenModeConfig = this.mNoMan.getZenModeConfig();
        if (Objects.equals(zenModeConfig, this.mConfig)) {
            return;
        }
        this.mConfig = zenModeConfig;
        this.mZenUpdateTime = System.currentTimeMillis();
        fireConfigChanged(zenModeConfig);
        NotificationManager.Policy consolidatedNotificationPolicy = this.mNoMan.getConsolidatedNotificationPolicy();
        if (Objects.equals(consolidatedNotificationPolicy, this.mConsolidatedNotificationPolicy)) {
            return;
        }
        this.mConsolidatedNotificationPolicy = consolidatedNotificationPolicy;
        ZenModeControllerImpl$$ExternalSyntheticLambda0 zenModeControllerImpl$$ExternalSyntheticLambda0 = new ZenModeControllerImpl$$ExternalSyntheticLambda0(1);
        zenModeControllerImpl$$ExternalSyntheticLambda0.f$0 = consolidatedNotificationPolicy;
        VarHandle.storeStoreFence();
        fireSafeChange(zenModeControllerImpl$$ExternalSyntheticLambda0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.ZenModeControllerImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ ZenModeControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            ZenModeControllerImpl zenModeControllerImpl = this.this$0;
            AnonymousClass4 anonymousClass4 = zenModeControllerImpl.mReceiver;
            BroadcastDispatcher broadcastDispatcher = zenModeControllerImpl.mBroadcastDispatcher;
            zenModeControllerImpl.mUserId = i;
            if (zenModeControllerImpl.mRegistered) {
                broadcastDispatcher.unregisterReceiver(anonymousClass4);
            }
            broadcastDispatcher.registerReceiver(anonymousClass4, new IntentFilter("android.app.action.NEXT_ALARM_CLOCK_CHANGED"), null, UserHandle.of(zenModeControllerImpl.mUserId));
            zenModeControllerImpl.mRegistered = true;
            zenModeControllerImpl.mSetupObserver.register();
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
