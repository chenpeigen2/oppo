package androidx.compose.material3;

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
public final /* synthetic */ class FloatingToolbarKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function3 f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ FloatingToolbarColors f$2;
    public /* synthetic */ PaddingValues f$3;
    public /* synthetic */ FloatingToolbarScrollBehavior f$4;
    public /* synthetic */ Shape f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    public /* synthetic */ FloatingToolbarKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.f$0;
                Modifier modifier = this.f$1;
                FloatingToolbarColors floatingToolbarColors = this.f$2;
                PaddingValues paddingValues = this.f$3;
                FloatingToolbarScrollBehavior floatingToolbarScrollBehavior = this.f$4;
                Shape shape = this.f$5;
                Function3 function3 = this.f$6;
                Function3 function32 = this.f$7;
                float f = this.f$8;
                float f2 = this.f$9;
                Function3 function33 = this.f$10;
                int i = this.f$11;
                int i2 = this.f$12;
                int i3 = this.f$13;
                ((Integer) obj2).intValue();
                FloatingToolbarKt.m1322VerticalFloatingToolbarLJWHXA8(z, modifier, floatingToolbarColors, paddingValues, floatingToolbarScrollBehavior, shape, function3, function32, f, f2, function33, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                break;
            default:
                boolean z2 = this.f$0;
                Modifier modifier2 = this.f$1;
                FloatingToolbarColors floatingToolbarColors2 = this.f$2;
                PaddingValues paddingValues2 = this.f$3;
                FloatingToolbarScrollBehavior floatingToolbarScrollBehavior2 = this.f$4;
                Shape shape2 = this.f$5;
                Function3 function34 = this.f$6;
                Function3 function35 = this.f$7;
                float f3 = this.f$8;
                float f4 = this.f$9;
                Function3 function36 = this.f$10;
                int i4 = this.f$11;
                int i5 = this.f$12;
                int i6 = this.f$13;
                ((Integer) obj2).intValue();
                FloatingToolbarKt.m1318HorizontalFloatingToolbarLJWHXA8(z2, modifier2, floatingToolbarColors2, paddingValues2, floatingToolbarScrollBehavior2, shape2, function34, function35, f3, f4, function36, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
