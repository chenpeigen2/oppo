package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FloatingToolbarKt$$ExternalSyntheticLambda16 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ float f$11;
    public /* synthetic */ float f$12;
    public /* synthetic */ Function3 f$13;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ FloatingToolbarColors f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ PaddingValues f$5;
    public /* synthetic */ FloatingToolbarScrollBehavior f$6;
    public /* synthetic */ Shape f$7;
    public /* synthetic */ FiniteAnimationSpec f$8;
    public /* synthetic */ Function2 f$9;

    public /* synthetic */ FloatingToolbarKt$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                FloatingToolbarKt.m1325VerticalFloatingToolbarWithFabLayoutNur2B3k(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$13, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(24577));
                break;
            default:
                ((Integer) obj2).getClass();
                FloatingToolbarKt.m1321HorizontalFloatingToolbarWithFabLayoutz3vpotQ(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$13, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(24577));
                break;
        }
        return Unit.INSTANCE;
    }
}
