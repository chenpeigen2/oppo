package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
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
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda14 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Object f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ PaddingValues f$6;
    public /* synthetic */ WindowInsets f$7;
    public /* synthetic */ BottomAppBarScrollBehavior f$8;
    public /* synthetic */ int f$9;

    public /* synthetic */ AppBarKt$$ExternalSyntheticLambda14(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function3 function3 = this.f$0;
                Modifier modifier = this.f$1;
                Function2 function2 = (Function2) this.f$2;
                long j = this.f$3;
                long j2 = this.f$4;
                float f = this.f$5;
                PaddingValues paddingValues = this.f$6;
                WindowInsets windowInsets = this.f$7;
                BottomAppBarScrollBehavior bottomAppBarScrollBehavior = this.f$8;
                int i = this.f$9;
                int i2 = this.f$10;
                ((Integer) obj2).intValue();
                AppBarKt.m1045BottomAppBarqhFBPw4(function3, modifier, function2, j, j2, f, paddingValues, windowInsets, bottomAppBarScrollBehavior, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Modifier modifier2 = this.f$1;
                long j3 = this.f$3;
                long j4 = this.f$4;
                PaddingValues paddingValues2 = this.f$6;
                Arrangement.Horizontal horizontal = (Arrangement.Horizontal) this.f$2;
                float f2 = this.f$5;
                WindowInsets windowInsets2 = this.f$7;
                BottomAppBarScrollBehavior bottomAppBarScrollBehavior2 = this.f$8;
                Function3 function32 = this.f$0;
                int i3 = this.f$9;
                int i4 = this.f$10;
                ((Integer) obj2).intValue();
                AppBarKt.m1048FlexibleBottomAppBarwBhsO_E(modifier2, j3, j4, paddingValues2, horizontal, f2, windowInsets2, bottomAppBarScrollBehavior2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
