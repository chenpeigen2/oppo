package androidx.compose.material3;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda26 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ AppBarKt$$ExternalSyntheticLambda26(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                BottomAppBarStateImpl bottomAppBarStateImpl = (BottomAppBarStateImpl) ((BottomAppBarScrollBehavior) obj2).getState();
                bottomAppBarStateImpl.setHeightOffset(bottomAppBarStateImpl.getHeightOffset() - fFloatValue);
                break;
            case 1:
                ((Placeable.PlacementScope) obj).place((Placeable) obj2, 0, 0, 0.0f);
                break;
            default:
                ((BottomAppBarStateImpl) obj2).setHeightOffset(((Number) ((AnimationScope) obj).getValue()).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
