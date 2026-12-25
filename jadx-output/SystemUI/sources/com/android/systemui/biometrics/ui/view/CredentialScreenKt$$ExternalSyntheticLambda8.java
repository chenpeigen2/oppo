package com.android.systemui.biometrics.ui.view;

import android.view.View;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialScreenKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ State f$10;
    public /* synthetic */ State f$11;
    public /* synthetic */ Function0 f$12;
    public /* synthetic */ String f$13;
    public /* synthetic */ View f$14;
    public /* synthetic */ State f$15;
    public /* synthetic */ State f$16;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ CredentialViewModel f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ State f$7;
    public /* synthetic */ State f$8;
    public /* synthetic */ State f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        boolean z = this.f$1;
        Function0 function02 = this.f$2;
        Function2 function2 = this.f$3;
        Function1 function1 = this.f$4;
        CredentialViewModel credentialViewModel = this.f$5;
        Function2 function22 = this.f$6;
        State state = this.f$7;
        State state2 = this.f$8;
        State state3 = this.f$9;
        State state4 = this.f$10;
        State state5 = this.f$11;
        Function0 function03 = this.f$12;
        String str = this.f$13;
        View view = this.f$14;
        State state6 = this.f$15;
        State state7 = this.f$16;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(621987110, iIntValue, -1, "com.android.systemui.biometrics.ui.view.CredentialScreen.<anonymous> (CredentialScreen.kt:162)");
            }
            Modifier modifierSysUiResTagContainer = SysuiTestTagKt.sysUiResTagContainer(SizeKt.wrapContentHeight$default(Modifier.Companion, null, false, 3, null));
            Alignment center = Alignment.Companion.getCenter();
            CredentialScreenKt$$ExternalSyntheticLambda10 credentialScreenKt$$ExternalSyntheticLambda10 = new CredentialScreenKt$$ExternalSyntheticLambda10();
            credentialScreenKt$$ExternalSyntheticLambda10.f$0 = function0;
            credentialScreenKt$$ExternalSyntheticLambda10.f$1 = z;
            credentialScreenKt$$ExternalSyntheticLambda10.f$2 = function02;
            credentialScreenKt$$ExternalSyntheticLambda10.f$3 = function2;
            credentialScreenKt$$ExternalSyntheticLambda10.f$4 = function1;
            credentialScreenKt$$ExternalSyntheticLambda10.f$5 = credentialViewModel;
            credentialScreenKt$$ExternalSyntheticLambda10.f$6 = function22;
            credentialScreenKt$$ExternalSyntheticLambda10.f$7 = state;
            credentialScreenKt$$ExternalSyntheticLambda10.f$8 = state2;
            credentialScreenKt$$ExternalSyntheticLambda10.f$9 = state3;
            credentialScreenKt$$ExternalSyntheticLambda10.f$10 = state4;
            credentialScreenKt$$ExternalSyntheticLambda10.f$11 = state5;
            credentialScreenKt$$ExternalSyntheticLambda10.f$12 = function03;
            credentialScreenKt$$ExternalSyntheticLambda10.f$13 = str;
            credentialScreenKt$$ExternalSyntheticLambda10.f$14 = view;
            credentialScreenKt$$ExternalSyntheticLambda10.f$15 = state6;
            credentialScreenKt$$ExternalSyntheticLambda10.f$16 = state7;
            VarHandle.storeStoreFence();
            BoxWithConstraintsKt.BoxWithConstraints(modifierSysUiResTagContainer, center, false, ComposableLambdaKt.rememberComposableLambda(59044220, true, credentialScreenKt$$ExternalSyntheticLambda10, composer, 54), composer, 3126, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
