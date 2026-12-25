package com.android.systemui.biometrics.ui.view;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.MutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPinViewKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ View f$0;
    public /* synthetic */ AccessibilityManager f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ MutableState f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view = this.f$0;
        AccessibilityManager accessibilityManager = this.f$1;
        Function0 function0 = this.f$2;
        MutableState mutableState = this.f$3;
        String str = (String) obj;
        if (((String) mutableState.getValue()).length() < 16) {
            accessibilityManager.getClass();
            CredentialPinViewKt.notifyPinTextChanged(view, accessibilityManager, ((String) mutableState.getValue()).length(), str);
            mutableState.setValue(((String) mutableState.getValue()) + str);
            function0.invoke();
        }
        return Unit.INSTANCE;
    }
}
