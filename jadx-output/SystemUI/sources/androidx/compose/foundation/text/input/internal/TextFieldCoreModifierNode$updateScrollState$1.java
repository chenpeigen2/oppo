package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.geometry.Rect;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TextFieldCoreModifierNode$updateScrollState$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $currSelection;
    final /* synthetic */ float $offsetDifference;
    final /* synthetic */ Rect $rawCursorRect;
    final /* synthetic */ boolean $shouldBringIntoView;
    float F$0;
    int label;
    final /* synthetic */ TextFieldCoreModifierNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldCoreModifierNode$updateScrollState$1(float f, TextFieldCoreModifierNode textFieldCoreModifierNode, boolean z, long j, Rect rect, Continuation continuation) {
        super(2, continuation);
        this.$offsetDifference = f;
        this.this$0 = textFieldCoreModifierNode;
        this.$shouldBringIntoView = z;
        this.$currSelection = j;
        this.$rawCursorRect = rect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextFieldCoreModifierNode$updateScrollState$1(this.$offsetDifference, this.this$0, this.$shouldBringIntoView, this.$currSelection, this.$rawCursorRect, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFieldCoreModifierNode$updateScrollState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a7, code lost:
    
        if (((androidx.compose.foundation.relocation.BringIntoViewRequesterImpl) r1).bringIntoView(r8, r7) != r0) goto L38;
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L14
            kotlin.ResultKt.throwOnFailure(r8)
            goto Laa
        L14:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L1b:
            float r1 = r7.F$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L58
        L21:
            kotlin.ResultKt.throwOnFailure(r8)
            float r8 = r7.$offsetDifference
            float r1 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierKt.DefaultCursorThickness
            boolean r1 = java.lang.Float.isNaN(r8)
            if (r1 != 0) goto L3f
            boolean r1 = java.lang.Float.isInfinite(r8)
            if (r1 == 0) goto L35
            goto L3f
        L35:
            int r1 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r1 <= 0) goto L41
            double r5 = (double) r8
            double r5 = java.lang.Math.ceil(r5)
        L3e:
            float r8 = (float) r5
        L3f:
            r1 = r8
            goto L47
        L41:
            double r5 = (double) r8
            double r5 = java.lang.Math.floor(r5)
            goto L3e
        L47:
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r8 = r7.this$0
            androidx.compose.foundation.ScrollState r8 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.access$getScrollState$p(r8)
            r7.F$0 = r1
            r7.label = r4
            java.lang.Object r8 = androidx.compose.foundation.gestures.ScrollExtensionsKt.scrollBy(r8, r1, r7)
            if (r8 != r0) goto L58
            goto La9
        L58:
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            boolean r4 = r7.$shouldBringIntoView
            if (r4 == 0) goto Laa
            long r4 = r7.$currSelection
            boolean r4 = androidx.compose.ui.text.TextRange.m4215getCollapsedimpl(r4)
            if (r4 == 0) goto L93
            androidx.compose.ui.geometry.Rect r4 = r7.$rawCursorRect
            float r5 = r4.getRight()
            float r4 = r4.getLeft()
            float r5 = r5 - r4
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 > 0) goto L93
            float r1 = r1 - r8
            float r8 = java.lang.Math.abs(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 >= 0) goto L85
            goto L93
        L85:
            androidx.compose.ui.geometry.Rect r8 = r7.$rawCursorRect
            float r4 = r8.getRight()
            float r4 = r4 + r1
            r1 = 11
            androidx.compose.ui.geometry.Rect r8 = androidx.compose.ui.geometry.Rect.copy$default(r8, r2, r4, r2, r1)
            goto L95
        L93:
            androidx.compose.ui.geometry.Rect r8 = r7.$rawCursorRect
        L95:
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r1 = r7.this$0
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode.access$getTextLayoutState$p(r1)
            androidx.compose.foundation.relocation.BringIntoViewRequester r1 = r1.getBringIntoViewRequester()
            r7.label = r3
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl r1 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl) r1
            java.lang.Object r7 = r1.bringIntoView(r8, r7)
            if (r7 != r0) goto Laa
        La9:
            return r0
        Laa:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
