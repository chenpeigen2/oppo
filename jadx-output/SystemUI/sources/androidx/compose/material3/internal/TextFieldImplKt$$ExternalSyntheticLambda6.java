package androidx.compose.material3.internal;

import androidx.compose.material3.TextFieldLabelPosition;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Size;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldImplKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ TextFieldLabelPosition f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ MutableState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextFieldLabelPosition textFieldLabelPosition = this.f$0;
        Function0 function0 = this.f$1;
        MutableState mutableState = this.f$2;
        Size size = (Size) obj;
        if (textFieldLabelPosition instanceof TextFieldLabelPosition.Above) {
            return Unit.INSTANCE;
        }
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (size.packedValue >> 32)) * fFloatValue;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (size.packedValue & 4294967295L)) * fFloatValue;
        if (Float.intBitsToFloat((int) (((Size) mutableState.getValue()).packedValue >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((Size) mutableState.getValue()).packedValue & 4294967295L)) != fIntBitsToFloat2) {
            mutableState.setValue(Size.m2871boximpl((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L)));
        }
        return Unit.INSTANCE;
    }
}
