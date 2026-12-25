package com.android.wm.shell.draganddrop;

import android.app.ActivityManager;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import android.view.DragEvent;
import android.view.IWindowManager;
import android.window.IGlobalDragListener;
import android.window.IUnhandledDragCallback;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.util.function.Consumer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.random.Random;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GlobalDragListener {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "GlobalDragListener";
    private GlobalDragListenerCallback callback;
    private final IGlobalDragListener globalDragListener = new IGlobalDragListener.Stub() { // from class: com.android.wm.shell.draganddrop.GlobalDragListener$globalDragListener$1
        public void onCrossWindowDrop(final ActivityManager.RunningTaskInfo runningTaskInfo) {
            ShellExecutor shellExecutor = this.this$0.mainExecutor;
            final GlobalDragListener globalDragListener = this.this$0;
            shellExecutor.execute(new Runnable() { // from class: com.android.wm.shell.draganddrop.GlobalDragListener$globalDragListener$1$onCrossWindowDrop$1
                @Override // java.lang.Runnable
                public final void run() {
                    globalDragListener.onCrossWindowDrop(runningTaskInfo);
                }
            });
        }

        public void onUnhandledDrop(final DragEvent dragEvent, final IUnhandledDragCallback iUnhandledDragCallback) {
            ShellExecutor shellExecutor = this.this$0.mainExecutor;
            final GlobalDragListener globalDragListener = this.this$0;
            shellExecutor.execute(new Runnable() { // from class: com.android.wm.shell.draganddrop.GlobalDragListener$globalDragListener$1$onUnhandledDrop$1
                @Override // java.lang.Runnable
                public final void run() {
                    globalDragListener.onUnhandledDrop(dragEvent, iUnhandledDragCallback);
                }
            });
        }
    };
    private final ShellExecutor mainExecutor;
    private final IWindowManager wmService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface GlobalDragListenerCallback {
        default void onCrossWindowDrop(ActivityManager.RunningTaskInfo runningTaskInfo) {
        }

        default void onUnhandledDrop(DragEvent dragEvent, Consumer<Boolean> consumer) {
        }
    }

    public GlobalDragListener(IWindowManager iWindowManager, ShellExecutor shellExecutor) {
        this.wmService = iWindowManager;
        this.mainExecutor = shellExecutor;
    }

    public final void onCrossWindowDrop(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, "onCrossWindowDrop: %s", new Object[]{runningTaskInfo});
        GlobalDragListenerCallback globalDragListenerCallback = this.callback;
        if (globalDragListenerCallback != null) {
            globalDragListenerCallback.onCrossWindowDrop(runningTaskInfo);
        }
    }

    public final void onUnhandledDrop(DragEvent dragEvent, final IUnhandledDragCallback iUnhandledDragCallback) {
        final int iNextInt = Random.Default.nextInt();
        Trace.asyncTraceBegin(32L, "GlobalDragListener.onUnhandledDrop", iNextInt);
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, "onUnhandledDrop: %s", new Object[]{dragEvent});
        GlobalDragListenerCallback globalDragListenerCallback = this.callback;
        if (globalDragListenerCallback == null) {
            iUnhandledDragCallback.notifyUnhandledDropComplete(false);
            Trace.asyncTraceEnd(32L, "GlobalDragListener.onUnhandledDrop", iNextInt);
        } else if (globalDragListenerCallback != null) {
            globalDragListenerCallback.onUnhandledDrop(dragEvent, new Consumer() { // from class: com.android.wm.shell.draganddrop.GlobalDragListener.onUnhandledDrop.1
                @Override // java.util.function.Consumer
                public final void accept(Boolean bool) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, "Notifying onUnhandledDrop complete: %b", new Object[]{bool});
                    iUnhandledDragCallback.notifyUnhandledDropComplete(bool.booleanValue());
                    Trace.asyncTraceEnd(32L, "GlobalDragListener.onUnhandledDrop", iNextInt);
                }
            });
        }
    }

    public final void setListener(GlobalDragListenerCallback globalDragListenerCallback) {
        GlobalDragListenerCallback globalDragListenerCallback2 = this.callback;
        boolean z = (globalDragListenerCallback2 == null && globalDragListenerCallback != null) || (globalDragListenerCallback2 != null && globalDragListenerCallback == null);
        this.callback = globalDragListenerCallback;
        if (z) {
            try {
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, "%s unhandled drag listener", new Object[]{globalDragListenerCallback != null ? "Registering" : "Unregistering"});
                this.wmService.setGlobalDragListener(this.callback != null ? this.globalDragListener : null);
            } catch (RemoteException unused) {
                Log.e(TAG, "Failed to set unhandled drag listener");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
