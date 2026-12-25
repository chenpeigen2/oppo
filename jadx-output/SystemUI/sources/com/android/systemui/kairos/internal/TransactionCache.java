package com.android.systemui.kairos.internal;

import androidx.fragment.app.Fragment$$ExternalSyntheticBUOutline0;
import com.android.systemui.kairos.internal.TransactionStore;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TransactionCache {
    public long epoch = Long.MIN_VALUE;
    private TransactionStore.Key key;

    public final Object getCurrentValue(EvalScope evalScope) {
        if (this.epoch != evalScope.getEpoch()) {
            Fragment$$ExternalSyntheticBUOutline0.m$1("no value for ", this.key, " in this transaction");
            return null;
        }
        TransactionStore transactionStore = evalScope.getTransactionStore();
        TransactionStore.Key key = this.key;
        key.getClass();
        return transactionStore.m5834get66F5WcU(key.index);
    }

    public final long getEpoch() {
        return this.epoch;
    }

    public final Object getOrPut(EvalScope evalScope, Function0 function0) {
        if (this.epoch >= evalScope.getEpoch()) {
            TransactionStore transactionStore = evalScope.getTransactionStore();
            TransactionStore.Key key = this.key;
            key.getClass();
            return transactionStore.m5834get66F5WcU(key.index);
        }
        this.epoch = evalScope.getEpoch();
        Object objInvoke = function0.invoke();
        int iM5835putzJH3bJ4 = evalScope.getTransactionStore().m5835putzJH3bJ4(objInvoke);
        TransactionStore.Key key2 = new TransactionStore.Key();
        key2.index = iM5835putzJH3bJ4;
        VarHandle.storeStoreFence();
        this.key = key2;
        return objInvoke;
    }

    public final void put(EvalScope evalScope, Object obj) {
        this.epoch = evalScope.getEpoch();
        int iM5835putzJH3bJ4 = evalScope.getTransactionStore().m5835putzJH3bJ4(obj);
        TransactionStore.Key key = new TransactionStore.Key();
        key.index = iM5835putzJH3bJ4;
        VarHandle.storeStoreFence();
        this.key = key;
    }
}
