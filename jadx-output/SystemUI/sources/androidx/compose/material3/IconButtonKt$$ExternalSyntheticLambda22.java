package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class IconButtonKt$$ExternalSyntheticLambda22 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ IconButtonColors f$4;
    public /* synthetic */ MutableInteractionSource f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Function0 function0 = this.f$1;
        boolean z = this.f$2;
        Shape shape = this.f$3;
        IconButtonColors iconButtonColors = this.f$4;
        MutableInteractionSource mutableInteractionSource = this.f$5;
        Function2 function2 = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).intValue();
        IconButtonKt.IconButtonImpl(modifier, function0, z, shape, iconButtonColors, mutableInteractionSource, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
