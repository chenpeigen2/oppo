package com.oplusos.systemui.common.blurability;

import com.oplusos.systemui.common.olivelink.Scalar;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LocalScalar implements Scalar {
    private final Number initialValue;

    public LocalScalar(Number number) {
        this.initialValue = number;
    }

    @Override // com.oplusos.systemui.common.olivelink.Scalar
    public Number get() {
        return this.initialValue;
    }

    @Override // com.oplusos.systemui.common.olivelink.Scalar
    public void registerChangeListener(Object obj, Function0 function0) {
    }

    @Override // com.oplusos.systemui.common.olivelink.Scalar
    public void set(Number number) {
    }
}
