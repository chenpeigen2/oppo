package androidx.compose.ui.graphics.colorspace;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class Rgb$Companion$$ExternalSyntheticLambda0 implements DoubleFunction {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransferParameters f$0;

    public /* synthetic */ Rgb$Companion$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double invoke(double d) {
        int i = this.$r8$classId;
        TransferParameters transferParameters = this.f$0;
        switch (i) {
            case 0:
                return ColorSpaces.INSTANCE.transferHlgEotf$ui_graphics(transferParameters, d);
            case 1:
                return ColorSpaces.INSTANCE.transferSt2048Eotf$ui_graphics(transferParameters, d);
            case 2:
                double a = transferParameters.getA();
                return d >= transferParameters.getD() ? Math.pow((a * d) + transferParameters.getB(), transferParameters.getGamma()) : transferParameters.getC() * d;
            case 3:
                double a2 = transferParameters.getA();
                double b = transferParameters.getB();
                double c = transferParameters.getC();
                return d >= transferParameters.getD() ? Math.pow((a2 * d) + b, transferParameters.getGamma()) + transferParameters.getE() : (c * d) + transferParameters.getF();
            case 4:
                return ColorSpaces.INSTANCE.transferHlgOetf$ui_graphics(transferParameters, d);
            case 5:
                return ColorSpaces.INSTANCE.transferSt2048Oetf$ui_graphics(transferParameters, d);
            case 6:
                double a3 = transferParameters.getA();
                double b2 = transferParameters.getB();
                double c2 = transferParameters.getC();
                return d >= transferParameters.getD() * c2 ? (Math.pow(d, 1.0d / transferParameters.getGamma()) - b2) / a3 : d / c2;
            default:
                double a4 = transferParameters.getA();
                double b3 = transferParameters.getB();
                double c3 = transferParameters.getC();
                return d >= transferParameters.getD() * c3 ? (Math.pow(d - transferParameters.getE(), 1.0d / transferParameters.getGamma()) - b3) / a4 : (d - transferParameters.getF()) / c3;
        }
    }
}
