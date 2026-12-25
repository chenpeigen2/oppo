package androidx.compose.foundation.text.selection;

import androidx.compose.ui.text.TextRange;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SelectionManager$suggestSelectionForLongPressOrDoubleClick$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<TextRange> $selectionInSelectable;
    final /* synthetic */ Ref$LongRef $targetSelectableId;
    final /* synthetic */ Ref$ObjectRef<CharSequence> $textInSelectable;
    int label;
    final /* synthetic */ SelectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionManager$suggestSelectionForLongPressOrDoubleClick$2(SelectionManager selectionManager, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$LongRef ref$LongRef, Continuation continuation) {
        super(2, continuation);
        this.this$0 = selectionManager;
        this.$textInSelectable = ref$ObjectRef;
        this.$selectionInSelectable = ref$ObjectRef2;
        this.$targetSelectableId = ref$LongRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SelectionManager$suggestSelectionForLongPressOrDoubleClick$2(this.this$0, this.$textInSelectable, this.$selectionInSelectable, this.$targetSelectableId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SelectionManager$suggestSelectionForLongPressOrDoubleClick$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L16
            if (r1 != r3) goto L10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L38
        L10:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r2
        L16:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.foundation.text.selection.SelectionManager r11 = r10.this$0
            androidx.compose.foundation.text.selection.PlatformSelectionBehaviors r11 = r11.getPlatformSelectionBehaviors$foundation()
            if (r11 == 0) goto L3b
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.CharSequence> r1 = r10.$textInSelectable
            T r1 = r1.element
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.ui.text.TextRange> r4 = r10.$selectionInSelectable
            T r4 = r4.element
            androidx.compose.ui.text.TextRange r4 = (androidx.compose.ui.text.TextRange) r4
            long r4 = r4.packedValue
            r10.label = r3
            java.lang.Object r11 = r11.mo968suggestSelectionForLongPressOrDoubleClickpYaCww(r1, r4, r10)
            if (r11 != r0) goto L38
            return r0
        L38:
            androidx.compose.ui.text.TextRange r11 = (androidx.compose.ui.text.TextRange) r11
            goto L3c
        L3b:
            r11 = r2
        L3c:
            if (r11 == 0) goto Lc4
            long r0 = r11.packedValue
            kotlin.jvm.internal.Ref$ObjectRef<androidx.compose.ui.text.TextRange> r3 = r10.$selectionInSelectable
            T r3 = r3.element
            boolean r11 = r11.equals(r3)
            if (r11 != 0) goto Lc4
            androidx.compose.foundation.text.selection.SelectionManager r11 = r10.this$0
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r11 = androidx.compose.foundation.text.selection.SelectionManager.access$getSelectionRegistrar$p(r11)
            androidx.collection.LongObjectMap r11 = r11.getSelectableMap$foundation()
            kotlin.jvm.internal.Ref$LongRef r3 = r10.$targetSelectableId
            long r3 = r3.element
            java.lang.Object r11 = r11.get(r3)
            androidx.compose.foundation.text.selection.Selectable r11 = (androidx.compose.foundation.text.selection.Selectable) r11
            if (r11 == 0) goto Lc4
            androidx.compose.ui.text.AnnotatedString r3 = r11.getText()
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.CharSequence> r4 = r10.$textInSelectable
            T r4 = r4.element
            if (r3 != r4) goto Lc4
            androidx.compose.ui.text.TextLayoutResult r11 = r11.textLayoutResult()
            if (r11 != 0) goto L73
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L73:
            androidx.compose.foundation.text.selection.Selection r3 = new androidx.compose.foundation.text.selection.Selection
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r4 = new androidx.compose.foundation.text.selection.Selection$AnchorInfo
            r5 = 32
            long r6 = r0 >> r5
            int r6 = (int) r6
            androidx.compose.ui.text.style.ResolvedTextDirection r6 = androidx.compose.foundation.text.selection.SelectionHelpersKt.getTextDirectionForOffset(r11, r6)
            long r7 = r0 >> r5
            int r5 = (int) r7
            kotlin.jvm.internal.Ref$LongRef r7 = r10.$targetSelectableId
            long r7 = r7.element
            r4.<init>(r6, r5, r7)
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = new androidx.compose.foundation.text.selection.Selection$AnchorInfo
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r0 & r6
            int r8 = (int) r8
            androidx.compose.ui.text.style.ResolvedTextDirection r11 = androidx.compose.foundation.text.selection.SelectionHelpersKt.getTextDirectionForOffset(r11, r8)
            long r0 = r0 & r6
            int r0 = (int) r0
            kotlin.jvm.internal.Ref$LongRef r1 = r10.$targetSelectableId
            long r6 = r1.element
            r5.<init>(r11, r0, r6)
            r11 = 0
            r3.<init>(r4, r5, r11)
            androidx.compose.foundation.text.selection.SelectionManager r11 = r10.this$0
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r11 = androidx.compose.foundation.text.selection.SelectionManager.access$getSelectionRegistrar$p(r11)
            kotlin.jvm.internal.Ref$LongRef r0 = r10.$targetSelectableId
            long r0 = r0.element
            androidx.collection.MutableLongObjectMap r0 = androidx.collection.LongObjectMapKt.mutableLongObjectMapOf(r0, r3)
            r11.setSubselections(r0)
            androidx.compose.foundation.text.selection.SelectionManager r11 = r10.this$0
            kotlin.jvm.functions.Function1 r11 = r11.getOnSelectionChange()
            r11.invoke(r3)
            androidx.compose.foundation.text.selection.SelectionManager r10 = r10.this$0
            r10.setPreviousSelectionLayout$foundation(r2)
        Lc4:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionManager$suggestSelectionForLongPressOrDoubleClick$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
