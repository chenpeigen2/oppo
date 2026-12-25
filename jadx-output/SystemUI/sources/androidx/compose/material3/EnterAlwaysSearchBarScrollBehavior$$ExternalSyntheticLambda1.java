package androidx.compose.material3;

import androidx.compose.animation.core.AnimationScope;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EnterAlwaysSearchBarScrollBehavior$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EnterAlwaysSearchBarScrollBehavior f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        EnterAlwaysSearchBarScrollBehavior enterAlwaysSearchBarScrollBehavior = this.f$0;
        switch (i) {
            case 0:
                enterAlwaysSearchBarScrollBehavior.setScrollOffset(((Number) ((AnimationScope) obj).getValue()).floatValue());
                break;
            case 1:
                enterAlwaysSearchBarScrollBehavior.setScrollOffset(enterAlwaysSearchBarScrollBehavior.getScrollOffset() + ((Float) obj).floatValue());
                break;
            default:
                enterAlwaysSearchBarScrollBehavior.setScrollOffsetLimit(-((int) (((IntSize) obj).packedValue & 4294967295L)));
                break;
        }
        return Unit.INSTANCE;
    }
}
