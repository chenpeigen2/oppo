package com.android.wm.shell.pinnedlayer.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PinnedLayerControllerExtensionsKt {
    public static final boolean isNotPinned(PinnedLayerController pinnedLayerController, int i) {
        return !pinnedLayerController.isPinned(i);
    }
}
