package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FloatingToolbarKt$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ float f$10;
    public /* synthetic */ Function3 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ FloatingToolbarColors f$3;
    public /* synthetic */ PaddingValues f$4;
    public /* synthetic */ FloatingToolbarScrollBehavior f$5;
    public /* synthetic */ Shape f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ FiniteAnimationSpec f$8;
    public /* synthetic */ float f$9;

    public /* synthetic */ FloatingToolbarKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                Function2 function2 = this.f$1;
                Modifier modifier = this.f$2;
                FloatingToolbarColors floatingToolbarColors = this.f$3;
                PaddingValues paddingValues = this.f$4;
                FloatingToolbarScrollBehavior floatingToolbarScrollBehavior = this.f$5;
                Shape shape = this.f$6;
                int i = this.f$7;
                FiniteAnimationSpec finiteAnimationSpec = this.f$8;
                float f = this.f$9;
                float f2 = this.f$10;
                Function3 function3 = this.f$11;
                int i2 = this.f$12;
                int i3 = this.f$13;
                int i4 = this.f$14;
                ((Integer) obj2).intValue();
                FloatingToolbarKt.m1319HorizontalFloatingToolbarekznXB8(z, function2, modifier, floatingToolbarColors, paddingValues, floatingToolbarScrollBehavior, shape, i, finiteAnimationSpec, f, f2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
                break;
            default:
                boolean z2 = this.f$0;
                Function2 function22 = this.f$1;
                Modifier modifier2 = this.f$2;
                FloatingToolbarColors floatingToolbarColors2 = this.f$3;
                PaddingValues paddingValues2 = this.f$4;
                FloatingToolbarScrollBehavior floatingToolbarScrollBehavior2 = this.f$5;
                Shape shape2 = this.f$6;
                int i5 = this.f$7;
                FiniteAnimationSpec finiteAnimationSpec2 = this.f$8;
                float f3 = this.f$9;
                float f4 = this.f$10;
                Function3 function32 = this.f$11;
                int i6 = this.f$12;
                int i7 = this.f$13;
                int i8 = this.f$14;
                ((Integer) obj2).intValue();
                FloatingToolbarKt.m1323VerticalFloatingToolbarNTTHHFE(z2, function22, modifier2, floatingToolbarColors2, paddingValues2, floatingToolbarScrollBehavior2, shape2, i5, finiteAnimationSpec2, f3, f4, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i6 | 1), RecomposeScopeImplKt.updateChangedFlags(i7), i8);
                break;
        }
        return Unit.INSTANCE;
    }
}
