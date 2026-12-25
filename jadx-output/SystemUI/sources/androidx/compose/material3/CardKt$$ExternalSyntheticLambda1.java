package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CardKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ CardColors f$4;
    public /* synthetic */ CardElevation f$5;
    public /* synthetic */ BorderStroke f$6;
    public /* synthetic */ MutableInteractionSource f$7;
    public /* synthetic */ Function3 f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                Modifier modifier = this.f$1;
                boolean z = this.f$2;
                Shape shape = this.f$3;
                CardColors cardColors = this.f$4;
                CardElevation cardElevation = this.f$5;
                BorderStroke borderStroke = this.f$6;
                MutableInteractionSource mutableInteractionSource = this.f$7;
                Function3 function3 = this.f$8;
                int i = this.f$9;
                int i2 = this.f$10;
                ((Integer) obj2).intValue();
                CardKt.Card(function0, modifier, z, shape, cardColors, cardElevation, borderStroke, mutableInteractionSource, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Function0 function02 = this.f$0;
                Modifier modifier2 = this.f$1;
                boolean z2 = this.f$2;
                Shape shape2 = this.f$3;
                CardColors cardColors2 = this.f$4;
                CardElevation cardElevation2 = this.f$5;
                BorderStroke borderStroke2 = this.f$6;
                MutableInteractionSource mutableInteractionSource2 = this.f$7;
                Function3 function32 = this.f$8;
                int i3 = this.f$9;
                int i4 = this.f$10;
                ((Integer) obj2).intValue();
                CardKt.OutlinedCard(function02, modifier2, z2, shape2, cardColors2, cardElevation2, borderStroke2, mutableInteractionSource2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
