package com.oplus.keyguard.security.view;

import com.android.keyguard.KeyguardSecurityCallback;
import com.oplus.keyguard.security.anim.OplusKsSwitchable;
import com.oplus.keyguard.security.anim.OplusKsSwitcher;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusKeyguardInputViewController$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ OplusKeyguardInputViewController f$0;
    public /* synthetic */ KeyguardSecurityCallback f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusKeyguardInputViewController oplusKeyguardInputViewController = this.f$0;
        KeyguardSecurityCallback keyguardSecurityCallback = this.f$1;
        OplusKsSwitchable switchable = oplusKeyguardInputViewController.getSwitchable();
        if (switchable == null) {
            return null;
        }
        OplusKeyguardInputViewController$switcher$2$1 oplusKeyguardInputViewController$switcher$2$1 = new OplusKeyguardInputViewController$switcher$2$1();
        oplusKeyguardInputViewController$switcher$2$1.$keyguardSecurityCallback = keyguardSecurityCallback;
        oplusKeyguardInputViewController$switcher$2$1.this$0 = oplusKeyguardInputViewController;
        VarHandle.storeStoreFence();
        switchable.setOnStateListener(oplusKeyguardInputViewController$switcher$2$1);
        return new OplusKsSwitcher(switchable);
    }
}
