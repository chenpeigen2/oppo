package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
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
public final /* synthetic */ class IconButtonKt$$ExternalSyntheticLambda9 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ IconToggleButtonColors f$5;
    public /* synthetic */ BorderStroke f$6;
    public /* synthetic */ MutableInteractionSource f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ int f$9;

    public /* synthetic */ IconButtonKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                Function1 function1 = this.f$1;
                IconToggleButtonShapes iconToggleButtonShapes = (IconToggleButtonShapes) this.f$2;
                Modifier modifier = this.f$3;
                boolean z2 = this.f$4;
                IconToggleButtonColors iconToggleButtonColors = this.f$5;
                BorderStroke borderStroke = this.f$6;
                MutableInteractionSource mutableInteractionSource = this.f$7;
                Function2 function2 = this.f$8;
                int i = this.f$9;
                int i2 = this.f$10;
                ((Integer) obj2).intValue();
                IconButtonKt.OutlinedIconToggleButton(z, function1, iconToggleButtonShapes, modifier, z2, iconToggleButtonColors, borderStroke, mutableInteractionSource, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                boolean z3 = this.f$0;
                Function1 function12 = this.f$1;
                Modifier modifier2 = this.f$3;
                boolean z4 = this.f$4;
                Shape shape = (Shape) this.f$2;
                IconToggleButtonColors iconToggleButtonColors2 = this.f$5;
                BorderStroke borderStroke2 = this.f$6;
                MutableInteractionSource mutableInteractionSource2 = this.f$7;
                Function2 function22 = this.f$8;
                int i3 = this.f$9;
                int i4 = this.f$10;
                ((Integer) obj2).intValue();
                IconButtonKt.OutlinedIconToggleButton(z3, function12, modifier2, z4, shape, iconToggleButtonColors2, borderStroke2, mutableInteractionSource2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
