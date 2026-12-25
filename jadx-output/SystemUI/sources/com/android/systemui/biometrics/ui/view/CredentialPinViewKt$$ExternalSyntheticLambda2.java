package com.android.systemui.biometrics.ui.view;

import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPinViewKt$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Function1 f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0 = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        MutableState mutableState = this.f$2;
        Function2 function2 = this.f$3;
        Function1 function1 = this.f$4;
        if (((String) mutableState.getValue()).length() > 0) {
            function0.invoke();
            BuildersKt.launch$default(coroutineScope, null, null, new CredentialPinViewKt$CredentialPinView$3$3$1$1(function2, function1, mutableState, null), 3);
        }
        return Unit.INSTANCE;
    }
}
