package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ TopAppBarScrollBehavior f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ Function f$2;
    public /* synthetic */ Function f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ Alignment.Horizontal f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ WindowInsets f$8;
    public /* synthetic */ TopAppBarColors f$9;

    public /* synthetic */ AppBarKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function2 function2 = this.f$0;
                Modifier modifier = this.f$1;
                Function2 function22 = (Function2) this.f$2;
                Function2 function23 = (Function2) this.f$3;
                Function3 function3 = this.f$4;
                Alignment.Horizontal horizontal = this.f$5;
                float f = this.f$6;
                float f2 = this.f$7;
                WindowInsets windowInsets = this.f$8;
                TopAppBarColors topAppBarColors = this.f$9;
                TopAppBarScrollBehavior topAppBarScrollBehavior = this.f$10;
                int i = this.f$11;
                int i2 = this.f$12;
                int i3 = this.f$13;
                ((Integer) obj2).intValue();
                AppBarKt.m1051MediumFlexibleTopAppBareXZ4JBQ(function2, modifier, function22, function23, function3, horizontal, f, f2, windowInsets, topAppBarColors, topAppBarScrollBehavior, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
                break;
            case 1:
                Function2 function24 = this.f$0;
                Modifier modifier2 = this.f$1;
                Function2 function25 = (Function2) this.f$2;
                Function2 function26 = (Function2) this.f$3;
                Function3 function32 = this.f$4;
                Alignment.Horizontal horizontal2 = this.f$5;
                float f3 = this.f$6;
                float f4 = this.f$7;
                WindowInsets windowInsets2 = this.f$8;
                TopAppBarColors topAppBarColors2 = this.f$9;
                TopAppBarScrollBehavior topAppBarScrollBehavior2 = this.f$10;
                int i4 = this.f$11;
                int i5 = this.f$12;
                int i6 = this.f$13;
                ((Integer) obj2).intValue();
                AppBarKt.m1049LargeFlexibleTopAppBareXZ4JBQ(function24, modifier2, function25, function26, function32, horizontal2, f3, f4, windowInsets2, topAppBarColors2, topAppBarScrollBehavior2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
                break;
            default:
                Function3 function33 = this.f$4;
                Modifier modifier3 = this.f$1;
                Function3 function34 = (Function3) this.f$2;
                Function2 function27 = this.f$0;
                Function3 function35 = (Function3) this.f$3;
                Alignment.Horizontal horizontal3 = this.f$5;
                float f5 = this.f$6;
                float f6 = this.f$7;
                WindowInsets windowInsets3 = this.f$8;
                TopAppBarColors topAppBarColors3 = this.f$9;
                TopAppBarScrollBehavior topAppBarScrollBehavior3 = this.f$10;
                int i7 = this.f$11;
                int i8 = this.f$12;
                int i9 = this.f$13;
                ((Integer) obj2).intValue();
                AppBarKt.m1057TwoRowsTopAppBareXZ4JBQ(function33, modifier3, function34, function27, function35, horizontal3, f5, f6, windowInsets3, topAppBarColors3, topAppBarScrollBehavior3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i7 | 1), RecomposeScopeImplKt.updateChangedFlags(i8), i9);
                break;
        }
        return Unit.INSTANCE;
    }
}
