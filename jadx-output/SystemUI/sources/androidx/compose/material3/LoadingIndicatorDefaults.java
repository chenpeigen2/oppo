package androidx.compose.material3;

import androidx.compose.material3.MaterialShapes;
import androidx.compose.material3.internal.ShapeUtilKt;
import androidx.compose.material3.tokens.LoadingIndicatorTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.Shape;
import androidx.graphics.shapes.RoundedPolygon;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LoadingIndicatorDefaults {
    public static final float ActiveIndicatorScale;
    public static final float ContainerHeight;
    public static final float ContainerWidth;
    private static final List<RoundedPolygon> DeterminateIndicatorPolygons;
    public static final LoadingIndicatorDefaults INSTANCE = new LoadingIndicatorDefaults();
    private static final List<RoundedPolygon> IndeterminateIndicatorPolygons;
    public static final float IndicatorSize;

    static {
        LoadingIndicatorTokens loadingIndicatorTokens = LoadingIndicatorTokens.INSTANCE;
        float fM2265getContainerWidthD9Ej5fM = loadingIndicatorTokens.m2265getContainerWidthD9Ej5fM();
        ContainerWidth = fM2265getContainerWidthD9Ej5fM;
        float fM2264getContainerHeightD9Ej5fM = loadingIndicatorTokens.m2264getContainerHeightD9Ej5fM();
        ContainerHeight = fM2264getContainerHeightD9Ej5fM;
        float fM2263getActiveSizeD9Ej5fM = loadingIndicatorTokens.m2263getActiveSizeD9Ej5fM();
        IndicatorSize = fM2263getActiveSizeD9Ej5fM;
        MaterialShapes.Companion companion = MaterialShapes.Companion;
        IndeterminateIndicatorPolygons = CollectionsKt__CollectionsKt.listOf((Object[]) new RoundedPolygon[]{companion.getSoftBurst(), companion.getCookie9Sided(), companion.getPentagon(), companion.getPill(), companion.getSunny(), companion.getCookie4Sided(), companion.getOval()});
        RoundedPolygon circle = companion.getCircle();
        float[] fArrM3091constructorimpl = Matrix.m3091constructorimpl(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f});
        Matrix.m3099rotateZimpl(18.0f, fArrM3091constructorimpl);
        DeterminateIndicatorPolygons = CollectionsKt__CollectionsKt.listOf((Object[]) new RoundedPolygon[]{ShapeUtilKt.m1936transformedEL8BTi8(circle, fArrM3091constructorimpl), companion.getSoftBurst()});
        ActiveIndicatorScale = fM2263getActiveSizeD9Ej5fM / Math.min(fM2265getContainerWidthD9Ej5fM, fM2264getContainerHeightD9Ej5fM);
    }

    public final float getActiveIndicatorScale$material3() {
        return ActiveIndicatorScale;
    }

    public final long getContainedContainerColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1228434263, i, -1, "androidx.compose.material3.LoadingIndicatorDefaults.<get-containedContainerColor> (LoadingIndicator.kt:523)");
        }
        long value = ColorSchemeKt.getValue(LoadingIndicatorTokens.INSTANCE.getContainedContainerColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    public final long getContainedIndicatorColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(507506629, i, -1, "androidx.compose.material3.LoadingIndicatorDefaults.<get-containedIndicatorColor> (LoadingIndicator.kt:519)");
        }
        long value = ColorSchemeKt.getValue(LoadingIndicatorTokens.INSTANCE.getContainedActiveColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getContainerHeight-D9Ej5fM, reason: not valid java name */
    public final float m1462getContainerHeightD9Ej5fM() {
        return ContainerHeight;
    }

    public final Shape getContainerShape(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-177211483, i, -1, "androidx.compose.material3.LoadingIndicatorDefaults.<get-containerShape> (LoadingIndicator.kt:505)");
        }
        Shape value = ShapesKt.getValue(LoadingIndicatorTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getContainerWidth-D9Ej5fM, reason: not valid java name */
    public final float m1463getContainerWidthD9Ej5fM() {
        return ContainerWidth;
    }

    public final List<RoundedPolygon> getDeterminateIndicatorPolygons() {
        return DeterminateIndicatorPolygons;
    }

    public final List<RoundedPolygon> getIndeterminateIndicatorPolygons() {
        return IndeterminateIndicatorPolygons;
    }

    public final long getIndicatorColor(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2068204953, i, -1, "androidx.compose.material3.LoadingIndicatorDefaults.<get-indicatorColor> (LoadingIndicator.kt:512)");
        }
        long value = ColorSchemeKt.getValue(LoadingIndicatorTokens.INSTANCE.getActiveIndicatorColor(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* renamed from: getIndicatorSize-D9Ej5fM, reason: not valid java name */
    public final float m1464getIndicatorSizeD9Ej5fM() {
        return IndicatorSize;
    }
}
