package com.android.systemui.biometrics;

import com.android.systemui.biometrics.AuthRippleController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AuthRippleController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ AuthRippleController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AuthRippleController authRippleController = this.f$0;
        AuthRippleController.AuthRippleCommand authRippleCommand = new AuthRippleController.AuthRippleCommand();
        authRippleCommand.this$0 = authRippleController;
        VarHandle.storeStoreFence();
        return authRippleCommand;
    }
}
