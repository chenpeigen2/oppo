package com.android.systemui.biometrics.ui.view;

import android.content.Context;
import com.android.internal.widget.LockPatternView;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPatternViewKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        Function2 function2 = this.f$2;
        Function1 function1 = this.f$3;
        LockPatternView lockPatternView = new LockPatternView((Context) obj);
        CredentialPatternViewKt$CredentialPatternView$1$1$1$1$1 credentialPatternViewKt$CredentialPatternView$1$1$1$1$1 = new CredentialPatternViewKt$CredentialPatternView$1$1$1$1$1();
        credentialPatternViewKt$CredentialPatternView$1$1$1$1$1.$onPatternCellAdded = function0;
        credentialPatternViewKt$CredentialPatternView$1$1$1$1$1.$this_apply = lockPatternView;
        credentialPatternViewKt$CredentialPatternView$1$1$1$1$1.$scope = coroutineScope;
        credentialPatternViewKt$CredentialPatternView$1$1$1$1$1.$onVerify = function2;
        credentialPatternViewKt$CredentialPatternView$1$1$1$1$1.$onSuccess = function1;
        VarHandle.storeStoreFence();
        lockPatternView.setOnPatternListener(credentialPatternViewKt$CredentialPatternView$1$1$1$1$1);
        return lockPatternView;
    }
}
