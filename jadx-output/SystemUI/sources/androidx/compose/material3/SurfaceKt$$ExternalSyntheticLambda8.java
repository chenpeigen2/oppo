package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SurfaceKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ ColorProducer f$0;
    public /* synthetic */ ColorScheme f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ float f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ColorProducer colorProducer = this.f$0;
        ColorScheme colorScheme = this.f$1;
        boolean z = this.f$2;
        float f = this.f$3;
        DrawScope drawScope = (DrawScope) obj;
        long jMo1245invoke0d7_KjU = colorProducer.mo1245invoke0d7_KjU();
        long jM1189getSurface0d7_KjU = colorScheme.m1189getSurface0d7_KjU();
        Color.Companion companion = Color.Companion;
        if (ULong.m10838equalsimpl0(jMo1245invoke0d7_KjU, jM1189getSurface0d7_KjU) && z) {
            jMo1245invoke0d7_KjU = ColorSchemeKt.m1210surfaceColorAtElevation3ABfNKs(colorScheme, f);
        }
        DrawScope.m3253drawRectnJ9OG0$default(drawScope, jMo1245invoke0d7_KjU, 0L, 0L, 0.0f, null, null, 0, 126);
        return Unit.INSTANCE;
    }
}
