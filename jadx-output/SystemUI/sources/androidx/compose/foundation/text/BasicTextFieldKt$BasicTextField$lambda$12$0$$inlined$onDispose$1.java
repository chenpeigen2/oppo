package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicTextFieldKt$BasicTextField$lambda$12$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ TextFieldSelectionState $textFieldSelectionState$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$textFieldSelectionState$inlined.dispose();
    }
}
