package androidx.compose.material3;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iMinIntrinsicHeight;
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case 0:
                iMinIntrinsicHeight = intrinsicMeasurable.minIntrinsicHeight(num.intValue());
                break;
            case 1:
                iMinIntrinsicHeight = intrinsicMeasurable.maxIntrinsicWidth(num.intValue());
                break;
            case 2:
                iMinIntrinsicHeight = intrinsicMeasurable.maxIntrinsicHeight(num.intValue());
                break;
            default:
                iMinIntrinsicHeight = intrinsicMeasurable.minIntrinsicWidth(num.intValue());
                break;
        }
        return Integer.valueOf(iMinIntrinsicHeight);
    }
}
