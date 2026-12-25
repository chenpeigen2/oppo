package com.oplus.systemui.keyguard.anim;

import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1 implements Runnable {
    public /* synthetic */ RemoteAnimationTarget[] $apps;
    public /* synthetic */ IRemoteAnimationFinishedCallback $finishedCallback;
    public /* synthetic */ RemoteAnimationTarget[] $nonApps;
    public /* synthetic */ int $transit;
    public /* synthetic */ RemoteAnimationTarget[] $wallpapers;
    public /* synthetic */ OplusKeyguardAppearAnimControllerImpl.PanoramicAodAppearAnimRunner this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.startTask = null;
        if (!this.this$0.cancelled) {
            this.this$0.onAnimationStartInner(this.$transit, this.$apps, this.$wallpapers, this.$nonApps, this.$finishedCallback);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->PanoramicAodAppearAnimRunner start dropped, already cancelled");
        }
        this.this$0.finishCancelledStart();
    }
}
