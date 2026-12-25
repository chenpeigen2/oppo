package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.Network;
import com.android.systemui.kairos.internal.StateScopeImpl;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LocalNetwork implements KairosNetwork {
    private final Lazy deathSignalLazy;
    private final NameData nameData;
    private final Network network;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.LocalNetwork$activateSpec$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ NameTag $name;
        final /* synthetic */ Function1 $spec;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ LocalNetwork this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(NameTag nameTag, LocalNetwork localNetwork, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$name = nameTag;
            this.this$0 = localNetwork;
            this.$spec = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$name, this.this$0, this.$spec, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r10v6, types: [T, kotlinx.coroutines.DisposableHandle] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NameData fullNameTag;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NameData nameData = TaggingKt.toNameData(this.$name, "KairosNetwork.activateSpec");
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            if (!TaggingKt.TaggingEnabled) {
                fullNameTag = NameTaggingDisabled.INSTANCE;
            } else if (nameData instanceof NameTaggingDisabled) {
                fullNameTag = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
                LocalNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1 localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1 = new LocalNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1(0);
                FullNameTag fullNameTag2 = (FullNameTag) nameData;
                localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1.$this_mapName = fullNameTag2;
                VarHandle.storeStoreFence();
                fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) localNetwork$activateSpec$2$invokeSuspend$$inlined$mapName$1), fullNameTag2.getOperatorName());
            }
            CoalescingMutableEvents coalescingMutableEventsConflatedMutableEvents = EventsKt.ConflatedMutableEvents(fullNameTag);
            Job job = JobKt.getJob(coroutineScope.getCoroutineContext());
            LocalNetwork$activateSpec$2$$ExternalSyntheticLambda0 localNetwork$activateSpec$2$$ExternalSyntheticLambda0 = new LocalNetwork$activateSpec$2$$ExternalSyntheticLambda0();
            localNetwork$activateSpec$2$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
            localNetwork$activateSpec$2$$ExternalSyntheticLambda0.f$1 = coalescingMutableEventsConflatedMutableEvents;
            VarHandle.storeStoreFence();
            job.invokeOnCompletion(localNetwork$activateSpec$2$$ExternalSyntheticLambda0);
            Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, CoroutineStart.LAZY, new LocalNetwork$activateSpec$2$job$1(this.this$0, ref$ObjectRef, coroutineScope, coalescingMutableEventsConflatedMutableEvents, nameData, this.$spec, null), 1);
            Job job2 = JobKt.getJob(this.this$0.scope.getCoroutineContext());
            LocalNetwork$$ExternalSyntheticLambda1 localNetwork$$ExternalSyntheticLambda1 = new LocalNetwork$$ExternalSyntheticLambda1(2);
            localNetwork$$ExternalSyntheticLambda1.f$0 = jobLaunch$default;
            VarHandle.storeStoreFence();
            ref$ObjectRef.element = job2.invokeOnCompletion(localNetwork$$ExternalSyntheticLambda1);
            jobLaunch$default.start();
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.LocalNetwork$awaitOrCancel$1, reason: invalid class name */
    final class AnonymousClass1<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocalNetwork.this.awaitOrCancel(null, this);
        }
    }

    public LocalNetwork(NameData nameData, Network network, CoroutineScope coroutineScope, Lazy lazy) {
        this.nameData = nameData;
        this.network = network;
        this.scope = coroutineScope;
        this.deathSignalLazy = lazy;
        TaggingKt.forceInit(nameData);
    }

    public static final BuildScopeImpl access$enterBuildScope(LocalNetwork localNetwork, EvalScope evalScope, CoroutineScope coroutineScope) {
        return new BuildScopeImpl(localNetwork.nameData, evalScope.getEpoch(), new StateScopeImpl(localNetwork.nameData, evalScope.getEpoch(), evalScope, localNetwork.deathSignalLazy), coroutineScope);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$joinOrCancel(com.android.systemui.kairos.LocalNetwork r4, kotlinx.coroutines.Job r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof com.android.systemui.kairos.LocalNetwork$joinOrCancel$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.kairos.LocalNetwork$joinOrCancel$1 r0 = (com.android.systemui.kairos.LocalNetwork$joinOrCancel$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.kairos.LocalNetwork$joinOrCancel$1 r0 = new com.android.systemui.kairos.LocalNetwork$joinOrCancel$1
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r4 = r0.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L32
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.Job r5 = (kotlinx.coroutines.Job) r5
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.util.concurrent.CancellationException -> L30
            goto L47
        L30:
            r4 = move-exception
            goto L4a
        L32:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L39:
            kotlin.ResultKt.throwOnFailure(r4)
            r0.L$0 = r5     // Catch: java.util.concurrent.CancellationException -> L30
            r0.label = r2     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r4 = r5.join(r0)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r4 != r6) goto L47
            return r6
        L47:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L4a:
            r5.cancel(r4)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.LocalNetwork.access$joinOrCancel(com.android.systemui.kairos.LocalNetwork, kotlinx.coroutines.Job, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.kairos.KairosNetwork
    public Object activateSpec(NameTag nameTag, Function1 function1, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(nameTag, this, function1, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object awaitOrCancel(kotlinx.coroutines.Deferred r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.kairos.LocalNetwork.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.kairos.LocalNetwork$awaitOrCancel$1 r0 = (com.android.systemui.kairos.LocalNetwork.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.kairos.LocalNetwork$awaitOrCancel$1 r0 = new com.android.systemui.kairos.LocalNetwork$awaitOrCancel$1
            r0.<init>(r6)
        L18:
            java.lang.Object r4 = r0.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            java.lang.Object r5 = r0.L$0
            kotlinx.coroutines.Deferred r5 = (kotlinx.coroutines.Deferred) r5
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.util.concurrent.CancellationException -> L2d
            return r4
        L2d:
            r4 = move-exception
            goto L45
        L2f:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L36:
            kotlin.ResultKt.throwOnFailure(r4)
            r0.L$0 = r5     // Catch: java.util.concurrent.CancellationException -> L2d
            r0.label = r2     // Catch: java.util.concurrent.CancellationException -> L2d
            java.lang.Object r4 = r5.await(r0)     // Catch: java.util.concurrent.CancellationException -> L2d
            if (r4 != r6) goto L44
            return r6
        L44:
            return r4
        L45:
            r5.cancel(r4)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.LocalNetwork.awaitOrCancel(kotlinx.coroutines.Deferred, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }

    @Override // com.android.systemui.kairos.KairosNetwork
    public <R> Object transact(Function1 function1, Continuation continuation) {
        Network network = this.network;
        LocalNetwork$$ExternalSyntheticLambda1 localNetwork$$ExternalSyntheticLambda1 = new LocalNetwork$$ExternalSyntheticLambda1(0);
        localNetwork$$ExternalSyntheticLambda1.f$0 = function1;
        VarHandle.storeStoreFence();
        return awaitOrCancel(network.transaction("KairosNetwork.transact", localNetwork$$ExternalSyntheticLambda1), continuation);
    }
}
