package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldKt$$ExternalSyntheticLambda8 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ Shape f$13;
    public /* synthetic */ TextFieldColors f$14;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ VisualTransformation f$3;
    public /* synthetic */ MutableInteractionSource f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    public /* synthetic */ TextFieldKt$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VisualTransformation visualTransformation;
        Function2 function2;
        switch (this.$r8$classId) {
            case 0:
                String str = (String) this.f$0;
                boolean z = this.f$1;
                boolean z2 = this.f$2;
                VisualTransformation visualTransformation2 = this.f$3;
                MutableInteractionSource mutableInteractionSource = this.f$4;
                boolean z3 = this.f$5;
                Function2 function22 = this.f$6;
                Function2 function23 = this.f$7;
                Function2 function24 = this.f$8;
                Function2 function25 = this.f$9;
                Function2 function26 = this.f$10;
                Function2 function27 = this.f$11;
                Function2 function28 = this.f$12;
                Shape shape = this.f$13;
                TextFieldColors textFieldColors = this.f$14;
                Function2 function29 = (Function2) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changedInstance(function29) ? 4 : 2;
                }
                int i = iIntValue;
                if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        visualTransformation = visualTransformation2;
                        ComposerKt.traceEventStart(1451491557, i, -1, "androidx.compose.material3.TextField.<anonymous>.<anonymous> (TextField.kt:479)");
                    } else {
                        visualTransformation = visualTransformation2;
                    }
                    TextFieldDefaults.INSTANCE.DecorationBox(str, function29, z, z2, visualTransformation, mutableInteractionSource, z3, function22, function23, function24, function25, function26, function27, function28, shape, textFieldColors, null, null, composer, (i << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, 100663296, 196608);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                TextFieldValue textFieldValue = (TextFieldValue) this.f$0;
                boolean z4 = this.f$1;
                boolean z5 = this.f$2;
                VisualTransformation visualTransformation3 = this.f$3;
                MutableInteractionSource mutableInteractionSource2 = this.f$4;
                boolean z6 = this.f$5;
                Function2 function210 = this.f$6;
                Function2 function211 = this.f$7;
                Function2 function212 = this.f$8;
                Function2 function213 = this.f$9;
                Function2 function214 = this.f$10;
                Function2 function215 = this.f$11;
                Function2 function216 = this.f$12;
                Shape shape2 = this.f$13;
                TextFieldColors textFieldColors2 = this.f$14;
                Function2 function217 = (Function2) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changedInstance(function217) ? 4 : 2;
                }
                int i2 = iIntValue2;
                if (composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        function2 = function213;
                        ComposerKt.traceEventStart(-609710734, i2, -1, "androidx.compose.material3.TextField.<anonymous>.<anonymous> (TextField.kt:629)");
                    } else {
                        function2 = function213;
                    }
                    TextFieldDefaults.INSTANCE.DecorationBox(textFieldValue.getText(), function217, z4, z5, visualTransformation3, mutableInteractionSource2, z6, function210, function211, function212, function2, function214, function215, function216, shape2, textFieldColors2, null, null, composer2, (i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, 100663296, 196608);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
