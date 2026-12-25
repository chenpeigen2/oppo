package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.LazyWindowInfo;
import androidx.compose.ui.platform.WindowInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldCoreModifierNode$startCursorJob$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TextFieldCoreModifierNode f$0;
    public /* synthetic */ Ref$IntRef f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextFieldCoreModifierNode textFieldCoreModifierNode = this.f$0;
        Ref$IntRef ref$IntRef = this.f$1;
        textFieldCoreModifierNode.textFieldState.getVisualText();
        int i = (textFieldCoreModifierNode.isAttached && ((LazyWindowInfo) ((WindowInfo) CompositionLocalConsumerModifierNodeKt.currentValueOf(textFieldCoreModifierNode, CompositionLocalsKt.getLocalWindowInfo()))).isWindowFocused()) ? 1 : 2;
        int i2 = ref$IntRef.element;
        int i3 = i * i2;
        ref$IntRef.element = i2 * (-1);
        return Integer.valueOf(i3);
    }
}
