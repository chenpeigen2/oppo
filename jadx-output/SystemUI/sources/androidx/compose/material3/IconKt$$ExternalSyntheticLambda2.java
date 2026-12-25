package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.painter.Painter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class IconKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Painter f$0;
    public /* synthetic */ ColorProducer f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Painter painter = this.f$0;
        ColorProducer colorProducer = this.f$1;
        String str = this.f$2;
        Modifier modifier = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        IconKt.Icon(painter, colorProducer, str, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
