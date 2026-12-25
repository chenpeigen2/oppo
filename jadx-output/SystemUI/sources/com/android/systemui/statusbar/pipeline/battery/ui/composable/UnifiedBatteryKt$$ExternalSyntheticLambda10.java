package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryGlyph;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ BatteryGlyph f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Stroke f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        long j;
        BatteryGlyph batteryGlyph = this.f$0;
        Function0 function0 = this.f$1;
        Stroke stroke = this.f$2;
        DrawScope drawScope = (DrawScope) obj;
        float fMin = Math.min(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) / batteryGlyph.getWidth(), Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) / batteryGlyph.getHeight());
        BatteryColors batteryColors = (BatteryColors) function0.invoke();
        long jM2843getZeroF1C5BW0 = Offset.Companion.m2843getZeroF1C5BW0();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3242scale0AR0LA0(fMin, fMin, jM2843getZeroF1C5BW0);
            DrawScope.m3251drawPathLG529CI$default(drawScope, batteryGlyph.getPath(), Color.Companion.m3018getBlack0d7_KjU(), stroke, BlendMode.Companion.m2939getClear0nO6VwU(), 20);
            Path path = batteryGlyph.getPath();
            j = jMo3235getSizeNHjbRc;
            try {
                DrawScope.m3251drawPathLG529CI$default(drawScope, path, batteryColors.mo6782getAttribution0d7_KjU(), null, 0, 60);
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j = jMo3235getSizeNHjbRc;
        }
    }
}
