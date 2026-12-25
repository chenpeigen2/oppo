package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class ScenarioDialogViewBinder$HomeScenarioHeader$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $currentTip$delegate;
    final /* synthetic */ SnapshotStateList $localTipsQueue;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$2$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$2$1$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ SnapshotStateList $localTipsQueue;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$2$1$3$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
                anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(z);
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(SnapshotStateList snapshotStateList, Continuation continuation) {
            super(2, continuation);
            this.$localTipsQueue = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.$localTipsQueue, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            SnapshotStateList snapshotStateList = this.$localTipsQueue;
            ScenarioDialogViewBinder$HomeScenarioHeader$2$1$$ExternalSyntheticLambda0 scenarioDialogViewBinder$HomeScenarioHeader$2$1$$ExternalSyntheticLambda0 = new ScenarioDialogViewBinder$HomeScenarioHeader$2$1$$ExternalSyntheticLambda0(1);
            scenarioDialogViewBinder$HomeScenarioHeader$2$1$$ExternalSyntheticLambda0.f$0 = snapshotStateList;
            VarHandle.storeStoreFence();
            Flow flowSnapshotFlow = SnapshotStateKt.snapshotFlow(scenarioDialogViewBinder$HomeScenarioHeader$2$1$$ExternalSyntheticLambda0);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
            this.label = 1;
            Object objFirst = FlowKt.first(flowSnapshotFlow, anonymousClass2, this);
            return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScenarioDialogViewBinder$HomeScenarioHeader$2$1(SnapshotStateList snapshotStateList, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$localTipsQueue = snapshotStateList;
        this.$currentTip$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScenarioDialogViewBinder$HomeScenarioHeader$2$1(this.$localTipsQueue, this.$currentTip$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScenarioDialogViewBinder$HomeScenarioHeader$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (r10 == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0061, code lost:
    
        if (r10 == r0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0085 -> B:13:0x0025). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0088 -> B:13:0x0025). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 3
            r4 = 1
            r5 = 0
            r6 = 2
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 == r6) goto L1a
            if (r1 != r3) goto L14
            goto L22
        L14:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            return r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L64
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L4f
        L22:
            kotlin.ResultKt.throwOnFailure(r10)
        L25:
            androidx.compose.runtime.MutableState r10 = r9.$currentTip$delegate
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder r1 = com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.INSTANCE
            java.lang.Object r10 = r10.getValue()
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L52
            androidx.compose.runtime.snapshots.SnapshotStateList r10 = r9.$localTipsQueue
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$2$1$$ExternalSyntheticLambda0 r1 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$2$1$$ExternalSyntheticLambda0
            r1.<init>(r2)
            r1.f$0 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.flow.Flow r10 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r1)
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$2$1$2 r1 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$2$1$2
            r1.<init>(r6, r5)
            r9.label = r4
            java.lang.Object r10 = kotlinx.coroutines.flow.FlowKt.first(r10, r1, r9)
            if (r10 != r0) goto L4f
            goto L87
        L4f:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            goto L66
        L52:
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$2$1$3 r10 = new com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$2$1$3
            androidx.compose.runtime.snapshots.SnapshotStateList r1 = r9.$localTipsQueue
            r10.<init>(r1, r5)
            r9.label = r6
            r7 = 1100(0x44c, double:5.435E-321)
            java.lang.Object r10 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r7, r10, r9)
            if (r10 != r0) goto L64
            goto L87
        L64:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
        L66:
            androidx.compose.runtime.snapshots.SnapshotStateList r10 = r9.$localTipsQueue
            boolean r10 = r10.isEmpty()
            androidx.compose.runtime.MutableState r1 = r9.$currentTip$delegate
            if (r10 != 0) goto L88
            androidx.compose.runtime.snapshots.SnapshotStateList r10 = r9.$localTipsQueue
            java.lang.Object r10 = r10.remove(r2)
            java.lang.String r10 = (java.lang.String) r10
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder r7 = com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.INSTANCE
            r1.setValue(r10)
            r9.label = r3
            r7 = 400(0x190, double:1.976E-321)
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r7, r9)
            if (r10 != r0) goto L25
        L87:
            return r0
        L88:
            com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder r10 = com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.INSTANCE
            r1.setValue(r5)
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder$HomeScenarioHeader$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
