package com.oplus.systemui.notification.headsup.windowframe;

import android.widget.FrameLayout;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SnackbarWindow$show$1$1 implements COUISnackBar.OnStatusChangeListener {
    public /* synthetic */ FrameLayout $windowView;
    public /* synthetic */ SnackbarWindow this$0;

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onDismissed(COUISnackBar cOUISnackBar) {
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "SnackbarWindow", "onDismissed.", null, 8);
        this.this$0.getWindowManager().removeView(this.$windowView);
    }

    @Override // com.coui.appcompat.snackbar.COUISnackBar.OnStatusChangeListener
    public final void onShown(COUISnackBar cOUISnackBar) {
    }
}
