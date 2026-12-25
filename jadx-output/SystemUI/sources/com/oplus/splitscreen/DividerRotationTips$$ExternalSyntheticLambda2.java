package com.oplus.splitscreen;

import android.view.WindowManager;
import android.widget.PopupWindow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DividerRotationTips$$ExternalSyntheticLambda2 implements PopupWindow.OnDismissListener {
    public /* synthetic */ DividerRotationTips f$0;

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        DividerRotationTips dividerRotationTips = this.f$0;
        if (dividerRotationTips.mTipsAnchorView != null) {
            ((WindowManager) dividerRotationTips.mContext.getSystemService(WindowManager.class)).removeViewImmediate(dividerRotationTips.mTipsAnchorView);
            dividerRotationTips.mTipsAnchorView = null;
        }
    }
}
