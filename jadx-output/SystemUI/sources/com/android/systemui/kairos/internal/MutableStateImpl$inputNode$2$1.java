package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MutableStateImpl;
import java.util.function.UnaryOperator;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MutableStateImpl$inputNode$2$1 implements UnaryOperator {
    public static final MutableStateImpl$inputNode$2$1 INSTANCE = new MutableStateImpl$inputNode$2$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        MutableStateImpl.Data data = (MutableStateImpl.Data) obj;
        if (data.getConnectedData() != null) {
            return MutableStateImpl.Data.copy$default(data, null, null, 3);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Network mismatch");
        return null;
    }
}
