package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TextFieldSelectionManager$contextMenuAreaModifier$2 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ TextFieldSelectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionManager$contextMenuAreaModifier$2(TextFieldSelectionManager textFieldSelectionManager, Continuation continuation) {
        super(1, continuation);
        this.this$0 = textFieldSelectionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new TextFieldSelectionManager$contextMenuAreaModifier$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((TextFieldSelectionManager$contextMenuAreaModifier$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r8.mo967onShowSelectionToolbarSbBc2M(r4, r5, r7) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r8)
            goto L52
        L12:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L19:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L2b
        L1d:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r8 = r7.this$0
            r7.label = r3
            java.lang.Object r8 = r8.updateClipboardEntry$foundation(r7)
            if (r8 != r0) goto L2b
            goto L51
        L2b:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r8 = r7.this$0
            kotlin.Pair r8 = androidx.compose.foundation.text.selection.TextFieldSelectionManager.access$getContextTextAndSelection(r8)
            if (r8 == 0) goto L52
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r1 = r7.this$0
            java.lang.Object r4 = r8.component1()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r8 = r8.component2()
            androidx.compose.ui.text.TextRange r8 = (androidx.compose.ui.text.TextRange) r8
            long r5 = r8.packedValue
            androidx.compose.foundation.text.selection.PlatformSelectionBehaviors r8 = r1.getPlatformSelectionBehaviors$foundation()
            if (r8 == 0) goto L52
            r7.label = r2
            java.lang.Object r8 = r8.mo967onShowSelectionToolbarSbBc2M(r4, r5, r7)
            if (r8 != r0) goto L52
        L51:
            return r0
        L52:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r7 = r7.this$0
            r7.setTextToolbarShownViaProvider$foundation(r3)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
