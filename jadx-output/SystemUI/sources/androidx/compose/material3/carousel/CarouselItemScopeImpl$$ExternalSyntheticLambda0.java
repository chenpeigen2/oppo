package androidx.compose.material3.carousel;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarouselItemScopeImpl$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ CarouselItemScopeImpl f$0;
    public /* synthetic */ Shape f$1;
    public /* synthetic */ Density f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CarouselItemScopeImpl carouselItemScopeImpl = this.f$0;
        Shape shape = this.f$1;
        Density density = this.f$2;
        Path path = (Path) obj;
        Rect rectIntersect = ((CarouselItemDrawInfoImpl) carouselItemScopeImpl.getCarouselItemDrawInfo()).getMaskRect().intersect(SizeKt.m2882toRectuvyYCjk(((Size) obj2).packedValue));
        OutlineKt.addOutline(path, shape.mo170createOutlinePq9zytI(rectIntersect.m2854getSizeNHjbRc(), (LayoutDirection) obj3, density));
        float left = rectIntersect.getLeft();
        float top = rectIntersect.getTop();
        AndroidPath androidPath = (AndroidPath) path;
        androidPath.m2928translatek4lQ0M((Float.floatToRawIntBits(top) & 4294967295L) | (Float.floatToRawIntBits(left) << 32));
        return Unit.INSTANCE;
    }
}
