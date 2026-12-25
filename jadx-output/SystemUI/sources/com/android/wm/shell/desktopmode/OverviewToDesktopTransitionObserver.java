package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Slog;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OverviewToDesktopTransitionObserver implements Transitions.TransitionObserver {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "OverviewToDesktopTransitionObserver";
    private final Map<IBinder, IMoveToDesktopCallback> transitionToCallback = new LinkedHashMap();
    private final Transitions transitions;

    public OverviewToDesktopTransitionObserver(Transitions transitions, ShellInit shellInit) {
        this.transitions = transitions;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.OverviewToDesktopTransitionObserver.1
            @Override // java.lang.Runnable
            public final void run() {
                OverviewToDesktopTransitionObserver.this.onInit();
            }
        }, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addPendingOverviewTransition(IBinder iBinder, IMoveToDesktopCallback iMoveToDesktopCallback) {
        Map<IBinder, IMoveToDesktopCallback> map = this.transitionToCallback;
        Pair pair = TuplesKt.to(iBinder, iMoveToDesktopCallback);
        map.put(pair.getFirst(), pair.getSecond());
    }

    public final void onInit() {
        this.transitions.registerObserver(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(IBinder iBinder, boolean z) {
        try {
            IMoveToDesktopCallback iMoveToDesktopCallback = this.transitionToCallback.get(iBinder);
            if (iMoveToDesktopCallback != null) {
                iMoveToDesktopCallback.onTaskMovedToDesktop();
            }
            this.transitionToCallback.clear();
        } catch (RemoteException e) {
            Slog.e(TAG, "onTransitionFinished: Error calling onTaskMovedToDesktop", e);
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
