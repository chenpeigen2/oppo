package androidx.compose.foundation.text;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda8 implements Function0 {
    public /* synthetic */ TextFieldValue f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextFieldValue textFieldValue = this.f$0;
        MutableState mutableState = this.f$1;
        if (!TextRange.m4214equalsimpl0(textFieldValue.m4363getSelectiond9O1mEE(), ((TextFieldValue) mutableState.getValue()).m4363getSelectiond9O1mEE()) || !Intrinsics.areEqual(textFieldValue.m4362getCompositionMzsxiRA(), ((TextFieldValue) mutableState.getValue()).m4362getCompositionMzsxiRA())) {
            mutableState.setValue(textFieldValue);
        }
        return Unit.INSTANCE;
    }
}
