package com.android.systemui;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.Log;
import android.util.Slog;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.os.BinderInternal;
import com.android.systemui.application.SystemUIApplication;
import com.android.systemui.application.impl.OplusSystemUIApplicationUtils;
import com.android.systemui.application.impl.SystemUIApplicationImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.common.manager.OplusSystemUiManagerEx;
import com.android.systemui.dump.DumpHandler;
import com.android.systemui.dump.LogBufferEulogizer;
import com.android.systemui.dump.LogBufferFreezer;
import com.android.systemui.dump.SystemUIAuxiliaryDumpService;
import com.android.systemui.shared.system.UncaughtExceptionPreHandlerManager;
import com.android.systemui.statusbar.policy.BatteryStateNotifier;
import com.oplusos.systemui.util.DumpHelper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class SystemUIService extends Service {
    public final BatteryStateNotifier mBatteryStateNotifier;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final DumpHandler mDumpHandler;
    public final LogBufferEulogizer mLogBufferEulogizer;
    public final LogBufferFreezer mLogBufferFreezer;
    public final Handler mMainHandler;
    public final UncaughtExceptionPreHandlerManager mUncaughtExceptionPreHandlerManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.SystemUIService$1, reason: invalid class name */
    public final class AnonymousClass1 implements BinderInternal.BinderProxyCountEventListener {
        public final void onLimitReached(int i) {
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "uid ", " sent too many Binder proxies to uid ");
            sbM.append(Process.myUid());
            Slog.w("SystemUIService", sbM.toString());
        }
    }

    public SystemUIService(Handler handler, DumpHandler dumpHandler, BroadcastDispatcher broadcastDispatcher, LogBufferEulogizer logBufferEulogizer, LogBufferFreezer logBufferFreezer, BatteryStateNotifier batteryStateNotifier, UncaughtExceptionPreHandlerManager uncaughtExceptionPreHandlerManager) {
        this.mMainHandler = handler;
        this.mDumpHandler = dumpHandler;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mLogBufferEulogizer = logBufferEulogizer;
        this.mLogBufferFreezer = logBufferFreezer;
        this.mBatteryStateNotifier = batteryStateNotifier;
        this.mUncaughtExceptionPreHandlerManager = uncaughtExceptionPreHandlerManager;
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String[] strArr2 = strArr.length == 0 ? new String[]{DumpHandler.PRIORITY_ARG, DumpHandler.PRIORITY_ARG_CRITICAL} : strArr;
        try {
            DumpHelper.onSystemUIServiceDump(((SystemUIApplicationImpl) getApplication()).getServices(), printWriter, strArr);
            this.mDumpHandler.dump(fileDescriptor, printWriter, strArr2);
        } catch (Exception e) {
            Log.e(OplusSystemUIApplicationUtils.TAG, "catch dump exception: " + Log.getStackTraceString(e));
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return ((OplusSystemUiManagerEx) DependencyEx.sDependency.getDependency(OplusSystemUiManagerEx.class)).getBinder();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        ((SystemUIApplication) getApplication()).startSystemUserServicesIfNeeded();
        ((OplusSystemUiManagerEx) DependencyEx.sDependency.getDependency(OplusSystemUiManagerEx.class)).initComponentAfterStartingServices();
        this.mLogBufferFreezer.attach(this.mBroadcastDispatcher);
        UncaughtExceptionPreHandlerManager uncaughtExceptionPreHandlerManager = this.mUncaughtExceptionPreHandlerManager;
        SystemUIService$$ExternalSyntheticLambda0 systemUIService$$ExternalSyntheticLambda0 = new SystemUIService$$ExternalSyntheticLambda0();
        systemUIService$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        uncaughtExceptionPreHandlerManager.registerHandler(systemUIService$$ExternalSyntheticLambda0);
        if (getResources().getBoolean(R.bool.config_showNotificationForUnknownBatteryState)) {
            this.mBatteryStateNotifier.startListening();
        }
        boolean z = Build.IS_DEBUGGABLE;
        if (z && SystemProperties.getBoolean("debug.crash_sysui", false)) {
            throw new RuntimeException();
        }
        if (z) {
            BinderInternal.nSetBinderProxyCountEnabled(true);
            BinderInternal.nSetBinderProxyCountWatermarks(1000, 900, 950);
            BinderInternal.setBinderProxyCountCallback(new AnonymousClass1(), this.mMainHandler);
        }
        startServiceAsUser(new Intent(getApplicationContext(), (Class<?>) SystemUIAuxiliaryDumpService.class), UserHandle.SYSTEM);
    }
}
