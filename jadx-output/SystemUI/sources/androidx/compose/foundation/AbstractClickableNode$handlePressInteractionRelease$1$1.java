package androidx.compose.foundation;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class AbstractClickableNode$handlePressInteractionRelease$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableInteractionSource $interactionSource;
    final /* synthetic */ Job $job;
    final /* synthetic */ long $offset;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractClickableNode$handlePressInteractionRelease$1$1(Job job, long j, MutableInteractionSource mutableInteractionSource, Continuation continuation) {
        super(2, continuation);
        this.$job = job;
        this.$offset = j;
        this.$interactionSource = mutableInteractionSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AbstractClickableNode$handlePressInteractionRelease$1$1(this.$job, this.$offset, this.$interactionSource, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AbstractClickableNode$handlePressInteractionRelease$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (((androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r7).emit(r1, r6) != r0) goto L21;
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
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L28
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r7)
            goto L61
        L15:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L1c:
            java.lang.Object r1 = r6.L$0
            androidx.compose.foundation.interaction.PressInteraction$Release r1 = (androidx.compose.foundation.interaction.PressInteraction.Release) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L51
        L24:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L36
        L28:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.Job r7 = r6.$job
            r6.label = r4
            java.lang.Object r7 = r7.join(r6)
            if (r7 != r0) goto L36
            goto L60
        L36:
            androidx.compose.foundation.interaction.PressInteraction$Press r7 = new androidx.compose.foundation.interaction.PressInteraction$Press
            long r4 = r6.$offset
            r7.<init>(r4)
            androidx.compose.foundation.interaction.PressInteraction$Release r1 = new androidx.compose.foundation.interaction.PressInteraction$Release
            r1.<init>(r7)
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = r6.$interactionSource
            r6.L$0 = r1
            r6.label = r3
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r4 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r4
            java.lang.Object r7 = r4.emit(r7, r6)
            if (r7 != r0) goto L51
            goto L60
        L51:
            androidx.compose.foundation.interaction.MutableInteractionSource r7 = r6.$interactionSource
            r3 = 0
            r6.L$0 = r3
            r6.label = r2
            androidx.compose.foundation.interaction.MutableInteractionSourceImpl r7 = (androidx.compose.foundation.interaction.MutableInteractionSourceImpl) r7
            java.lang.Object r6 = r7.emit(r1, r6)
            if (r6 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractClickableNode$handlePressInteractionRelease$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
