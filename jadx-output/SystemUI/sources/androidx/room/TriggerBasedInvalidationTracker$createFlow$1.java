package androidx.room;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class TriggerBasedInvalidationTracker$createFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $emitInitialState;
    final /* synthetic */ String[] $resolvedTableNames;
    final /* synthetic */ int[] $tableIds;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ TriggerBasedInvalidationTracker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, Continuation continuation) {
            super(2, continuation);
            this.this$0 = triggerBasedInvalidationTracker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = this.this$0;
                this.label = 1;
                if (triggerBasedInvalidationTracker.syncTriggers$room_runtime(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2, reason: invalid class name */
    /* loaded from: classes5.dex */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ Ref$ObjectRef $currentVersions;
        public /* synthetic */ boolean $emitInitialState;
        public /* synthetic */ String[] $resolvedTableNames;
        public /* synthetic */ int[] $tableIds;

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r1.emit(r13, r3) == r4) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0096, code lost:
        
            if (r1.emit(r13, r3) == r4) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
        
            return r4;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(int[] r14, kotlin.coroutines.Continuation r15) {
            /*
                r13 = this;
                java.lang.String[] r0 = r13.$resolvedTableNames
                kotlinx.coroutines.flow.FlowCollector r1 = r13.$$this$flow
                kotlin.jvm.internal.Ref$ObjectRef r2 = r13.$currentVersions
                boolean r3 = r15 instanceof androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1
                if (r3 == 0) goto L19
                r3 = r15
                androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 r3 = (androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1) r3
                int r4 = r3.label
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r6 = r4 & r5
                if (r6 == 0) goto L19
                int r4 = r4 - r5
                r3.label = r4
                goto L1e
            L19:
                androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 r3 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1
                r3.<init>(r13, r15)
            L1e:
                java.lang.Object r15 = r3.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r5 = r3.label
                r6 = 0
                r7 = 2
                r8 = 1
                if (r5 == 0) goto L3f
                if (r5 == r8) goto L36
                if (r5 != r7) goto L30
                goto L36
            L30:
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r13)
                return r6
            L36:
                java.lang.Object r13 = r3.L$0
                r14 = r13
                int[] r14 = (int[]) r14
                kotlin.ResultKt.throwOnFailure(r15)
                goto L99
            L3f:
                kotlin.ResultKt.throwOnFailure(r15)
                T r15 = r2.element
                if (r15 != 0) goto L59
                boolean r13 = r13.$emitInitialState
                if (r13 == 0) goto L99
                java.util.Set r13 = kotlin.collections.ArraysKt___ArraysKt.toSet(r0)
                r3.L$0 = r14
                r3.label = r8
                java.lang.Object r13 = r1.emit(r13, r3)
                if (r13 != r4) goto L99
                goto L98
            L59:
                int[] r13 = r13.$tableIds
                java.util.ArrayList r15 = new java.util.ArrayList
                r15.<init>()
                int r5 = r0.length
                r8 = 0
                r9 = r8
            L63:
                if (r8 >= r5) goto L84
                r10 = r0[r8]
                int r11 = r9 + 1
                T r12 = r2.element
                if (r12 == 0) goto L7e
                int[] r12 = (int[]) r12
                r9 = r13[r9]
                r12 = r12[r9]
                r9 = r14[r9]
                if (r12 == r9) goto L7a
                r15.add(r10)
            L7a:
                int r8 = r8 + 1
                r9 = r11
                goto L63
            L7e:
                java.lang.String r13 = "Required value was null."
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r13)
                return r6
            L84:
                boolean r13 = r15.isEmpty()
                if (r13 != 0) goto L99
                java.util.Set r13 = kotlin.collections.CollectionsKt___CollectionsKt.toSet(r15)
                r3.L$0 = r14
                r3.label = r7
                java.lang.Object r13 = r1.emit(r13, r3)
                if (r13 != r4) goto L99
            L98:
                return r4
            L99:
                r2.element = r14
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$createFlow$1.AnonymousClass2.emit(int[], kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$createFlow$1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, int[] iArr, boolean z, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.this$0 = triggerBasedInvalidationTracker;
        this.$tableIds = iArr;
        this.$emitInitialState = z;
        this.$resolvedTableNames = strArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TriggerBasedInvalidationTracker$createFlow$1 triggerBasedInvalidationTracker$createFlow$1 = new TriggerBasedInvalidationTracker$createFlow$1(this.this$0, this.$tableIds, this.$emitInitialState, this.$resolvedTableNames, continuation);
        triggerBasedInvalidationTracker$createFlow$1.L$0 = obj;
        return triggerBasedInvalidationTracker$createFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TriggerBasedInvalidationTracker$createFlow$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext((kotlin.coroutines.CoroutineContext) r11, r5, r10) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009a, code lost:
    
        if (r4.collect(r5, r10) != r0) goto L28;
     */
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
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L30
            if (r1 == r5) goto L28
            if (r1 == r4) goto L20
            if (r1 == r3) goto L18
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            return r2
        L18:
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L1d
            goto L9d
        L1d:
            r11 = move-exception
            goto La3
        L20:
            java.lang.Object r1 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6e
        L28:
            java.lang.Object r1 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L5a
        L30:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
            androidx.room.TriggerBasedInvalidationTracker r1 = r10.this$0
            androidx.room.ObservedTableStates r1 = androidx.room.TriggerBasedInvalidationTracker.access$getObservedTableStates$p(r1)
            int[] r6 = r10.$tableIds
            boolean r1 = r1.onObserverAdded$room_runtime(r6)
            if (r1 == 0) goto L6f
            androidx.room.TriggerBasedInvalidationTracker r1 = r10.this$0
            androidx.room.RoomDatabase r1 = androidx.room.TriggerBasedInvalidationTracker.access$getDatabase$p(r1)
            r10.L$0 = r11
            r10.label = r5
            r5 = 0
            java.lang.Object r1 = androidx.room.util.DBUtil.getCoroutineContext(r1, r5, r10)
            if (r1 != r0) goto L57
            goto L9c
        L57:
            r9 = r1
            r1 = r11
            r11 = r9
        L5a:
            kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1 r5 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1
            androidx.room.TriggerBasedInvalidationTracker r6 = r10.this$0
            r5.<init>(r6, r2)
            r10.L$0 = r1
            r10.label = r4
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r11, r5, r10)
            if (r11 != r0) goto L6e
            goto L9c
        L6e:
            r11 = r1
        L6f:
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L1d
            r1.<init>()     // Catch: java.lang.Throwable -> L1d
            androidx.room.TriggerBasedInvalidationTracker r4 = r10.this$0     // Catch: java.lang.Throwable -> L1d
            androidx.room.ObservedTableVersions r4 = androidx.room.TriggerBasedInvalidationTracker.access$getObservedTableVersions$p(r4)     // Catch: java.lang.Throwable -> L1d
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2 r5 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2     // Catch: java.lang.Throwable -> L1d
            boolean r6 = r10.$emitInitialState     // Catch: java.lang.Throwable -> L1d
            java.lang.String[] r7 = r10.$resolvedTableNames     // Catch: java.lang.Throwable -> L1d
            int[] r8 = r10.$tableIds     // Catch: java.lang.Throwable -> L1d
            r5.<init>()     // Catch: java.lang.Throwable -> L1d
            r5.$currentVersions = r1     // Catch: java.lang.Throwable -> L1d
            r5.$emitInitialState = r6     // Catch: java.lang.Throwable -> L1d
            r5.$$this$flow = r11     // Catch: java.lang.Throwable -> L1d
            r5.$resolvedTableNames = r7     // Catch: java.lang.Throwable -> L1d
            r5.$tableIds = r8     // Catch: java.lang.Throwable -> L1d
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L1d
            r10.L$0 = r2     // Catch: java.lang.Throwable -> L1d
            r10.label = r3     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r11 = r4.collect(r5, r10)     // Catch: java.lang.Throwable -> L1d
            if (r11 != r0) goto L9d
        L9c:
            return r0
        L9d:
            kotlin.KotlinNothingValueException r11 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L1d
            r11.<init>()     // Catch: java.lang.Throwable -> L1d
            throw r11     // Catch: java.lang.Throwable -> L1d
        La3:
            androidx.room.TriggerBasedInvalidationTracker r0 = r10.this$0
            androidx.room.ObservedTableStates r0 = androidx.room.TriggerBasedInvalidationTracker.access$getObservedTableStates$p(r0)
            int[] r10 = r10.$tableIds
            r0.onObserverRemoved$room_runtime(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$createFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
