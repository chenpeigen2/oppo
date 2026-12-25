package androidx.compose.ui.graphics.colorspace;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class Rgb$$ExternalSyntheticLambda5 implements DoubleFunction {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ double f$0;

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double invoke(double d) {
        switch (this.$r8$classId) {
            case 0:
                double d2 = this.f$0;
                if (d < 0.0d) {
                    d = 0.0d;
                }
                return Math.pow(d, 1.0d / d2);
            default:
                double d3 = this.f$0;
                if (d < 0.0d) {
                    d = 0.0d;
                }
                return Math.pow(d, d3);
        }
    }
}
