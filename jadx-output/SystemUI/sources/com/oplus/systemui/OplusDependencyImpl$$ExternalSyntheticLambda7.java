package com.oplus.systemui;

import android.content.Context;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.oplus.systemui.OplusDependencyImpl;
import com.oplus.systemui.common.dialog.OplusDialogControllerExImpl;
import com.oplus.systemui.common.dialog.OplusQsDialogBlurBackgroundExImp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusDependencyImpl$$ExternalSyntheticLambda7 implements OplusDependencyImpl.LazyDependencyCreator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusDependencyImpl f$0;

    public /* synthetic */ OplusDependencyImpl$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.systemui.OplusDependencyImpl.LazyDependencyCreator
    public final Object createDependency(Context context) {
        int i = this.$r8$classId;
        OplusDependencyImpl oplusDependencyImpl = this.f$0;
        switch (i) {
            case 0:
                return (NotificationRemoteInputManager) oplusDependencyImpl.mNotificationRemoteInputManager.get();
            case 1:
                return oplusDependencyImpl.mOplusDisableGesturesQuery.get();
            case 2:
                return oplusDependencyImpl.mOplusAppSwitchDispatcher.get();
            case 3:
                return (OplusDialogControllerExImpl) oplusDependencyImpl.mOplusDialogControllerExImpl.get();
            default:
                return (OplusQsDialogBlurBackgroundExImp) oplusDependencyImpl.mOplusQsDialogBlurBackgroundExImp.get();
        }
    }
}
