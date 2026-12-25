package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FilterNodeKt$$ExternalSyntheticLambda1 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Integer) obj3).intValue();
        Object objM5871unboximpl = ((Maybe) obj2).m5871unboximpl();
        if (objM5871unboximpl != Maybe.MissingValue.INSTANCE) {
            return objM5871unboximpl;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("unexpected missing filter result");
        return null;
    }
}
