package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CoreTextFieldKt$previewKeyEventToDeselectOnBack$1 implements Function1 {
    public /* synthetic */ TextFieldSelectionManager $manager;
    public /* synthetic */ LegacyTextFieldState $state;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
        if (this.$state.getHandleState() == HandleState.Selection && KeyEventHelpers_androidKt.m696cancelsTextSelectionZmokQxo(keyEventM3704unboximpl)) {
            this.$manager.m1013deselect_kEHs6E$foundation(null);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
