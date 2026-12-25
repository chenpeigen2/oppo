package com.android.compose.animation.scene;

import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface SwipeSource {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Resolved {
        boolean equals(Object obj);

        int hashCode();
    }

    boolean equals(Object obj);

    int hashCode();

    Resolved resolve(LayoutDirection layoutDirection);
}
