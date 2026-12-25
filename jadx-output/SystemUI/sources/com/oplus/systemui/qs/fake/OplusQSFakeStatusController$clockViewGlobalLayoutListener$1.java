package com.oplus.systemui.qs.fake;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSFakeStatusController$clockViewGlobalLayoutListener$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ OplusQSFakeStatusController this$0;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        View clockView = this.this$0.oplusQSFooterViewController.getClockView();
        if (clockView != null && (viewTreeObserver = clockView.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
        OplusQSFakeStatusController oplusQSFakeStatusController = this.this$0;
        oplusQSFakeStatusController.clockBaseLine = oplusQSFakeStatusController.oplusQSFooterViewController.getClockView() != null ? r1.getBaseline() : 0.0f;
        this.this$0.oplusQSFooterViewController.setClockBaseline((int) this.this$0.clockBaseLine);
        LogUtil.i$default(LogUtil.TAG_QS, OplusQSFakeStatusController.TAG, Protection$$ExternalSyntheticOutline0.m(this.this$0.clockBaseLine, "clockBaseLine:"), null, 8);
    }
}
