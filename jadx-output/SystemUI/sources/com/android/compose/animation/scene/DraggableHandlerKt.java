package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.input.pointer.PointerType;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.SwipeDirection;
import com.android.compose.animation.scene.SwipeSource;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DraggableHandlerKt {
    /* renamed from: access$resolveSwipe-DrK6AWw, reason: not valid java name */
    public static final Swipe.Resolved m4872access$resolveSwipeDrK6AWw(Orientation orientation, boolean z, SwipeSource.Resolved resolved, int i, PointerType pointerType) {
        SwipeDirection.Resolved resolved2;
        int iOrdinal = orientation.ordinal();
        if (iOrdinal == 0) {
            resolved2 = z ? SwipeDirection.Resolved.Up : SwipeDirection.Resolved.Down;
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            resolved2 = z ? SwipeDirection.Resolved.Left : SwipeDirection.Resolved.Right;
        }
        return new Swipe.Resolved(resolved2, i, resolved, pointerType);
    }
}
