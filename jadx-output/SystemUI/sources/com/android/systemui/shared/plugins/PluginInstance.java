package com.android.systemui.shared.plugins;

import android.app.ActivityThread;
import android.app.LoadedApk;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.text.TextUtils;
import android.view.LayoutInflater;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.core.MessageBuffer;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginFragment;
import com.android.systemui.plugins.PluginLifecycleManager;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginProtector;
import com.android.systemui.plugins.PluginWrapper;
import com.android.systemui.plugins.ProtectedPluginListener;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PluginInstance implements PluginLifecycleManager, ProtectedPluginListener {
    private static final String FAIL_MESSAGE = "ErrorMessage";
    private static final String FAIL_TIME = "FailureTime";
    private static final String SEEDLING_PLUGIN_PACKAGE = "com.oplus.systemui.plugins";
    private static final String SYSTEMUI_PACKAGE_NAME = "com.android.systemui";
    private static final String TAG = "PluginInstance";
    private final ComponentName componentName;
    public final String debugName;
    private final PluginEnvironment env;
    public boolean hasError;
    private final Context hostContext;
    private final PluginListener<Plugin> listener;
    private final Logger logger;
    private final String packageName;
    private PluginData pluginData;
    private final PluginFactory pluginFactory;
    private final String tag;
    public static final Companion Companion = new Companion();
    private static final List<String> FILTERED_PACKAGES = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"androidx.compose", "androidx.constraintlayout.widget", "com.android.systemui.common", "com.android.systemui.log", "com.android.systemui.plugin", "com.android.compose.animation.scene", "kotlin.jvm.functions"});

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClassLoaderFilter extends ClassLoader {
        private final List<String> packages;
        private final ClassLoader target;

        public ClassLoaderFilter(ClassLoader classLoader, List<String> list, ClassLoader classLoader2) {
            super(classLoader2);
            this.target = classLoader;
            this.packages = list;
        }

        @Override // java.lang.ClassLoader
        public Class<?> findClass(String str) {
            Iterator<String> it = this.packages.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.startsWith(str, it.next(), false)) {
                    return this.target.loadClass(str);
                }
            }
            return super.findClass(str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class PluginContextWrapper extends ContextWrapper {
        public static final /* synthetic */ int $r8$clinit = 0;
        private final ClassLoader classLoader;
        private final Lazy inflater$delegate;

        public PluginContextWrapper(Context context, ClassLoader classLoader) {
            super(context);
            this.classLoader = classLoader;
            PluginInstance$PluginContextWrapper$$ExternalSyntheticLambda0 pluginInstance$PluginContextWrapper$$ExternalSyntheticLambda0 = new PluginInstance$PluginContextWrapper$$ExternalSyntheticLambda0();
            pluginInstance$PluginContextWrapper$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.inflater$delegate = LazyKt__LazyJVMKt.lazy(pluginInstance$PluginContextWrapper$$ExternalSyntheticLambda0);
        }

        private final LayoutInflater getInflater() {
            return (LayoutInflater) this.inflater$delegate.getValue();
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public ClassLoader getClassLoader() {
            return this.classLoader;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            return "layout_inflater".equals(str) ? getInflater() : getBaseContext().getSystemService(str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class PluginData {
        private final Context context;
        public final Object plugin;

        public PluginData(Object obj, Context context) {
            this.plugin = obj;
            this.context = context;
        }

        public final Context component2() {
            return this.context;
        }

        public final PluginData copy(Object obj, Context context) {
            return new PluginData(obj, context);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PluginData)) {
                return false;
            }
            PluginData pluginData = (PluginData) obj;
            return Intrinsics.areEqual(this.plugin, pluginData.plugin) && Intrinsics.areEqual(this.context, pluginData.context);
        }

        public final Context getContext() {
            return this.context;
        }

        public final Object getPlugin() {
            return this.plugin;
        }

        public final int hashCode() {
            Object obj = this.plugin;
            return this.context.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
        }

        public String toString() {
            return "PluginData(plugin=" + this.plugin + ", context=" + this.context + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PluginFactory {
        private final ClassLoader baseClassLoader;
        private final ComponentName componentName;
        private final PluginEnvironment env;
        private final Function1 getCacheClassLoader;
        private final Context hostContext;
        private final Function1 instanceFactory;
        private final Logger logger = new Logger(PluginManagerImpl.Companion.getDEFAULT_LOGBUFFER(), PluginInstance.TAG);
        private final ApplicationInfo pluginAppInfo;
        private final Class<Plugin> pluginClass;
        private final Function2 setCacheClassLoader;
        private final VersionChecker versionChecker;

        public PluginFactory(Context context, Function1 function1, ApplicationInfo applicationInfo, ComponentName componentName, VersionChecker versionChecker, Class<Plugin> cls, ClassLoader classLoader, PluginEnvironment pluginEnvironment, Function1 function12, Function2 function2) {
            this.hostContext = context;
            this.instanceFactory = function1;
            this.pluginAppInfo = applicationInfo;
            this.componentName = componentName;
            this.versionChecker = versionChecker;
            this.pluginClass = cls;
            this.baseClassLoader = classLoader;
            this.env = pluginEnvironment;
            this.getCacheClassLoader = function12;
            this.setCacheClassLoader = function2;
        }

        public final boolean checkVersion(Plugin plugin) {
            if (plugin == null && (plugin = createPlugin(null)) == null) {
                return false;
            }
            if (plugin instanceof PluginWrapper) {
                plugin = (Plugin) ((PluginWrapper) plugin).getPlugin();
            }
            return this.versionChecker.checkVersion(plugin.getClass(), this.pluginClass, plugin);
        }

        public final ClassLoader createClassLoader() {
            if ("com.android.systemui".equals(this.pluginAppInfo.packageName)) {
                return this.hostContext.getApplicationContext().getClassLoader();
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LoadedApk.makePaths((ActivityThread) null, true, this.pluginAppInfo, arrayList, arrayList2);
            ClassLoaderFilter classLoaderFilter = new ClassLoaderFilter(this.baseClassLoader, PluginInstance.FILTERED_PACKAGES, ClassLoader.getSystemClassLoader());
            if (!PluginInstance.SEEDLING_PLUGIN_PACKAGE.equals(this.pluginAppInfo.packageName)) {
                String str = File.pathSeparator;
                return new PathClassLoader(TextUtils.join(str, arrayList), TextUtils.join(str, arrayList2), classLoaderFilter);
            }
            String str2 = File.pathSeparator;
            String strJoin = TextUtils.join(str2, arrayList);
            String strJoin2 = TextUtils.join(str2, arrayList2);
            ClassLoader classLoader = this.baseClassLoader;
            OPlusPluginClassLoader oPlusPluginClassLoader = new OPlusPluginClassLoader(strJoin, strJoin2, ClassLoader.getSystemClassLoader());
            oPlusPluginClassLoader.mBase = classLoader;
            oPlusPluginClassLoader.mPackages = new String[]{"com.android.systemui.common", "com.android.systemui.log", "com.android.systemui.plugin"};
            VarHandle.storeStoreFence();
            return oPlusPluginClassLoader;
        }

        public final Plugin createPlugin(ProtectedPluginListener protectedPluginListener) {
            try {
                ClassLoader classLoaderCreateClassLoader = (ClassLoader) this.getCacheClassLoader.invoke(this.pluginAppInfo.packageName);
                if (classLoaderCreateClassLoader == null) {
                    classLoaderCreateClassLoader = createClassLoader();
                    this.setCacheClassLoader.invoke(this.pluginAppInfo.packageName, classLoaderCreateClassLoader);
                }
                Plugin plugin = (Plugin) this.instanceFactory.invoke(Class.forName(this.componentName.getClassName(), true, classLoaderCreateClassLoader));
                Logger logger = this.logger;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.VERBOSE, new PluginInstance$$ExternalSyntheticLambda0(5), null);
                logMessageObtain.setStr1(String.valueOf(plugin));
                logger.getBuffer().commit(logMessageObtain);
                return this.env.isTestMode() ? plugin : (Plugin) PluginProtector.protectIfAble(plugin, protectedPluginListener);
            } catch (ReflectiveOperationException e) {
                this.logger.wtf("Failed to load plugin", e);
                return null;
            }
        }

        public final Context createPluginContext() {
            try {
                ClassLoader classLoaderCreateClassLoader = (ClassLoader) this.getCacheClassLoader.invoke(this.pluginAppInfo.packageName);
                if (classLoaderCreateClassLoader == null) {
                    classLoaderCreateClassLoader = createClassLoader();
                    this.setCacheClassLoader.invoke(this.pluginAppInfo.packageName, classLoaderCreateClassLoader);
                }
                return new PluginContextWrapper(this.hostContext.createApplicationContext(this.pluginAppInfo, 0), classLoaderCreateClassLoader);
            } catch (PackageManager.NameNotFoundException e) {
                this.logger.e("Failed to create plugin context", e);
                return null;
            }
        }

        public final VersionInfo getVersionInfo(Plugin plugin) {
            if (plugin == null) {
                Plugin pluginCreatePlugin = createPlugin(null);
                if (pluginCreatePlugin == null) {
                    return null;
                }
                plugin = pluginCreatePlugin;
            }
            if (plugin instanceof PluginWrapper) {
                plugin = (Plugin) ((PluginWrapper) plugin).getPlugin();
            }
            return this.versionChecker.getVersionInfo(plugin.getClass());
        }
    }

    public PluginInstance(Context context, PluginListener<Plugin> pluginListener, ComponentName componentName, PluginFactory pluginFactory, PluginEnvironment pluginEnvironment) {
        boolean z;
        this.hostContext = context;
        this.listener = pluginListener;
        this.componentName = componentName;
        this.pluginFactory = pluginFactory;
        this.env = pluginEnvironment;
        String shortClassName = getComponentName().getShortClassName();
        this.debugName = shortClassName;
        String strM = KeyguardLogger$$ExternalSyntheticOutline0.m("PluginInstance[", shortClassName, "]@", hashCode());
        this.tag = strM;
        MessageBuffer logBuffer = pluginListener.getLogBuffer();
        Logger logger = new Logger(logBuffer == null ? PluginManagerImpl.Companion.getDEFAULT_LOGBUFFER() : logBuffer, strM);
        this.logger = logger;
        this.packageName = getComponentName().getPackageName();
        synchronized (this) {
            SharedPreferences sharedPreferences = getSharedPreferences();
            z = false;
            if (pluginEnvironment.isEng || pluginEnvironment.isTestMode()) {
                this.hasError = false;
            } else if (sharedPreferences.getLong(FAIL_TIME, 0L) < System.currentTimeMillis() - 86400000) {
                this.hasError = false;
            } else {
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, new PluginInstance$$ExternalSyntheticLambda0(2), null);
                logMessageObtain.setStr1(shortClassName);
                logMessageObtain.setStr2(sharedPreferences.getString(FAIL_MESSAGE, "Unknown"));
                logger.getBuffer().commit(logMessageObtain);
                z = true;
                this.hasError = true;
            }
        }
        this.hasError = z;
    }

    private final SharedPreferences getSharedPreferences() {
        return this.hostContext.getSharedPreferences("PluginFailure_" + this.debugName, 0);
    }

    public final synchronized boolean checkVersion(Plugin plugin) {
        if (this.hasError) {
            return false;
        }
        if (this.pluginFactory.checkVersion(plugin)) {
            return true;
        }
        Logger logger = this.logger;
        PluginInstance$$ExternalSyntheticLambda0 pluginInstance$$ExternalSyntheticLambda0 = new PluginInstance$$ExternalSyntheticLambda0(1);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WTF, pluginInstance$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(this.debugName);
        logger.getBuffer().commit(logMessageObtain);
        this.hasError = true;
        unloadPlugin();
        this.listener.onPluginDetached(this);
        return false;
    }

    public final boolean containsPluginClass(Class<?> cls) {
        return Intrinsics.areEqual(getComponentName().getClassName(), cls.getName());
    }

    @Override // com.android.systemui.plugins.PluginLifecycleManager
    public ComponentName getComponentName() {
        return this.componentName;
    }

    public final boolean getHasError() {
        return this.hasError;
    }

    @Override // com.android.systemui.plugins.PluginLifecycleManager
    public String getPackageName() {
        return this.packageName;
    }

    @Override // com.android.systemui.plugins.PluginLifecycleManager
    public Plugin getPlugin() {
        PluginData pluginData;
        if (this.hasError || (pluginData = this.pluginData) == null) {
            return null;
        }
        return (Plugin) pluginData.getPlugin();
    }

    public final Context getPluginContext() {
        PluginData pluginData;
        if (this.hasError || (pluginData = this.pluginData) == null) {
            return null;
        }
        return pluginData.getContext();
    }

    public final VersionInfo getVersionInfo() {
        return this.pluginFactory.getVersionInfo(getPlugin());
    }

    @Override // com.android.systemui.plugins.PluginLifecycleManager
    public final synchronized void loadPlugin() {
        if (this.hasError) {
            Logger.w$default(this.logger, "Previous Fatal Exception detected for plugin class", null, 2, null);
            return;
        }
        if (this.pluginData != null) {
            Logger.d$default(this.logger, "Load request when already loaded", null, 2, null);
            return;
        }
        Plugin pluginCreatePlugin = this.pluginFactory.createPlugin(this);
        Context contextCreatePluginContext = this.pluginFactory.createPluginContext();
        if (pluginCreatePlugin != null && contextCreatePluginContext != null) {
            if (!checkVersion(pluginCreatePlugin)) {
                Logger.e$default(this.logger, "loadPlugin: version check failed", null, 2, null);
                return;
            }
            this.pluginData = new PluginData(pluginCreatePlugin, contextCreatePluginContext);
            Logger.e$default(this.logger, "Loaded plugin; running callbacks", null, 2, null);
            if (!(pluginCreatePlugin instanceof PluginFragment)) {
                pluginCreatePlugin.onCreate(this.hostContext, contextCreatePluginContext);
            }
            this.listener.onPluginLoaded(pluginCreatePlugin, contextCreatePluginContext, this);
            return;
        }
        Logger.e$default(this.logger, "Requested load, but failed", null, 2, null);
    }

    public final synchronized void onCreate() {
        if (this.hasError) {
            Logger.w$default(this.logger, "Previous Fatal Exception detected for plugin class", null, 2, null);
            return;
        }
        boolean zOnPluginAttached = this.listener.onPluginAttached(this);
        PluginData pluginData = this.pluginData;
        if (!zOnPluginAttached) {
            if (pluginData != null) {
                Logger.d$default(this.logger, "onCreate: auto-unload", null, 2, null);
                unloadPlugin();
            }
            return;
        }
        if (pluginData == null) {
            Logger.d$default(this.logger, "onCreate: auto-load", null, 2, null);
            loadPlugin();
            return;
        }
        Plugin plugin = (Plugin) pluginData.plugin;
        Context contextComponent2 = pluginData.component2();
        boolean zCheckVersion = checkVersion(plugin);
        Logger logger = this.logger;
        if (!zCheckVersion) {
            Logger.d$default(logger, "onCreate: version check failed", null, 2, null);
            return;
        }
        Logger.i$default(logger, "onCreate: load callbacks", null, 2, null);
        if (!(plugin instanceof PluginFragment)) {
            plugin.onCreate(this.hostContext, contextComponent2);
        }
        this.listener.onPluginLoaded(plugin, contextComponent2, this);
    }

    public final synchronized void onDestroy() {
        boolean z = this.hasError;
        Logger logger = this.logger;
        if (z) {
            Logger.d$default(logger, "onDestroy - no-op", null, 2, null);
            return;
        }
        Logger.i$default(logger, "onDestroy", null, 2, null);
        unloadPlugin();
        this.listener.onPluginDetached(this);
    }

    @Override // com.android.systemui.plugins.ProtectedPluginListener
    public synchronized boolean onFail(String str, String str2, Throwable th) {
        Logger logger = this.logger;
        PluginInstance$$ExternalSyntheticLambda0 pluginInstance$$ExternalSyntheticLambda0 = new PluginInstance$$ExternalSyntheticLambda0(0);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, pluginInstance$$ExternalSyntheticLambda0, th);
        logMessageObtain.setStr1(this.debugName);
        logger.getBuffer().commit(logMessageObtain);
        storeFailure(th);
        this.hasError = true;
        unloadPlugin();
        this.listener.onPluginDetached(this);
        return true;
    }

    public final synchronized void storeFailure(Throwable th) {
        try {
            SharedPreferences.Editor editorEdit = getSharedPreferences().edit();
            editorEdit.clear();
            editorEdit.putLong(FAIL_TIME, System.currentTimeMillis());
            editorEdit.putString(FAIL_MESSAGE, th.getMessage());
            for (int i = 0; i < th.getStackTrace().length && i < 20; i++) {
                editorEdit.putString("Stack[" + i + "]", String.valueOf(th.getStackTrace()[i]));
            }
            editorEdit.commit();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public String toString() {
        return this.tag;
    }

    @Override // com.android.systemui.plugins.PluginLifecycleManager
    public final synchronized void unloadPlugin() {
        PluginData pluginData = this.pluginData;
        if (pluginData == null) {
            Logger.d$default(this.logger, "Unload request when already unloaded", null, 2, null);
            return;
        }
        Plugin plugin = (Plugin) pluginData.plugin;
        Logger.i$default(this.logger, "Unloading plugin, running callbacks", null, 2, null);
        this.listener.onPluginUnloaded(plugin, this);
        if (!(plugin instanceof PluginFragment)) {
            plugin.onDestroy();
        }
        this.pluginData = null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Factory {
        private final ClassLoader baseClassLoader;
        private final Map<String, ClassLoader> cacheClassLoaders;
        private final PluginEnvironment env;
        private final Function1 instanceFactory;
        private final Logger logger;
        private final PackageConfig packages;
        private final VersionChecker versionChecker;

        /* renamed from: $r8$lambda$q2mQk5cY-Fg0Lu8ypetepNE30SQ, reason: not valid java name */
        public static Plugin m6683$r8$lambda$q2mQk5cYFg0Lu8ypetepNE30SQ(Factory factory, Class cls) {
            return (Plugin) factory.instanceFactory.invoke(cls);
        }

        public Factory(VersionChecker versionChecker, ClassLoader classLoader, PackageConfig packageConfig, PluginEnvironment pluginEnvironment, Function1 function1) {
            this.versionChecker = versionChecker;
            this.baseClassLoader = classLoader;
            this.packages = packageConfig;
            this.env = pluginEnvironment;
            this.instanceFactory = function1;
            this.logger = new Logger(PluginManagerImpl.Companion.getDEFAULT_LOGBUFFER(), PluginInstance.TAG);
            this.cacheClassLoaders = new LinkedHashMap();
        }

        public static final ClassLoader access$getCacheClassLoader(Factory factory, String str) {
            factory.getClass();
            if ("com.android.systemui".equals(str)) {
                return null;
            }
            ClassLoader classLoader = factory.cacheClassLoaders.get(str);
            Logger.i$default(factory.logger, "getCacheClassLoader pkg=" + str + ", classLoader=" + classLoader, null, 2, null);
            return classLoader;
        }

        public static final void access$setCacheClassLoader(Factory factory, String str, ClassLoader classLoader) {
            Logger.i$default(factory.logger, "setCacheClassLoader pkg=" + str + ", classLoader=" + classLoader, null, 2, null);
            if ("com.android.systemui".equals(str)) {
                return;
            }
            factory.cacheClassLoaders.put(str, classLoader);
        }

        public boolean clearClassLoader(String str) {
            Logger.i$default(this.logger, FileProvider$$ExternalSyntheticOutline0.m("clearClassLoader ", str), null, 2, null);
            return TypeIntrinsics.asMutableMap(this.cacheClassLoaders).remove(str) != null;
        }

        public <T extends Plugin> PluginInstance create(Context context, ApplicationInfo applicationInfo, ComponentName componentName, Class<T> cls, PluginListener<T> pluginListener) {
            if (this.env.isDebuggable || this.packages.isPackagePrivileged(applicationInfo.packageName)) {
                PluginInstance$Factory$$ExternalSyntheticLambda2 pluginInstance$Factory$$ExternalSyntheticLambda2 = new PluginInstance$Factory$$ExternalSyntheticLambda2();
                pluginInstance$Factory$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                return new PluginInstance(context, pluginListener, componentName, new PluginFactory(context, pluginInstance$Factory$$ExternalSyntheticLambda2, applicationInfo, componentName, this.versionChecker, cls, this.baseClassLoader, this.env, new PluginInstance$Factory$create$4(1, this, Factory.class, "getCacheClassLoader", "getCacheClassLoader(Ljava/lang/String;)Ljava/lang/ClassLoader;", 0), new PluginInstance$Factory$create$5(2, this, Factory.class, "setCacheClassLoader", "setCacheClassLoader(Ljava/lang/String;Ljava/lang/ClassLoader;)V", 0)), this.env);
            }
            Logger logger = this.logger;
            PluginInstance$$ExternalSyntheticLambda0 pluginInstance$$ExternalSyntheticLambda0 = new PluginInstance$$ExternalSyntheticLambda0(4);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, pluginInstance$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(applicationInfo.sourceDir);
            logMessageObtain.setStr2(applicationInfo.packageName);
            logger.getBuffer().commit(logMessageObtain);
            return null;
        }

        public Factory(VersionChecker versionChecker, ClassLoader classLoader, PackageConfig packageConfig, PluginEnvironment pluginEnvironment) {
            this(versionChecker, classLoader, packageConfig, pluginEnvironment, new PluginInstance$$ExternalSyntheticLambda0(3));
        }
    }
}
