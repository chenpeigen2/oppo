package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.ProvideContentColorTextStyleKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.TextStyle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ButtonKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ long f$0;
    public /* synthetic */ PaddingValues f$1;
    public /* synthetic */ Function3 f$2;

    public /* synthetic */ ButtonKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                long j = this.f$0;
                PaddingValues paddingValues = this.f$1;
                Function3 function3 = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-535639973, iIntValue, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:167)");
                    }
                    TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge();
                    ButtonKt$$ExternalSyntheticLambda14 buttonKt$$ExternalSyntheticLambda14 = new ButtonKt$$ExternalSyntheticLambda14(0);
                    buttonKt$$ExternalSyntheticLambda14.f$0 = paddingValues;
                    buttonKt$$ExternalSyntheticLambda14.f$1 = function3;
                    VarHandle.storeStoreFence();
                    ProvideContentColorTextStyleKt.m1934ProvideContentColorTextStyle3JVO9M(j, labelLarge, ComposableLambdaKt.rememberComposableLambda(417635459, true, buttonKt$$ExternalSyntheticLambda14, composer, 54), composer, 384);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                long j2 = this.f$0;
                PaddingValues paddingValues2 = this.f$1;
                Function3 function32 = this.f$2;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1669820704, iIntValue2, -1, "androidx.compose.material3.Button.<anonymous> (Button.kt:271)");
                    }
                    TextStyle labelLarge2 = MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge();
                    ButtonKt$$ExternalSyntheticLambda14 buttonKt$$ExternalSyntheticLambda142 = new ButtonKt$$ExternalSyntheticLambda14(1);
                    buttonKt$$ExternalSyntheticLambda142.f$0 = paddingValues2;
                    buttonKt$$ExternalSyntheticLambda142.f$1 = function32;
                    VarHandle.storeStoreFence();
                    ProvideContentColorTextStyleKt.m1934ProvideContentColorTextStyle3JVO9M(j2, labelLarge2, ComposableLambdaKt.rememberComposableLambda(-2115100680, true, buttonKt$$ExternalSyntheticLambda142, composer2, 54), composer2, 384);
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
