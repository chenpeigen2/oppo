package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.MaybeKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Init {
    private Function1 block;
    private final CompletableLazy cache;
    private final NameData nameData;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Initialized {
        private final Object networkId;
        public final Object value;

        public Initialized(Object obj, Object obj2) {
            this.networkId = obj;
            this.value = obj2;
        }

        public final Object component1() {
            return this.networkId;
        }

        public final Initialized copy(Object obj, Object obj2) {
            return new Initialized(obj, obj2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Initialized)) {
                return false;
            }
            Initialized initialized = (Initialized) obj;
            return Intrinsics.areEqual(this.networkId, initialized.networkId) && Intrinsics.areEqual(this.value, initialized.value);
        }

        public final Object getNetworkId() {
            return this.networkId;
        }

        public final Object getValue() {
            return this.value;
        }

        public final int hashCode() {
            int iHashCode = this.networkId.hashCode() * 31;
            Object obj = this.value;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        public String toString() {
            return "Initialized(networkId=" + this.networkId + ", value=" + this.value + ")";
        }
    }

    public Init(NameData nameData, Function1 function1) {
        this.nameData = nameData;
        TaggingKt.forceInit(nameData);
        this.block = function1;
        this.cache = new CompletableLazy((String) null, 3);
    }

    public final Object connect(InitScope initScope) {
        Function1 function1 = this.block;
        if (function1 != null) {
            Object objInvoke = function1.invoke(initScope);
            this.cache.setValue(new Initialized(initScope.getNetworkId(), objInvoke));
            this.block = null;
            return objInvoke;
        }
        Initialized initialized = (Initialized) this.cache.getValue();
        Object objComponent1 = initialized.component1();
        Object obj = initialized.value;
        if (Intrinsics.areEqual(objComponent1, initScope.getNetworkId())) {
            return obj;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Network mismatch");
        return null;
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    /* renamed from: getUnsafe-f9iE5qs, reason: not valid java name */
    public final Object m5827getUnsafef9iE5qs() {
        return this.cache.isInitialized() ? MaybeKt.maybeOf(((Initialized) this.cache.getValue()).getValue()) : MaybeKt.maybeOf();
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
