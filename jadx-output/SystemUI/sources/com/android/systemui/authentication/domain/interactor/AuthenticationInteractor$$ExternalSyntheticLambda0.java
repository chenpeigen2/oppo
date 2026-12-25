package com.android.systemui.authentication.domain.interactor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AuthenticationInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AuthenticationInteractor f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ AuthenticationInteractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return AuthenticationInteractor.$r8$lambda$YXcH3PmVVhLtx0jYVM9pa6fV1Sg(this.f$0, (Ref$BooleanRef) this.f$1);
            default:
                this.f$0.removeOnAuthenticationResultListener((AuthenticationInteractor$onAuthenticationResult$1$listener$1) this.f$1);
                return Unit.INSTANCE;
        }
    }
}
