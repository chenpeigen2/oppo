package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.graphics.TileMode;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ShaderKt {
    /* renamed from: CompositeShader-7EN7VTw, reason: not valid java name */
    public static final Shader m3138CompositeShader7EN7VTw(Shader shader, Shader shader2, int i) {
        return AndroidShader_androidKt.m2931ActualCompositeShader7EN7VTw(shader, shader2, i);
    }

    /* renamed from: ImageShader-F49vj9s, reason: not valid java name */
    public static final Shader m3139ImageShaderF49vj9s(ImageBitmap imageBitmap, int i, int i2) {
        return AndroidShader_androidKt.m2932ActualImageShaderF49vj9s(imageBitmap, i, i2);
    }

    /* renamed from: ImageShader-F49vj9s$default, reason: not valid java name */
    public static /* synthetic */ Shader m3140ImageShaderF49vj9s$default(ImageBitmap imageBitmap) {
        TileMode.Companion companion = TileMode.Companion;
        return m3139ImageShaderF49vj9s(imageBitmap, companion.m3174getClamp3opZhB0(), companion.m3174getClamp3opZhB0());
    }

    /* renamed from: LinearGradientShader-VjE6UOU, reason: not valid java name */
    public static final Shader m3141LinearGradientShaderVjE6UOU(long j, long j2, List<Color> list, List<Float> list2, int i) {
        return AndroidShader_androidKt.m2933ActualLinearGradientShaderVjE6UOU(j, j2, list, list2, i);
    }

    /* renamed from: RadialGradientShader-8uybcMk, reason: not valid java name */
    public static final Shader m3142RadialGradientShader8uybcMk(long j, float f, List<Color> list, List<Float> list2, int i) {
        return AndroidShader_androidKt.m2934ActualRadialGradientShader8uybcMk(j, f, list, list2, i);
    }

    /* renamed from: SweepGradientShader-9KIMszo, reason: not valid java name */
    public static final Shader m3143SweepGradientShader9KIMszo(long j, List<Color> list, List<Float> list2) {
        return AndroidShader_androidKt.m2935ActualSweepGradientShader9KIMszo(j, list, list2);
    }
}
