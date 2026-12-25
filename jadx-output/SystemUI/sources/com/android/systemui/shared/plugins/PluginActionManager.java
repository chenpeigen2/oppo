package com.android.systemui.shared.plugins;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Process;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.shared.plugins.PluginEnabler;
import com.android.systemui.shared.plugins.PluginInstance;
import com.android.systemui.shared.plugins.VersionInfo;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.presentation.view.PresentationLockIconView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginActionManager {
    public static final Companion Companion = new Companion();
    public static final String PLUGIN_PERMISSION = "com.android.systemui.permission.PLUGIN";
    private static final String TAG = "PluginActionManager";
    private final String action;
    public final boolean allowMultiple;
    private final Executor bgExecutor;
    private final PluginEnvironment env;
    private final Context hostContext;
    private final PluginListener<Plugin> listener;
    private final Logger logger;
    private final Executor mainExecutor;
    private final NotificationManager notificationManager;
    private final PackageManager packageManager;
    private final PackageConfig packages;
    private final Class<Plugin> pluginClass;
    private final PluginEnabler pluginEnabler;
    private final PluginInstance.Factory pluginInstanceFactory;
    private final List<PluginInstance> pluginInstances = new ArrayList();
    private final PluginPrefs pluginPrefs;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Factory {
        private final Executor bgExecutor;
        private final PluginEnvironment env;
        private final Context hostContext;
        private final Executor mainExecutor;
        private final NotificationManager notificationManager;
        private final PackageManager packageManager;
        private final PackageConfig packages;
        private final PluginEnabler pluginEnabler;
        private final PluginInstance.Factory pluginInstanceFactory;
        private final PluginPrefs pluginPrefs;

        public Factory(Context context, PackageManager packageManager, Executor executor, Executor executor2, NotificationManager notificationManager, PluginEnabler pluginEnabler, PackageConfig packageConfig, PluginInstance.Factory factory, PluginPrefs pluginPrefs, PluginEnvironment pluginEnvironment) {
            this.hostContext = context;
            this.packageManager = packageManager;
            this.mainExecutor = executor;
            this.bgExecutor = executor2;
            this.notificationManager = notificationManager;
            this.pluginEnabler = pluginEnabler;
            this.packages = packageConfig;
            this.pluginInstanceFactory = factory;
            this.pluginPrefs = pluginPrefs;
            this.env = pluginEnvironment;
        }

        public final <T extends Plugin> PluginActionManager create(String str, PluginListener<T> pluginListener, Class<T> cls, boolean z) {
            return new PluginActionManager(this.hostContext, this.packageManager, str, pluginListener, cls, z, this.mainExecutor, this.bgExecutor, this.env, this.notificationManager, this.pluginEnabler, this.packages, this.pluginInstanceFactory, this.pluginPrefs);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.plugins.PluginActionManager$destroy$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ PluginInstance $plugInstance;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PluginActionManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws SecurityException, IllegalArgumentException {
            Object objM10817constructorimpl;
            switch (this.$r8$classId) {
                case 0:
                    PluginActionManager pluginActionManager = this.this$0;
                    PluginInstance pluginInstance = this.$plugInstance;
                    pluginInstance.getClass();
                    PluginActionManager.access$onPluginDisconnected(pluginActionManager, pluginInstance);
                    break;
                case 1:
                    int threadPriority = Process.getThreadPriority(Process.myTid());
                    PluginActionManager pluginActionManager2 = this.this$0;
                    PluginInstance pluginInstance2 = this.$plugInstance;
                    try {
                        Process.setThreadPriority(-19);
                        PluginActionManager.access$onPluginConnected(pluginActionManager2, pluginInstance2);
                        objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                    if (thM10818exceptionOrNullimpl != null) {
                        Log.e(PluginActionManager.TAG, "handleQueryPlugins Exception " + thM10818exceptionOrNullimpl.getMessage(), thM10818exceptionOrNullimpl);
                    }
                    Process.setThreadPriority(threadPriority);
                    break;
                default:
                    PluginActionManager.access$onPluginDisconnected(this.this$0, this.$plugInstance);
                    this.this$0.pluginInstanceFactory.clearClassLoader(this.$plugInstance.getPackageName());
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.plugins.PluginActionManager$loadAll$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class RunnableC16191 implements Runnable {
        public /* synthetic */ PluginActionManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            PluginActionManager.access$queryAll(this.this$0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shared.plugins.PluginActionManager$reloadPackage$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC16201 implements Runnable {
        public /* synthetic */ String $pkg;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PluginActionManager this$0;

        public /* synthetic */ RunnableC16201(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    PluginActionManager.access$removePkg(this.this$0, this.$pkg);
                    PluginActionManager.access$queryPkg(this.this$0, this.$pkg);
                    break;
                default:
                    PluginActionManager.access$removePkg(this.this$0, this.$pkg);
                    break;
            }
        }
    }

    public PluginActionManager(Context context, PackageManager packageManager, String str, PluginListener pluginListener, Class cls, boolean z, Executor executor, Executor executor2, PluginEnvironment pluginEnvironment, NotificationManager notificationManager, PluginEnabler pluginEnabler, PackageConfig packageConfig, PluginInstance.Factory factory, PluginPrefs pluginPrefs) {
        this.hostContext = context;
        this.packageManager = packageManager;
        this.action = str;
        this.listener = pluginListener;
        this.pluginClass = cls;
        this.allowMultiple = z;
        this.mainExecutor = executor;
        this.bgExecutor = executor2;
        this.env = pluginEnvironment;
        this.notificationManager = notificationManager;
        this.pluginEnabler = pluginEnabler;
        this.packages = packageConfig;
        this.pluginInstanceFactory = factory;
        this.pluginPrefs = pluginPrefs;
        MessageBuffer logBuffer = pluginListener.getLogBuffer();
        this.logger = new Logger(logBuffer == null ? PluginManagerImpl.Companion.getDEFAULT_LOGBUFFER() : logBuffer, Bundler$$ExternalSyntheticOutline0.m("PluginActionManager[", str, "]"));
    }

    public static final void access$onPluginConnected(PluginActionManager pluginActionManager, PluginInstance pluginInstance) {
        Logger.d$default(pluginActionManager.logger, "onPluginConnected", null, 2, null);
        pluginActionManager.pluginPrefs.setHasPlugins(true);
        pluginInstance.onCreate();
    }

    public static final void access$onPluginDisconnected(PluginActionManager pluginActionManager, PluginInstance pluginInstance) {
        Logger.d$default(pluginActionManager.logger, "onPluginDisconnected", null, 2, null);
        pluginInstance.onDestroy();
    }

    public static final void access$queryAll(PluginActionManager pluginActionManager) {
        int i = 2;
        Logger.d$default(pluginActionManager.logger, "queryAll", null, 2, null);
        int size = pluginActionManager.pluginInstances.size() - 1;
        if (size >= 0) {
            while (true) {
                int i2 = size - 1;
                PluginInstance pluginInstance = pluginActionManager.pluginInstances.get(size);
                Executor executor = pluginActionManager.mainExecutor;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                anonymousClass1.this$0 = pluginActionManager;
                anonymousClass1.$plugInstance = pluginInstance;
                VarHandle.storeStoreFence();
                executor.execute(anonymousClass1);
                if (i2 < 0) {
                    break;
                } else {
                    size = i2;
                }
            }
        }
        pluginActionManager.pluginInstances.clear();
        pluginActionManager.handleQueryPlugins(null);
    }

    public static final void access$queryPkg(PluginActionManager pluginActionManager, String str) {
        Logger logger = pluginActionManager.logger;
        PluginActionManager$$ExternalSyntheticLambda0 pluginActionManager$$ExternalSyntheticLambda0 = new PluginActionManager$$ExternalSyntheticLambda0(0);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, pluginActionManager$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logger.getBuffer().commit(logMessageObtain);
        if (pluginActionManager.allowMultiple || pluginActionManager.pluginInstances.size() == 0) {
            pluginActionManager.handleQueryPlugins(str);
        } else {
            Logger.d$default(pluginActionManager.logger, "Too many matching packages found", null, 2, null);
        }
    }

    public static final void access$removePkg(PluginActionManager pluginActionManager, String str) {
        int size = pluginActionManager.pluginInstances.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            PluginInstance pluginInstance = pluginActionManager.pluginInstances.get(size);
            if (Intrinsics.areEqual(pluginInstance.getPackageName(), str)) {
                Executor executor = pluginActionManager.mainExecutor;
                PluginActionManager$removePkg$1 pluginActionManager$removePkg$1 = new PluginActionManager$removePkg$1();
                pluginActionManager$removePkg$1.this$0 = pluginActionManager;
                pluginActionManager$removePkg$1.$pluginInstance = pluginInstance;
                pluginActionManager$removePkg$1.$pkg = str;
                VarHandle.storeStoreFence();
                executor.execute(pluginActionManager$removePkg$1);
                pluginActionManager.pluginInstances.remove(size);
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final boolean checkAndDisable(String str) {
        ArrayList arrayList = new ArrayList(this.pluginInstances);
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            PluginInstance pluginInstance = (PluginInstance) obj;
            if (StringsKt__StringsJVMKt.startsWith(str, pluginInstance.getPackageName(), false)) {
                z = z || disable(pluginInstance, PluginEnabler.DisableReason.DISABLED_FROM_EXPLICIT_CRASH);
            }
        }
        return z;
    }

    public final <C> boolean dependsOn(Plugin plugin, Class<C> cls) {
        Iterator it = new ArrayList(this.pluginInstances).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            PluginInstance pluginInstance = (PluginInstance) it.next();
            if (pluginInstance.containsPluginClass(plugin.getClass())) {
                VersionInfo versionInfo = pluginInstance.getVersionInfo();
                if (versionInfo != null) {
                    return versionInfo.hasClass(cls);
                }
            }
        }
        return false;
    }

    public final void destroy() {
        Logger.d$default(this.logger, "stopListening", null, 2, null);
        Iterator it = new ArrayList(this.pluginInstances).iterator();
        while (it.hasNext()) {
            PluginInstance pluginInstance = (PluginInstance) it.next();
            Executor executor = this.mainExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            anonymousClass1.$plugInstance = pluginInstance;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass1);
        }
    }

    public final boolean disable(PluginInstance pluginInstance, PluginEnabler.DisableReason disableReason) {
        ComponentName componentName = pluginInstance.getComponentName();
        boolean zIsPrivileged = this.packages.isPrivileged(componentName);
        Logger logger = this.logger;
        if (zIsPrivileged) {
            PluginActionManager$$ExternalSyntheticLambda0 pluginActionManager$$ExternalSyntheticLambda0 = new PluginActionManager$$ExternalSyntheticLambda0(1);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, pluginActionManager$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(componentName.flattenToShortString());
            logger.getBuffer().commit(logMessageObtain);
            return false;
        }
        PluginActionManager$$ExternalSyntheticLambda0 pluginActionManager$$ExternalSyntheticLambda02 = new PluginActionManager$$ExternalSyntheticLambda0(2);
        LogMessage logMessageObtain2 = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, pluginActionManager$$ExternalSyntheticLambda02, null);
        logMessageObtain2.setStr1(componentName.flattenToShortString());
        logger.getBuffer().commit(logMessageObtain2);
        this.pluginEnabler.setDisabled(componentName, disableReason);
        return true;
    }

    public final void disableAll() {
        ArrayList arrayList = new ArrayList(this.pluginInstances);
        int size = arrayList.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            z = z || disable((PluginInstance) arrayList.get(i), PluginEnabler.DisableReason.DISABLED_FROM_SYSTEM_CRASH);
        }
    }

    public final void handleQueryPlugins(String str) {
        Intent intent = new Intent(this.action);
        if (str != null) {
            intent.setPackage(str);
        }
        this.listener.beforeQueryPlugin(intent);
        List<ResolveInfo> listQueryIntentServices = this.packageManager.queryIntentServices(intent, 0);
        LogLevel logLevel = listQueryIntentServices.size() <= 0 ? LogLevel.DEBUG : LogLevel.INFO;
        StringBuilder sb = new StringBuilder("Found ");
        sb.append(listQueryIntentServices.size());
        sb.append(" plugins");
        int i = 1;
        if (listQueryIntentServices.size() > 1 && !this.allowMultiple) {
            sb.append(", but multiple plugins are disallowed.");
            logLevel = LogLevel.ERROR;
        }
        LogLevel logLevel2 = logLevel;
        sb.append(" (" + this.env + ")");
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
            sb.append("\n " + componentName);
            LogLevel logLevel3 = LogLevel.ERROR;
            if (logLevel2 != logLevel3) {
                PluginInstance pluginInstanceCreate = null;
                if (!this.env.isDebuggable && !this.packages.isPrivileged(componentName)) {
                    Logger logger = this.logger;
                    LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), logLevel3, new PluginActionManager$$ExternalSyntheticLambda0(3), null);
                    logMessageObtain.setStr1(String.valueOf(componentName));
                    logger.getBuffer().commit(logMessageObtain);
                } else if (this.pluginEnabler.isEnabled(componentName)) {
                    try {
                        String packageName = componentName.getPackageName();
                        if (this.packageManager.checkPermission(PLUGIN_PERMISSION, packageName) != 0) {
                            Logger logger2 = this.logger;
                            LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), logLevel3, new PluginActionManager$$ExternalSyntheticLambda0(5), null);
                            logMessageObtain2.setStr1(packageName);
                            logger2.getBuffer().commit(logMessageObtain2);
                        } else {
                            ApplicationInfo applicationInfo = this.packageManager.getApplicationInfo(packageName, 0);
                            Logger logger3 = this.logger;
                            LogMessage logMessageObtain3 = logger3.getBuffer().obtain(logger3.getTag(), LogLevel.DEBUG, new PluginActionManager$$ExternalSyntheticLambda0(6), null);
                            logMessageObtain3.setStr1(String.valueOf(componentName));
                            logger3.getBuffer().commit(logMessageObtain3);
                            try {
                                pluginInstanceCreate = this.pluginInstanceFactory.create(this.hostContext, applicationInfo, componentName, this.pluginClass, this.listener);
                            } catch (VersionInfo.InvalidVersionException e) {
                                reportInvalidVersion(componentName, componentName.getClassName(), e);
                            }
                        }
                    } catch (Throwable th) {
                        Logger logger4 = this.logger;
                        LogMessage logMessageObtain4 = logger4.getBuffer().obtain(logger4.getTag(), LogLevel.ERROR, new PluginActionManager$$ExternalSyntheticLambda0(7), th);
                        logMessageObtain4.setStr1(String.valueOf(componentName));
                        logger4.getBuffer().commit(logMessageObtain4);
                    }
                } else {
                    Logger logger5 = this.logger;
                    LogMessage logMessageObtain5 = logger5.getBuffer().obtain(logger5.getTag(), LogLevel.WARNING, new PluginActionManager$$ExternalSyntheticLambda0(4), null);
                    logMessageObtain5.setStr1(String.valueOf(componentName));
                    logger5.getBuffer().commit(logMessageObtain5);
                }
                if (pluginInstanceCreate != null) {
                    this.pluginInstances.add(pluginInstanceCreate);
                    Executor executor = this.mainExecutor;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                    anonymousClass1.this$0 = this;
                    anonymousClass1.$plugInstance = pluginInstanceCreate;
                    VarHandle.storeStoreFence();
                    executor.execute(anonymousClass1);
                }
            }
        }
        Logger.log$default(this.logger, logLevel2, sb.toString(), null, 4, null);
    }

    public final void loadAll() {
        Logger.d$default(this.logger, "startListening", null, 2, null);
        Executor executor = this.bgExecutor;
        RunnableC16191 runnableC16191 = new RunnableC16191();
        runnableC16191.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC16191);
    }

    public final void onPackageRemoved(String str) {
        Executor executor = this.bgExecutor;
        RunnableC16201 runnableC16201 = new RunnableC16201(1);
        runnableC16201.this$0 = this;
        runnableC16201.$pkg = str;
        VarHandle.storeStoreFence();
        executor.execute(runnableC16201);
    }

    public final void reloadPackage(String str) {
        Executor executor = this.bgExecutor;
        RunnableC16201 runnableC16201 = new RunnableC16201(0);
        runnableC16201.this$0 = this;
        runnableC16201.$pkg = str;
        VarHandle.storeStoreFence();
        executor.execute(runnableC16201);
    }

    public final void reportInvalidVersion(ComponentName componentName, String str, VersionInfo.InvalidVersionException invalidVersionException) {
        Notification.Builder color = new Notification.Builder(this.hostContext, "ALR").setStyle(new Notification.BigTextStyle()).setSmallIcon(Resources.getSystem().getIdentifier("stat_sys_warning", PresentationLockIconView.DRAWABLE_DEF_TYPE, "android")).setWhen(0L).setShowWhen(false).setVisibility(1).setColor(this.hostContext.getColor(Resources.getSystem().getIdentifier("system_notification_accent_color", LauncherMessenger.KEY_COLOR, "android")));
        try {
            str = String.valueOf(this.packageManager.getServiceInfo(componentName, 0).loadLabel(this.packageManager));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (invalidVersionException.isTooNew()) {
            color.setContentTitle("Plugin '" + str + "' is too new").setContentText("Check to see if an OTA is available. " + invalidVersionException.getMessage());
        } else {
            color.setContentTitle("Plugin '" + str + "' is too old").setContentText("Contact plugin developer to get an updated version. " + invalidVersionException.getMessage());
        }
        color.addAction(new Notification.Action.Builder((Icon) null, "Disable plugin", PendingIntent.getBroadcast(this.hostContext, 0, new Intent(PluginManagerImpl.DISABLE_PLUGIN).setData(Uri.parse("package://" + componentName.flattenToString())), 67108864)).build());
        this.notificationManager.notify(6, color.build());
        this.logger.e("Error loading plugin", invalidVersionException);
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(PluginActionManager.class).getSimpleName() + "@" + hashCode() + " (action=" + this.action + ")";
    }
}
