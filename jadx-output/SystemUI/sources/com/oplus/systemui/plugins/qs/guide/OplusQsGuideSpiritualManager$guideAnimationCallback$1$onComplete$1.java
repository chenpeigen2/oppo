package com.oplus.systemui.plugins.qs.guide;

import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsGuideSpiritualManager$guideAnimationCallback$1$onComplete$1 implements Runnable {
    public /* synthetic */ OplusQsGuideSpiritualManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.i$default(LogUtil.TAG_QS, "OplusQsGuideSpiritualManager", "guide onComplete!!!!!", null, 8);
        this.this$0.releaseGuide();
    }
}
