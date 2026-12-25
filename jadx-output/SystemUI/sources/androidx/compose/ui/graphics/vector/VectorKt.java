package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.PathFillType;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class VectorKt {
    public static final String DefaultGroupName = "";
    public static final String DefaultPathName = "";
    private static final List<PathNode> EmptyPath = CollectionsKt__CollectionsKt.emptyList();
    public static final int DefaultStrokeLineCap = StrokeCap.Companion.m3165getButtKaPHkGw();
    public static final int DefaultStrokeLineJoin = StrokeJoin.Companion.m3170getMiterLxFBmk8();
    public static final int DefaultTintBlendMode = BlendMode.Companion.m2964getSrcIn0nO6VwU();
    public static final long DefaultTintColor = Color.Companion.m3027getTransparent0d7_KjU();
    public static final int DefaultFillType = PathFillType.Companion.m3119getNonZeroRgk1Os();

    public static final List<PathNode> PathData(Function1 function1) {
        PathBuilder pathBuilder = new PathBuilder();
        function1.invoke(pathBuilder);
        return pathBuilder.getNodes();
    }

    public static final List<PathNode> addPathNodes(String str) {
        return str == null ? EmptyPath : new PathParser().parsePathString(str).toNodes();
    }

    public static final int getDefaultFillType() {
        return DefaultFillType;
    }

    public static final int getDefaultStrokeLineCap() {
        return DefaultStrokeLineCap;
    }

    public static final int getDefaultStrokeLineJoin() {
        return DefaultStrokeLineJoin;
    }

    public static final int getDefaultTintBlendMode() {
        return DefaultTintBlendMode;
    }

    public static final long getDefaultTintColor() {
        return DefaultTintColor;
    }

    public static final List<PathNode> getEmptyPath() {
        return EmptyPath;
    }

    public static final boolean tintableWithAlphaMask(ColorFilter colorFilter) {
        if (!(colorFilter instanceof BlendModeColorFilter)) {
            return colorFilter == null;
        }
        BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) colorFilter;
        int iM2968getBlendMode0nO6VwU = blendModeColorFilter.m2968getBlendMode0nO6VwU();
        BlendMode.Companion companion = BlendMode.Companion;
        return iM2968getBlendMode0nO6VwU == companion.m2964getSrcIn0nO6VwU() || blendModeColorFilter.m2968getBlendMode0nO6VwU() == companion.m2966getSrcOver0nO6VwU();
    }
}
