package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.PathSpec;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UnifiedBatteryKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ PathSpec f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        Function0 function02 = this.f$1;
        Function0 function03 = this.f$2;
        PathSpec pathSpec = this.f$3;
        DrawScope drawScope = (DrawScope) obj;
        BatteryColors batteryColors = (BatteryColors) function0.invoke();
        long jMo6785getFill0d7_KjU = ((Boolean) function02.invoke()).booleanValue() ? batteryColors.mo6785getFill0d7_KjU() : !((Collection) function03.invoke()).isEmpty() ? batteryColors.mo6784getBackgroundWithGlyph0d7_KjU() : batteryColors.mo6783getBackgroundOnly0d7_KjU();
        float fMin = Math.min(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) / pathSpec.viewportWidth, Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) / pathSpec.viewportHeight);
        long jM2843getZeroF1C5BW0 = Offset.Companion.m2843getZeroF1C5BW0();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3242scale0AR0LA0(fMin, fMin, jM2843getZeroF1C5BW0);
            DrawScope.m3251drawPathLG529CI$default(drawScope, pathSpec.getPath(), jMo6785getFill0d7_KjU, null, 0, 60);
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, jMo3235getSizeNHjbRc);
            throw th;
        }
    }
}
