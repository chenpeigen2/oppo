package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldScrollKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ TextFieldScrollerPosition f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextFieldScrollerPosition textFieldScrollerPosition = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        float offset = textFieldScrollerPosition.getOffset() + fFloatValue;
        if (offset > textFieldScrollerPosition.getMaximum()) {
            fFloatValue = textFieldScrollerPosition.getMaximum() - textFieldScrollerPosition.getOffset();
        } else if (offset < 0.0f) {
            fFloatValue = -textFieldScrollerPosition.getOffset();
        }
        textFieldScrollerPosition.setOffset(textFieldScrollerPosition.getOffset() + fFloatValue);
        return Float.valueOf(fFloatValue);
    }
}
