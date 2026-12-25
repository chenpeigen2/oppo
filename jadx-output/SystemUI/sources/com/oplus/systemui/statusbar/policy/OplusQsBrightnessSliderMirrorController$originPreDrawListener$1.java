package com.oplus.systemui.statusbar.policy;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsBrightnessSliderMirrorController$originPreDrawListener$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ OplusQsBrightnessSliderMirrorController this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        View originView = this.this$0.getOriginView();
        if (originView != null && this.this$0.mBrightnessMirror.getVisibility() == 0 && originView.isShown() && originView.getWindowToken() != null && !OplusQsBrightnessSliderMirrorController.access$isQSPanelHiddenByAlpha(this.this$0) && originView.isLaidOut()) {
            int i = this.this$0.originInt2Cache[0];
            int i2 = this.this$0.originInt2Cache[1];
            originView.getLocationInWindow(this.this$0.originInt2Cache);
            if (this.this$0.originInt2Cache[0] != i || this.this$0.originInt2Cache[1] != i2) {
                this.this$0.setMirrorTranslationAndSize();
            }
        }
        return true;
    }
}
