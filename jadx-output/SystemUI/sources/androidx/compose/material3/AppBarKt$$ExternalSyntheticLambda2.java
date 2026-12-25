package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ WindowInsets f$5;
    public /* synthetic */ TopAppBarColors f$6;
    public /* synthetic */ TopAppBarScrollBehavior f$7;
    public /* synthetic */ PaddingValues f$8;
    public /* synthetic */ int f$9;

    public /* synthetic */ AppBarKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function2 function2 = this.f$0;
                Modifier modifier = this.f$1;
                Function2 function22 = this.f$2;
                Function3 function3 = this.f$3;
                float f = this.f$4;
                WindowInsets windowInsets = this.f$5;
                TopAppBarColors topAppBarColors = this.f$6;
                TopAppBarScrollBehavior topAppBarScrollBehavior = this.f$7;
                PaddingValues paddingValues = this.f$8;
                int i = this.f$9;
                int i2 = this.f$10;
                ((Integer) obj2).intValue();
                AppBarKt.m1055TopAppBargNPyAyM(function2, modifier, function22, function3, f, windowInsets, topAppBarColors, topAppBarScrollBehavior, paddingValues, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Function2 function23 = this.f$0;
                Modifier modifier2 = this.f$1;
                Function2 function24 = this.f$2;
                Function3 function32 = this.f$3;
                float f2 = this.f$4;
                WindowInsets windowInsets2 = this.f$5;
                TopAppBarColors topAppBarColors2 = this.f$6;
                TopAppBarScrollBehavior topAppBarScrollBehavior2 = this.f$7;
                PaddingValues paddingValues2 = this.f$8;
                int i3 = this.f$9;
                int i4 = this.f$10;
                ((Integer) obj2).intValue();
                AppBarKt.m1047CenterAlignedTopAppBargNPyAyM(function23, modifier2, function24, function32, f2, windowInsets2, topAppBarColors2, topAppBarScrollBehavior2, paddingValues2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
