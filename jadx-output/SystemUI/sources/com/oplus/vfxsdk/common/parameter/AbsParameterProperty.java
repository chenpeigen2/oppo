package com.oplus.vfxsdk.common.parameter;

import android.util.Property;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class AbsParameterProperty extends Property {
    public AbsParameterProperty(Class<Object> cls) {
        super(cls, "Parameter");
    }

    @Override // android.util.Property
    public final void set(AbsParameter absParameter, Object obj) {
        if (Intrinsics.areEqual(absParameter.getValue(), obj)) {
            return;
        }
        absParameter.updateValue(obj);
    }

    @Override // android.util.Property
    public final Object get(AbsParameter absParameter) {
        return absParameter.getValue();
    }
}
