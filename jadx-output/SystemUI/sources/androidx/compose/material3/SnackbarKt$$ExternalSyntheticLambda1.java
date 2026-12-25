package androidx.compose.material3;

import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.window.PopupPositionProvider;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SnackbarKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SnackbarData f$0;

    public /* synthetic */ SnackbarKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        int i2 = 0;
        SnackbarData snackbarData = this.f$0;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1812633777, iIntValue, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:248)");
                    }
                    String strM1938getString2EP1pXo = Strings_androidKt.m1938getString2EP1pXo(R.string.m3c_snackbar_dismiss, composer, 0);
                    PopupPositionProvider popupPositionProviderM1853rememberTooltipPositionProviderHu5FAss = TooltipDefaults.INSTANCE.m1853rememberTooltipPositionProviderHu5FAss(TooltipAnchorPosition.Companion.m1841getAbovelOKsHw4(), 0.0f, composer, 390, 2);
                    SnackbarKt$$ExternalSyntheticLambda6 snackbarKt$$ExternalSyntheticLambda6 = new SnackbarKt$$ExternalSyntheticLambda6(i2);
                    snackbarKt$$ExternalSyntheticLambda6.f$0 = strM1938getString2EP1pXo;
                    VarHandle.storeStoreFence();
                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1030267332, true, snackbarKt$$ExternalSyntheticLambda6, composer, 54);
                    TooltipState tooltipStateRememberTooltipState = TooltipKt.rememberTooltipState(false, false, null, composer, 0, 7);
                    SnackbarKt$$ExternalSyntheticLambda7 snackbarKt$$ExternalSyntheticLambda7 = new SnackbarKt$$ExternalSyntheticLambda7();
                    snackbarKt$$ExternalSyntheticLambda7.f$0 = snackbarData;
                    snackbarKt$$ExternalSyntheticLambda7.f$1 = strM1938getString2EP1pXo;
                    VarHandle.storeStoreFence();
                    TooltipKt.TooltipBox(popupPositionProviderM1853rememberTooltipPositionProviderHu5FAss, composableLambdaRememberComposableLambda, tooltipStateRememberTooltipState, null, null, false, false, false, ComposableLambdaKt.rememberComposableLambda(1926608556, true, snackbarKt$$ExternalSyntheticLambda7, composer, 54), composer, 100663344, 248);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1266389126, iIntValue2, -1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:278)");
                    }
                    TextKt.m1734TextNvy7gAk(snackbarData.getVisuals().getMessage(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262142);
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
