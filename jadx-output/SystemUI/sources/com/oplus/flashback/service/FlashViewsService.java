package com.oplus.flashback.service;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Binder;
import android.os.IBinder;
import android.provider.Settings;
import com.oplus.flashback.FlashBackModule;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.flashback.manager.ConfigurationManager$$ExternalSyntheticOutline0;
import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.manager.FlashBackManager;
import com.oplus.flashback.monitor.MessageCompat;
import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashback.settings.utils.SettingsUtils;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.FlashViewHelper;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashbackmsgsdk.MonitorConfig;
import com.oplus.flashbacksdk.ViewsConfiguration;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlashViewsService extends Service {
    public static final Companion Companion = new Companion();
    public static final String TAG = "FlashViewsService";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) throws NumberFormatException, Settings.SettingNotFoundException {
        if (printWriter != null) {
            DumpHelper.INSTANCE.dump(fileDescriptor, printWriter, strArr);
        }
        super.dump(fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        String str = "";
        try {
            String stringExtra = intent.getStringExtra("appName");
            if (stringExtra != null) {
                str = stringExtra;
            }
        } catch (IllegalArgumentException e) {
            LogUtils.e(TAG, e.toString());
        }
        String appName = SettingsUtils.getAppName(Binder.getCallingPid(), this);
        LogUtils.d(TAG, "onBind caller : " + str + " , trulyCaller : " + appName);
        if (!SettingsUtils.isValidCaller(this, appName)) {
            LogUtils.e(TAG, "onBind invalid non-sys caller : " + str + " , trulyCaller : " + appName);
            return null;
        }
        FlashBackModule flashBackModule = FlashBackModule.INSTANCE;
        if (!flashBackModule.getFeatureEnable() || (!ConfigurationManager.mFeatureEnable && !"com.android.systemui".equals(str) && !Intrinsics.areEqual(MonitorConfig.SERVICE_TYPE, intent.getType()))) {
            LogUtils.e(TAG, "FlashBack is not support.  [" + flashBackModule.getFeatureEnable() + ", " + ConfigurationManager.mFeatureEnable + ']');
            return null;
        }
        if (!Intrinsics.areEqual(ViewsConfiguration.getSERVICE_ACTION(), intent.getAction()) || !Intrinsics.areEqual(ViewsConfiguration.getSERVICE_PKG(), intent.getPackage())) {
            LogUtils.e(TAG, "Pkg name or action does not match. [" + intent.getAction() + ", " + intent.getPackage() + ']');
            return null;
        }
        if (Intrinsics.areEqual(MonitorConfig.SERVICE_TYPE, intent.getType())) {
            LogUtils.d(TAG, "onBind monitor " + intent + ", " + Binder.getCallingUid() + " from " + str);
            MessageCompat messageCompat = MessageCompat.getInstance();
            if (messageCompat.mCompatHealth.get()) {
                messageCompat.mCompatHealth.set(!"com.heytap.health".equals(str));
            }
            return MonitorManager.getInstance().getMonitorService();
        }
        if (!ConfigurationManager.isSupportFlashViews(str) && !"com.android.systemui".equals(str)) {
            LogUtils.e(TAG, "Return null bind! caller = ".concat(str));
            return null;
        }
        LogUtils.d(TAG, "onBind service " + intent + ", " + Binder.getCallingUid() + " from " + str);
        return FlashBackManager.INSTANCE.getViewsService();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        LogUtils.d(TAG, "service onConfigurationChanged.");
        super.onConfigurationChanged(configuration);
        if (FlashBackModule.INSTANCE.getFeatureEnable()) {
            DisplayConfigurationManager.notifyConfigurationChanged(configuration);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        FlashBackModule flashBackModule = FlashBackModule.INSTANCE;
        flashBackModule.getClass();
        boolean z = FlashBackModule.isInitSuccess;
        LogUtils.d(TAG, "service onCreate isInitSuccess : " + z);
        if (flashBackModule.getFeatureEnable() && z) {
            DisplayConfigurationManager.notifyConfigurationChanged(getResources().getConfiguration());
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        LogUtils.d(TAG, "service onDestroy.");
        super.onDestroy();
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        LogUtils.d(TAG, "onUnbind " + intent + ", " + Binder.getCallingUid());
        if (FlashBackModule.INSTANCE.getFeatureEnable()) {
            FlashBackManager flashBackManager = FlashBackManager.INSTANCE;
            Binder.getCallingUid();
            flashBackManager.getClass();
            try {
                HashMap map = FlashViewHelper.mAppKeepAliveMap;
                synchronized (map) {
                    try {
                        LogUtils.d("FlashViewHelper", "AppKeepAliveMap size: " + map.size());
                        if (!map.isEmpty()) {
                            Iterator it = map.keySet().iterator();
                            while (it.hasNext()) {
                                FlashViewHelper.setAppKeepAliveInternal((String) it.next(), false);
                            }
                            FlashViewHelper.mAppKeepAliveMap.clear();
                        }
                    } finally {
                    }
                }
            } catch (Exception e) {
                ConfigurationManager$$ExternalSyntheticOutline0.m(e, new StringBuilder("clearAppAlive e="), "FlashViewHelper");
            }
            MonitorManager monitorManager = MonitorManager.getInstance();
            monitorManager.mMonitorHelper.getMessageMap().clear();
            monitorManager.mMessageMap.clear();
            monitorManager.mLastMessageStub = null;
            monitorManager.mLastViewState = null;
            LogUtils.d("MonitorManager", "onUnBind !");
        }
        return super.onUnbind(intent);
    }
}
