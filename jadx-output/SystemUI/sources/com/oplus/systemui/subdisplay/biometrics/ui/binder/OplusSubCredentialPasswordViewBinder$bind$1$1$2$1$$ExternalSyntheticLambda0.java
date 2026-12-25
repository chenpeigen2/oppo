package com.oplus.systemui.subdisplay.biometrics.ui.binder;

import com.android.systemui.biometrics.ui.viewmodel.CredentialHeaderViewModel;
import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ CredentialViewModel f$1;
    public /* synthetic */ CredentialHeaderViewModel f$2;

    public /* synthetic */ OplusSubCredentialPasswordViewBinder$bind$1$1$2$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default(this.f$0, null, null, new OplusSubCredentialPasswordViewBinder$bind$1$1$2$1$1$1(this.f$1, (CharSequence) obj, this.f$2, null), 3);
                break;
            default:
                BuildersKt.launch$default(this.f$0, null, null, new OplusSubCredentialPasswordViewBinder$bind$1$1$2$1$2$1(this.f$1, (CharSequence) obj, this.f$2, null), 3);
                break;
        }
        return Unit.INSTANCE;
    }
}
