package androidx.compose.foundation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ImageKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Painter f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Alignment f$3;
    public /* synthetic */ ContentScale f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ ColorFilter f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Painter painter = this.f$0;
        String str = this.f$1;
        Modifier modifier = this.f$2;
        Alignment alignment = this.f$3;
        ContentScale contentScale = this.f$4;
        float f = this.f$5;
        ColorFilter colorFilter = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        ImageKt.Image(painter, str, modifier, alignment, contentScale, f, colorFilter, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
