package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.InputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.collection.MutableVector;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultImeEditCommandScope implements ImeEditCommandScope {
    public int batchDepth;
    private TextFieldBuffer batchEditTextFieldBuffer;
    private final MutableVector editCommands = new MutableVector(new Function1[16], 0);
    private final TransformedTextFieldState transformedTextFieldState;

    public DefaultImeEditCommandScope(TransformedTextFieldState transformedTextFieldState) {
        this.transformedTextFieldState = transformedTextFieldState;
    }

    @Override // androidx.compose.foundation.text.input.internal.ImeEditCommandScope
    public void edit(Function1 function1) {
        this.batchDepth++;
        this.editCommands.add(function1);
        endBatchEdit();
    }

    public final boolean endBatchEdit() {
        int i = this.batchDepth - 1;
        this.batchDepth = i;
        if (i == 0 && this.editCommands.getSize() != 0) {
            TransformedTextFieldState transformedTextFieldState = this.transformedTextFieldState;
            TextFieldState textFieldState = transformedTextFieldState.textFieldState;
            InputTransformation inputTransformation = transformedTextFieldState.inputTransformation;
            TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.MergeIfPossible;
            textFieldState.getMainBuffer$foundation().getChangeTracker$foundation().clearChanges();
            TextFieldBuffer mainBuffer$foundation = textFieldState.getMainBuffer$foundation();
            if (!this.transformedTextFieldState.isTransformed()) {
                this.batchEditTextFieldBuffer = mainBuffer$foundation;
            }
            MutableVector mutableVector = this.editCommands;
            Object[] objArr = mutableVector.content;
            int size = mutableVector.getSize();
            for (int i2 = 0; i2 < size; i2++) {
                ((Function1) objArr[i2]).invoke(mainBuffer$foundation);
            }
            transformedTextFieldState.updateWedgeAffinity(mainBuffer$foundation);
            TextFieldState.access$commitEditAsUser(textFieldState, inputTransformation, false, textFieldEditUndoBehavior);
            textFieldState.setUserCommit(true);
            this.editCommands.clear();
        }
        return this.batchDepth > 0;
    }

    @Override // androidx.compose.foundation.text.input.internal.ImeEditCommandScope
    public int getTransformedLength() {
        TextFieldBuffer textFieldBuffer = this.batchEditTextFieldBuffer;
        return textFieldBuffer != null ? textFieldBuffer.getLength() : this.transformedTextFieldState.getVisualText().getLength();
    }

    @Override // androidx.compose.foundation.text.input.internal.ImeEditCommandScope
    /* renamed from: mapFromTransformed-GEjPoXI */
    public final long mo824mapFromTransformedGEjPoXI(long j) {
        return this.transformedTextFieldState.isTransformed() ? this.transformedTextFieldState.m885mapFromTransformedGEjPoXI(j) : j;
    }

    @Override // androidx.compose.foundation.text.input.internal.ImeEditCommandScope
    /* renamed from: mapToTransformed-GEjPoXI */
    public final long mo825mapToTransformedGEjPoXI(long j) {
        return this.transformedTextFieldState.isTransformed() ? this.transformedTextFieldState.m886mapToTransformedGEjPoXI(j) : j;
    }
}
