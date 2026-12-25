package com.android.wm.shell.performance;

import android.content.Context;
import android.os.PerformanceHintManager;
import android.os.Process;
import android.util.Log;
import android.window.SystemPerformanceHinter;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PerfHintController {
    private final SystemPerformanceHinter hinter;
    private final ShellExecutor mBackgroundExecutor;
    private final Context mContext;
    private final ShellExecutor mMainExecutor;
    private final ShellCommandHandler mShellCommandHandler;

    public PerfHintController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @ShellMainThread ShellExecutor shellExecutor, @ShellBackgroundThread ShellExecutor shellExecutor2) {
        this.mContext = context;
        this.mShellCommandHandler = shellCommandHandler;
        this.mMainExecutor = shellExecutor;
        this.mBackgroundExecutor = shellExecutor2;
        this.hinter = new SystemPerformanceHinter(context, rootTaskDisplayAreaOrganizer.getPerformanceRootProvider());
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.performance.PerfHintController.1
            @Override // java.lang.Runnable
            public final void run() {
                PerfHintController.this.onInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.mShellCommandHandler.addDumpCallback(new BiConsumer() { // from class: com.android.wm.shell.performance.PerfHintController.onInit.1
            @Override // java.util.function.BiConsumer
            public final void accept(PrintWriter printWriter, String str) {
                PerfHintController.this.dump(printWriter, str);
            }
        }, this);
        final PerformanceHintManager performanceHintManager = (PerformanceHintManager) this.mContext.getSystemService(PerformanceHintManager.class);
        final int iMyTid = Process.myTid();
        if (performanceHintManager != null) {
            this.mBackgroundExecutor.execute(new Runnable() { // from class: com.android.wm.shell.performance.PerfHintController.onInit.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        final PerformanceHintManager.Session sessionCreateHintSession = performanceHintManager.createHintSession(new int[]{iMyTid}, 1000000000L);
                        if (sessionCreateHintSession != null) {
                            ShellExecutor shellExecutor = this.mMainExecutor;
                            final PerfHintController perfHintController = this;
                            shellExecutor.execute(new Runnable() { // from class: com.android.wm.shell.performance.PerfHintController.onInit.2.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    perfHintController.getHinter().setAdpfSession(sessionCreateHintSession);
                                }
                            });
                        }
                    } catch (RuntimeException e) {
                        Log.w("PerfHintController", "Failed to create ADPF session", e);
                    }
                }
            });
        }
    }

    public final void dump(PrintWriter printWriter, String str) {
        this.hinter.dump(printWriter, str);
    }

    public final SystemPerformanceHinter getHinter() {
        return this.hinter;
    }
}
