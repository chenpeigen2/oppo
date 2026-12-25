package androidx.compose.foundation.text;

import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIcon_androidKt;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextPointerIcon_androidKt {
    private static final PointerIcon handwritingPointerIcon = PointerIcon_androidKt.PointerIcon(Transitions.TRANSIT_END_RECENTS_TRANSITION);

    public static final PointerIcon getHandwritingPointerIcon() {
        return handwritingPointerIcon;
    }
}
