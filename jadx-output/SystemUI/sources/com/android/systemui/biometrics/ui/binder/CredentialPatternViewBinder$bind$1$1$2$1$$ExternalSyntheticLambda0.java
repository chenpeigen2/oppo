package com.android.systemui.biometrics.ui.binder;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.widget.LockPatternView;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPatternViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CredentialViewModel f$0;
    public /* synthetic */ LockPatternView f$1;
    public /* synthetic */ CoroutineScope f$2;
    public /* synthetic */ CredentialHeaderViewModel f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CredentialViewModel credentialViewModel = this.f$0;
        LockPatternView lockPatternView = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        CredentialHeaderViewModel credentialHeaderViewModel = this.f$3;
        List list = (List) obj;
        if (CollectionsKt___CollectionsKt.toList(list).size() < 4) {
            credentialViewModel.showPatternTooShortError();
        } else {
            lockPatternView.setEnabled(false);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new CredentialPatternViewBinder$bind$1$1$2$1$1$1(credentialHeaderViewModel, credentialViewModel, list, null), 7);
        }
        return Unit.INSTANCE;
    }
}
