package com.oplus.systemui.statusbar.phone.workfile;

import android.app.ActivityTaskManager;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OPWLBHelperImpl$setOnClickListener$4 implements View.OnClickListener {
    public /* synthetic */ int $taskId;
    public /* synthetic */ OPWLBHelperImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        OplusTrackProxyUtil.onCommon(this.this$0.context, OPWLBHelperImpl.WLB_APPID, OPWLBHelperImpl.FRICTION_POPUP_WLB, OPWLBHelperImpl.FRICTION_POPUP_WLB_EV_001, OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m(OPWLBHelperImpl.FRICTION_POPUP_GO_BACK, "1"));
        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
        oPWLBHelperImpl.removeView(oPWLBHelperImpl.mContainer);
        ActivityManagerWrapper activityManagerWrapper = ActivityManagerWrapper.getInstance();
        int i = this.$taskId;
        activityManagerWrapper.getClass();
        try {
            ActivityTaskManager.getService().removeTask(i);
        } catch (RemoteException e) {
            Log.w("ActivityManagerWrapper", "Failed to remove task=" + i, e);
        }
    }
}
