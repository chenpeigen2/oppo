package com.oplus.systemui.statusbar.phone;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardNearbyUnlockControllerImpl$checkPswToken$1 implements Runnable {
    public /* synthetic */ Ref$BooleanRef $allowUnlockKeyguard;
    public /* synthetic */ Function1 $onChecked;
    public /* synthetic */ byte[] $pswToken;
    public /* synthetic */ long $tokenHandle;
    public /* synthetic */ KeyguardNearbyUnlockControllerImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.phone.KeyguardNearbyUnlockControllerImpl$checkPswToken$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Ref$BooleanRef $allowUnlockKeyguard;
        public /* synthetic */ Function1 $onChecked;

        @Override // java.lang.Runnable
        public final void run() {
            ((KeyguardNearbyUnlockControllerImpl$performNearbyUnlockKeyguard$1$1$1) this.$onChecked).invoke(Boolean.valueOf(this.$allowUnlockKeyguard.element));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!KeyguardNearbyUnlockControllerImpl.access$unlockUserWithToken(this.this$0, this.$tokenHandle, this.$pswToken, KeyguardUpdateMonitor.getCurrentUser())) {
            KgdLogUtil.i("KeyguardNearbyUnlockController", "checkPswToken: Psw token is not match");
            this.$allowUnlockKeyguard.element = false;
        }
        Function1 function1 = this.$onChecked;
        Ref$BooleanRef ref$BooleanRef = this.$allowUnlockKeyguard;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onChecked = function1;
        anonymousClass1.$allowUnlockKeyguard = ref$BooleanRef;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }
}
