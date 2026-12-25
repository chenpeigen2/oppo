package androidx.compose.material3;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldMeasurePolicy$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iMinIntrinsicWidth;
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case 0:
                iMinIntrinsicWidth = intrinsicMeasurable.minIntrinsicWidth(num.intValue());
                break;
            case 1:
                iMinIntrinsicWidth = intrinsicMeasurable.maxIntrinsicWidth(num.intValue());
                break;
            case 2:
                iMinIntrinsicWidth = intrinsicMeasurable.minIntrinsicHeight(num.intValue());
                break;
            default:
                iMinIntrinsicWidth = intrinsicMeasurable.maxIntrinsicHeight(num.intValue());
                break;
        }
        return Integer.valueOf(iMinIntrinsicWidth);
    }
}
