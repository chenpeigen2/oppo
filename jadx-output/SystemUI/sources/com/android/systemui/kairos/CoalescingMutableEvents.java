package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.InputNode;
import com.android.systemui.kairos.internal.Network;
import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyKt__LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CoalescingMutableEvents extends Events {
    public static final /* synthetic */ int $r8$clinit = 0;
    private final Function2 coalesce;
    private final Function0 getInitialValue;
    private final InputNode impl;
    private final NameData nameData;
    private final AtomicReference<Network> networkRef;
    private final AtomicReference<Pair<Boolean, Lazy>> storage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.kairos.CoalescingMutableEvents$emit$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements UnaryOperator {
        public /* synthetic */ Object $value;
        public /* synthetic */ CoalescingMutableEvents this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return TuplesKt.to(Boolean.TRUE, LazyKt__LazyKt.lazyOf(this.this$0.getCoalesce$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos().invoke((Lazy) ((Pair) obj).component2(), this.$value)));
        }
    }

    public static Unit $r8$lambda$7qO9wLQz2R7l8MMEnEHkc9cEgok(CoalescingMutableEvents coalescingMutableEvents, EvalScope evalScope) {
        AtomicReference<Pair<Boolean, Lazy>> atomicReference = coalescingMutableEvents.storage;
        Boolean bool = Boolean.FALSE;
        CoalescingMutableEvents$$ExternalSyntheticLambda2 coalescingMutableEvents$$ExternalSyntheticLambda2 = new CoalescingMutableEvents$$ExternalSyntheticLambda2(1);
        coalescingMutableEvents$$ExternalSyntheticLambda2.f$0 = coalescingMutableEvents;
        VarHandle.storeStoreFence();
        coalescingMutableEvents.impl.visit(evalScope, ((Lazy) atomicReference.getAndSet(TuplesKt.to(bool, LazyKt__LazyJVMKt.lazy(coalescingMutableEvents$$ExternalSyntheticLambda2))).component2()).getValue());
        return Unit.INSTANCE;
    }

    public CoalescingMutableEvents(NameData nameData, Function2 function2, Function0 function0, AtomicReference atomicReference, InputNode inputNode) {
        this.nameData = nameData;
        this.coalesce = function2;
        this.getInitialValue = function0;
        this.networkRef = atomicReference;
        this.impl = inputNode;
        TaggingKt.forceInit(nameData);
        Boolean bool = Boolean.FALSE;
        CoalescingMutableEvents$$ExternalSyntheticLambda2 coalescingMutableEvents$$ExternalSyntheticLambda2 = new CoalescingMutableEvents$$ExternalSyntheticLambda2(0);
        coalescingMutableEvents$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.storage = new AtomicReference<>(TuplesKt.to(bool, LazyKt__LazyJVMKt.lazy(coalescingMutableEvents$$ExternalSyntheticLambda2)));
    }

    public final void emit(Object obj) {
        Network network = this.networkRef.get();
        if (network == null) {
            return;
        }
        AtomicReference<Pair<Boolean, Lazy>> atomicReference = this.storage;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$value = obj;
        VarHandle.storeStoreFence();
        if (((Boolean) atomicReference.getAndUpdate(anonymousClass1).component1()).booleanValue()) {
            return;
        }
        CoalescingMutableEvents$$ExternalSyntheticLambda0 coalescingMutableEvents$$ExternalSyntheticLambda0 = new CoalescingMutableEvents$$ExternalSyntheticLambda0(2);
        coalescingMutableEvents$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        network.transaction("CoalescingMutableEvents.emit", coalescingMutableEvents$$ExternalSyntheticLambda0);
    }

    public final Function2 getCoalesce$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.coalesce;
    }

    public final InputNode getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.impl;
    }

    public final NameData getNameData$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.nameData;
    }

    public final AtomicReference<Network> getNetworkRef$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.networkRef;
    }

    public String toString() {
        return Reflection.getOrCreateKotlinClass(CoalescingMutableEvents.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CoalescingMutableEvents(NameData nameData, Function2 function2, Function0 function0, Network network) {
        final int i = 0;
        final int i2 = 1;
        this(nameData, function2, network, function0, new InputNode(nameData, new Function1() { // from class: com.android.systemui.kairos.internal.InputNode$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                }
                return Unit.INSTANCE;
            }
        }, new Function1() { // from class: com.android.systemui.kairos.internal.InputNode$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                }
                return Unit.INSTANCE;
            }
        }));
    }

    public CoalescingMutableEvents(NameData nameData, Function2 function2, Function0 function0) {
        AtomicReference atomicReference = new AtomicReference(null);
        CoalescingMutableEvents$$ExternalSyntheticLambda0 coalescingMutableEvents$$ExternalSyntheticLambda0 = new CoalescingMutableEvents$$ExternalSyntheticLambda0(0);
        coalescingMutableEvents$$ExternalSyntheticLambda0.f$0 = atomicReference;
        VarHandle.storeStoreFence();
        CoalescingMutableEvents$$ExternalSyntheticLambda0 coalescingMutableEvents$$ExternalSyntheticLambda02 = new CoalescingMutableEvents$$ExternalSyntheticLambda0(1);
        coalescingMutableEvents$$ExternalSyntheticLambda02.f$0 = atomicReference;
        VarHandle.storeStoreFence();
        this(nameData, function2, function0, atomicReference, new InputNode(nameData, coalescingMutableEvents$$ExternalSyntheticLambda0, coalescingMutableEvents$$ExternalSyntheticLambda02));
    }

    public CoalescingMutableEvents(NameData nameData, Function2 function2, Network network, Function0 function0, InputNode inputNode) {
        this(nameData, function2, function0, new AtomicReference(network), inputNode);
    }
}
