package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class WrapContentElement$Companion$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                return IntOffset.m4547boximpl(((Alignment.Horizontal) obj3).align(0, (int) (((IntSize) obj).packedValue >> 32), (LayoutDirection) obj2) << 32);
            case 1:
                return IntOffset.m4547boximpl(((Alignment.Vertical) obj3).align(0, (int) (((IntSize) obj).packedValue & 4294967295L)) & 4294967295L);
            default:
                return IntOffset.m4547boximpl(((Alignment) obj3).mo2714alignKFBX0sM(IntSize.Companion.m4577getZeroYbymL2g(), ((IntSize) obj).packedValue, (LayoutDirection) obj2));
        }
    }
}
