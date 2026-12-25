package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellAnimThread;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ExternalMainThread;
import com.android.wm.shell.shared.annotations.ShellAnimationThread;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellDesktopThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.annotations.ShellSplashscreenThread;
import com.android.wm.shell.startingsurface.StartingWindowBooster;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class WMShellConcurrencyModule {
    private static final int MSGQ_SLOW_DELIVERY_THRESHOLD_MS = 30;
    private static final int MSGQ_SLOW_DISPATCH_THRESHOLD_MS = 30;

    public static HandlerThread createShellMainThread() {
        return new HandlerThread("wmshell.main", -4);
    }

    public static boolean enableShellMainThread(Context context) {
        return context.getResources().getBoolean(R.bool.config_enableShellMainThread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$provideShellMainChoreographer$0(Choreographer[] choreographerArr) {
        choreographerArr[0] = Choreographer.getInstance();
    }

    @WMSingleton
    @ShellDesktopThread
    public static ShellExecutor provideDesktopModeMiscExecutor(@ShellDesktopThread Handler handler) {
        return new HandlerExecutor(handler);
    }

    @WMSingleton
    @ShellDesktopThread
    public static Handler provideDesktopModeMiscHandler() {
        HandlerThread handlerThread = new HandlerThread("wmshell.desktop", -10);
        handlerThread.start();
        return handlerThread.getThreadHandler();
    }

    @ExternalMainThread
    public static Handler provideMainHandler() {
        return new Handler(Looper.getMainLooper());
    }

    @ShellBackgroundThread
    @WMSingleton
    public static ShellExecutor provideSharedBackgroundExecutor(@ShellBackgroundThread Handler handler) {
        return new HandlerExecutor(handler, 10, -2);
    }

    @ShellBackgroundThread
    @WMSingleton
    public static Handler provideSharedBackgroundHandler() {
        HandlerThread handlerThread = new HandlerThread("wmshell.background", 10);
        handlerThread.start();
        com.android.wm.shell.ShellBackgroundThread.inject(handlerThread.getThreadHandler());
        return handlerThread.getThreadHandler();
    }

    @ShellAnimationThread
    @WMSingleton
    public static ShellExecutor provideShellAnimationExecutor(@ShellAnimationThread Handler handler) {
        return new HandlerExecutor(handler);
    }

    @ShellAnimationThread
    @WMSingleton
    public static Handler provideShellAnimationHandler() {
        HandlerThread handlerThread = new HandlerThread("wmshell.anim", -4);
        handlerThread.start();
        ShellAnimThread.inject(handlerThread.getThreadHandler());
        ShellAnimThread.inject(handlerThread);
        if (Build.IS_DEBUGGABLE) {
            handlerThread.getLooper().setTraceTag(32L);
            handlerThread.getLooper().setSlowLogThresholdMs(30L, 30L);
        }
        return Handler.createAsync(handlerThread.getLooper());
    }

    @ShellMainThread
    @WMSingleton
    public static Choreographer provideShellMainChoreographer(@ShellMainThread ShellExecutor shellExecutor) {
        try {
            Choreographer[] choreographerArr = new Choreographer[1];
            WMShellConcurrencyModule$$ExternalSyntheticLambda0 wMShellConcurrencyModule$$ExternalSyntheticLambda0 = new WMShellConcurrencyModule$$ExternalSyntheticLambda0();
            wMShellConcurrencyModule$$ExternalSyntheticLambda0.f$0 = choreographerArr;
            VarHandle.storeStoreFence();
            shellExecutor.executeBlocking(wMShellConcurrencyModule$$ExternalSyntheticLambda0);
            return choreographerArr[0];
        } catch (InterruptedException e) {
            Status$$ExternalSyntheticBUOutline0.m("Failed to obtain main Choreographer.", e);
            return null;
        }
    }

    @ShellMainThread
    @WMSingleton
    public static ShellExecutor provideShellMainExecutor(Context context, @ShellMainThread Handler handler, @ExternalMainThread ShellExecutor shellExecutor) {
        return enableShellMainThread(context) ? new HandlerExecutor(handler) : shellExecutor;
    }

    @ShellMainThread
    @WMSingleton
    public static Handler provideShellMainHandler(Context context, @ShellMainThread HandlerThread handlerThread, @ExternalMainThread Handler handler) {
        if (!enableShellMainThread(context)) {
            com.android.wm.shell.ShellMainThread.inject(handler);
            return handler;
        }
        if (handlerThread == null) {
            handlerThread = createShellMainThread();
            handlerThread.start();
        }
        if (Build.IS_DEBUGGABLE) {
            handlerThread.getLooper().setTraceTag(32L);
            handlerThread.getLooper().setSlowLogThresholdMs(30L, 30L);
        }
        com.android.wm.shell.ShellMainThread.inject(handlerThread.getThreadHandler());
        com.android.wm.shell.ShellMainThread.inject(handlerThread);
        return Handler.createAsync(handlerThread.getLooper());
    }

    @ShellSplashscreenThread
    @WMSingleton
    public static ShellExecutor provideSplashScreenExecutor() {
        HandlerThread handlerThread = new HandlerThread("wmshell.splashscreen", -10);
        handlerThread.start();
        StartingWindowBooster.notifyUIFirstWhenAddStartingWindow(true, true, handlerThread.getThreadId());
        return new HandlerExecutor(handlerThread.getThreadHandler());
    }

    @ExternalMainThread
    @WMSingleton
    public static ShellExecutor provideSysUIMainExecutor(@ExternalMainThread Handler handler) {
        return new HandlerExecutor(handler);
    }

    @ShellBackgroundThread
    @WMSingleton
    public abstract Executor bindShellBackgroundExecutor(@ShellBackgroundThread ShellExecutor shellExecutor);

    @ShellMainThread
    @WMSingleton
    public abstract Executor bindShellMainExecutor(@ShellMainThread ShellExecutor shellExecutor);
}
