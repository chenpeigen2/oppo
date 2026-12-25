package androidx.compose.foundation.text;

import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.text.TextStyle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class HeightInLinesModifierKt {
    public static final Modifier heightInLines(Modifier modifier, TextStyle textStyle, int i, int i2) {
        validateMinMaxLines(i, i2);
        return (i == 1 && i2 == Integer.MAX_VALUE) ? modifier : modifier.then(new HeightInLinesElement(textStyle, i, i2));
    }

    public static final Modifier legacyHeightInLines(Modifier modifier, final TextStyle textStyle, final int i, final int i2) {
        Function1 noInspectorInfo = InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.foundation.text.HeightInLinesModifierKt$legacyHeightInLines$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName("heightInLines");
                inspectorInfo.getProperties().set("minLines", Integer.valueOf(i));
                inspectorInfo.getProperties().set("maxLines", Integer.valueOf(i2));
                inspectorInfo.getProperties().set("textStyle", textStyle);
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo();
        HeightInLinesModifierKt$$ExternalSyntheticLambda0 heightInLinesModifierKt$$ExternalSyntheticLambda0 = new HeightInLinesModifierKt$$ExternalSyntheticLambda0();
        heightInLinesModifierKt$$ExternalSyntheticLambda0.f$0 = textStyle;
        heightInLinesModifierKt$$ExternalSyntheticLambda0.f$1 = i;
        heightInLinesModifierKt$$ExternalSyntheticLambda0.f$2 = i2;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, noInspectorInfo, heightInLinesModifierKt$$ExternalSyntheticLambda0);
    }

    public static final void validateMinMaxLines(int i, int i2) {
        if (!(i > 0 && i2 > 0)) {
            InlineClassHelperKt.throwIllegalArgumentException("both minLines " + i + " and maxLines " + i2 + " must be greater than zero");
        }
        if (i <= i2) {
            return;
        }
        InlineClassHelperKt.throwIllegalArgumentException("minLines " + i + " must be less than or equal to maxLines " + i2);
    }
}
