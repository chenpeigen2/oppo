package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda10 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ TextFieldColors f$13;
    public /* synthetic */ Shape f$14;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ VisualTransformation f$3;
    public /* synthetic */ MutableInteractionSource f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function2 f$8;
    public /* synthetic */ Function2 f$9;

    public /* synthetic */ OutlinedTextFieldKt$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function2 function2;
        Function2 function22;
        switch (this.$r8$classId) {
            case 0:
                String str = (String) this.f$0;
                boolean z = this.f$1;
                boolean z2 = this.f$2;
                VisualTransformation visualTransformation = this.f$3;
                MutableInteractionSource mutableInteractionSource = this.f$4;
                boolean z3 = this.f$5;
                Function2 function23 = this.f$6;
                Function2 function24 = this.f$7;
                Function2 function25 = this.f$8;
                Function2 function26 = this.f$9;
                Function2 function27 = this.f$10;
                Function2 function28 = this.f$11;
                Function2 function29 = this.f$12;
                TextFieldColors textFieldColors = this.f$13;
                Shape shape = this.f$14;
                Function2 function210 = (Function2) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= composer.changedInstance(function210) ? 4 : 2;
                }
                int i = iIntValue;
                if (composer.shouldExecute((i & 19) != 18, i & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        function2 = function24;
                        ComposerKt.traceEventStart(-1189274459, i, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:439)");
                    } else {
                        function2 = function24;
                    }
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.INSTANCE;
                    OutlinedTextFieldKt$$ExternalSyntheticLambda14 outlinedTextFieldKt$$ExternalSyntheticLambda14 = new OutlinedTextFieldKt$$ExternalSyntheticLambda14(2);
                    outlinedTextFieldKt$$ExternalSyntheticLambda14.f$0 = z;
                    outlinedTextFieldKt$$ExternalSyntheticLambda14.f$1 = z3;
                    outlinedTextFieldKt$$ExternalSyntheticLambda14.f$2 = mutableInteractionSource;
                    outlinedTextFieldKt$$ExternalSyntheticLambda14.f$3 = textFieldColors;
                    outlinedTextFieldKt$$ExternalSyntheticLambda14.f$4 = shape;
                    VarHandle.storeStoreFence();
                    outlinedTextFieldDefaults.DecorationBox(str, function210, z, z2, visualTransformation, mutableInteractionSource, z3, function23, function2, function25, function26, function27, function28, function29, textFieldColors, null, ComposableLambdaKt.rememberComposableLambda(-656940872, true, outlinedTextFieldKt$$ExternalSyntheticLambda14, composer, 54), composer, (i << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, 14155776, 32768);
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
                VisualTransformation visualTransformation2 = this.f$3;
                MutableInteractionSource mutableInteractionSource2 = this.f$4;
                boolean z6 = this.f$5;
                Function2 function211 = this.f$6;
                Function2 function212 = this.f$7;
                Function2 function213 = this.f$8;
                Function2 function214 = this.f$9;
                Function2 function215 = this.f$10;
                Function2 function216 = this.f$11;
                Function2 function217 = this.f$12;
                TextFieldColors textFieldColors2 = this.f$13;
                Shape shape2 = this.f$14;
                Function2 function218 = (Function2) obj;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= composer2.changedInstance(function218) ? 4 : 2;
                }
                int i2 = iIntValue2;
                if (composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        function22 = function214;
                        ComposerKt.traceEventStart(674541106, i2, -1, "androidx.compose.material3.OutlinedTextField.<anonymous>.<anonymous> (OutlinedTextField.kt:606)");
                    } else {
                        function22 = function214;
                    }
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults2 = OutlinedTextFieldDefaults.INSTANCE;
                    String text = textFieldValue.getText();
                    OutlinedTextFieldKt$$ExternalSyntheticLambda14 outlinedTextFieldKt$$ExternalSyntheticLambda142 = new OutlinedTextFieldKt$$ExternalSyntheticLambda14(1);
                    outlinedTextFieldKt$$ExternalSyntheticLambda142.f$0 = z4;
                    outlinedTextFieldKt$$ExternalSyntheticLambda142.f$1 = z6;
                    outlinedTextFieldKt$$ExternalSyntheticLambda142.f$2 = mutableInteractionSource2;
                    outlinedTextFieldKt$$ExternalSyntheticLambda142.f$3 = textFieldColors2;
                    outlinedTextFieldKt$$ExternalSyntheticLambda142.f$4 = shape2;
                    VarHandle.storeStoreFence();
                    outlinedTextFieldDefaults2.DecorationBox(text, function218, z4, z5, visualTransformation2, mutableInteractionSource2, z6, function211, function212, function213, function22, function215, function216, function217, textFieldColors2, null, ComposableLambdaKt.rememberComposableLambda(1409265477, true, outlinedTextFieldKt$$ExternalSyntheticLambda142, composer2, 54), composer2, (i2 << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT, 14155776, 32768);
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
