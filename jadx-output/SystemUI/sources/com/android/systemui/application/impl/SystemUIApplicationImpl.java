package com.android.systemui.application.impl;

import android.app.ActivityThread;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Process;
import android.os.SystemProperties;
import android.os.Trace;
import android.tracing.perfetto.InitArguments;
import android.tracing.perfetto.Producer;
import android.util.Log;
import android.util.TimingsTraceLog;
import android.view.SurfaceControl;
import android.view.ThreadedRenderer;
import android.view.View;
import androidx.compose.foundation.ComposeFoundationFlags;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ComposeView_androidKt;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.BootCompleteCacheImpl;
import com.android.systemui.CoreStartable;
import com.android.systemui.InitController;
import com.android.systemui.R;
import com.android.systemui.SystemUIAppComponentFactoryBase;
import com.android.systemui.SystemUIInitializer;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.application.ApplicationContextAvailableCallback;
import com.android.systemui.application.ApplicationContextInitializer;
import com.android.systemui.application.SystemUIApplication;
import com.android.systemui.dagger.GlobalRootComponent;
import com.android.systemui.dagger.SysUIComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.statusbar.phone.ConfigurationForwarder;
import com.android.systemui.util.NotificationChannels;
import com.android.wm.shell.dagger.HasWMComponent;
import com.android.wm.shell.dagger.WMComponent;
import com.oplus.dispatch.WorkDispatch;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class SystemUIApplicationImpl extends SystemUIApplication implements ApplicationContextInitializer, HasWMComponent {
    public static final /* synthetic */ int $r8$clinit = 0;
    public BootCompleteCacheImpl mBootCompleteCache;
    public ApplicationContextAvailableCallback mContextAvailableCallback;
    public SystemUIInitializer mInitializer;
    public ProcessWrapper mProcessWrapper;
    public final AtomicReference mServices = new AtomicReference();
    public final AtomicBoolean mServicesStarted = new AtomicBoolean(false);
    public SysUIComponent mSysUIComponent;
    public final OplusSystemUIApplicationEx mSystemUIApplicationEx;

    public SystemUIApplicationImpl() {
        String strCurrentProcessName = ActivityThread.currentProcessName();
        if (strCurrentProcessName == null || !strCurrentProcessName.contains(UserA11yQsShortcutsRepository.SETTING_SEPARATOR)) {
            Producer.init(new InitArguments(2, 1024));
            Trace.registerWithPerfetto();
        }
        OplusSystemUIApplicationEx oplusSystemUIApplicationEx = new OplusSystemUIApplicationEx();
        this.mSystemUIApplicationEx = oplusSystemUIApplicationEx;
        oplusSystemUIApplicationEx.speedupSystemUIIfNeeded(this, true);
        ProtoLog.REQUIRE_PROTOLOGTOOL = false;
        WorkDispatch.init();
    }

    public static void notifyBootCompleted(CoreStartable coreStartable) {
        if (Trace.isEnabled()) {
            Trace.traceBegin(4096L, coreStartable.getClass().getSimpleName().concat(".onBootCompleted()"));
        }
        coreStartable.onBootCompleted();
        Trace.endSection();
    }

    public static void startStartable(CoreStartable coreStartable) {
        if (Trace.isEnabled()) {
            Trace.traceBegin(4096L, coreStartable.getClass().getSimpleName().concat(".start()"));
        }
        coreStartable.start();
        Trace.endSection();
    }

    public static void timeInitialization(String str, Runnable runnable, TimingsTraceLog timingsTraceLog, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        timingsTraceLog.traceBegin(str2 + " " + str);
        runnable.run();
        timingsTraceLog.traceEnd();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 1000) {
            ConstraintSet$$ExternalSyntheticOutline0.m(SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(jCurrentTimeMillis2, "Initialization of ", str, " took "), " ms", "SystemUIService");
        }
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public GlobalRootComponent getRootComponent() {
        return this.mInitializer.getRootComponent();
    }

    public CoreStartable[] getServices() {
        return (CoreStartable[]) this.mServices.get();
    }

    @Override // com.android.wm.shell.dagger.HasWMComponent
    public WMComponent getWMComponent() {
        return this.mInitializer.getWMComponent();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) throws SecurityException, ClassNotFoundException, IllegalArgumentException {
        int threadPriority = Process.getThreadPriority(Process.myTid());
        if (threadPriority != -20) {
            LogUtil.i(LogUtil.TAG_COMMON, "SystemUIService", "lastThreadPriority = " + threadPriority);
            Process.setThreadPriority(-20);
        }
        LogUtil.i(LogUtil.TAG, "SystemUIService", "onConfigurationChanged frameWidth: " + getResources().getDimensionPixelSize(R.dimen.qs_frame_width) + " split: " + getResources().getBoolean(R.bool.config_use_split_notification_shade) + " resource orientation: " + getResources().getConfiguration().orientation + " newConfig orientation: " + configuration.orientation + " newConfig smallestScreenWidthDp: " + configuration.smallestScreenWidthDp + " newConfig densityDpi: " + configuration.densityDpi + " resource hash: " + getResources() + " mServicesStarted: " + this.mServicesStarted);
        OplusSystemUIApplicationUtils.tryResetApplicationTheme(configuration, this);
        if (this.mServicesStarted.get()) {
            this.mSystemUIApplicationEx.onConfigChangedStarted(configuration, getApplicationContext());
            ConfigurationForwarder configurationForwarder = this.mSysUIComponent.getConfigurationForwarder();
            if (Trace.isEnabled()) {
                Trace.traceBegin(4096L, configurationForwarder.getClass().getSimpleName().concat(".onConfigurationChanged()"));
            }
            configurationForwarder.onConfigurationChanged(configuration);
            Trace.endSection();
            this.mSystemUIApplicationEx.onConfigChangedFinished(configuration, getApplicationContext());
        }
        if (threadPriority != -10) {
            LogUtil.i(LogUtil.TAG_COMMON, "SystemUIService", "set thread Priority to -10 lastThreadPriority = " + threadPriority);
            Process.setThreadPriority(-10);
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        OplusSystemUIApplicationUtils.onCreateStep1(this);
        TimingsTraceLog timingsTraceLog = new TimingsTraceLog("SystemUIBootTiming", 4096L);
        timingsTraceLog.traceBegin("DependencyInjection");
        this.mInitializer = SystemUIAppComponentFactoryBase.access$createSystemUIInitializerInternal(((SystemUIAppComponentFactoryBase.AnonymousClass1) this.mContextAvailableCallback).this$0, this);
        OplusSystemUIApplicationUtils.onCreateStep2(this);
        SysUIComponent sysUIComponent = this.mInitializer.getSysUIComponent();
        this.mSysUIComponent = sysUIComponent;
        this.mBootCompleteCache = sysUIComponent.provideBootCacheImpl();
        timingsTraceLog.traceEnd();
        timingsTraceLog.traceBegin("LockPatterUtils");
        this.mSysUIComponent.getLockPatternUtils();
        timingsTraceLog.traceEnd();
        GlobalRootComponent rootComponent = this.mInitializer.getRootComponent();
        rootComponent.getMainLooper().setTraceTag(4096L);
        this.mProcessWrapper = rootComponent.getProcessWrapper();
        ComposeView_androidKt.disableWindowInsetsRulers(ComposeView.Companion);
        final int i = 0;
        ComposeFoundationFlags.isCacheWindowForPagerEnabled = false;
        setTheme(R.style.Theme_SystemUI);
        View.setTraceLayoutSteps(rootComponent.getSystemPropertiesHelper().getBoolean("persist.debug.trace_layouts", false));
        View.setTracedRequestLayoutClassClass(rootComponent.getSystemPropertiesHelper().get("persist.debug.trace_request_layout_class", null));
        this.mProcessWrapper.getClass();
        if (ProcessWrapper.isSystemUser()) {
            OplusSystemUIApplicationUtils.initSysUiCrashHandler(this);
            IntentFilter intentFilter = new IntentFilter("android.intent.action.LOCKED_BOOT_COMPLETED");
            intentFilter.setPriority(1000);
            int gPUContextPriority = SurfaceControl.getGPUContextPriority();
            Log.i("SystemUIService", "Found SurfaceFlinger's GPU Priority: " + gPUContextPriority);
            if (gPUContextPriority == ThreadedRenderer.EGL_CONTEXT_PRIORITY_REALTIME_NV || SystemProperties.getBoolean("ro.oplus.systemUI.EGL_CONTEXT_PRIORITY_HIGH_IMG", false)) {
                Log.i("SystemUIService", "Setting SysUI's GPU Context priority to: " + ThreadedRenderer.EGL_CONTEXT_PRIORITY_HIGH_IMG);
                ThreadedRenderer.setContextPriority(ThreadedRenderer.EGL_CONTEXT_PRIORITY_HIGH_IMG);
            }
            registerReceiver(new BroadcastReceiver(this) { // from class: com.android.systemui.application.impl.SystemUIApplicationImpl.2
                public final /* synthetic */ SystemUIApplicationImpl this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    switch (i) {
                        case 0:
                            if (!this.this$0.mBootCompleteCache.isBootComplete()) {
                                this.this$0.unregisterReceiver(this);
                                this.this$0.mBootCompleteCache.setBootComplete();
                                if (this.this$0.mServicesStarted.get()) {
                                    for (CoreStartable coreStartable : (CoreStartable[]) this.this$0.mServices.get()) {
                                        SystemUIApplicationImpl.notifyBootCompleted(coreStartable);
                                    }
                                    break;
                                }
                            }
                            break;
                        default:
                            if ("android.intent.action.LOCALE_CHANGED".equals(intent.getAction()) && this.this$0.mBootCompleteCache.isBootComplete()) {
                                NotificationChannels.createAll(context);
                                break;
                            }
                            break;
                    }
                }
            }, intentFilter);
            final int i2 = 1;
            registerReceiver(new BroadcastReceiver(this) { // from class: com.android.systemui.application.impl.SystemUIApplicationImpl.2
                public final /* synthetic */ SystemUIApplicationImpl this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    switch (i2) {
                        case 0:
                            if (!this.this$0.mBootCompleteCache.isBootComplete()) {
                                this.this$0.unregisterReceiver(this);
                                this.this$0.mBootCompleteCache.setBootComplete();
                                if (this.this$0.mServicesStarted.get()) {
                                    for (CoreStartable coreStartable : (CoreStartable[]) this.this$0.mServices.get()) {
                                        SystemUIApplicationImpl.notifyBootCompleted(coreStartable);
                                    }
                                    break;
                                }
                            }
                            break;
                        default:
                            if ("android.intent.action.LOCALE_CHANGED".equals(intent.getAction()) && this.this$0.mBootCompleteCache.isBootComplete()) {
                                NotificationChannels.createAll(context);
                                break;
                            }
                            break;
                    }
                }
            }, new IntentFilter("android.intent.action.LOCALE_CHANGED"));
            OplusSystemUIApplicationUtils.onCreateStep5(this);
        } else {
            String strCurrentProcessName = ActivityThread.currentProcessName();
            if (strCurrentProcessName != null && strCurrentProcessName.contains(UserA11yQsShortcutsRepository.SETTING_SEPARATOR)) {
                return;
            } else {
                startSecondaryUserServicesIfNeeded();
            }
        }
        OplusSystemUIApplicationUtils.onCreateStep3(this);
        this.mSystemUIApplicationEx.speedupSystemUIIfNeeded(this, false);
    }

    @Override // com.android.systemui.application.ApplicationContextInitializer
    public void setContextAvailableCallback(ApplicationContextAvailableCallback applicationContextAvailableCallback) {
        this.mContextAvailableCallback = applicationContextAvailableCallback;
    }

    @Override // com.android.systemui.application.SystemUIApplication
    public final void startSecondaryUserServicesIfNeeded() {
        this.mProcessWrapper.getClass();
        if (ProcessWrapper.isSystemUser()) {
            return;
        }
        TreeMap treeMap = new TreeMap(Comparator.comparing(new SystemUIApplicationImpl$$ExternalSyntheticLambda1()));
        treeMap.putAll(this.mSysUIComponent.getPerUserStartables());
        startServicesIfNeeded("StartSecondaryServices", null, treeMap);
    }

    public final void startServicesIfNeeded(String str, String str2, Map map) {
        ArrayDeque arrayDeque;
        if (this.mServicesStarted.get()) {
            return;
        }
        int size = map.size() + (str2 == null ? 0 : 1);
        CoreStartable[] coreStartableArr = new CoreStartable[size];
        this.mServices.set(coreStartableArr);
        if (!this.mBootCompleteCache.isBootComplete() && "1".equals(getRootComponent().getSystemPropertiesHelper().get("sys.boot_completed"))) {
            this.mBootCompleteCache.setBootComplete();
        }
        DumpManager dumpManagerCreateDumpManager = this.mSysUIComponent.createDumpManager();
        Process.myUserHandle().getIdentifier();
        TimingsTraceLog timingsTraceLog = new TimingsTraceLog("SystemUIBootTiming", 4096L);
        timingsTraceLog.traceBegin(str);
        HashSet hashSet = new HashSet();
        timingsTraceLog.traceBegin("Topologically start Core Startables");
        ArrayDeque arrayDeque2 = new ArrayDeque(((TreeMap) map).entrySet());
        int i = 0;
        int i2 = 0;
        while (true) {
            arrayDeque = new ArrayDeque(map.size());
            boolean z = false;
            while (!arrayDeque2.isEmpty()) {
                Map.Entry entry = (Map.Entry) arrayDeque2.removeFirst();
                Class cls = (Class) entry.getKey();
                Set<Class<? extends CoreStartable>> set = this.mSysUIComponent.getStartableDependencies().get(cls);
                if (set == null || hashSet.containsAll(set)) {
                    String name = cls.getName();
                    SystemUIApplicationImpl$$ExternalSyntheticLambda2 systemUIApplicationImpl$$ExternalSyntheticLambda2 = new SystemUIApplicationImpl$$ExternalSyntheticLambda2();
                    systemUIApplicationImpl$$ExternalSyntheticLambda2.f$0 = coreStartableArr;
                    systemUIApplicationImpl$$ExternalSyntheticLambda2.f$1 = i2;
                    systemUIApplicationImpl$$ExternalSyntheticLambda2.f$2 = name;
                    systemUIApplicationImpl$$ExternalSyntheticLambda2.f$3 = entry;
                    VarHandle.storeStoreFence();
                    timeInitialization(name, systemUIApplicationImpl$$ExternalSyntheticLambda2, timingsTraceLog, str);
                    hashSet.add(cls);
                    i2++;
                    z = true;
                } else {
                    arrayDeque.add(entry);
                }
            }
            i++;
            if (!z || arrayDeque.isEmpty()) {
                break;
            } else {
                arrayDeque2 = arrayDeque;
            }
        }
        if (!arrayDeque.isEmpty()) {
            while (!arrayDeque.isEmpty()) {
                Class cls2 = (Class) ((Map.Entry) arrayDeque.removeFirst()).getKey();
                Set<Class<? extends CoreStartable>> set2 = this.mSysUIComponent.getStartableDependencies().get(cls2);
                StringJoiner stringJoiner = new StringJoiner(", ");
                for (Class<? extends CoreStartable> cls3 : set2) {
                    if (!hashSet.contains(cls3)) {
                        stringJoiner.add(cls3.getName());
                    }
                }
                Log.e("SystemUIService", "Failed to start " + cls2.getName() + ". Missing dependencies: [" + stringJoiner + "]");
            }
            a$$ExternalSyntheticBUOutline0.m("Failed to start all CoreStartables. Check logcat!");
            return;
        }
        Log.i("SystemUIService", "Topological CoreStartables completed in " + i + " iterations");
        timingsTraceLog.traceEnd();
        if (str2 != null) {
            SystemUIApplicationImpl$$ExternalSyntheticLambda3 systemUIApplicationImpl$$ExternalSyntheticLambda3 = new SystemUIApplicationImpl$$ExternalSyntheticLambda3();
            systemUIApplicationImpl$$ExternalSyntheticLambda3.f$0 = coreStartableArr;
            systemUIApplicationImpl$$ExternalSyntheticLambda3.f$1 = str2;
            VarHandle.storeStoreFence();
            timeInitialization(str2, systemUIApplicationImpl$$ExternalSyntheticLambda3, timingsTraceLog, str);
        }
        for (int i3 = 0; i3 < size; i3++) {
            CoreStartable coreStartable = coreStartableArr[i3];
            if (this.mBootCompleteCache.isBootComplete()) {
                notifyBootCompleted(coreStartable);
            }
            if (coreStartable.isDumpCritical()) {
                dumpManagerCreateDumpManager.registerCriticalDumpable(coreStartable);
            } else {
                dumpManagerCreateDumpManager.registerNormalDumpable(coreStartable);
            }
        }
        InitController initController = this.mSysUIComponent.getInitController();
        while (!initController.mTasks.isEmpty()) {
            ((Runnable) initController.mTasks.remove(0)).run();
        }
        initController.mTasksExecuted = true;
        timingsTraceLog.traceEnd();
        this.mServicesStarted.set(true);
    }

    @Override // com.android.systemui.application.SystemUIApplication
    public final void startSystemUserServicesIfNeeded() {
        this.mProcessWrapper.getClass();
        if (!ProcessWrapper.isSystemUser()) {
            Log.wtf("SystemUIService", "Tried starting SystemUser services on non-SystemUser");
            return;
        }
        String vendorComponent = this.mInitializer.getVendorComponent(getResources());
        TreeMap treeMap = new TreeMap(Comparator.comparing(new SystemUIApplicationImpl$$ExternalSyntheticLambda1()));
        treeMap.putAll(this.mSystemUIApplicationEx.getCustomSystemUIServices(this.mSysUIComponent.getStartables(), getResources()));
        treeMap.putAll(this.mSysUIComponent.getPerUserStartables());
        startServicesIfNeeded("StartServices", vendorComponent, treeMap);
    }
}
