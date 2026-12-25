package com.oplus.systemui.plugins.qs.guide;

import com.effects.lingguang.LingguangManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSEffectView$releaseEffect$1$1 implements Runnable {
    public /* synthetic */ LingguangManager $it;

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSEffectView", "releaseEffect, start ", null, 8);
        this.$it.release();
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQSEffectView", "releaseEffect, end", null, 8);
    }
}
