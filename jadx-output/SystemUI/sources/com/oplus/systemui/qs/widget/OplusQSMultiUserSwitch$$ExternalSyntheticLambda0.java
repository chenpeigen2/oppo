package com.oplus.systemui.qs.widget;

import android.os.SystemClock;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.oplus.systemui.qs.widget.OplusQSMultiUserSwitch;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSMultiUserSwitch$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusQSMultiUserSwitch$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                OplusQSMultiUserSwitch oplusQSMultiUserSwitch = (OplusQSMultiUserSwitch) obj;
                int i2 = OplusQSMultiUserSwitch.$r8$clinit;
                if (LogUtil.getNormalDebug()) {
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, "ColorMultiUserSwitch", new StringBuilder("onClick: dismiss keyguard, keyguardIsShowing = "), ((KeyguardStateControllerImpl) oplusQSMultiUserSwitch.mKeyguardStateController).mShowing);
                }
                UserSwitcherInteractor userSwitcherInteractor = oplusQSMultiUserSwitch.mUserInteractor;
                if (userSwitcherInteractor != null) {
                    if (oplusQSMultiUserSwitch.mUserStateChangedListener == null) {
                        OplusQSMultiUserSwitch.AnonymousClass2 anonymousClass2 = new OplusQSMultiUserSwitch.AnonymousClass2();
                        anonymousClass2.this$0 = oplusQSMultiUserSwitch;
                        VarHandle.storeStoreFence();
                        oplusQSMultiUserSwitch.mUserStateChangedListener = anonymousClass2;
                        userSwitcherInteractor.addCallback(anonymousClass2);
                    }
                    oplusQSMultiUserSwitch.mShowUserSwitchDialogRequestTime = SystemClock.elapsedRealtime();
                    OplusQSMultiUserSwitch.AnonymousClass3 anonymousClass3 = new OplusQSMultiUserSwitch.AnonymousClass3();
                    anonymousClass3.this$0 = oplusQSMultiUserSwitch;
                    VarHandle.storeStoreFence();
                    oplusQSMultiUserSwitch.mShowUserSwitchDialogRunnable = anonymousClass3;
                }
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().showOrHideFingerprintIconTemporarily(false, "ColorMultiUserSwitch, MultiUser Switch");
                break;
            default:
                UserSwitcherInteractor userSwitcherInteractor2 = ((OplusQSMultiUserSwitch.AnonymousClass3) obj).this$0.mUserInteractor;
                if (userSwitcherInteractor2 != null) {
                    userSwitcherInteractor2.showUserSwitcher(null, null, null);
                    break;
                }
                break;
        }
    }
}
