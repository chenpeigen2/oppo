package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.material3.internal.PredictiveBackState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda63 implements Function2 {
    public /* synthetic */ SearchBarState f$0;
    public /* synthetic */ PredictiveBackState f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ Function3 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ PaddingValues f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Shape f$5;
    public /* synthetic */ SearchBarColors f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ WindowInsets f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SearchBarState searchBarState = this.f$0;
        PredictiveBackState predictiveBackState = this.f$1;
        Function2 function2 = this.f$2;
        PaddingValues paddingValues = this.f$3;
        Modifier modifier = this.f$4;
        Shape shape = this.f$5;
        SearchBarColors searchBarColors = this.f$6;
        float f = this.f$7;
        float f2 = this.f$8;
        WindowInsets windowInsets = this.f$9;
        boolean z = this.f$10;
        Function3 function3 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        ((Integer) obj2).getClass();
        SearchBarKt.m1584FullScreenSearchBarLayoutBXK5RNM(searchBarState, predictiveBackState, function2, paddingValues, modifier, shape, searchBarColors, f, f2, windowInsets, z, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
