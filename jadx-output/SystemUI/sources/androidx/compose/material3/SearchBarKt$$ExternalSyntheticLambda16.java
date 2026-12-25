package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.window.DialogProperties;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda16 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ SearchBarColors f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ DialogProperties f$8;
    public /* synthetic */ Function3 f$9;

    public /* synthetic */ SearchBarKt$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SearchBarState searchBarState = this.f$0;
                Function2 function2 = this.f$1;
                Modifier modifier = this.f$2;
                Shape shape = this.f$3;
                SearchBarColors searchBarColors = this.f$4;
                float f = this.f$5;
                float f2 = this.f$6;
                Function2 function22 = this.f$7;
                DialogProperties dialogProperties = this.f$8;
                Function3 function3 = this.f$9;
                int i = this.f$10;
                int i2 = this.f$11;
                ((Integer) obj2).intValue();
                SearchBarKt.m1582ExpandedFullScreenContainedSearchBar_UtchM0(searchBarState, function2, modifier, shape, searchBarColors, f, f2, function22, dialogProperties, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                SearchBarState searchBarState2 = this.f$0;
                Function2 function23 = this.f$1;
                Modifier modifier2 = this.f$2;
                Shape shape2 = this.f$3;
                SearchBarColors searchBarColors2 = this.f$4;
                float f3 = this.f$5;
                float f4 = this.f$6;
                Function2 function24 = this.f$7;
                DialogProperties dialogProperties2 = this.f$8;
                Function3 function32 = this.f$9;
                int i3 = this.f$10;
                int i4 = this.f$11;
                ((Integer) obj2).intValue();
                SearchBarKt.m1583ExpandedFullScreenSearchBar_UtchM0(searchBarState2, function23, modifier2, shape2, searchBarColors2, f3, f4, function24, dialogProperties2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
