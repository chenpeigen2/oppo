package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MaterialThemeKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ ColorScheme f$0;
    public /* synthetic */ MotionScheme f$1;
    public /* synthetic */ Shapes f$2;
    public /* synthetic */ Typography f$3;
    public /* synthetic */ Function2 f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ColorScheme colorSchemeExpressiveLightColorScheme = this.f$0;
        MotionScheme motionSchemeExpressive = this.f$1;
        Shapes shapes = this.f$2;
        Typography typography = this.f$3;
        Function2 function2 = this.f$4;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1535649272, iIntValue, -1, "androidx.compose.material3.MaterialExpressiveTheme.<anonymous> (MaterialTheme.kt:277)");
            }
            if (colorSchemeExpressiveLightColorScheme == null) {
                colorSchemeExpressiveLightColorScheme = ColorSchemeKt.expressiveLightColorScheme();
            }
            ColorScheme colorScheme = colorSchemeExpressiveLightColorScheme;
            if (motionSchemeExpressive == null) {
                motionSchemeExpressive = MotionScheme.Companion.expressive();
            }
            MotionScheme motionScheme = motionSchemeExpressive;
            if (shapes == null) {
                shapes = new Shapes();
            }
            Shapes shapes2 = shapes;
            if (typography == null) {
                typography = new Typography();
            }
            MaterialThemeKt.MaterialTheme(colorScheme, motionScheme, shapes2, typography, function2, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
