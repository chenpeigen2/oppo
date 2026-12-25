package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BasicText_androidKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final ProvidableCompositionLocal<Executor> LocalBackgroundTextMeasurementExecutor = CompositionLocalKt.staticCompositionLocalOf(new BasicText_androidKt$$ExternalSyntheticLambda1());
    private static Boolean backingCoreCountSatisfactory;

    public static final void BackgroundTextMeasurement(AnnotatedString annotatedString, TextStyle textStyle, FontFamily.Resolver resolver, List<AnnotatedString.Range> list, Composer composer, int i) {
        int length;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-650368117, i, -1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:112)");
        }
        Executor executor = (Executor) composer.consume(LocalBackgroundTextMeasurementExecutor);
        if (executor == null || (length = annotatedString.getLength()) < 8 || length >= 1000 || !getCoreCountSatisfactory()) {
            composer.startReplaceGroup(-517090505);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-518737659);
            LayoutDirection layoutDirection = (LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection());
            Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
            try {
                BasicText_androidKt$$ExternalSyntheticLambda0 basicText_androidKt$$ExternalSyntheticLambda0 = new BasicText_androidKt$$ExternalSyntheticLambda0();
                basicText_androidKt$$ExternalSyntheticLambda0.f$0 = textStyle;
                basicText_androidKt$$ExternalSyntheticLambda0.f$1 = layoutDirection;
                basicText_androidKt$$ExternalSyntheticLambda0.f$2 = list;
                basicText_androidKt$$ExternalSyntheticLambda0.f$3 = annotatedString;
                basicText_androidKt$$ExternalSyntheticLambda0.f$4 = density;
                basicText_androidKt$$ExternalSyntheticLambda0.f$5 = resolver;
                VarHandle.storeStoreFence();
                executor.execute(basicText_androidKt$$ExternalSyntheticLambda0);
            } catch (RejectedExecutionException unused) {
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    public static final boolean getCoreCountSatisfactory() {
        if (backingCoreCountSatisfactory == null) {
            backingCoreCountSatisfactory = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
        }
        Boolean bool = backingCoreCountSatisfactory;
        bool.getClass();
        return bool.booleanValue();
    }

    public static /* synthetic */ void getCoreCountSatisfactory$annotations() {
    }

    public static final ProvidableCompositionLocal<Executor> getLocalBackgroundTextMeasurementExecutor() {
        return LocalBackgroundTextMeasurementExecutor;
    }

    public static final void BackgroundTextMeasurement(String str, TextStyle textStyle, FontFamily.Resolver resolver, Composer composer, int i) {
        int length;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1589371739, i, -1, "androidx.compose.foundation.text.BackgroundTextMeasurement (BasicText.android.kt:68)");
        }
        Executor executor = (Executor) composer.consume(LocalBackgroundTextMeasurementExecutor);
        if (executor != null && (length = str.length()) >= 8 && length < 1000 && getCoreCountSatisfactory()) {
            composer.startReplaceGroup(1254298614);
            LayoutDirection layoutDirection = (LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection());
            Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
            try {
                BasicText_androidKt$$ExternalSyntheticLambda2 basicText_androidKt$$ExternalSyntheticLambda2 = new BasicText_androidKt$$ExternalSyntheticLambda2();
                basicText_androidKt$$ExternalSyntheticLambda2.f$0 = textStyle;
                basicText_androidKt$$ExternalSyntheticLambda2.f$1 = layoutDirection;
                basicText_androidKt$$ExternalSyntheticLambda2.f$2 = str;
                basicText_androidKt$$ExternalSyntheticLambda2.f$3 = density;
                basicText_androidKt$$ExternalSyntheticLambda2.f$4 = resolver;
                VarHandle.storeStoreFence();
                executor.execute(basicText_androidKt$$ExternalSyntheticLambda2);
            } catch (RejectedExecutionException unused) {
            }
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1255914055);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
