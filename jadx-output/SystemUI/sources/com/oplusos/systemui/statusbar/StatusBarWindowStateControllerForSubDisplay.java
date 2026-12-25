package com.oplusos.systemui.statusbar;

import android.content.Context;
import com.android.systemui.Dependency;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.window.StatusBarWindowStateListener;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StatusBarWindowStateControllerForSubDisplay {
    public static final Companion Companion = new Companion();
    private static volatile Context sContext;
    private static volatile StatusBarWindowStateControllerForSubDisplay sInstance;
    private final StatusBarWindowStateControllerForSubDisplay$commandQueueCallback$1 commandQueueCallback;
    private final Set<StatusBarWindowStateListener> listeners = new HashSet();
    public int windowState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final StatusBarWindowStateControllerForSubDisplay getInstance(Context context) {
            StatusBarWindowStateControllerForSubDisplay.sContext = context;
            if (StatusBarWindowStateControllerForSubDisplay.sInstance == null) {
                synchronized (StatusBarWindowStateControllerForSubDisplay.class) {
                    if (StatusBarWindowStateControllerForSubDisplay.sInstance == null) {
                        StatusBarWindowStateControllerForSubDisplay.sInstance = new StatusBarWindowStateControllerForSubDisplay();
                    }
                }
            }
            StatusBarWindowStateControllerForSubDisplay statusBarWindowStateControllerForSubDisplay = StatusBarWindowStateControllerForSubDisplay.sInstance;
            statusBarWindowStateControllerForSubDisplay.getClass();
            return statusBarWindowStateControllerForSubDisplay;
        }
    }

    public StatusBarWindowStateControllerForSubDisplay() {
        StatusBarWindowStateControllerForSubDisplay$commandQueueCallback$1 statusBarWindowStateControllerForSubDisplay$commandQueueCallback$1 = new StatusBarWindowStateControllerForSubDisplay$commandQueueCallback$1();
        statusBarWindowStateControllerForSubDisplay$commandQueueCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.commandQueueCallback = statusBarWindowStateControllerForSubDisplay$commandQueueCallback$1;
        Context context = sContext;
        if (context != null && CustomizeFeatureOption.sIsSupportMiniApp && OplusSubDisplayUtils.Companion.getInstance(context).getSupportSubDisplay()) {
            ((CommandQueue) Dependency.sDependency.getDependencyInner(CommandQueue.class)).addCallback((CommandQueue.Callbacks) statusBarWindowStateControllerForSubDisplay$commandQueueCallback$1);
        }
    }

    public static final void access$setWindowState(StatusBarWindowStateControllerForSubDisplay statusBarWindowStateControllerForSubDisplay, int i, int i2, int i3) {
        Context context = sContext;
        if (context == null || !CustomizeFeatureOption.sIsSupportMiniApp) {
            return;
        }
        OplusSubDisplayUtils companion = OplusSubDisplayUtils.Companion.getInstance(context);
        if (companion.getSupportSubDisplay() && i == companion.getSecondaryDisplayId() && i2 == 1 && statusBarWindowStateControllerForSubDisplay.windowState != i3) {
            statusBarWindowStateControllerForSubDisplay.windowState = i3;
            Iterator<T> it = statusBarWindowStateControllerForSubDisplay.listeners.iterator();
            while (it.hasNext()) {
                ((StatusBarWindowStateListener) it.next()).onStatusBarWindowStateChanged(i3);
            }
        }
    }

    private static /* synthetic */ void getWindowState$annotations() {
    }

    public final void addListener(StatusBarWindowStateListener statusBarWindowStateListener) {
        this.listeners.add(statusBarWindowStateListener);
        statusBarWindowStateListener.onStatusBarWindowStateChanged(this.windowState);
    }

    public int getStatusBarState() {
        return this.windowState;
    }
}
