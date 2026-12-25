package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ TextStyle f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ ColorProducer f$8;
    public /* synthetic */ TextAutoSize f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str = this.f$0;
        Modifier modifier = this.f$1;
        TextStyle textStyle = this.f$2;
        Function1 function1 = this.f$3;
        int i = this.f$4;
        boolean z = this.f$5;
        int i2 = this.f$6;
        int i3 = this.f$7;
        ColorProducer colorProducer = this.f$8;
        TextAutoSize textAutoSize = this.f$9;
        int i4 = this.f$10;
        int i5 = this.f$11;
        ((Integer) obj2).intValue();
        BasicTextKt.m679BasicTextRWo7tUw(str, modifier, textStyle, function1, i, z, i2, i3, colorProducer, textAutoSize, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), i5);
        return Unit.INSTANCE;
    }
}
