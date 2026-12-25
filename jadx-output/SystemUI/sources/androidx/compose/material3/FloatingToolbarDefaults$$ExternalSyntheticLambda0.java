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
public final /* synthetic */ class FloatingToolbarDefaults$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FloatingToolbarDefaults f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ MutableInteractionSource f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                FloatingToolbarDefaults floatingToolbarDefaults = this.f$0;
                Function0 function0 = this.f$1;
                Modifier modifier = this.f$2;
                Shape shape = this.f$3;
                long j = this.f$4;
                long j2 = this.f$5;
                MutableInteractionSource mutableInteractionSource = this.f$6;
                Function2 function2 = this.f$7;
                int i = this.f$8;
                int i2 = this.f$9;
                ((Integer) obj2).getClass();
                floatingToolbarDefaults.m1289VibrantFloatingActionButtonvRFhKjU(function0, modifier, shape, j, j2, mutableInteractionSource, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                FloatingToolbarDefaults floatingToolbarDefaults2 = this.f$0;
                Function0 function02 = this.f$1;
                Modifier modifier2 = this.f$2;
                Shape shape2 = this.f$3;
                long j3 = this.f$4;
                long j4 = this.f$5;
                MutableInteractionSource mutableInteractionSource2 = this.f$6;
                Function2 function22 = this.f$7;
                int i3 = this.f$8;
                int i4 = this.f$9;
                ((Integer) obj2).getClass();
                floatingToolbarDefaults2.m1288StandardFloatingActionButtonvRFhKjU(function02, modifier2, shape2, j3, j4, mutableInteractionSource2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
