package androidx.compose.ui.platform;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class WindowInfoImpl implements WindowInfo {
    public static final Companion Companion = new Companion();
    private static final MutableState GlobalKeyboardModifiers;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MutableState getGlobalKeyboardModifiers$ui() {
            return WindowInfoImpl.GlobalKeyboardModifiers;
        }
    }

    static {
        PointerKeyboardModifiers pointerKeyboardModifiers = new PointerKeyboardModifiers();
        pointerKeyboardModifiers.packedValue = 0;
        VarHandle.storeStoreFence();
        GlobalKeyboardModifiers = SnapshotStateKt.mutableStateOf(pointerKeyboardModifiers, SnapshotStateKt.structuralEqualityPolicy());
    }
}
