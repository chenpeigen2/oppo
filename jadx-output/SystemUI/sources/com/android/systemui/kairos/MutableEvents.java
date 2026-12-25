package com.android.systemui.kairos;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.InputNode;
import com.android.systemui.kairos.internal.Network;
import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MutableEvents extends Events {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final InputNode impl;
    private final NameData nameData;
    private final AtomicReference<Network> networkRef;
    private final AtomicReference<Job> storage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.MutableEvents$emit$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Network $network;
        final /* synthetic */ Object $value;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Network network, Object obj, Continuation continuation) {
            super(2, continuation);
            this.$network = network;
            this.$value = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = MutableEvents.this.new AnonymousClass2(this.$network, this.$value, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Job job;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                Ref$ObjectRef ref$ObjectRefM = DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(obj);
                Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, CoroutineStart.LAZY, new MutableEvents$emit$2$newEmit$1(ref$ObjectRefM, this.$network, MutableEvents.this, this.$value, null), 1);
                ref$ObjectRefM.element = MutableEvents.this.storage.getAndSet(jobLaunch$default);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(ref$ObjectRefM);
                this.L$2 = jobLaunch$default;
                this.label = 1;
                if (jobLaunch$default.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                job = jobLaunch$default;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                job = (Job) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxBoolean(MutableEvents.this.storage.compareAndSet(job, null));
        }
    }

    public MutableEvents(NameData nameData) {
        AtomicReference atomicReference = new AtomicReference(null);
        MutableEvents$$ExternalSyntheticLambda0 mutableEvents$$ExternalSyntheticLambda0 = new MutableEvents$$ExternalSyntheticLambda0(0);
        mutableEvents$$ExternalSyntheticLambda0.f$0 = atomicReference;
        VarHandle.storeStoreFence();
        MutableEvents$$ExternalSyntheticLambda0 mutableEvents$$ExternalSyntheticLambda02 = new MutableEvents$$ExternalSyntheticLambda0(1);
        mutableEvents$$ExternalSyntheticLambda02.f$0 = atomicReference;
        VarHandle.storeStoreFence();
        this(nameData, atomicReference, new InputNode(nameData, mutableEvents$$ExternalSyntheticLambda0, mutableEvents$$ExternalSyntheticLambda02));
    }

    public final Object emit(Object obj, Continuation continuation) {
        Object objCoroutineScope;
        Network network = this.networkRef.get();
        return (network != null && (objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(network, obj, null), continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objCoroutineScope : Unit.INSTANCE;
    }

    public final InputNode getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.impl;
    }

    public final NameData getNameData$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.nameData;
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(MutableEvents.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }

    public MutableEvents(NameData nameData, AtomicReference atomicReference, InputNode inputNode) {
        this.nameData = nameData;
        this.networkRef = atomicReference;
        this.impl = inputNode;
        TaggingKt.forceInit(nameData);
        this.storage = new AtomicReference<>(null);
    }

    public MutableEvents(NameData nameData, Network network, InputNode inputNode) {
        this(nameData, new AtomicReference(network), inputNode);
    }
}
