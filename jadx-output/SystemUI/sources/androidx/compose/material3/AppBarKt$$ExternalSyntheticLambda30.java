package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda30 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ WindowInsets f$10;
    public /* synthetic */ TopAppBarColors f$11;
    public /* synthetic */ TopAppBarScrollBehavior f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ TextStyle f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ TextStyle f$4;
    public /* synthetic */ Alignment.Horizontal f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ PaddingValues f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Function2 function2 = this.f$1;
        TextStyle textStyle = this.f$2;
        Function2 function22 = this.f$3;
        TextStyle textStyle2 = this.f$4;
        Alignment.Horizontal horizontal = this.f$5;
        Function2 function23 = this.f$6;
        Function3 function3 = this.f$7;
        float f = this.f$8;
        PaddingValues paddingValues = this.f$9;
        WindowInsets windowInsets = this.f$10;
        TopAppBarColors topAppBarColors = this.f$11;
        TopAppBarScrollBehavior topAppBarScrollBehavior = this.f$12;
        int i = this.f$13;
        int i2 = this.f$14;
        ((Integer) obj2).getClass();
        AppBarKt.m1053SingleRowTopAppBarTCVpFMg(modifier, function2, textStyle, function22, textStyle2, horizontal, function23, function3, f, paddingValues, windowInsets, topAppBarColors, topAppBarScrollBehavior, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
