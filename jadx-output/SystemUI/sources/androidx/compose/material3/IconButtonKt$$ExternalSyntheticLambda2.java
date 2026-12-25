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
public final /* synthetic */ class IconButtonKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ IconButtonColors f$3;
    public /* synthetic */ MutableInteractionSource f$4;
    public /* synthetic */ Shape f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                Modifier modifier = this.f$1;
                boolean z = this.f$2;
                IconButtonColors iconButtonColors = this.f$3;
                MutableInteractionSource mutableInteractionSource = this.f$4;
                Shape shape = this.f$5;
                Function2 function2 = this.f$6;
                int i = this.f$7;
                int i2 = this.f$8;
                ((Integer) obj2).intValue();
                IconButtonKt.IconButton(function0, modifier, z, iconButtonColors, mutableInteractionSource, shape, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            case 1:
                Function0 function02 = this.f$0;
                Modifier modifier2 = this.f$1;
                boolean z2 = this.f$2;
                Shape shape2 = this.f$5;
                IconButtonColors iconButtonColors2 = this.f$3;
                MutableInteractionSource mutableInteractionSource2 = this.f$4;
                Function2 function22 = this.f$6;
                int i3 = this.f$7;
                int i4 = this.f$8;
                ((Integer) obj2).intValue();
                IconButtonKt.FilledTonalIconButton(function02, modifier2, z2, shape2, iconButtonColors2, mutableInteractionSource2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            default:
                Function0 function03 = this.f$0;
                Modifier modifier3 = this.f$1;
                boolean z3 = this.f$2;
                Shape shape3 = this.f$5;
                IconButtonColors iconButtonColors3 = this.f$3;
                MutableInteractionSource mutableInteractionSource3 = this.f$4;
                Function2 function23 = this.f$6;
                int i5 = this.f$7;
                int i6 = this.f$8;
                ((Integer) obj2).intValue();
                IconButtonKt.FilledIconButton(function03, modifier3, z3, shape3, iconButtonColors3, mutableInteractionSource3, function23, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
