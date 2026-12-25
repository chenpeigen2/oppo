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
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda29 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Arrangement.Horizontal f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ PaddingValues f$6;
    public /* synthetic */ WindowInsets f$7;
    public /* synthetic */ BottomAppBarScrollBehavior f$8;
    public /* synthetic */ Function3 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f = this.f$0;
        Arrangement.Horizontal horizontal = this.f$1;
        Modifier modifier = this.f$2;
        long j = this.f$3;
        long j2 = this.f$4;
        float f2 = this.f$5;
        PaddingValues paddingValues = this.f$6;
        WindowInsets windowInsets = this.f$7;
        BottomAppBarScrollBehavior bottomAppBarScrollBehavior = this.f$8;
        Function3 function3 = this.f$9;
        int i = this.f$10;
        ((Integer) obj2).getClass();
        AppBarKt.m1046BottomAppBarLayoutt5fmz9U(f, horizontal, modifier, j, j2, f2, paddingValues, windowInsets, bottomAppBarScrollBehavior, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
