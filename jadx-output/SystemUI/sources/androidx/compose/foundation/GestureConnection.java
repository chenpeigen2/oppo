package androidx.compose.foundation;

import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputChange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface GestureConnection {
    default boolean isInterested(IndirectPointerInputChange indirectPointerInputChange) {
        return false;
    }

    default boolean isInterested(PointerInputChange pointerInputChange) {
        return false;
    }
}
