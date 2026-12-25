package com.android.systemui.biometrics.ui.view;

import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.focus.FocusRequester;
import com.android.systemui.common.ui.compose.SelectedUserAwareLocalContextKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPasswordViewKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ TextFieldState f$1;
    public /* synthetic */ FocusRequester f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Function0 f$4;
    public /* synthetic */ long f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        TextFieldState textFieldState = this.f$1;
        FocusRequester focusRequester = this.f$2;
        String str = this.f$3;
        Function0 function0 = this.f$4;
        long j = this.f$5;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1827893863, iIntValue, -1, "com.android.systemui.biometrics.ui.view.CredentialPasswordView.<anonymous>.<anonymous> (CredentialPasswordView.kt:94)");
            }
            CredentialPasswordViewKt$$ExternalSyntheticLambda3 credentialPasswordViewKt$$ExternalSyntheticLambda3 = new CredentialPasswordViewKt$$ExternalSyntheticLambda3();
            credentialPasswordViewKt$$ExternalSyntheticLambda3.f$0 = textFieldState;
            credentialPasswordViewKt$$ExternalSyntheticLambda3.f$1 = focusRequester;
            credentialPasswordViewKt$$ExternalSyntheticLambda3.f$2 = str;
            credentialPasswordViewKt$$ExternalSyntheticLambda3.f$3 = function0;
            credentialPasswordViewKt$$ExternalSyntheticLambda3.f$4 = j;
            VarHandle.storeStoreFence();
            SelectedUserAwareLocalContextKt.SelectedUserAwareLocalContext(i, ComposableLambdaKt.rememberComposableLambda(-127805303, true, credentialPasswordViewKt$$ExternalSyntheticLambda3, composer, 54), composer, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
