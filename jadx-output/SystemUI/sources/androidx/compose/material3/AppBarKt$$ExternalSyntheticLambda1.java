package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ PaddingValues f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ Alignment.Horizontal f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ WindowInsets f$7;
    public /* synthetic */ TopAppBarColors f$8;
    public /* synthetic */ TopAppBarScrollBehavior f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        Function2 function22 = this.f$1;
        Modifier modifier = this.f$2;
        Function2 function23 = this.f$3;
        Function3 function3 = this.f$4;
        Alignment.Horizontal horizontal = this.f$5;
        float f = this.f$6;
        WindowInsets windowInsets = this.f$7;
        TopAppBarColors topAppBarColors = this.f$8;
        TopAppBarScrollBehavior topAppBarScrollBehavior = this.f$9;
        PaddingValues paddingValues = this.f$10;
        int i = this.f$11;
        int i2 = this.f$12;
        int i3 = this.f$13;
        ((Integer) obj2).intValue();
        AppBarKt.m1054TopAppBar121YqSk(function2, function22, modifier, function23, function3, horizontal, f, windowInsets, topAppBarColors, topAppBarScrollBehavior, paddingValues, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
