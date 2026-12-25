package com.android.wm.shell.sysui;

import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DisplayImeChangeListener {
    default void onImeBoundsChanged(int i, Rect rect) {
    }

    default void onImeVisibilityChanged(int i, boolean z) {
    }
}
