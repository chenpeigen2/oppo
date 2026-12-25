package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.MutableStateImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MutableState extends State {
    private final MutableStateImpl impl;

    public MutableState(MutableStateImpl mutableStateImpl) {
        this.impl = mutableStateImpl;
    }

    public final MutableStateImpl getImpl$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.impl;
    }

    @Override // com.android.systemui.kairos.State
    public Init getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos() {
        return this.impl.getInit();
    }

    public final void setValue(Object obj) {
        MutableState$$ExternalSyntheticLambda0 mutableState$$ExternalSyntheticLambda0 = new MutableState$$ExternalSyntheticLambda0(1);
        mutableState$$ExternalSyntheticLambda0.f$0 = obj;
        VarHandle.storeStoreFence();
        update(mutableState$$ExternalSyntheticLambda0);
    }

    public final void setValueDeferred(DeferredValue deferredValue) {
        MutableState$$ExternalSyntheticLambda0 mutableState$$ExternalSyntheticLambda0 = new MutableState$$ExternalSyntheticLambda0(0);
        mutableState$$ExternalSyntheticLambda0.f$0 = deferredValue;
        VarHandle.storeStoreFence();
        update(mutableState$$ExternalSyntheticLambda0);
    }

    public String toString() {
        return this.impl.toString();
    }

    public final void update(Function1 function1) {
        this.impl.update(function1);
    }
}
