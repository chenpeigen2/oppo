package com.android.systemui.util;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class AnimAfsManager$scheduleAnimationCtrl$timeout$1 implements Runnable {
    public /* synthetic */ int $key;
    public /* synthetic */ int $sceneId;

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.i$default(LogUtil.TAG_COMMON, "AnimAfsManager", TextFieldBuffer$$ExternalSyntheticOutline0.m(this.$sceneId, AnimAfsManager.INSTANCE.enableAnimationCtrl(this.$key, false), "time out, enableAnimationCtrl key:", " enable:false result: "), null, 8);
        AnimAfsManager.timeoutTasks.remove(Integer.valueOf(this.$sceneId));
    }
}
