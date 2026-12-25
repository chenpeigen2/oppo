package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Rgb$$ExternalSyntheticLambda3 implements DoubleFunction {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function1 f$0;

    public /* synthetic */ Rgb$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double invoke(double d) {
        int i = this.$r8$classId;
        Function1 function1 = this.f$0;
        switch (i) {
        }
        return ((Number) function1.invoke(Double.valueOf(d))).doubleValue();
    }
}
