package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class CommonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ TextFieldSelectionState $selectionState;
    /* synthetic */ long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1(TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
        super(2, continuation);
        this.$selectionState = textFieldSelectionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CommonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1 commonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1 = new CommonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1(this.$selectionState, continuation);
        commonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1.J$0 = ((Offset) obj).packedValue;
        return commonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1) create(Offset.m2828boximpl(((Offset) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        if (r5.mo966onShowContextMenu_2OEclM(r6, r7, r9, r11) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r12)
            goto L64
        L12:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L19:
            long r3 = r11.J$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L32
        L1f:
            kotlin.ResultKt.throwOnFailure(r12)
            long r4 = r11.J$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r12 = r11.$selectionState
            r11.J$0 = r4
            r11.label = r3
            java.lang.Object r12 = r12.updateClipboardEntry(r11)
            if (r12 != r0) goto L31
            goto L63
        L31:
            r3 = r4
        L32:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r12 = r11.$selectionState
            androidx.compose.foundation.text.selection.PlatformSelectionBehaviors r5 = r12.getPlatformSelectionBehaviors$foundation()
            if (r5 == 0) goto L64
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r12 = r11.$selectionState
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r12 = r12.getTextFieldState$foundation()
            androidx.compose.foundation.text.input.TextFieldCharSequence r12 = r12.getVisualText()
            java.lang.CharSequence r6 = r12.getText()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r12 = r11.$selectionState
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r12 = r12.getTextFieldState$foundation()
            androidx.compose.foundation.text.input.TextFieldCharSequence r12 = r12.getVisualText()
            long r7 = r12.m813getSelectiond9O1mEE()
            androidx.compose.ui.geometry.Offset r9 = androidx.compose.ui.geometry.Offset.m2828boximpl(r3)
            r11.label = r2
            r10 = r11
            java.lang.Object r11 = r5.mo966onShowContextMenu_2OEclM(r6, r7, r9, r10)
            if (r11 != r0) goto L64
        L63:
            return r0
        L64:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.CommonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
