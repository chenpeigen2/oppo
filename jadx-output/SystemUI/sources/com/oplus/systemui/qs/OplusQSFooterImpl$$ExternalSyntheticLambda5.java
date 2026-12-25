package com.oplus.systemui.qs;

import com.oplus.systemui.qs.widget.CircleDrawable;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFooterImpl$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ OplusQSFooterImpl f$0;
    public /* synthetic */ CircleDrawable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        OplusQSFooterImpl oplusQSFooterImpl = this.f$0;
        CircleDrawable circleDrawable = this.f$1;
        oplusQSFooterImpl.mMultiUserAvatar.setImageDrawable(circleDrawable);
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "OplusQSFooterImpl", "Drawable = " + circleDrawable);
        }
    }
}
