package com.oplus.keyguard.security.view;

import com.android.systemui.keyguard.ScreenLifecycle;
import com.oplus.keyguard.IKeyguardLockDeadMsgService;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdLockdeadMsgViewController$screenObserver$1 implements ScreenLifecycle.Observer {
    public /* synthetic */ OplusKgdLockdeadMsgViewController this$0;

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOff() {
        OplusKgdLockdeadMsgViewController oplusKgdLockdeadMsgViewController = this.this$0;
        if (oplusKgdLockdeadMsgViewController.bind == null) {
            KgdLogUtil.e("OplusKgdLockdeadMsgRemoteView", "bind is null, not notify findPhone ScreenTurnedOff");
        }
        IKeyguardLockDeadMsgService iKeyguardLockDeadMsgService = oplusKgdLockdeadMsgViewController.bind;
        if (iKeyguardLockDeadMsgService != null) {
            iKeyguardLockDeadMsgService.onScreenStateChanged(0);
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        OplusKgdLockdeadMsgViewController oplusKgdLockdeadMsgViewController = this.this$0;
        if (oplusKgdLockdeadMsgViewController.bind == null) {
            KgdLogUtil.e("OplusKgdLockdeadMsgRemoteView", "bind is null, not notify findPhone ScreenTurnedOn");
        }
        IKeyguardLockDeadMsgService iKeyguardLockDeadMsgService = oplusKgdLockdeadMsgViewController.bind;
        if (iKeyguardLockDeadMsgService != null) {
            iKeyguardLockDeadMsgService.onScreenStateChanged(2);
        }
    }
}
