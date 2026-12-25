package com.android.systemui;

import com.android.internal.annotations.GuardedBy;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.BootCompleteCache;
import com.android.systemui.assist.PhoneStateMonitor;
import com.android.systemui.assist.PhoneStateMonitor$$ExternalSyntheticLambda0;
import com.android.systemui.dump.DumpManager;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BootCompleteCacheImpl implements BootCompleteCache, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "BootCompleteCacheImpl";
    private final AtomicBoolean bootComplete;

    @GuardedBy({"listeners"})
    private final List<WeakReference<BootCompleteCache.BootCompleteListener>> listeners;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public BootCompleteCacheImpl(DumpManager dumpManager) {
        dumpManager.registerNormalDumpable(TAG, this);
        this.listeners = new ArrayList();
        this.bootComplete = new AtomicBoolean(false);
    }

    @Override // com.android.systemui.BootCompleteCache
    public boolean addListener(BootCompleteCache.BootCompleteListener bootCompleteListener) {
        if (this.bootComplete.get()) {
            return true;
        }
        synchronized (this.listeners) {
            if (this.bootComplete.get()) {
                return true;
            }
            this.listeners.add(new WeakReference<>(bootCompleteListener));
            return false;
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("BootCompleteCache state:");
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  boot complete: ", this.bootComplete.get());
        if (this.bootComplete.get()) {
            return;
        }
        printWriter.println("  listeners:");
        synchronized (this.listeners) {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                printWriter.println("    " + ((WeakReference) it.next()));
            }
        }
    }

    public final boolean isBootComplete() {
        return this.bootComplete.get();
    }

    @Override // com.android.systemui.BootCompleteCache
    public void removeListener(BootCompleteCache.BootCompleteListener bootCompleteListener) {
        if (this.bootComplete.get()) {
            return;
        }
        synchronized (this.listeners) {
            List<WeakReference<BootCompleteCache.BootCompleteListener>> list = this.listeners;
            BootCompleteCacheImpl$removeListener$1$1 bootCompleteCacheImpl$removeListener$1$1 = new BootCompleteCacheImpl$removeListener$1$1();
            bootCompleteCacheImpl$removeListener$1$1.$listener = bootCompleteListener;
            VarHandle.storeStoreFence();
            list.removeIf(bootCompleteCacheImpl$removeListener$1$1);
        }
    }

    public final void setBootComplete() {
        if (this.bootComplete.compareAndSet(false, true)) {
            synchronized (this.listeners) {
                try {
                    Iterator<T> it = this.listeners.iterator();
                    while (it.hasNext()) {
                        BootCompleteCache.BootCompleteListener bootCompleteListener = (BootCompleteCache.BootCompleteListener) ((WeakReference) it.next()).get();
                        if (bootCompleteListener != null) {
                            ((PhoneStateMonitor$$ExternalSyntheticLambda0) bootCompleteListener).f$0.mDefaultHome = PhoneStateMonitor.getCurrentDefaultHome();
                        }
                    }
                    this.listeners.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
