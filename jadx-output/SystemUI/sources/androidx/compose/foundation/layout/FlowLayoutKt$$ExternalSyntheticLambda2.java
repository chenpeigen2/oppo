package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FlowLayoutKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Arrangement.Vertical f$1;
    public /* synthetic */ Arrangement.Horizontal f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ FlowLayoutOverflow f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    public /* synthetic */ FlowLayoutKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                Arrangement.Vertical vertical = this.f$1;
                Arrangement.Horizontal horizontal = this.f$2;
                Alignment.Horizontal horizontal2 = (Alignment.Horizontal) this.f$3;
                int i = this.f$4;
                int i2 = this.f$5;
                FlowColumnOverflow flowColumnOverflow = (FlowColumnOverflow) this.f$6;
                Function3 function3 = this.f$7;
                int i3 = this.f$8;
                int i4 = this.f$9;
                ((Integer) obj2).intValue();
                FlowLayoutKt.FlowColumn(modifier, vertical, horizontal, horizontal2, i, i2, flowColumnOverflow, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
            default:
                Modifier modifier2 = this.f$0;
                Arrangement.Horizontal horizontal3 = this.f$2;
                Arrangement.Vertical vertical2 = this.f$1;
                Alignment.Vertical vertical3 = (Alignment.Vertical) this.f$3;
                int i5 = this.f$4;
                int i6 = this.f$5;
                FlowRowOverflow flowRowOverflow = (FlowRowOverflow) this.f$6;
                Function3 function32 = this.f$7;
                int i7 = this.f$8;
                int i8 = this.f$9;
                ((Integer) obj2).intValue();
                FlowLayoutKt.FlowRow(modifier2, horizontal3, vertical2, vertical3, i5, i6, flowRowOverflow, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i7 | 1), i8);
                break;
        }
        return Unit.INSTANCE;
    }
}
