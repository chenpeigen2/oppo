package com.android.wm.shell.desktopmode.desktopfirst;

import android.util.ArrayMap;
import android.util.ArraySet;
import android.window.DisplayAreaInfo;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.desktopmode.DesktopFirstListener;
import com.android.wm.shell.sysui.ShellInit;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopFirstListenerManager implements DisplayController.OnDisplaysChangedListener {
    private final DisplayController displayController;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final ArrayMap<Integer, Boolean> notifiedIsDesktopFirstByDisplayId = new ArrayMap<>();
    private final ArraySet<DesktopFirstListener> listeners = new ArraySet<>();
    private final DesktopFirstListenerManager$rootTaskDisplayAreaListener$1 rootTaskDisplayAreaListener = new RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener() { // from class: com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager$rootTaskDisplayAreaListener$1
        @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
        public void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo) {
            int i = displayAreaInfo.displayId;
            boolean zIsDisplayDesktopFirst = DesktopFirstUtilsKt.isDisplayDesktopFirst(this.this$0.rootTaskDisplayAreaOrganizer, i);
            this.this$0.notifiedIsDesktopFirstByDisplayId.put(Integer.valueOf(i), Boolean.valueOf(zIsDisplayDesktopFirst));
            Iterator it = this.this$0.listeners.iterator();
            while (it.hasNext()) {
                ((DesktopFirstListener) it.next()).onStateChanged(i, zIsDisplayDesktopFirst);
            }
        }

        @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
        public void onDisplayAreaInfoChanged(DisplayAreaInfo displayAreaInfo) {
            int i = displayAreaInfo.displayId;
            boolean zIsDisplayDesktopFirst = DesktopFirstUtilsKt.isDisplayDesktopFirst(this.this$0.rootTaskDisplayAreaOrganizer, i);
            if (Intrinsics.areEqual(this.this$0.notifiedIsDesktopFirstByDisplayId.get(Integer.valueOf(i)), Boolean.valueOf(zIsDisplayDesktopFirst))) {
                return;
            }
            Iterator it = this.this$0.listeners.iterator();
            while (it.hasNext()) {
                ((DesktopFirstListener) it.next()).onStateChanged(i, zIsDisplayDesktopFirst);
            }
            this.this$0.notifiedIsDesktopFirstByDisplayId.put(Integer.valueOf(i), Boolean.valueOf(zIsDisplayDesktopFirst));
        }

        @Override // com.android.wm.shell.RootTaskDisplayAreaOrganizer.RootTaskDisplayAreaListener
        public void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
            this.this$0.notifiedIsDesktopFirstByDisplayId.remove(Integer.valueOf(displayAreaInfo.displayId));
        }
    };

    /* JADX WARN: Type inference failed for: r2v3, types: [com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager$rootTaskDisplayAreaListener$1] */
    public DesktopFirstListenerManager(ShellInit shellInit, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController) {
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.displayController = displayController;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopFirstListenerManager.this.onInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.displayController.addDisplayWindowListener(this);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayAdded(int i) {
        this.rootTaskDisplayAreaOrganizer.registerListener(i, this.rootTaskDisplayAreaListener);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayRemoved(int i) {
        this.rootTaskDisplayAreaOrganizer.unregisterListener(i, this.rootTaskDisplayAreaListener);
    }

    public final void registerListener(DesktopFirstListener desktopFirstListener) {
        if (this.listeners.add(desktopFirstListener)) {
            for (int i : this.rootTaskDisplayAreaOrganizer.getDisplayIds()) {
                desktopFirstListener.onStateChanged(i, DesktopFirstUtilsKt.isDisplayDesktopFirst(this.rootTaskDisplayAreaOrganizer, i));
            }
        }
    }

    public final void unregisterListener(DesktopFirstListener desktopFirstListener) {
        this.listeners.remove(desktopFirstListener);
    }
}
