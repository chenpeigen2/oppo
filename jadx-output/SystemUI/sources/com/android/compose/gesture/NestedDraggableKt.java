package com.android.compose.gesture;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollKt;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class NestedDraggableKt {
    public static final Modifier nestedDraggable(Modifier modifier, NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2) {
        if (overscrollEffect != null) {
            modifier = modifier.then(OverscrollKt.overscroll(Modifier.Companion, overscrollEffect));
        }
        return modifier.then(new NestedDraggableElement(nestedDraggable, orientation, overscrollEffect, z, z2));
    }

    public static /* synthetic */ Modifier nestedDraggable$default(Modifier modifier, NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, int i) {
        if ((i & 4) != 0) {
            overscrollEffect = null;
        }
        return nestedDraggable(modifier, nestedDraggable, orientation, overscrollEffect, z, true);
    }
}
