package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MaterialTheme {
    public static final MaterialTheme INSTANCE = new MaterialTheme();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Values {
        private final ColorScheme colorScheme;
        private final MotionScheme motionScheme;
        private final Shapes shapes;
        private final Typography typography;

        public Values(ColorScheme colorScheme, Typography typography, Shapes shapes, MotionScheme motionScheme) {
            this.colorScheme = colorScheme;
            this.typography = typography;
            this.shapes = shapes;
            this.motionScheme = motionScheme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || Values.class != obj.getClass()) {
                return false;
            }
            Values values = (Values) obj;
            return Intrinsics.areEqual(this.colorScheme, values.colorScheme) && Intrinsics.areEqual(this.typography, values.typography) && Intrinsics.areEqual(this.shapes, values.shapes) && Intrinsics.areEqual(this.motionScheme, values.motionScheme);
        }

        public final ColorScheme getColorScheme() {
            return this.colorScheme;
        }

        public final MotionScheme getMotionScheme() {
            return this.motionScheme;
        }

        public final Shapes getShapes() {
            return this.shapes;
        }

        public final Typography getTypography() {
            return this.typography;
        }

        public final int hashCode() {
            return this.motionScheme.hashCode() + ((this.shapes.hashCode() + ((this.typography.hashCode() + (this.colorScheme.hashCode() * 31)) * 31)) * 31);
        }

        public String toString() {
            return "Values(colorScheme=" + this.colorScheme + ", typography=" + this.typography + ", shapes=" + this.shapes + ", motionScheme=" + this.motionScheme + ')';
        }
    }

    @Deprecated
    public static /* synthetic */ void getLocalMotionScheme$annotations() {
    }

    public final ColorScheme getColorScheme(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-561618718, i, -1, "androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:130)");
        }
        ColorScheme colorScheme = ((Values) composer.consume(getLocalMaterialTheme())).getColorScheme();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return colorScheme;
    }

    public final CompositionLocal getLocalMaterialTheme() {
        return MaterialThemeKt._localMaterialTheme;
    }

    public final CompositionLocal getLocalMotionScheme() {
        return CompositionLocalKt.compositionLocalWithComputedDefaultOf(new MaterialTheme$$ExternalSyntheticLambda0());
    }

    public final MotionScheme getMotionScheme(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-506613891, i, -1, "androidx.compose.material3.MaterialTheme.<get-motionScheme> (MaterialTheme.kt:151)");
        }
        MotionScheme motionScheme = ((Values) composer.consume(getLocalMaterialTheme())).getMotionScheme();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return motionScheme;
    }

    public final Shapes getShapes(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(419509830, i, -1, "androidx.compose.material3.MaterialTheme.<get-shapes> (MaterialTheme.kt:146)");
        }
        Shapes shapes = ((Values) composer.consume(getLocalMaterialTheme())).getShapes();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return shapes;
    }

    public final Typography getTypography(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-942794935, i, -1, "androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:138)");
        }
        Typography typography = ((Values) composer.consume(getLocalMaterialTheme())).getTypography();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return typography;
    }
}
