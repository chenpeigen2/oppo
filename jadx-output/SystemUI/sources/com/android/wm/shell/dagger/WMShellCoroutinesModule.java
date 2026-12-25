package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellDesktopThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.annotations.ShellMainThreadImmediate;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellCoroutinesModule {
    @ShellMainThread
    @WMSingleton
    public final CoroutineScope provideApplicationScope(@ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher) {
        return CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher);
    }

    @ShellBackgroundThread
    @WMSingleton
    public final CoroutineContext provideBackgroundCoroutineContext(@ShellBackgroundThread MainCoroutineDispatcher mainCoroutineDispatcher) {
        return mainCoroutineDispatcher.plus(SupervisorKt.SupervisorJob(null));
    }

    @ShellBackgroundThread
    @WMSingleton
    public final CoroutineScope provideBackgroundCoroutineScope(@ShellBackgroundThread MainCoroutineDispatcher mainCoroutineDispatcher) {
        return CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher);
    }

    @ShellBackgroundThread
    public final MainCoroutineDispatcher provideBackgroundDispatcher(@ShellBackgroundThread Handler handler) {
        return HandlerDispatcherKt.from(handler, null);
    }

    @ShellDesktopThread
    public final MainCoroutineDispatcher provideDesktopDispatcher(@ShellDesktopThread Handler handler) {
        return HandlerDispatcherKt.from(handler, null);
    }

    @ShellMainThread
    public final MainCoroutineDispatcher provideMainDispatcher(@ShellMainThread Handler handler) {
        return HandlerDispatcherKt.from(handler, null);
    }

    @WMSingleton
    @ShellMainThreadImmediate
    public final CoroutineScope provideMainImmediateScope(@ShellMainThread MainCoroutineDispatcher mainCoroutineDispatcher) {
        return CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.getImmediate());
    }
}
