package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class IconButtonKt$$ExternalSyntheticLambda26 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ IconToggleButtonColors f$4;
    public /* synthetic */ MutableInteractionSource f$5;
    public /* synthetic */ Shape f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Function1 function1 = this.f$1;
        Modifier modifier = this.f$2;
        boolean z2 = this.f$3;
        IconToggleButtonColors iconToggleButtonColors = this.f$4;
        MutableInteractionSource mutableInteractionSource = this.f$5;
        Shape shape = this.f$6;
        Function2 function2 = this.f$7;
        int i = this.f$8;
        ((Integer) obj2).getClass();
        IconButtonKt.IconToggleButtonImpl(z, function1, modifier, z2, iconToggleButtonColors, mutableInteractionSource, shape, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
