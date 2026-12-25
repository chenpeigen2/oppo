package com.android.systemui.kairos.internal;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MutableStateImpl extends StateStore {
    private final AtomicReference<Data> dataRef;
    private final Init init;
    private final InputNode inputNode;
    private final NameData nameData;
    private final TransactionCache transactionCache;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConnectedData {
        private final Lazy currentValue;
        public final boolean emitScheduled;
        private final Network network;
        public final long writeEpoch;

        public ConnectedData(Network network, boolean z, Lazy lazy, long j) {
            this.network = network;
            this.emitScheduled = z;
            this.currentValue = lazy;
            this.writeEpoch = j;
        }

        public static /* synthetic */ ConnectedData copy$default(ConnectedData connectedData, boolean z, Lazy lazy, long j, int i) {
            Lazy lazy2 = lazy;
            Network network = connectedData.network;
            if ((i & 4) != 0) {
                lazy2 = connectedData.currentValue;
            }
            if ((i & 8) != 0) {
                j = connectedData.writeEpoch;
            }
            return connectedData.copy(network, z, lazy2, j);
        }

        public final Network component1() {
            return this.network;
        }

        public final Lazy component3() {
            return this.currentValue;
        }

        public final ConnectedData copy(Network network, boolean z, Lazy lazy, long j) {
            return new ConnectedData(network, z, lazy, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ConnectedData)) {
                return false;
            }
            ConnectedData connectedData = (ConnectedData) obj;
            return Intrinsics.areEqual(this.network, connectedData.network) && this.emitScheduled == connectedData.emitScheduled && Intrinsics.areEqual(this.currentValue, connectedData.currentValue) && this.writeEpoch == connectedData.writeEpoch;
        }

        public final Lazy getCurrentValue() {
            return this.currentValue;
        }

        public final boolean getEmitScheduled() {
            return this.emitScheduled;
        }

        public final Network getNetwork() {
            return this.network;
        }

        public final long getWriteEpoch() {
            return this.writeEpoch;
        }

        public final int hashCode() {
            return Long.hashCode(this.writeEpoch) + ((this.currentValue.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.network.hashCode() * 31, 31, this.emitScheduled)) * 31);
        }

        public String toString() {
            return "ConnectedData(network=" + this.network + ", emitScheduled=" + this.emitScheduled + ", currentValue=" + this.currentValue + ", writeEpoch=" + this.writeEpoch + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Data {
        private final ConnectedData connectedData;
        private final Lazy lastEmit;
        private final Long readEpoch;

        public Data(Lazy lazy, Long l, ConnectedData connectedData) {
            this.lastEmit = lazy;
            this.readEpoch = l;
            this.connectedData = connectedData;
        }

        public static /* synthetic */ Data copy$default(Data data, Long l, ConnectedData connectedData, int i) {
            Lazy lazy = data.lastEmit;
            if ((i & 2) != 0) {
                l = data.readEpoch;
            }
            if ((i & 4) != 0) {
                connectedData = data.connectedData;
            }
            return data.copy(lazy, l, connectedData);
        }

        public final Lazy component1() {
            return this.lastEmit;
        }

        public final Long component2() {
            return this.readEpoch;
        }

        public final ConnectedData component3() {
            return this.connectedData;
        }

        public final Data copy(Lazy lazy, Long l, ConnectedData connectedData) {
            return new Data(lazy, l, connectedData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return Intrinsics.areEqual(this.lastEmit, data.lastEmit) && Intrinsics.areEqual(this.readEpoch, data.readEpoch) && Intrinsics.areEqual(this.connectedData, data.connectedData);
        }

        public final ConnectedData getConnectedData() {
            return this.connectedData;
        }

        public final Lazy getLastEmit() {
            return this.lastEmit;
        }

        public final Long getReadEpoch() {
            return this.readEpoch;
        }

        public final int hashCode() {
            int iHashCode = this.lastEmit.hashCode() * 31;
            Long l = this.readEpoch;
            int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
            ConnectedData connectedData = this.connectedData;
            return iHashCode2 + (connectedData != null ? connectedData.hashCode() : 0);
        }

        public String toString() {
            return "Data(lastEmit=" + this.lastEmit + ", readEpoch=" + this.readEpoch + ", connectedData=" + this.connectedData + ")";
        }
    }

    public static Unit $r8$lambda$ERhZ7C8lKVonDEqC9XtmXeEmJhw(MutableStateImpl mutableStateImpl, EvalScope evalScope) {
        AtomicReference<Data> atomicReference = mutableStateImpl.dataRef;
        MutableStateImpl$inputNode$1$1 mutableStateImpl$inputNode$1$1 = new MutableStateImpl$inputNode$1$1(0);
        mutableStateImpl$inputNode$1$1.$this_InputNode = evalScope;
        VarHandle.storeStoreFence();
        atomicReference.updateAndGet(mutableStateImpl$inputNode$1$1);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$GFY1IDi1i-0jALXq9SbHFPPtIbk, reason: not valid java name */
    public static Unit m5828$r8$lambda$GFY1IDi1i0jALXq9SbHFPPtIbk(MutableStateImpl mutableStateImpl, EvalScope evalScope) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        AtomicReference<Data> atomicReference = mutableStateImpl.dataRef;
        MutableStateImpl$pushUpdate$data$1 mutableStateImpl$pushUpdate$data$1 = new MutableStateImpl$pushUpdate$data$1();
        mutableStateImpl$pushUpdate$data$1.$evalScope = evalScope;
        mutableStateImpl$pushUpdate$data$1.$changed = ref$BooleanRef;
        VarHandle.storeStoreFence();
        Data andUpdate = atomicReference.getAndUpdate(mutableStateImpl$pushUpdate$data$1);
        ConnectedData connectedData = andUpdate.getConnectedData();
        if (connectedData != null) {
            mutableStateImpl.transactionCache.put(evalScope, TuplesKt.to(connectedData.getCurrentValue().getValue(), Long.valueOf(connectedData.getWriteEpoch())));
            Object value = andUpdate.getLastEmit().getValue();
            if (ref$BooleanRef.element) {
                mutableStateImpl.inputNode.visit(evalScope, value);
            }
        }
        return Unit.INSTANCE;
    }

    public static Pair $r8$lambda$SRN8l0OTAvqlE7O_5ZKAth3H53I(MutableStateImpl mutableStateImpl, EvalScope evalScope) {
        Pair pair;
        AtomicReference<Data> atomicReference = mutableStateImpl.dataRef;
        MutableStateImpl$inputNode$1$1 mutableStateImpl$inputNode$1$1 = new MutableStateImpl$inputNode$1$1(1);
        mutableStateImpl$inputNode$1$1.$this_InputNode = evalScope;
        VarHandle.storeStoreFence();
        Data dataUpdateAndGet = atomicReference.updateAndGet(mutableStateImpl$inputNode$1$1);
        ConnectedData connectedData = dataUpdateAndGet.getConnectedData();
        if (connectedData != null && (pair = TuplesKt.to(connectedData.getCurrentValue().getValue(), Long.valueOf(connectedData.getWriteEpoch()))) != null) {
            return pair;
        }
        Object value = dataUpdateAndGet.getLastEmit().getValue();
        Long readEpoch = dataUpdateAndGet.getReadEpoch();
        readEpoch.getClass();
        return TuplesKt.to(value, readEpoch);
    }

    /* renamed from: $r8$lambda$haV-DzlOvfgSxSkUPnnC4NQ_y58, reason: not valid java name */
    public static Unit m5829$r8$lambda$haVDzlOvfgSxSkUPnnC4NQ_y58(MutableStateImpl mutableStateImpl) {
        mutableStateImpl.dataRef.updateAndGet(MutableStateImpl$inputNode$2$1.INSTANCE);
        return Unit.INSTANCE;
    }

    public MutableStateImpl(NameData nameData, Lazy lazy) {
        this.nameData = nameData;
        TaggingKt.forceInit(nameData);
        this.transactionCache = new TransactionCache();
        this.dataRef = new AtomicReference<>(new Data(lazy, null, null));
        MutableStateImpl$$ExternalSyntheticLambda1 mutableStateImpl$$ExternalSyntheticLambda1 = new MutableStateImpl$$ExternalSyntheticLambda1(1);
        mutableStateImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        MutableStateImpl$$ExternalSyntheticLambda1 mutableStateImpl$$ExternalSyntheticLambda12 = new MutableStateImpl$$ExternalSyntheticLambda1(2);
        mutableStateImpl$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        InputNode inputNode = new InputNode(nameData, mutableStateImpl$$ExternalSyntheticLambda1, mutableStateImpl$$ExternalSyntheticLambda12);
        this.inputNode = inputNode;
        this.init = new Init(nameData, new InitKt$constInit$1(new StateImpl(nameData, InputsKt.activated(inputNode), this)));
    }

    @Override // com.android.systemui.kairos.internal.StateStore
    public Pair<Object, Long> getCurrentWithEpoch(EvalScope evalScope) {
        TransactionCache transactionCache = this.transactionCache;
        MutableStateImpl$$ExternalSyntheticLambda0 mutableStateImpl$$ExternalSyntheticLambda0 = new MutableStateImpl$$ExternalSyntheticLambda0();
        mutableStateImpl$$ExternalSyntheticLambda0.f$0 = this;
        mutableStateImpl$$ExternalSyntheticLambda0.f$1 = evalScope;
        VarHandle.storeStoreFence();
        return (Pair) transactionCache.getOrPut(evalScope, mutableStateImpl$$ExternalSyntheticLambda0);
    }

    public final Init getInit() {
        return this.init;
    }

    public final NameData getNameData$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.nameData;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }

    public final void update(Function1 function1) {
        AtomicReference<Data> atomicReference = this.dataRef;
        MutableStateImpl$inputNode$1$1 mutableStateImpl$inputNode$1$1 = new MutableStateImpl$inputNode$1$1(2);
        mutableStateImpl$inputNode$1$1.$this_InputNode = function1;
        VarHandle.storeStoreFence();
        ConnectedData connectedData = atomicReference.getAndUpdate(mutableStateImpl$inputNode$1$1).getConnectedData();
        if (connectedData != null) {
            if (connectedData.getEmitScheduled()) {
                connectedData = null;
            }
            if (connectedData != null) {
                Network network = connectedData.getNetwork();
                MutableStateImpl$$ExternalSyntheticLambda1 mutableStateImpl$$ExternalSyntheticLambda1 = new MutableStateImpl$$ExternalSyntheticLambda1(0);
                mutableStateImpl$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                network.transaction("MutableState.update", mutableStateImpl$$ExternalSyntheticLambda1);
            }
        }
    }
}
