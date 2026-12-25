package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldMagnifierNodeImpl28$restartAnimationJob$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TextFieldMagnifierNodeImpl28 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28 = this.f$0;
        return (textFieldMagnifierNodeImpl28.visible || textFieldMagnifierNodeImpl28.textFieldSelectionState.getDirectDragGestureInitiator() == TextFieldSelectionState.InputType.Touch) ? Offset.m2828boximpl(TextFieldMagnifierKt.m899calculateSelectionMagnifierCenterAndroidhUlJWOE(textFieldMagnifierNodeImpl28.textFieldState, textFieldMagnifierNodeImpl28.textFieldSelectionState, textFieldMagnifierNodeImpl28.textLayoutState, textFieldMagnifierNodeImpl28.m901getMagnifierSizeYbymL2g())) : Offset.m2828boximpl(Offset.Companion.m2842getUnspecifiedF1C5BW0());
    }
}
