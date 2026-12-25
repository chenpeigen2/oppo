package androidx.compose.foundation.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicSecureTextFieldKt$DisableCutCopy$copyDisabledToolbar$1$1 implements TextToolbar {
    public /* synthetic */ TextToolbar $$delegate_0;
    public /* synthetic */ TextToolbar $currentToolbar;

    @Override // androidx.compose.ui.platform.TextToolbar
    public TextToolbarStatus getStatus() {
        return this.$$delegate_0.getStatus();
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public final void showMenu(Rect rect, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05) {
        this.$currentToolbar.showMenu(rect, null, function02, null, function04, function05);
    }

    @Override // androidx.compose.ui.platform.TextToolbar
    public final void showMenu(Rect rect, Function0 function0, Function0 function02, Function0 function03, Function0 function04) {
        this.$$delegate_0.showMenu(rect, function0, function02, function03, function04);
    }
}
