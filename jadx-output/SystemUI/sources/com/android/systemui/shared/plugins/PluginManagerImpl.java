package com.android.systemui.shared.plugins;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.shared.plugins.PluginActionManager;
import com.android.systemui.shared.plugins.PluginEnabler;
import com.android.systemui.shared.plugins.PluginInstance;
import com.android.systemui.shared.plugins.VersionChecker;
import com.android.systemui.shared.system.UncaughtExceptionPreHandlerManager;
import java.io.PrintWriter;
import java.lang.Thread;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.ArrayIteratorKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginManagerImpl extends BroadcastReceiver implements PluginManager, Dumpable {
    public static final Companion Companion = new Companion();
    private static final LogcatOnlyMessageBuffer DEFAULT_LOGBUFFER;
    public static final String DISABLE_PLUGIN = "com.android.systemui.action.DISABLE_PLUGIN";
    public static final String PLUGIN_CLASSLOADER = "plugin_classloader";
    public static final String PLUGIN_THREAD = "plugin_thread";
    private static final String TAG;
    private final PluginActionManager.Factory actionManagerFactory;
    private final PluginEnvironment env;
    private final Context hostContext;
    public boolean isListening;
    private final PackageConfig packages;
    private final PluginEnabler pluginEnabler;
    private final PluginPrefs pluginPrefs;
    private final Map<PluginListener<?>, PluginActionManager> pluginMap = new LinkedHashMap();
    private final Logger logger = new Logger(DEFAULT_LOGBUFFER, TAG);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public final PluginManagerImpl create(Context context, List<String> list, PluginEnabler pluginEnabler, Executor executor, UncaughtExceptionPreHandlerManager uncaughtExceptionPreHandlerManager) {
            boolean z = false;
            PluginEnvironment pluginEnvironment = new PluginEnvironment(15, z, z);
            PluginPrefs pluginPrefs = new PluginPrefs(context);
            String[] strArr = (String[]) list.toArray(new String[0]);
            PackageConfig packageConfig = new PackageConfig((String[]) Arrays.copyOf(strArr, strArr.length));
            VersionChecker.Impl impl = new VersionChecker.Impl();
            ClassLoader classLoader = Companion.class.getClassLoader();
            classLoader.getClass();
            return new PluginManagerImpl(context, new PluginActionManager.Factory(context, context.getPackageManager(), context.getMainExecutor(), executor, (NotificationManager) context.getSystemService(NotificationManager.class), pluginEnabler, packageConfig, new PluginInstance.Factory(impl, classLoader, packageConfig, pluginEnvironment), pluginPrefs, pluginEnvironment), uncaughtExceptionPreHandlerManager, pluginEnabler, pluginPrefs, packageConfig, pluginEnvironment);
        }

        public final LogcatOnlyMessageBuffer getDEFAULT_LOGBUFFER() {
            return PluginManagerImpl.DEFAULT_LOGBUFFER;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PluginExceptionHandler implements Thread.UncaughtExceptionHandler {
        public /* synthetic */ PluginManagerImpl this$0;

        public final boolean checkStack(Throwable th) {
            boolean z;
            if (th != null) {
                PluginManagerImpl pluginManagerImpl = this.this$0;
                synchronized (this) {
                    Iterator it = ArrayIteratorKt.iterator(th.getStackTrace());
                    z = false;
                    while (it.hasNext()) {
                        StackTraceElement stackTraceElement = (StackTraceElement) it.next();
                        Iterator it2 = pluginManagerImpl.pluginMap.entrySet().iterator();
                        while (it2.hasNext()) {
                            z = z || ((PluginActionManager) ((Map.Entry) it2.next()).getValue()).checkAndDisable(stackTraceElement.getClassName());
                        }
                    }
                }
                if (z || checkStack(th.getCause())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (this.this$0.env.isTestMode()) {
                return;
            }
            boolean zCheckStack = checkStack(th);
            PluginManagerImpl pluginManagerImpl = this.this$0;
            if (zCheckStack) {
                pluginManagerImpl.logger.e("Uncaught plugin error", th);
                return;
            }
            synchronized (this) {
                pluginManagerImpl.logger.e("System Crash; Disabling all plugins", th);
                Iterator it = pluginManagerImpl.pluginMap.entrySet().iterator();
                while (it.hasNext()) {
                    ((PluginActionManager) ((Map.Entry) it.next()).getValue()).disableAll();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    static {
        /*
            com.android.systemui.shared.plugins.PluginManagerImpl$Companion r0 = new com.android.systemui.shared.plugins.PluginManagerImpl$Companion
            r0.<init>()
            com.android.systemui.shared.plugins.PluginManagerImpl.Companion = r0
            boolean r0 = android.os.Build.IS_DEBUGGABLE
            if (r0 != 0) goto L2c
            java.lang.String r0 = "persist.sys.debug.enable"
            r1 = 0
            boolean r0 = android.os.SystemProperties.getBoolean(r0, r1)
            if (r0 != 0) goto L2c
            java.lang.String r0 = "ro.oplus.dailyota"
            boolean r0 = android.os.SystemProperties.getBoolean(r0, r1)
            if (r0 != 0) goto L2c
            java.lang.String r0 = "ro.build.version.ota"
            java.lang.String r0 = android.os.SystemProperties.get(r0)
            java.lang.String r2 = "PRE"
            boolean r0 = kotlin.text.StringsKt__StringsKt.contains(r0, r2, r1)
            if (r0 == 0) goto L2d
        L2c:
            r1 = 1
        L2d:
            com.android.systemui.log.LogcatOnlyMessageBuffer r0 = new com.android.systemui.log.LogcatOnlyMessageBuffer
            if (r1 == 0) goto L34
            com.android.systemui.log.core.LogLevel r1 = com.android.systemui.log.core.LogLevel.DEBUG
            goto L36
        L34:
            com.android.systemui.log.core.LogLevel r1 = com.android.systemui.log.core.LogLevel.INFO
        L36:
            r0.<init>(r1)
            com.android.systemui.shared.plugins.PluginManagerImpl.DEFAULT_LOGBUFFER = r0
            java.lang.Class<com.android.systemui.shared.plugins.PluginManagerImpl> r0 = com.android.systemui.shared.plugins.PluginManagerImpl.class
            java.lang.String r0 = "PluginManagerImpl"
            com.android.systemui.shared.plugins.PluginManagerImpl.TAG = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.plugins.PluginManagerImpl.<clinit>():void");
    }

    public PluginManagerImpl(Context context, PluginActionManager.Factory factory, UncaughtExceptionPreHandlerManager uncaughtExceptionPreHandlerManager, PluginEnabler pluginEnabler, PluginPrefs pluginPrefs, PackageConfig packageConfig, PluginEnvironment pluginEnvironment) {
        this.hostContext = context;
        this.actionManagerFactory = factory;
        this.pluginEnabler = pluginEnabler;
        this.pluginPrefs = pluginPrefs;
        this.packages = packageConfig;
        this.env = pluginEnvironment;
        if (uncaughtExceptionPreHandlerManager != null) {
            PluginExceptionHandler pluginExceptionHandler = new PluginExceptionHandler();
            pluginExceptionHandler.this$0 = this;
            VarHandle.storeStoreFence();
            uncaughtExceptionPreHandlerManager.registerHandler(pluginExceptionHandler);
        }
    }

    public static final PluginManagerImpl create(Context context, List<String> list, PluginEnabler pluginEnabler, Executor executor, UncaughtExceptionPreHandlerManager uncaughtExceptionPreHandlerManager) {
        return Companion.create(context, list, pluginEnabler, executor, uncaughtExceptionPreHandlerManager);
    }

    public final <T extends Plugin> void addPluginListener(String str, PluginListener<T> pluginListener, Class<T> cls, boolean z) {
        this.pluginPrefs.addAction(str);
        PluginActionManager pluginActionManagerCreate = this.actionManagerFactory.create(str, pluginListener, cls, z);
        pluginActionManagerCreate.loadAll();
        synchronized (this) {
            this.pluginMap.put(pluginListener, pluginActionManagerCreate);
        }
        if (this.isListening) {
            return;
        }
        this.isListening = true;
        Context context = this.hostContext;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        context.registerReceiver(this, intentFilter);
        Context context2 = this.hostContext;
        IntentFilter intentFilter2 = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter2.addAction("android.intent.action.PACKAGE_CHANGED");
        intentFilter2.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter2.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter2.addAction("com.android.systemui.action.PLUGIN_CHANGED");
        intentFilter2.addAction(DISABLE_PLUGIN);
        intentFilter2.addDataScheme("package");
        context2.registerReceiver(this, intentFilter2, PluginActionManager.PLUGIN_PERMISSION, null, 2);
        this.hostContext.registerReceiver(this, new IntentFilter("android.intent.action.USER_UNLOCKED"));
    }

    @Override // com.android.systemui.plugins.PluginManager
    public synchronized <T> boolean dependsOn(Plugin plugin, Class<T> cls) {
        Iterator<Map.Entry<PluginListener<?>, PluginActionManager>> it = this.pluginMap.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().dependsOn(plugin, cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.Dumpable
    public synchronized void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("  plugin map (" + this.pluginMap.size() + "):");
        for (Map.Entry<PluginListener<?>, PluginActionManager> entry : this.pluginMap.entrySet()) {
            printWriter.println("    " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String encodedSchemeSpecificPart;
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 502255875) {
                if (iHashCode == 833559602 && action.equals("android.intent.action.USER_UNLOCKED")) {
                    synchronized (this) {
                        Iterator<Map.Entry<PluginListener<?>, PluginActionManager>> it = this.pluginMap.entrySet().iterator();
                        while (it.hasNext()) {
                            it.next().getValue().loadAll();
                        }
                    }
                    return;
                }
            } else if (action.equals(DISABLE_PLUGIN)) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(String.valueOf(intent.getData()).substring(10));
                if (componentNameUnflattenFromString == null) {
                    Path$$ExternalSyntheticBUOutline0.m$1(FileProvider$$ExternalSyntheticOutline0.m(intent.getData(), "Received invalid URI: "));
                    return;
                }
                if (this.packages.isPrivileged(componentNameUnflattenFromString)) {
                    return;
                }
                this.pluginEnabler.setDisabled(componentNameUnflattenFromString, PluginEnabler.DisableReason.DISABLED_INVALID_VERSION);
                NotificationManager notificationManager = (NotificationManager) this.hostContext.getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    notificationManager.cancel(componentNameUnflattenFromString.getClassName(), 6);
                    return;
                }
                return;
            }
        }
        Uri data = intent.getData();
        if (data == null || (encodedSchemeSpecificPart = data.getEncodedSchemeSpecificPart()) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1(FileProvider$$ExternalSyntheticOutline0.m(intent.getData(), "Received invalid URI: "));
            return;
        }
        ComponentName componentNameUnflattenFromString2 = ComponentName.unflattenFromString(encodedSchemeSpecificPart);
        if ("android.intent.action.PACKAGE_REPLACED".equals(intent.getAction()) && componentNameUnflattenFromString2 != null && this.pluginEnabler.getDisableReason(componentNameUnflattenFromString2).getAutoEnable()) {
            Logger logger = this.logger;
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new PluginManagerImpl$$ExternalSyntheticLambda0(), null);
            logMessageObtain.setStr1(componentNameUnflattenFromString2.flattenToShortString());
            logger.getBuffer().commit(logMessageObtain);
            this.pluginEnabler.setEnabled(componentNameUnflattenFromString2);
        }
        boolean z = "android.intent.action.PACKAGE_ADDED".equals(intent.getAction()) || "android.intent.action.PACKAGE_CHANGED".equals(intent.getAction()) || "android.intent.action.PACKAGE_REPLACED".equals(intent.getAction());
        synchronized (this) {
            try {
                for (PluginActionManager pluginActionManager : this.pluginMap.values()) {
                    if (z) {
                        pluginActionManager.reloadPackage(encodedSchemeSpecificPart);
                    } else {
                        pluginActionManager.onPackageRemoved(encodedSchemeSpecificPart);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.plugins.PluginManager
    public synchronized void removePluginListener(PluginListener<?> pluginListener) {
        try {
            if (this.pluginMap.containsKey(pluginListener)) {
                PluginActionManager pluginActionManagerRemove = this.pluginMap.remove(pluginListener);
                if (pluginActionManagerRemove != null) {
                    pluginActionManagerRemove.destroy();
                }
                if (this.pluginMap.isEmpty() && this.isListening) {
                    this.isListening = false;
                    this.hostContext.unregisterReceiver(this);
                }
            }
        } finally {
        }
    }

    @Override // com.android.systemui.plugins.PluginManager
    public <T extends Plugin> void addPluginListener(PluginListener<T> pluginListener, Class<T> cls, boolean z) {
        addPluginListener(PluginManager.Companion.getAction(cls), pluginListener, cls, z);
    }
}
