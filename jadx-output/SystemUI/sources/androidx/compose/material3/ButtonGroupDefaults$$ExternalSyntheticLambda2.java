package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ButtonGroupDefaults$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ButtonGroupDefaults f$0;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ IconButtonColors f$5;
    public /* synthetic */ MutableInteractionSource f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ButtonGroupDefaults buttonGroupDefaults = this.f$0;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        Shape shape = this.f$4;
        IconButtonColors iconButtonColors = this.f$5;
        MutableInteractionSource mutableInteractionSource = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).getClass();
        buttonGroupDefaults.OverflowIndicator(null, modifier, z, shape, iconButtonColors, mutableInteractionSource, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
