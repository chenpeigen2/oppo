package androidx.compose.material3;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MinimumInteractiveModifierNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        ((Placeable.PlacementScope) obj).place(this.f$1, MathKt.roundToInt((i - r1.getWidth()) / 2.0f), MathKt.roundToInt((this.f$2 - r1.getHeight()) / 2.0f), 0.0f);
        return Unit.INSTANCE;
    }
}
