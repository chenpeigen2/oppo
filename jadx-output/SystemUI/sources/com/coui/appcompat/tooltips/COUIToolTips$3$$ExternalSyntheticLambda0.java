package com.coui.appcompat.tooltips;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.tooltips.COUIToolTips;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class COUIToolTips$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ COUIToolTips.AnonymousClass3 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            COUIToolTips cOUIToolTips = this.f$0.this$0;
            if (cOUIToolTips.mParent != null) {
                cOUIToolTips.refreshWhileLayoutChange();
            } else {
                COUILog.e("COUIToolTips", "onLayoutChange post mParent == null!");
            }
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("refreshWhileLayoutChange fail,e:"), "COUIToolTips");
        }
    }
}
