package com.android.systemui.shade;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CombinedShadeHeadersConstraintManagerKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        Function1 function12 = this.f$1;
        ConstraintSet constraintSet = (ConstraintSet) obj;
        function1.invoke(constraintSet);
        function12.invoke(constraintSet);
        return Unit.INSTANCE;
    }
}
