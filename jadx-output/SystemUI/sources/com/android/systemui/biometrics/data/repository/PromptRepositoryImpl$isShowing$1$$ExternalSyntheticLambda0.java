package com.android.systemui.biometrics.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PromptRepositoryImpl$isShowing$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PromptRepositoryImpl f$0;
    public /* synthetic */ PromptRepositoryImpl$isShowing$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PromptRepositoryImpl promptRepositoryImpl = this.f$0;
        promptRepositoryImpl.authController.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
