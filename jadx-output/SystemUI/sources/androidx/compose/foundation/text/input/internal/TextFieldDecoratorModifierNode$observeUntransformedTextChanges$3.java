package androidx.compose.foundation.text.input.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldDecoratorModifierNode$observeUntransformedTextChanges$3 implements FlowCollector {
    public /* synthetic */ TextFieldDecoratorModifierNode this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        this.this$0.setAutofillHighlightOn(false);
        return Unit.INSTANCE;
    }
}
