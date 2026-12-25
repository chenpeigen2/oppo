package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.os.Trace;
import android.util.Pools;
import android.view.Display;
import android.view.SurfaceControl;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PooledWindowDecorViewHostSupplier implements WindowDecorViewHostSupplier<WindowDecorViewHost> {
    private final Context context;
    private final DesktopState desktopState;
    private final DisplayController displayController;
    private final HashMap<Integer, Pools.Pool<WindowDecorViewHost>> displayPools = new HashMap<>();
    private final CoroutineScope mainScope;
    private final int maxPoolSize;
    private int nextDecorViewHostId;
    private final Pools.Pool<WindowDecorViewHost> pool;
    private final int preWarmSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.common.viewhost.PooledWindowDecorViewHostSupplier$preWarmViewHosts$1, reason: invalid class name and case insensitive filesystem */
    final class C19171 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $displayId;
        final /* synthetic */ int $preWarmSize;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C19171(int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$displayId = i;
            this.$preWarmSize = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PooledWindowDecorViewHostSupplier.this.new C19171(this.$displayId, this.$preWarmSize, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C19171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            Context displayContext = PooledWindowDecorViewHostSupplier.this.displayController.getDisplayContext(this.$displayId);
            if (displayContext == null) {
                return Unit.INSTANCE;
            }
            int i = this.$preWarmSize;
            PooledWindowDecorViewHostSupplier pooledWindowDecorViewHostSupplier = PooledWindowDecorViewHostSupplier.this;
            for (int i2 = 0; i2 < i; i2++) {
                ReusableWindowDecorViewHost reusableWindowDecorViewHostNewInstance = pooledWindowDecorViewHostSupplier.newInstance(displayContext, displayContext.getDisplay());
                reusableWindowDecorViewHostNewInstance.warmUp();
                pooledWindowDecorViewHostSupplier.release(reusableWindowDecorViewHostNewInstance, transaction);
            }
            return Unit.INSTANCE;
        }
    }

    public PooledWindowDecorViewHostSupplier(Context context, @ShellMainThread CoroutineScope coroutineScope, ShellInit shellInit, DesktopState desktopState, DisplayController displayController, int i, int i2) {
        this.context = context;
        this.mainScope = coroutineScope;
        this.desktopState = desktopState;
        this.displayController = displayController;
        this.maxPoolSize = i;
        this.preWarmSize = i2;
        this.pool = new Pools.SynchronizedPool(i);
        if (i2 <= i) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.windowdecor.common.viewhost.PooledWindowDecorViewHostSupplier.2
                @Override // java.lang.Runnable
                public final void run() {
                    PooledWindowDecorViewHostSupplier.this.onShellInit();
                }
            }, this);
        } else {
            Path$$ExternalSyntheticBUOutline0.m("Pre-warm size should not exceed pool size");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReusableWindowDecorViewHost newInstance(Context context, Display display) {
        CoroutineScope coroutineScope = this.mainScope;
        int i = this.nextDecorViewHostId;
        this.nextDecorViewHostId = i + 1;
        return new ReusableWindowDecorViewHost(context, coroutineScope, display, i, null, null, 48, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onShellInit() {
        this.displayController.addDisplayWindowListener(new DisplayController.OnDisplaysChangedListener() { // from class: com.android.wm.shell.windowdecor.common.viewhost.PooledWindowDecorViewHostSupplier.onShellInit.1
            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayAdded(int i) {
                if (PooledWindowDecorViewHostSupplier.this.displayPools.containsKey(Integer.valueOf(i))) {
                    return;
                }
                PooledWindowDecorViewHostSupplier.this.displayPools.put(Integer.valueOf(i), new Pools.SynchronizedPool(PooledWindowDecorViewHostSupplier.this.maxPoolSize));
                if (PooledWindowDecorViewHostSupplier.this.preWarmSize <= 0 || !PooledWindowDecorViewHostSupplier.this.desktopState.isDesktopModeSupportedOnDisplay(i)) {
                    return;
                }
                PooledWindowDecorViewHostSupplier pooledWindowDecorViewHostSupplier = PooledWindowDecorViewHostSupplier.this;
                pooledWindowDecorViewHostSupplier.preWarmViewHosts(pooledWindowDecorViewHostSupplier.preWarmSize, i);
            }

            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayRemoved(int i) {
                Pools.Pool pool = (Pools.Pool) PooledWindowDecorViewHostSupplier.this.displayPools.remove(Integer.valueOf(i));
                WindowDecorViewHost windowDecorViewHost = pool != null ? (WindowDecorViewHost) pool.acquire() : null;
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                while (windowDecorViewHost != null) {
                    windowDecorViewHost.release(transaction);
                    windowDecorViewHost = pool != null ? (WindowDecorViewHost) pool.acquire() : null;
                }
                transaction.apply();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void preWarmViewHosts(int i, int i2) {
        BuildersKt.launch$default(this.mainScope, null, null, new C19171(i2, i, null), 3);
    }

    public static /* synthetic */ void preWarmViewHosts$default(PooledWindowDecorViewHostSupplier pooledWindowDecorViewHostSupplier, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        pooledWindowDecorViewHostSupplier.preWarmViewHosts(i, i2);
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier
    public WindowDecorViewHost acquire(Context context, Display display) {
        Pools.Pool<WindowDecorViewHost> pool = this.displayPools.get(Integer.valueOf(display.getDisplayId()));
        WindowDecorViewHost windowDecorViewHost = pool != null ? (WindowDecorViewHost) pool.acquire() : null;
        if (windowDecorViewHost != null) {
            return windowDecorViewHost;
        }
        Trace.beginSection("PooledWindowDecorViewHostSupplier#acquire-newInstance");
        ReusableWindowDecorViewHost reusableWindowDecorViewHostNewInstance = newInstance(context, display);
        Trace.endSection();
        return reusableWindowDecorViewHostNewInstance;
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier
    public void release(WindowDecorViewHost windowDecorViewHost, SurfaceControl.Transaction transaction) {
        windowDecorViewHost.reset();
        Pools.Pool<WindowDecorViewHost> pool = this.displayPools.get(Integer.valueOf(windowDecorViewHost.getDisplayId()));
        if (pool == null || !pool.release(windowDecorViewHost)) {
            windowDecorViewHost.release(transaction);
        }
    }
}
