package com.oplus.systemui.keyguard.anim.transition;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMultiLayerBlurManager$attachQuickAffordanceLayer$1$2 implements Consumer {
    public /* synthetic */ Runnable $applyCompleted;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusMultiLayerBlurManager-->attachQuickAffordanceLayer transaction completed");
        }
        Runnable runnable = this.$applyCompleted;
        if (runnable != null) {
            runnable.run();
        }
    }
}
