package androidx.compose.foundation.text.input.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ TextFieldCoreModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1(TextFieldCoreModifierNode textFieldCoreModifierNode, Continuation continuation) {
        super(1, continuation);
        this.this$0 = textFieldCoreModifierNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0061, code lost:
    
        if (r7.mo967onShowSelectionToolbarSbBc2M(r1, r4, r6) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r7)
            goto L64
        L12:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L19:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L2f
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r7 = r6.this$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r7 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.access$getTextFieldSelectionState$p(r7)
            r6.label = r3
            java.lang.Object r7 = r7.updateClipboardEntry(r6)
            if (r7 != r0) goto L2f
            goto L63
        L2f:
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r7 = r6.this$0
            androidx.compose.foundation.text.selection.PlatformSelectionBehaviors r7 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.access$getPlatformSelectionBehaviors$p(r7)
            if (r7 == 0) goto L64
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r1 = r6.this$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.access$getTextFieldSelectionState$p(r1)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r1.getTextFieldState$foundation()
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r1.getVisualText()
            java.lang.CharSequence r1 = r1.getText()
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r4 = r6.this$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r4 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.access$getTextFieldSelectionState$p(r4)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4 = r4.getTextFieldState$foundation()
            androidx.compose.foundation.text.input.TextFieldCharSequence r4 = r4.getVisualText()
            long r4 = r4.m813getSelectiond9O1mEE()
            r6.label = r2
            java.lang.Object r7 = r7.mo967onShowSelectionToolbarSbBc2M(r1, r4, r6)
            if (r7 != r0) goto L64
        L63:
            return r0
        L64:
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r6 = r6.this$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r6 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.access$getTextFieldSelectionState$p(r6)
            r6.setTextToolbarShown$foundation(r3)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
