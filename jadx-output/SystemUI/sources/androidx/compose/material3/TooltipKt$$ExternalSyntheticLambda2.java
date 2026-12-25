package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TooltipKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ TooltipScope f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Shape f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TooltipScope tooltipScope = this.f$0;
        Modifier modifier = this.f$1;
        Shape shape = this.f$2;
        float f = this.f$3;
        Shape shape2 = this.f$4;
        long j = this.f$5;
        long j2 = this.f$6;
        float f2 = this.f$7;
        float f3 = this.f$8;
        Function2 function2 = this.f$9;
        int i = this.f$10;
        int i2 = this.f$11;
        ((Integer) obj2).intValue();
        TooltipKt.m1856PlainTooltipgv3ox5I(tooltipScope, modifier, shape, f, shape2, j, j2, f2, f3, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
