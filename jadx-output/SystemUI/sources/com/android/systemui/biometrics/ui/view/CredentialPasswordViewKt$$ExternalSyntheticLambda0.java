package com.android.systemui.biometrics.ui.view;

import androidx.compose.foundation.text.input.TextFieldState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPasswordViewKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TextFieldState f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TextFieldState textFieldState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        Function2 function2 = this.f$2;
        Function1 function1 = this.f$3;
        if (textFieldState.getText().length() > 0) {
            BuildersKt.launch$default(coroutineScope, null, null, new CredentialPasswordViewKt$CredentialPasswordView$onSubmit$1$1$1(function2, textFieldState, function1, null), 3);
        }
        return Unit.INSTANCE;
    }
}
