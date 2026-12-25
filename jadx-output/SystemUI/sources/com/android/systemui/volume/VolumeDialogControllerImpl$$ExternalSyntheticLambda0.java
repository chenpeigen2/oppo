package com.android.systemui.volume;

import android.os.Process;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        String str = VolumeDialogControllerImpl.TAG;
        OplusSysUiSchedMgr.getInstance().reportKeyThread("VolumeDialogControllerImpl", Process.myTid(), OplusSysUiSchedMgr.UafSceneEvent.VOLUME_DIALOG_SHOWING, false);
    }
}
