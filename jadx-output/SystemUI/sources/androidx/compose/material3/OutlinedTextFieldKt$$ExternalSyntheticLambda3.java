package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.FloatProducer;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ FloatProducer f$10;
    public /* synthetic */ FloatProducer f$11;
    public /* synthetic */ FloatProducer f$12;
    public /* synthetic */ Function1 f$13;
    public /* synthetic */ Function2 f$14;
    public /* synthetic */ Function2 f$15;
    public /* synthetic */ PaddingValues f$16;
    public /* synthetic */ int f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ Function3 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ TextFieldLabelPosition f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Function2 function2 = this.f$1;
        Function3 function3 = this.f$2;
        Function2 function22 = this.f$3;
        Function2 function23 = this.f$4;
        Function2 function24 = this.f$5;
        Function2 function25 = this.f$6;
        Function2 function26 = this.f$7;
        boolean z = this.f$8;
        TextFieldLabelPosition textFieldLabelPosition = this.f$9;
        FloatProducer floatProducer = this.f$10;
        FloatProducer floatProducer2 = this.f$11;
        FloatProducer floatProducer3 = this.f$12;
        Function1 function1 = this.f$13;
        Function2 function27 = this.f$14;
        Function2 function28 = this.f$15;
        PaddingValues paddingValues = this.f$16;
        int i = this.f$17;
        int i2 = this.f$18;
        ((Integer) obj2).intValue();
        OutlinedTextFieldKt.OutlinedTextFieldLayout(modifier, function2, function3, function22, function23, function24, function25, function26, z, textFieldLabelPosition, floatProducer, floatProducer2, floatProducer3, function1, function27, function28, paddingValues, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
