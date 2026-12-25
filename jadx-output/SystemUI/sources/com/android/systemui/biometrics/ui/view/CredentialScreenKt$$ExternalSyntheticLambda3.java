package com.android.systemui.biometrics.ui.view;

import com.android.systemui.biometrics.ui.viewmodel.CredentialViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CredentialScreenKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                break;
            case 1:
                ((CredentialViewModel) obj).onSwitchToFallbackScreen();
                break;
            default:
                ((Function1) obj).invoke(0);
                break;
        }
        return Unit.INSTANCE;
    }
}
