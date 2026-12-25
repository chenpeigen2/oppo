package com.android.systemui.doze;

import android.content.Context;
import android.content.res.Configuration;
import android.service.dreams.DreamService;
import android.util.Log;
import android.view.KeyEvent;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.display.BrightnessSynchronizer;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.dagger.DozeComponent;
import com.android.systemui.plugins.DozeServicePlugin;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class DozeService extends DreamService implements DozeMachine.Service, DozeServicePlugin.RequestDoze, PluginListener {
    public static final boolean DEBUG = Log.isLoggable("DozeService", 3);
    public final Executor mBgExecutor;
    public final DozeLog mDozeLog;
    public DozeServicePlugin mDozePlugin;
    public final FalsingCollector mFalsingCollector;
    public int mLastState;
    public final PluginManager mPluginManager;

    public static void $r8$lambda$WyOLEbIwvU4m6kUdHMSex0W1n8s(DozeService dozeService, float f) {
        dozeService.mDozeLog.mLogger.logDozeScreenBrightness(f, false);
        super.setDozeScreenBrightness(f);
        dozeService.mDozeLog.mLogger.logDozeScreenBrightness(f, true);
    }

    public DozeService(DozeComponent.Builder builder, PluginManager pluginManager, FalsingCollector falsingCollector, DozeLog dozeLog, Executor executor) {
        this.mDozeLog = dozeLog;
        this.mBgExecutor = executor;
        setDebug(true);
        this.mPluginManager = pluginManager;
        this.mFalsingCollector = falsingCollector;
    }

    @Override // android.service.dreams.DreamService, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().dispatchKeyEvent(keyEvent);
    }

    public final void dumpOnHandler(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dumpOnHandler(fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().onConfigurationChanged(configuration);
    }

    @Override // android.service.dreams.DreamService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        setWindowless(true);
        this.mPluginManager.addPluginListener(this, DozeServicePlugin.class, false);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().onCreate(this, this.mFalsingCollector);
        int brightnessBeforeDozing = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().setBrightnessBeforeDozing();
        if (brightnessBeforeDozing != -1) {
            setDozeScreenBrightness(BrightnessSynchronizer.brightnessIntToFloat(brightnessBeforeDozing));
        }
    }

    @Override // android.service.dreams.DreamService, android.app.Service
    public final void onDestroy() {
        PluginManager pluginManager = this.mPluginManager;
        if (pluginManager != null) {
            pluginManager.removePluginListener(this);
        }
        super.onDestroy();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().onDestroy();
    }

    @Override // android.service.dreams.DreamService
    public final void onDreamingStarted() {
        super.onDreamingStarted();
        startDozing();
        DozeServicePlugin dozeServicePlugin = this.mDozePlugin;
        if (dozeServicePlugin != null) {
            dozeServicePlugin.onDreamingStarted();
        }
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().onDreamingStarted(false);
    }

    @Override // android.service.dreams.DreamService
    public final void onDreamingStopped() {
        super.onDreamingStopped();
        DozeServicePlugin dozeServicePlugin = this.mDozePlugin;
        if (dozeServicePlugin != null) {
            dozeServicePlugin.onDreamingStopped();
        }
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusDozeService().onDreamingStopped();
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginConnected(Plugin plugin, Context context) {
        DozeServicePlugin dozeServicePlugin = (DozeServicePlugin) plugin;
        this.mDozePlugin = dozeServicePlugin;
        dozeServicePlugin.setDozeRequester(this);
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginDisconnected(Plugin plugin) {
        DozeServicePlugin dozeServicePlugin = this.mDozePlugin;
        if (dozeServicePlugin != null) {
            dozeServicePlugin.onDreamingStopped();
            this.mDozePlugin = null;
        }
    }

    @Override // com.android.systemui.plugins.DozeServicePlugin.RequestDoze
    public final void onRequestHideDoze() {
    }

    @Override // com.android.systemui.plugins.DozeServicePlugin.RequestDoze
    public final void onRequestShowDoze() {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    @Override // com.android.systemui.doze.DozeMachine.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void requestWakeUp(int r7) {
        /*
            r6 = this;
            java.lang.Class<android.os.PowerManager> r0 = android.os.PowerManager.class
            java.lang.Object r6 = r6.getSystemService(r0)
            android.os.PowerManager r6 = (android.os.PowerManager) r6
            long r0 = android.os.SystemClock.uptimeMillis()
            r2 = 3
            if (r7 == r2) goto L2a
            r3 = 15
            r4 = 4
            if (r7 == r4) goto L28
            r5 = 6
            if (r7 == r5) goto L2c
            if (r7 == r3) goto L26
            r2 = 9
            if (r7 == r2) goto L28
            r2 = 10
            if (r7 == r2) goto L23
            r2 = r4
            goto L2c
        L23:
            r2 = 17
            goto L2c
        L26:
            r2 = 1
            goto L2c
        L28:
            r2 = r3
            goto L2c
        L2a:
            r2 = 16
        L2c:
            java.lang.String r7 = com.android.systemui.doze.DozeLog.reasonToString(r7)
            java.lang.String r3 = "com.android.systemui:NODOZE "
            java.lang.String r7 = r3.concat(r7)
            r6.wakeUp(r0, r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeService.requestWakeUp(int):void");
    }

    @Override // com.android.systemui.doze.DozeMachine.Service
    public void setDozeScreenBrightness(float f) {
        Executor executor = this.mBgExecutor;
        DozeService$$ExternalSyntheticLambda0 dozeService$$ExternalSyntheticLambda0 = new DozeService$$ExternalSyntheticLambda0();
        dozeService$$ExternalSyntheticLambda0.f$0 = this;
        dozeService$$ExternalSyntheticLambda0.f$1 = f;
        VarHandle.storeStoreFence();
        executor.execute(dozeService$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.doze.DozeMachine.Service
    public void setDozeScreenState(int i) {
        this.mDozeLog.mLogger.logDisplayStateChanged(i, false);
        if (this.mLastState != i) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "setDozeScreenState: state ", ", isDozing() ");
            sbM.append(isDozing());
            Log.d("DozeService", sbM.toString());
            this.mLastState = i;
        }
        if (isDozing()) {
            super.setDozeScreenState(i);
        }
        this.mDozeLog.mLogger.logDisplayStateChanged(i, true);
    }
}
