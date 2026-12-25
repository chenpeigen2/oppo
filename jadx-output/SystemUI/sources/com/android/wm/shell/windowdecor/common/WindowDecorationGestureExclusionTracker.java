package com.android.wm.shell.windowdecor.common;

import android.content.Context;
import android.graphics.Region;
import android.os.RemoteException;
import android.util.Slog;
import android.view.ISystemGestureExclusionListener;
import android.view.IWindowManager;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellInit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WindowDecorationGestureExclusionTracker implements DisplayController.OnDisplaysChangedListener {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "WindowDecorGestureExclTracker";
    private final Context context;
    private final DisplayController displayController;
    private final WindowDecorationGestureExclusionTracker$exclusionListener$1 exclusionListener;
    private final Region exclusionRegion = new Region();
    private final WindowDecorationGestureExclusionTracker$exclusionRegions$1 exclusionRegions = new WindowDecorationGestureExclusionTracker$exclusionRegions$1(this);
    private final ShellExecutor mainExecutor;
    private final IWindowManager windowManager;

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker$exclusionListener$1] */
    public WindowDecorationGestureExclusionTracker(Context context, IWindowManager iWindowManager, DisplayController displayController, @ShellMainThread ShellExecutor shellExecutor, ShellInit shellInit, final Function2 function2) {
        this.context = context;
        this.windowManager = iWindowManager;
        this.displayController = displayController;
        this.mainExecutor = shellExecutor;
        this.exclusionListener = new ISystemGestureExclusionListener.Stub() { // from class: com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker$exclusionListener$1
            public void onSystemGestureExclusionChanged(final int i, final Region region, Region region2) {
                boolean zIsTrue = DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue();
                WindowDecorationGestureExclusionTracker windowDecorationGestureExclusionTracker = this.this$0;
                if (zIsTrue) {
                    ShellExecutor shellExecutor2 = windowDecorationGestureExclusionTracker.mainExecutor;
                    final WindowDecorationGestureExclusionTracker windowDecorationGestureExclusionTracker2 = this.this$0;
                    final Function2 function22 = function2;
                    shellExecutor2.execute(new Runnable() { // from class: com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((Region) windowDecorationGestureExclusionTracker2.exclusionRegions.get((Object) Integer.valueOf(i))).set(region);
                            function22.invoke(Integer.valueOf(i), windowDecorationGestureExclusionTracker2.exclusionRegions.get((Object) Integer.valueOf(i)));
                        }
                    });
                    return;
                }
                if (windowDecorationGestureExclusionTracker.context.getDisplayId() != i) {
                    return;
                }
                ShellExecutor shellExecutor3 = this.this$0.mainExecutor;
                final WindowDecorationGestureExclusionTracker windowDecorationGestureExclusionTracker3 = this.this$0;
                final Function2 function23 = function2;
                shellExecutor3.execute(new Runnable() { // from class: com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$2
                    @Override // java.lang.Runnable
                    public final void run() {
                        windowDecorationGestureExclusionTracker3.exclusionRegion.set(region);
                        function23.invoke(Integer.valueOf(i), windowDecorationGestureExclusionTracker3.exclusionRegion);
                    }
                });
            }
        };
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker.1
            @Override // java.lang.Runnable
            public final void run() {
                WindowDecorationGestureExclusionTracker.this.onShellInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onShellInit() {
        if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue()) {
            this.displayController.addDisplayWindowListener(this);
            return;
        }
        try {
            this.windowManager.registerSystemGestureExclusionListener(this.exclusionListener, this.context.getDisplayId());
        } catch (RemoteException e) {
            Slog.e(TAG, "Failed to register window manager callbacks for display: " + this.context.getDisplayId(), e);
        }
    }

    public final Region getExclusionRegion(int i) {
        return (Region) this.exclusionRegions.get((Object) Integer.valueOf(i));
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayAdded(int i) {
        try {
            this.windowManager.registerSystemGestureExclusionListener(this.exclusionListener, i);
            this.exclusionRegions.put(Integer.valueOf(i), new Region());
        } catch (RemoteException e) {
            Slog.e(TAG, "Failed to register window manager callbacks for display: " + i, e);
        }
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayRemoved(int i) throws Exception {
        try {
            this.windowManager.unregisterSystemGestureExclusionListener(this.exclusionListener, i);
        } catch (Exception e) {
            if (!(e instanceof IllegalArgumentException) && !(e instanceof RemoteException)) {
                throw e;
            }
            Slog.e(TAG, "Failed to unregister window manager callbacks for display: " + i);
        }
        this.exclusionRegions.remove((Object) Integer.valueOf(i));
    }

    public String toString() {
        return this.exclusionRegions.toString();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
