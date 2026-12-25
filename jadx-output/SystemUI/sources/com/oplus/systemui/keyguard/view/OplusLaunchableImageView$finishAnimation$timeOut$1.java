package com.oplus.systemui.keyguard.view;

import android.animation.Animator;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusLaunchableImageView$finishAnimation$timeOut$1 implements Runnable {
    public /* synthetic */ Animator $animatorToRadius;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$animatorToRadius.isRunning()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LaunchableImageView-->animatorToRadius timeOut");
            }
            this.$animatorToRadius.end();
        }
    }
}
