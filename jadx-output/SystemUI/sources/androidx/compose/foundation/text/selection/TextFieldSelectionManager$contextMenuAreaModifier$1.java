package androidx.compose.foundation.text.selection;

import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TextFieldSelectionManager$contextMenuAreaModifier$1 extends SuspendLambda implements Function2 {
    /* synthetic */ long J$0;
    int label;
    final /* synthetic */ TextFieldSelectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionManager$contextMenuAreaModifier$1(TextFieldSelectionManager textFieldSelectionManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = textFieldSelectionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFieldSelectionManager$contextMenuAreaModifier$1 textFieldSelectionManager$contextMenuAreaModifier$1 = new TextFieldSelectionManager$contextMenuAreaModifier$1(this.this$0, continuation);
        textFieldSelectionManager$contextMenuAreaModifier$1.J$0 = ((Offset) obj).packedValue;
        return textFieldSelectionManager$contextMenuAreaModifier$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFieldSelectionManager$contextMenuAreaModifier$1) create(Offset.m2828boximpl(((Offset) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r6.mo966onShowContextMenu_2OEclM(r7, r8, r10, r12) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5f
        L12:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            r12 = 0
            return r12
        L19:
            long r3 = r12.J$0
            kotlin.ResultKt.throwOnFailure(r13)
            goto L32
        L1f:
            kotlin.ResultKt.throwOnFailure(r13)
            long r4 = r12.J$0
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r13 = r12.this$0
            r12.J$0 = r4
            r12.label = r3
            java.lang.Object r13 = r13.updateClipboardEntry$foundation(r12)
            if (r13 != r0) goto L31
            goto L5e
        L31:
            r3 = r4
        L32:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r13 = r12.this$0
            kotlin.Pair r13 = androidx.compose.foundation.text.selection.TextFieldSelectionManager.access$getContextTextAndSelection(r13)
            if (r13 == 0) goto L5f
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r1 = r12.this$0
            java.lang.Object r5 = r13.component1()
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r13 = r13.component2()
            androidx.compose.ui.text.TextRange r13 = (androidx.compose.ui.text.TextRange) r13
            long r8 = r13.packedValue
            androidx.compose.foundation.text.selection.PlatformSelectionBehaviors r6 = r1.getPlatformSelectionBehaviors$foundation()
            if (r6 == 0) goto L5f
            androidx.compose.ui.geometry.Offset r10 = androidx.compose.ui.geometry.Offset.m2828boximpl(r3)
            r12.label = r2
            r11 = r12
            java.lang.Object r12 = r6.mo966onShowContextMenu_2OEclM(r7, r8, r10, r11)
            if (r12 != r0) goto L5f
        L5e:
            return r0
        L5f:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
