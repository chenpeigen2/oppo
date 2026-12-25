package androidx.compose.material3;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda22 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TopAppBarState f$0;

    public /* synthetic */ AppBarKt$$ExternalSyntheticLambda22(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        TopAppBarState topAppBarState = this.f$0;
        switch (i) {
            case 0:
                topAppBarState.setHeightOffset(((Number) ((AnimationScope) obj).getValue()).floatValue());
                break;
            default:
                topAppBarState.setHeightOffsetLimit(-(((int) (((IntSize) obj).packedValue & 4294967295L)) - topAppBarState.getHeightOffset()));
                break;
        }
        return Unit.INSTANCE;
    }
}
