package androidx.compose.material3;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.internal.BackEventProgress;
import androidx.compose.material3.internal.BackHandlerKt;
import androidx.compose.material3.internal.PredictiveBack;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda61 implements Function3 {
    public /* synthetic */ Shape f$0;
    public /* synthetic */ Shape f$1;
    public /* synthetic */ Density f$2;
    public /* synthetic */ SearchBarState f$3;
    public /* synthetic */ MutableState f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fTransform;
        Shape shape = this.f$0;
        Shape shape2 = this.f$1;
        Density density = this.f$2;
        SearchBarState searchBarState = this.f$3;
        MutableState mutableState = this.f$4;
        Path path = (Path) obj;
        Size size = (Size) obj2;
        LayoutDirection layoutDirection = (LayoutDirection) obj3;
        if (shape == RoundedCornerShapeKt.getCircleShape() && shape2 == RectangleShapeKt.getRectangleShape()) {
            float progress = 1.0f - searchBarState.getProgress();
            BackEventProgress.InProgress inProgress = (BackEventProgress.InProgress) mutableState.getValue();
            if (inProgress == null) {
                fTransform = 0.0f;
            } else {
                PredictiveBack predictiveBack = PredictiveBack.INSTANCE;
                float progress2 = inProgress.getProgress();
                predictiveBack.getClass();
                fTransform = BackHandlerKt.PredictiveBackEasing.transform(progress2);
            }
            if (density.mo239toPx0680j_4(Dp.m4514constructorimpl(SearchBarKt.SearchBarCornerRadius * Math.max(progress, fTransform))) < 0.001d) {
                path.addRect(SizeKt.m2882toRectuvyYCjk(size.packedValue), Path.Direction.CounterClockwise);
            } else {
                path.addRoundRect(RoundRectKt.m2869RoundRectsniSvfs(SizeKt.m2882toRectuvyYCjk(size.packedValue), (Float.floatToRawIntBits(r6) << 32) | (Float.floatToRawIntBits(r6) & 4294967295L)), Path.Direction.CounterClockwise);
            }
        } else {
            if (searchBarState.getProgress() >= 0.5f) {
                shape = shape2;
            }
            OutlineKt.addOutline(path, shape.mo170createOutlinePq9zytI(size.packedValue, layoutDirection, density));
        }
        return Unit.INSTANCE;
    }
}
