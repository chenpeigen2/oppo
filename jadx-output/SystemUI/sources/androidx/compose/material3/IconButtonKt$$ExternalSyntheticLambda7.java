package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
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
public final /* synthetic */ class IconButtonKt$$ExternalSyntheticLambda7 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ IconButtonColors f$4;
    public /* synthetic */ BorderStroke f$5;
    public /* synthetic */ MutableInteractionSource f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                IconButtonShapes iconButtonShapes = (IconButtonShapes) this.f$1;
                Modifier modifier = this.f$2;
                boolean z = this.f$3;
                IconButtonColors iconButtonColors = this.f$4;
                BorderStroke borderStroke = this.f$5;
                MutableInteractionSource mutableInteractionSource = this.f$6;
                Function2 function2 = this.f$7;
                int i = this.f$8;
                int i2 = this.f$9;
                ((Integer) obj2).intValue();
                IconButtonKt.OutlinedIconButton(function0, iconButtonShapes, modifier, z, iconButtonColors, borderStroke, mutableInteractionSource, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Function0 function02 = this.f$0;
                Modifier modifier2 = this.f$2;
                boolean z2 = this.f$3;
                Shape shape = (Shape) this.f$1;
                IconButtonColors iconButtonColors2 = this.f$4;
                BorderStroke borderStroke2 = this.f$5;
                MutableInteractionSource mutableInteractionSource2 = this.f$6;
                Function2 function22 = this.f$7;
                int i3 = this.f$8;
                int i4 = this.f$9;
                ((Integer) obj2).intValue();
                IconButtonKt.OutlinedIconButton(function02, modifier2, z2, shape, iconButtonColors2, borderStroke2, mutableInteractionSource2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
