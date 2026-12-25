package androidx.compose.ui.graphics;

import android.graphics.ColorSpace;
import androidx.compose.ui.graphics.colorspace.DoubleFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ColorSpaceVerificationHelper$$ExternalSyntheticLambda2 implements DoubleFunction {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSpace f$0;

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public final double invoke(double d) {
        int i = this.$r8$classId;
        ColorSpace colorSpace = this.f$0;
        switch (i) {
            case 0:
                return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d);
            default:
                return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d);
        }
    }
}
