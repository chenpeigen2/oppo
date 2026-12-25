package com.android.wm.shell.pinnedlayer.phone;

import android.graphics.Rect;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class PinnedLayerUtils {
    public static final PinnedLayerUtils INSTANCE = new PinnedLayerUtils();

    private PinnedLayerUtils() {
    }

    public static /* synthetic */ WindowContainerTransaction getLayerPinnedWct$default(PinnedLayerUtils pinnedLayerUtils, WindowContainerToken windowContainerToken, Rect rect, int i, Object obj) {
        if ((i & 2) != 0) {
            rect = null;
        }
        return pinnedLayerUtils.getLayerPinnedWct(windowContainerToken, rect);
    }

    public static /* synthetic */ WindowContainerTransaction getLayerUnpinnedWct$default(PinnedLayerUtils pinnedLayerUtils, WindowContainerToken windowContainerToken, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return pinnedLayerUtils.getLayerUnpinnedWct(windowContainerToken, z);
    }

    public final WindowContainerTransaction getLayerPinnedWct(WindowContainerToken windowContainerToken, Rect rect) {
        WindowContainerTransaction windowContainerTransactionReparent = new WindowContainerTransaction().setWindowingMode(windowContainerToken, 5).reparent(windowContainerToken, (WindowContainerToken) null, true);
        if (rect != null) {
            windowContainerTransactionReparent.setBounds(windowContainerToken, rect);
        }
        return windowContainerTransactionReparent.setAlwaysOnTop(windowContainerToken, true).setDisablePip(windowContainerToken, true);
    }

    public final WindowContainerTransaction getLayerUnpinnedWct(WindowContainerToken windowContainerToken, boolean z) {
        WindowContainerTransaction alwaysOnTop = new WindowContainerTransaction().setAlwaysOnTop(windowContainerToken, false);
        if (z) {
            alwaysOnTop.reorder(windowContainerToken, false);
            return alwaysOnTop;
        }
        alwaysOnTop.removeTask(windowContainerToken);
        return alwaysOnTop;
    }

    public final WindowContainerTransaction getRemovedFromLayerWct(WindowContainerToken windowContainerToken) {
        return new WindowContainerTransaction().setAlwaysOnTop(windowContainerToken, false).setDisablePip(windowContainerToken, false);
    }
}
