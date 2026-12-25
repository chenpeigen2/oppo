package androidx.room;

import androidx.room.ObservedTableStates;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Transactor $connection;
    final /* synthetic */ ObservedTableStates.ObserveOp[] $tablesToSync;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(ObservedTableStates.ObserveOp[] observeOpArr, TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, Transactor transactor, Continuation continuation) {
        super(2, continuation);
        this.$tablesToSync = observeOpArr;
        this.this$0 = triggerBasedInvalidationTracker;
        this.$connection = transactor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(this.$tablesToSync, this.this$0, this.$connection, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1) create((TransactionScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        if (androidx.room.TriggerBasedInvalidationTracker.access$startTrackingTable(r8, r12, r7, r11) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        r7 = r12;
        r6 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:26:0x007f). Please report as a decompilation issue!!! */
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2b
            if (r1 == r4) goto Lf
            if (r1 != r3) goto L25
        Lf:
            int r1 = r11.I$2
            int r5 = r11.I$1
            int r6 = r11.I$0
            java.lang.Object r7 = r11.L$2
            androidx.room.Transactor r7 = (androidx.room.Transactor) r7
            java.lang.Object r8 = r11.L$1
            androidx.room.TriggerBasedInvalidationTracker r8 = (androidx.room.TriggerBasedInvalidationTracker) r8
            java.lang.Object r9 = r11.L$0
            androidx.room.ObservedTableStates$ObserveOp[] r9 = (androidx.room.ObservedTableStates.ObserveOp[]) r9
            kotlin.ResultKt.throwOnFailure(r12)
            goto L62
        L25:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r2
        L2b:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.room.ObservedTableStates$ObserveOp[] r12 = r11.$tablesToSync
            androidx.room.TriggerBasedInvalidationTracker r1 = r11.this$0
            androidx.room.Transactor r5 = r11.$connection
            int r6 = r12.length
            r7 = 0
            r9 = r12
            r8 = r1
            r12 = r5
            r1 = r6
            r5 = r7
        L3b:
            if (r5 >= r1) goto L81
            r6 = r9[r5]
            int r10 = r7 + 1
            int r6 = r6.ordinal()
            if (r6 == 0) goto L7e
            if (r6 == r4) goto L69
            if (r6 != r3) goto L65
            r11.L$0 = r9
            r11.L$1 = r8
            r11.L$2 = r12
            r11.I$0 = r10
            r11.I$1 = r5
            r11.I$2 = r1
            r11.label = r3
            java.lang.Object r6 = androidx.room.TriggerBasedInvalidationTracker.access$stopTrackingTable(r8, r12, r7, r11)
            if (r6 != r0) goto L60
            goto L7d
        L60:
            r7 = r12
            r6 = r10
        L62:
            r12 = r7
            r7 = r6
            goto L7f
        L65:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r2
        L69:
            r11.L$0 = r9
            r11.L$1 = r8
            r11.L$2 = r12
            r11.I$0 = r10
            r11.I$1 = r5
            r11.I$2 = r1
            r11.label = r4
            java.lang.Object r6 = androidx.room.TriggerBasedInvalidationTracker.access$startTrackingTable(r8, r12, r7, r11)
            if (r6 != r0) goto L60
        L7d:
            return r0
        L7e:
            r7 = r10
        L7f:
            int r5 = r5 + r4
            goto L3b
        L81:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
