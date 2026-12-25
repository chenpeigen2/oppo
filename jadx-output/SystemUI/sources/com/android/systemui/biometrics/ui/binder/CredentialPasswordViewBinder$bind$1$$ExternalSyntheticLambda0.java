package com.android.systemui.biometrics.ui.binder;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialPasswordViewBinder$bind$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LifecycleOwner f$0;
    public /* synthetic */ CredentialViewModel f$1;
    public /* synthetic */ CredentialHeaderViewModel f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(this.f$0), null, null, null, new CredentialPasswordViewBinder$bind$1$3$1(this.f$1, (CharSequence) obj, this.f$2, null), 7);
        return Unit.INSTANCE;
    }
}
