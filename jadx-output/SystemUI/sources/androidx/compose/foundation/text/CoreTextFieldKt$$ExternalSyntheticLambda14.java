package androidx.compose.foundation.text;

import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ LegacyTextFieldState f$0;
    public /* synthetic */ TextFieldValue f$1;
    public /* synthetic */ OffsetMapping f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LegacyTextFieldState legacyTextFieldState = this.f$0;
        TextFieldValue textFieldValue = this.f$1;
        OffsetMapping offsetMapping = this.f$2;
        DrawScope drawScope = (DrawScope) obj;
        TextLayoutResultProxy layoutResult = legacyTextFieldState.getLayoutResult();
        if (layoutResult != null) {
            TextFieldDelegate.Companion.m769drawQ1vqE60$foundation(((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getCanvas(), textFieldValue, legacyTextFieldState.m745getSelectionPreviewHighlightRanged9O1mEE(), legacyTextFieldState.m742getDeletionPreviewHighlightRanged9O1mEE(), offsetMapping, layoutResult.getValue(), legacyTextFieldState.getHighlightPaint(), legacyTextFieldState.m744getSelectionBackgroundColor0d7_KjU());
        }
        return Unit.INSTANCE;
    }
}
