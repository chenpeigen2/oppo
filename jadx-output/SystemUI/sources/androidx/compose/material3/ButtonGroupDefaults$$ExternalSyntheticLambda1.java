package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ButtonGroupDefaults$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ IconButtonColors f$4;
    public /* synthetic */ MutableInteractionSource f$5;
    public /* synthetic */ String f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        Shape shape = this.f$3;
        IconButtonColors iconButtonColors = this.f$4;
        MutableInteractionSource mutableInteractionSource = this.f$5;
        String str = this.f$6;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i = 0;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-519192434, iIntValue, -1, "androidx.compose.material3.ButtonGroupDefaults.OverflowIndicator.<anonymous> (ButtonGroup.kt:424)");
            }
            boolean zChangedInstance = composer.changedInstance(null);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ButtonGroupDefaults$$ExternalSyntheticLambda3();
                composer.updateRememberedValue(objRememberedValue);
            }
            ButtonGroupDefaults$$ExternalSyntheticLambda4 buttonGroupDefaults$$ExternalSyntheticLambda4 = new ButtonGroupDefaults$$ExternalSyntheticLambda4(i);
            buttonGroupDefaults$$ExternalSyntheticLambda4.f$0 = str;
            VarHandle.storeStoreFence();
            IconButtonKt.FilledIconButton((Function0) objRememberedValue, modifier, z, shape, iconButtonColors, mutableInteractionSource, ComposableLambdaKt.rememberComposableLambda(-833349714, true, buttonGroupDefaults$$ExternalSyntheticLambda4, composer, 54), composer, 1572864, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
