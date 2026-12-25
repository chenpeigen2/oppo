package androidx.compose.foundation.text;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda9 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        MutableState mutableState = this.f$1;
        MutableState mutableState2 = this.f$2;
        TextFieldValue textFieldValue = (TextFieldValue) obj;
        mutableState.setValue(textFieldValue);
        boolean zAreEqual = Intrinsics.areEqual((String) mutableState2.getValue(), textFieldValue.getText());
        mutableState2.setValue(textFieldValue.getText());
        if (!zAreEqual) {
            function1.invoke(textFieldValue.getText());
        }
        return Unit.INSTANCE;
    }
}
