package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderDefaults$Track$4$1 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public static final SliderDefaults$Track$4$1 INSTANCE$1 = new SliderDefaults$Track$4$1(1);
    public static final SliderDefaults$Track$4$1 INSTANCE$2 = new SliderDefaults$Track$4$1(2);
    public static final SliderDefaults$Track$4$1 INSTANCE$3 = new SliderDefaults$Track$4$1(3);
    public static final SliderDefaults$Track$4$1 INSTANCE = new SliderDefaults$Track$4$1(0);
    public static final SliderDefaults$Track$4$1 INSTANCE$4 = new SliderDefaults$Track$4$1(4);

    public /* synthetic */ SliderDefaults$Track$4$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                long j = ((Offset) obj2).packedValue;
                long j2 = ((Color) obj3).value;
                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                sliderDefaults.m1623drawStopIndicatorx3O1jOs((DrawScope) obj, j, sliderDefaults.m1624getTickSizeD9Ej5fM(), j2);
                break;
            case 1:
                long j3 = ((Offset) obj2).packedValue;
                long j4 = ((Color) obj3).value;
                SliderDefaults sliderDefaults2 = SliderDefaults.INSTANCE;
                sliderDefaults2.m1623drawStopIndicatorx3O1jOs((DrawScope) obj, j3, sliderDefaults2.m1624getTickSizeD9Ej5fM(), j4);
                break;
            case 2:
                long j5 = ((Offset) obj2).packedValue;
                long j6 = ((Color) obj3).value;
                SliderDefaults sliderDefaults3 = SliderDefaults.INSTANCE;
                sliderDefaults3.m1623drawStopIndicatorx3O1jOs((DrawScope) obj, j5, sliderDefaults3.m1624getTickSizeD9Ej5fM(), j6);
                break;
            case 3:
                long j7 = ((Offset) obj2).packedValue;
                long j8 = ((Color) obj3).value;
                SliderDefaults sliderDefaults4 = SliderDefaults.INSTANCE;
                sliderDefaults4.m1623drawStopIndicatorx3O1jOs((DrawScope) obj, j7, sliderDefaults4.m1624getTickSizeD9Ej5fM(), j8);
                break;
            default:
                long j9 = ((Offset) obj2).packedValue;
                long j10 = ((Color) obj3).value;
                SliderDefaults sliderDefaults5 = SliderDefaults.INSTANCE;
                sliderDefaults5.m1623drawStopIndicatorx3O1jOs((DrawScope) obj, j9, sliderDefaults5.m1624getTickSizeD9Ej5fM(), j10);
                break;
        }
        return Unit.INSTANCE;
    }
}
