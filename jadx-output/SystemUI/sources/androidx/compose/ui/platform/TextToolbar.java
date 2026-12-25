package androidx.compose.ui.platform;

import androidx.compose.ui.geometry.Rect;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TextToolbar {
    TextToolbarStatus getStatus();

    void showMenu(Rect rect, Function0 function0, Function0 function02, Function0 function03, Function0 function04);

    default void showMenu(Rect rect, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05) {
        showMenu(rect, function0, function02, function03, function04);
    }
}
