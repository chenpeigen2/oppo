package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class IconButtonKt$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ IconToggleButtonShapes f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ IconToggleButtonColors f$5;
    public /* synthetic */ MutableInteractionSource f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                Function1 function1 = this.f$1;
                IconToggleButtonShapes iconToggleButtonShapes = this.f$2;
                Modifier modifier = this.f$3;
                boolean z2 = this.f$4;
                IconToggleButtonColors iconToggleButtonColors = this.f$5;
                MutableInteractionSource mutableInteractionSource = this.f$6;
                Function2 function2 = this.f$7;
                int i = this.f$8;
                int i2 = this.f$9;
                ((Integer) obj2).intValue();
                IconButtonKt.FilledIconToggleButton(z, function1, iconToggleButtonShapes, modifier, z2, iconToggleButtonColors, mutableInteractionSource, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            case 1:
                boolean z3 = this.f$0;
                Function1 function12 = this.f$1;
                IconToggleButtonShapes iconToggleButtonShapes2 = this.f$2;
                Modifier modifier2 = this.f$3;
                boolean z4 = this.f$4;
                IconToggleButtonColors iconToggleButtonColors2 = this.f$5;
                MutableInteractionSource mutableInteractionSource2 = this.f$6;
                Function2 function22 = this.f$7;
                int i3 = this.f$8;
                int i4 = this.f$9;
                ((Integer) obj2).intValue();
                IconButtonKt.FilledTonalIconToggleButton(z3, function12, iconToggleButtonShapes2, modifier2, z4, iconToggleButtonColors2, mutableInteractionSource2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            default:
                boolean z5 = this.f$0;
                Function1 function13 = this.f$1;
                IconToggleButtonShapes iconToggleButtonShapes3 = this.f$2;
                Modifier modifier3 = this.f$3;
                boolean z6 = this.f$4;
                IconToggleButtonColors iconToggleButtonColors3 = this.f$5;
                MutableInteractionSource mutableInteractionSource3 = this.f$6;
                Function2 function23 = this.f$7;
                int i5 = this.f$8;
                int i6 = this.f$9;
                ((Integer) obj2).intValue();
                IconButtonKt.IconToggleButton(z5, function13, iconToggleButtonShapes3, modifier3, z6, iconToggleButtonColors3, mutableInteractionSource3, function23, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
