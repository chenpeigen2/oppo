package com.android.systemui.shade;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CombinedShadeHeadersConstraintManagerKt {
    public static final Function1 plus(Function1 function1, Function1 function12) {
        if (function1 == null) {
            return function12;
        }
        if (function12 == null) {
            return function1;
        }
        CombinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0 combinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0 = new CombinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0();
        combinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0.f$0 = function1;
        combinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0.f$1 = function12;
        VarHandle.storeStoreFence();
        return combinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0;
    }
}
