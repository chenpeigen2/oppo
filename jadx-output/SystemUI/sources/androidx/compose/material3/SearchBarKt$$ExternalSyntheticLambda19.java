package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda19 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Shape f$10;
    public /* synthetic */ SearchBarColors f$11;
    public /* synthetic */ float f$12;
    public /* synthetic */ float f$13;
    public /* synthetic */ WindowInsets f$14;
    public /* synthetic */ MutableInteractionSource f$15;
    public /* synthetic */ Function3 f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        Function1 function1 = this.f$1;
        Function1 function12 = this.f$2;
        boolean z = this.f$3;
        Function1 function13 = this.f$4;
        Modifier modifier = this.f$5;
        boolean z2 = this.f$6;
        Function2 function2 = this.f$7;
        Function2 function22 = this.f$8;
        Function2 function23 = this.f$9;
        Shape shape = this.f$10;
        SearchBarColors searchBarColors = this.f$11;
        float f = this.f$12;
        float f2 = this.f$13;
        WindowInsets windowInsets = this.f$14;
        MutableInteractionSource mutableInteractionSource = this.f$15;
        Function3 function3 = this.f$16;
        int i = this.f$17;
        int i2 = this.f$18;
        int i3 = this.f$19;
        ((Integer) obj2).intValue();
        SearchBarKt.m1585SearchBarWuY5d9Q(str, function1, function12, z, function13, modifier, z2, function2, function22, function23, shape, searchBarColors, f, f2, windowInsets, mutableInteractionSource, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
