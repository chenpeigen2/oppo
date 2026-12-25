package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TooltipKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ TooltipScope f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Shape f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ Shape f$6;
    public /* synthetic */ RichTooltipColors f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TooltipScope tooltipScope = this.f$0;
        Modifier modifier = this.f$1;
        Function2 function2 = this.f$2;
        Function2 function22 = this.f$3;
        Shape shape = this.f$4;
        float f = this.f$5;
        Shape shape2 = this.f$6;
        RichTooltipColors richTooltipColors = this.f$7;
        float f2 = this.f$8;
        float f3 = this.f$9;
        Function2 function23 = this.f$10;
        int i = this.f$11;
        int i2 = this.f$12;
        int i3 = this.f$13;
        ((Integer) obj2).intValue();
        TooltipKt.m1857RichTooltipEkvW5A0(tooltipScope, modifier, function2, function22, shape, f, shape2, richTooltipColors, f2, f3, function23, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
