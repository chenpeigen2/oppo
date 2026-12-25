package com.android.launcher3.util;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface FlagOp {
    public static final FlagOp$$ExternalSyntheticLambda0 NO_OP = new FlagOp$$ExternalSyntheticLambda0();

    int apply(int i);

    default FlagOp setFlag(int i, boolean z) {
        if (z) {
            FlagOp$$ExternalSyntheticLambda1 flagOp$$ExternalSyntheticLambda1 = new FlagOp$$ExternalSyntheticLambda1(0);
            flagOp$$ExternalSyntheticLambda1.f$0 = this;
            flagOp$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            return flagOp$$ExternalSyntheticLambda1;
        }
        FlagOp$$ExternalSyntheticLambda1 flagOp$$ExternalSyntheticLambda12 = new FlagOp$$ExternalSyntheticLambda1(1);
        flagOp$$ExternalSyntheticLambda12.f$0 = this;
        flagOp$$ExternalSyntheticLambda12.f$1 = i;
        VarHandle.storeStoreFence();
        return flagOp$$ExternalSyntheticLambda12;
    }
}
