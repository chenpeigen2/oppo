package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CardKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Shape f$1;
    public /* synthetic */ CardColors f$2;
    public /* synthetic */ CardElevation f$3;
    public /* synthetic */ BorderStroke f$4;
    public /* synthetic */ Function3 f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                Shape shape = this.f$1;
                CardColors cardColors = this.f$2;
                CardElevation cardElevation = this.f$3;
                BorderStroke borderStroke = this.f$4;
                Function3 function3 = this.f$5;
                int i = this.f$6;
                int i2 = this.f$7;
                ((Integer) obj2).intValue();
                CardKt.OutlinedCard(modifier, shape, cardColors, cardElevation, borderStroke, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Modifier modifier2 = this.f$0;
                Shape shape2 = this.f$1;
                CardColors cardColors2 = this.f$2;
                CardElevation cardElevation2 = this.f$3;
                BorderStroke borderStroke2 = this.f$4;
                Function3 function32 = this.f$5;
                int i3 = this.f$6;
                int i4 = this.f$7;
                ((Integer) obj2).intValue();
                CardKt.Card(modifier2, shape2, cardColors2, cardElevation2, borderStroke2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
