package com.android.systemui.kairos.internal;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.util.HashStringKt;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TransactionalImpl {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Const extends TransactionalImpl {
        private final Lazy value;

        public Const(Lazy lazy) {
            this.value = lazy;
        }

        public final Lazy component1() {
            return this.value;
        }

        public final Const copy(Lazy lazy) {
            return new Const(lazy);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Const) && Intrinsics.areEqual(this.value, ((Const) obj).value);
        }

        public final Lazy getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return "Const(value=" + this.value + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Impl extends TransactionalImpl {
        private final Function1 block;
        private final TransactionCache cache = new TransactionCache();

        public Impl(Function1 function1) {
            this.block = function1;
        }

        public final Function1 getBlock() {
            return this.block;
        }

        public final TransactionCache getCache() {
            return this.cache;
        }

        public String toString() {
            return CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(Reflection.getOrCreateKotlinClass(Impl.class).getSimpleName(), "@", HashStringKt.getHashString(this));
        }
    }
}
