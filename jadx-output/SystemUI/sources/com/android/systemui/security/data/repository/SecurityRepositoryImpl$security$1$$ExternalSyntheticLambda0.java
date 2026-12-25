package com.android.systemui.security.data.repository;

import com.android.systemui.statusbar.policy.SecurityController;
import com.android.systemui.statusbar.policy.SecurityControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SecurityRepositoryImpl$security$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SecurityRepositoryImpl f$0;
    public /* synthetic */ SecurityController.SecurityControllerCallback f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SecurityRepositoryImpl securityRepositoryImpl = this.f$0;
        ((SecurityControllerImpl) securityRepositoryImpl.securityController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
