package com.android.systemui.statusbar.phone;

import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class KeyguardDismissUtil {
    public final ActivityStarter mActivityStarter;
    public final KeyguardStateController mKeyguardStateController;
    public final SysuiStatusBarStateController mStatusBarStateController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardDismissUtil$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ Runnable val$onDismissRunnable;
        public /* synthetic */ boolean val$willRunAnimationOnKeyguard;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            this.val$onDismissRunnable.run();
            return false;
        }

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean willRunAnimationOnKeyguard() {
            return this.val$willRunAnimationOnKeyguard;
        }
    }

    public KeyguardDismissUtil(KeyguardStateController keyguardStateController, SysuiStatusBarStateController sysuiStatusBarStateController, ActivityStarter activityStarter) {
        this.mKeyguardStateController = keyguardStateController;
        this.mStatusBarStateController = sysuiStatusBarStateController;
        this.mActivityStarter = activityStarter;
    }

    public final void dismissKeyguardThenExecute(Runnable runnable, boolean z, boolean z2) {
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("KeyguardDismissUtil", "dismissKeyguardThenExecute isStayOnKeyguard = " + z);
        }
        SysuiStatusBarStateController sysuiStatusBarStateController = this.mStatusBarStateController;
        sysuiStatusBarStateController.setSkipActionDueToUserSwitch(true);
        sysuiStatusBarStateController.setKeepStayOnKeyguard(z);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$onDismissRunnable = runnable;
        anonymousClass1.val$willRunAnimationOnKeyguard = z2;
        VarHandle.storeStoreFence();
        this.mActivityStarter.dismissKeyguardThenExecute(anonymousClass1, null, false);
    }

    public final void executeWhenUnlocked(ActivityStarter.OnDismissAction onDismissAction, boolean z, boolean z2) {
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing && z) {
            this.mStatusBarStateController.setLeaveOpenOnKeyguardHide(true);
        }
        this.mActivityStarter.dismissKeyguardThenExecute(onDismissAction, null, z2);
    }
}
