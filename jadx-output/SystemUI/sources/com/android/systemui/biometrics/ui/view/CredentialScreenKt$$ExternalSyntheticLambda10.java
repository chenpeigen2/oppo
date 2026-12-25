package com.android.systemui.biometrics.ui.view;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialScreenKt$$ExternalSyntheticLambda10 implements Function3 {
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

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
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
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(59044220, iIntValue, -1, "com.android.systemui.biometrics.ui.view.CredentialScreen.<anonymous>.<anonymous> (CredentialScreen.kt:166)");
            }
            CredentialScreenKt$$ExternalSyntheticLambda11 credentialScreenKt$$ExternalSyntheticLambda11 = new CredentialScreenKt$$ExternalSyntheticLambda11();
            credentialScreenKt$$ExternalSyntheticLambda11.f$0 = function2;
            credentialScreenKt$$ExternalSyntheticLambda11.f$1 = function1;
            credentialScreenKt$$ExternalSyntheticLambda11.f$2 = credentialViewModel;
            credentialScreenKt$$ExternalSyntheticLambda11.f$3 = function22;
            credentialScreenKt$$ExternalSyntheticLambda11.f$4 = state;
            credentialScreenKt$$ExternalSyntheticLambda11.f$5 = state2;
            credentialScreenKt$$ExternalSyntheticLambda11.f$6 = state3;
            credentialScreenKt$$ExternalSyntheticLambda11.f$7 = state4;
            credentialScreenKt$$ExternalSyntheticLambda11.f$8 = state5;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(888216759, true, credentialScreenKt$$ExternalSyntheticLambda11, composer, 54);
            CredentialScreenKt$$ExternalSyntheticLambda12 credentialScreenKt$$ExternalSyntheticLambda12 = new CredentialScreenKt$$ExternalSyntheticLambda12();
            credentialScreenKt$$ExternalSyntheticLambda12.f$0 = function03;
            credentialScreenKt$$ExternalSyntheticLambda12.f$1 = str;
            credentialScreenKt$$ExternalSyntheticLambda12.f$2 = credentialViewModel;
            credentialScreenKt$$ExternalSyntheticLambda12.f$3 = view;
            credentialScreenKt$$ExternalSyntheticLambda12.f$4 = state6;
            credentialScreenKt$$ExternalSyntheticLambda12.f$5 = state4;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1120207761, true, credentialScreenKt$$ExternalSyntheticLambda12, composer, 54);
            if (((Boolean) state7.getValue()).booleanValue()) {
                composer.startReplaceGroup(-1947902200);
                CredentialScreenKt.LandscapeCredentialLayout((CredentialHeaderViewModel) state4.getValue(), composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, function0, z, function02, composer, 432);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1947516808);
                CredentialScreenKt.PortraitCredentialLayout((CredentialHeaderViewModel) state4.getValue(), composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, function0, Intrinsics.areEqual((PromptKind) state.getValue(), PromptKind.Pin.INSTANCE), function02, composer, 432);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
