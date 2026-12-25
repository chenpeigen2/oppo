package androidx.compose.material3.internal;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProvideContentColorTextStyleKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ long f$0;
    public /* synthetic */ TextStyle f$1;
    public /* synthetic */ ProvidedValue[] f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j = this.f$0;
        TextStyle textStyle = this.f$1;
        ProvidedValue[] providedValueArr = this.f$2;
        Function2 function2 = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).getClass();
        ProvideContentColorTextStyleKt.m1935ProvideContentColorTextStyleKTwxG1Y(j, textStyle, providedValueArr, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
