package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ ListItemShapes f$1;
    public /* synthetic */ String f$10;
    public /* synthetic */ ListItemColors f$11;
    public /* synthetic */ ListItemElevation f$12;
    public /* synthetic */ PaddingValues f$13;
    public /* synthetic */ MutableInteractionSource f$14;
    public /* synthetic */ Function2 f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Alignment.Vertical f$8;
    public /* synthetic */ Function0 f$9;

    public /* synthetic */ ListItemKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                ListItemShapes listItemShapes = this.f$1;
                Modifier modifier = this.f$2;
                boolean z = this.f$3;
                Function2 function2 = this.f$4;
                Function2 function22 = this.f$5;
                Function2 function23 = this.f$6;
                Function2 function24 = this.f$7;
                Alignment.Vertical vertical = this.f$8;
                Function0 function02 = this.f$9;
                String str = this.f$10;
                ListItemColors listItemColors = this.f$11;
                ListItemElevation listItemElevation = this.f$12;
                PaddingValues paddingValues = this.f$13;
                MutableInteractionSource mutableInteractionSource = this.f$14;
                Function2 function25 = this.f$15;
                int i = this.f$16;
                int i2 = this.f$17;
                int i3 = this.f$18;
                ((Integer) obj2).intValue();
                ListItemKt.SegmentedListItem(function0, listItemShapes, modifier, z, function2, function22, function23, function24, vertical, function02, str, listItemColors, listItemElevation, paddingValues, mutableInteractionSource, function25, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                break;
            default:
                Function0 function03 = this.f$0;
                Modifier modifier2 = this.f$2;
                boolean z2 = this.f$3;
                Function2 function26 = this.f$4;
                Function2 function27 = this.f$5;
                Function2 function28 = this.f$6;
                Function2 function29 = this.f$7;
                Alignment.Vertical vertical2 = this.f$8;
                Function0 function04 = this.f$9;
                String str2 = this.f$10;
                ListItemShapes listItemShapes2 = this.f$1;
                ListItemColors listItemColors2 = this.f$11;
                ListItemElevation listItemElevation2 = this.f$12;
                PaddingValues paddingValues2 = this.f$13;
                MutableInteractionSource mutableInteractionSource2 = this.f$14;
                Function2 function210 = this.f$15;
                int i4 = this.f$16;
                int i5 = this.f$17;
                int i6 = this.f$18;
                ((Integer) obj2).intValue();
                ListItemKt.ListItem(function03, modifier2, z2, function26, function27, function28, function29, vertical2, function04, str2, listItemShapes2, listItemColors2, listItemElevation2, paddingValues2, mutableInteractionSource2, function210, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
