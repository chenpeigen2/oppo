package com.android.systemui.camera;

import android.app.ActivityOptions;
import android.app.IActivityTaskManager;
import android.app.IApplicationThread;
import android.app.ProfilerInfo;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CameraGestureHelper$launchCamera$runnable$1 implements Runnable {
    public /* synthetic */ Intent $intent;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CameraGestureHelper this$0;

    public /* synthetic */ CameraGestureHelper$launchCamera$runnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                activityOptionsMakeBasic.setDisallowEnterPictureInPictureWhileLaunching(true);
                activityOptionsMakeBasic.setLaunchDisplayId(this.this$0.displayTracker.getDefaultDisplayId());
                activityOptionsMakeBasic.setRotationAnimationHint(3);
                this.$intent.collectExtraIntentKeys();
                this.$intent.addFlags(67108864);
                try {
                    OplusSysUiSchedMgr.Companion.getInstance().schedForSystemUiSwitched(0);
                    IActivityTaskManager iActivityTaskManager = this.this$0.activityTaskManager;
                    String basePackageName = this.this$0.context.getBasePackageName();
                    String attributionTag = this.this$0.context.getAttributionTag();
                    Intent intent = this.$intent;
                    iActivityTaskManager.startActivityAsUser((IApplicationThread) null, basePackageName, attributionTag, intent, intent.resolveTypeIfNeeded(this.this$0.contentResolver), (IBinder) null, (String) null, 0, 268435456, (ProfilerInfo) null, activityOptionsMakeBasic.toBundle(), this.this$0.selectedUserInteractor.getSelectedUserId());
                } catch (RemoteException e) {
                    Log.w(CameraGestureHelper.TAG, "Unable to start camera activity", e);
                }
                this.this$0.unbindCameraPrewarmService();
                break;
            default:
                CameraGestureHelper.access$handlePackageChanged(this.this$0, this.$intent);
                break;
        }
    }
}
