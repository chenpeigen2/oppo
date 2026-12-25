package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InputTransformationByValue implements InputTransformation {
    private final Function2 transformation;

    public InputTransformationByValue(Function2 function2) {
        this.transformation = function2;
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public /* bridge */ /* synthetic */ void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        super.applySemantics(semanticsPropertyReceiver);
    }

    public final Function2 component1() {
        return this.transformation;
    }

    public final InputTransformationByValue copy(Function2 function2) {
        return new InputTransformationByValue(function2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InputTransformationByValue) && Intrinsics.areEqual(this.transformation, ((InputTransformationByValue) obj).transformation);
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public /* bridge */ /* synthetic */ KeyboardOptions getKeyboardOptions() {
        return super.getKeyboardOptions();
    }

    public final Function2 getTransformation() {
        return this.transformation;
    }

    public final int hashCode() {
        return this.transformation.hashCode();
    }

    public String toString() {
        return "InputTransformation.byValue(transformation=" + this.transformation + ')';
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void transformInput(TextFieldBuffer textFieldBuffer) {
        TextFieldCharSequence textFieldCharSequenceM804toTextFieldCharSequencewFTz33Y$foundation$default = TextFieldBuffer.m804toTextFieldCharSequencewFTz33Y$foundation$default(textFieldBuffer, 0L, null, null, 15);
        CharSequence charSequence = (CharSequence) this.transformation.invoke(textFieldBuffer.getOriginalValue$foundation(), textFieldCharSequenceM804toTextFieldCharSequencewFTz33Y$foundation$default);
        if (charSequence == textFieldCharSequenceM804toTextFieldCharSequencewFTz33Y$foundation$default) {
            return;
        }
        if (charSequence == textFieldBuffer.getOriginalValue$foundation()) {
            textFieldBuffer.revertAllChanges();
        } else {
            textFieldBuffer.setTextIfChanged$foundation(charSequence);
        }
    }
}
