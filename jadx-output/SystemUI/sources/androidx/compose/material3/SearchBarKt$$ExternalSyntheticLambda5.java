package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ WindowInsets f$10;
    public /* synthetic */ Function3 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ Object f$2;
    public /* synthetic */ Object f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Shape f$6;
    public /* synthetic */ Object f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    public /* synthetic */ SearchBarKt$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Animatable animatable = (Animatable) this.f$0;
                MutableFloatState mutableFloatState = (MutableFloatState) this.f$1;
                MutableState mutableState = (MutableState) this.f$2;
                MutableState mutableState2 = (MutableState) this.f$3;
                Modifier modifier = this.f$4;
                Function2 function2 = this.f$5;
                Shape shape = this.f$6;
                SearchBarColors searchBarColors = (SearchBarColors) this.f$7;
                float f = this.f$8;
                float f2 = this.f$9;
                WindowInsets windowInsets = this.f$10;
                Function3 function3 = this.f$11;
                int i = this.f$12;
                int i2 = this.f$13;
                int i3 = this.f$14;
                ((Integer) obj2).intValue();
                SearchBarKt.m1588SearchBarImplj1jLAyQ(animatable, mutableFloatState, mutableState, mutableState2, modifier, function2, shape, searchBarColors, f, f2, windowInsets, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                break;
            default:
                SearchBarState searchBarState = (SearchBarState) this.f$0;
                Function2 function22 = this.f$5;
                Modifier modifier2 = this.f$4;
                Function2 function23 = (Function2) this.f$1;
                Function3 function32 = this.f$11;
                Shape shape2 = this.f$6;
                AppBarWithSearchColors appBarWithSearchColors = (AppBarWithSearchColors) this.f$2;
                float f3 = this.f$8;
                float f4 = this.f$9;
                PaddingValues paddingValues = (PaddingValues) this.f$3;
                WindowInsets windowInsets2 = this.f$10;
                SearchBarScrollBehavior searchBarScrollBehavior = (SearchBarScrollBehavior) this.f$7;
                int i4 = this.f$12;
                int i5 = this.f$13;
                int i6 = this.f$14;
                ((Integer) obj2).intValue();
                SearchBarKt.m1574AppBarWithSearchii5sN6A(searchBarState, function22, modifier2, function23, function32, shape2, appBarWithSearchColors, f3, f4, paddingValues, windowInsets2, searchBarScrollBehavior, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                break;
        }
        return Unit.INSTANCE;
    }
}
