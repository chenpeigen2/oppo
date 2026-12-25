package com.oplus.systemui.notification.row.customrow.guidetips;

import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.oplus.flexibletask.utils.FlexibleUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusCustomRowLockScreenInteractor$statusBarStateListener$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ OplusCustomRowLockScreenInteractor this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        OplusCustomRowLockScreenInteractor oplusCustomRowLockScreenInteractor = this.this$0;
        if (i == 0) {
            OplusCustomRowLockScreenInteractor.requestHideGuideTips$default(oplusCustomRowLockScreenInteractor, FlexibleUtils.ZOOM_TO_CANVAS_STATE_FULL_VERTICAL);
        } else {
            if (i != 2) {
                return;
            }
            OplusCustomRowLockScreenInteractor.requestHideGuideTips$default(oplusCustomRowLockScreenInteractor, FlexibleUtils.ZOOM_TO_CANVAS_STATE_FULL_HORIZONTAL);
        }
    }
}
