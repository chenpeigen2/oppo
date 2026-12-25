package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.DpKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FloatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ Placeable f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ Placeable f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ Shape f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                float f = this.f$0;
                float f2 = this.f$1;
                State state = this.f$2;
                Placeable placeable = this.f$3;
                int i = this.f$4;
                int i2 = this.f$5;
                Placeable placeable2 = this.f$6;
                int i3 = this.f$7;
                int i4 = this.f$8;
                Shape shape = this.f$9;
                Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
                float fFloatValue = ((Number) state.getValue()).floatValue();
                float fM4524lerpMdfbLM = DpKt.m4524lerpMdfbLM(f, f2, fFloatValue <= 1.0f ? fFloatValue : 1.0f);
                FloatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda1 floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda1 = new FloatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda1(0);
                floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda1.f$0 = fM4524lerpMdfbLM;
                floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda1.f$1 = shape;
                VarHandle.storeStoreFence();
                Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope, placeable, i, i2, 0.0f, floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda1, 4, (Object) null);
                Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, i3, i4, 0.0f, 4, null);
                break;
            default:
                float f3 = this.f$0;
                float f4 = this.f$1;
                State state2 = this.f$2;
                Placeable placeable3 = this.f$3;
                int i5 = this.f$4;
                int i6 = this.f$5;
                Placeable placeable4 = this.f$6;
                int i7 = this.f$7;
                int i8 = this.f$8;
                Shape shape2 = this.f$9;
                Placeable.PlacementScope placementScope2 = (Placeable.PlacementScope) obj;
                float fFloatValue2 = ((Number) state2.getValue()).floatValue();
                float fM4524lerpMdfbLM2 = DpKt.m4524lerpMdfbLM(f3, f4, fFloatValue2 <= 1.0f ? fFloatValue2 : 1.0f);
                FloatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda1 floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda12 = new FloatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda1(1);
                floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda12.f$0 = fM4524lerpMdfbLM2;
                floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda12.f$1 = shape2;
                VarHandle.storeStoreFence();
                Placeable.PlacementScope.placeRelativeWithLayer$default(placementScope2, placeable3, i5, i6, 0.0f, floatingToolbarKt$VerticalFloatingToolbarWithFabLayout$3$1$$ExternalSyntheticLambda12, 4, (Object) null);
                Placeable.PlacementScope.placeRelative$default(placementScope2, placeable4, i7, i8, 0.0f, 4, null);
                break;
        }
        return Unit.INSTANCE;
    }
}
