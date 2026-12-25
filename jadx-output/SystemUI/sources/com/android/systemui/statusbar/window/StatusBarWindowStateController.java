package com.android.systemui.statusbar.window;

import android.util.Log;
import com.android.systemui.DependencyEx;
import com.android.systemui.common.dialog.OplusDialogControllerEx;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import com.android.systemui.statusbar.CommandQueue;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarWindowStateController implements SystemUIDisplaySubcomponent.LifecycleListener {
    private final CommandQueue commandQueue;
    private final StatusBarWindowStateController$commandQueueCallback$1 commandQueueCallback;
    private final Set<StatusBarWindowStateListener> listeners;
    public final int thisDisplayId;
    public int windowState;

    public StatusBarWindowStateController(int i, CommandQueue commandQueue) {
        this.thisDisplayId = i;
        this.commandQueue = commandQueue;
        StatusBarWindowStateController$commandQueueCallback$1 statusBarWindowStateController$commandQueueCallback$1 = new StatusBarWindowStateController$commandQueueCallback$1();
        statusBarWindowStateController$commandQueueCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.commandQueueCallback = statusBarWindowStateController$commandQueueCallback$1;
        this.listeners = new HashSet();
        commandQueue.addCallback((CommandQueue.Callbacks) statusBarWindowStateController$commandQueueCallback$1);
    }

    public static final void access$setWindowState(StatusBarWindowStateController statusBarWindowStateController, int i, int i2, int i3) {
        if (i != statusBarWindowStateController.thisDisplayId) {
            return;
        }
        if (((OplusDialogControllerEx) DependencyEx.sDependency.getDependency(OplusDialogControllerEx.class)).dialogIsShowing()) {
            Log.d(LogUtil.TAG_STATUSBAR, "Status bar OplusDialogController isShown, setWindowState return ");
            return;
        }
        if (i2 == 1 && statusBarWindowStateController.windowState != i3) {
            statusBarWindowStateController.windowState = i3;
            Iterator<T> it = statusBarWindowStateController.listeners.iterator();
            while (it.hasNext()) {
                ((StatusBarWindowStateListener) it.next()).onStatusBarWindowStateChanged(i3);
            }
        }
    }

    private static /* synthetic */ void getWindowState$annotations() {
    }

    public final void addListener(StatusBarWindowStateListener statusBarWindowStateListener) {
        this.listeners.add(statusBarWindowStateListener);
    }

    public final void removeListener(StatusBarWindowStateListener statusBarWindowStateListener) {
        this.listeners.remove(statusBarWindowStateListener);
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent.LifecycleListener
    public final void stop() {
        this.commandQueue.removeCallback((CommandQueue.Callbacks) this.commandQueueCallback);
    }
}
