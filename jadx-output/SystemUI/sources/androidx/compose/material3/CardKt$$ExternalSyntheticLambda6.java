package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CardKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Shape f$1;
    public /* synthetic */ CardColors f$2;
    public /* synthetic */ CardElevation f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Shape shape = this.f$1;
        CardColors cardColors = this.f$2;
        CardElevation cardElevation = this.f$3;
        Function3 function3 = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        CardKt.ElevatedCard(modifier, shape, cardColors, cardElevation, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
