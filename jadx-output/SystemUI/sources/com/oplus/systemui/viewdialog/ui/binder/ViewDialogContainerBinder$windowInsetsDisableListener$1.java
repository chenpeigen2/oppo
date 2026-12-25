package com.oplus.systemui.viewdialog.ui.binder;

import android.view.View;
import android.view.WindowInsets;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewDialogContainerBinder$windowInsetsDisableListener$1 implements View.OnApplyWindowInsetsListener {
    public static final ViewDialogContainerBinder$windowInsetsDisableListener$1 INSTANCE = new ViewDialogContainerBinder$windowInsetsDisableListener$1();

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        LogUtil.i$default(LogUtil.TAG_QS, "ViewDialogContainerBinder", "windowInsetsListener: edge-to-edge, padding cleared", null, 8);
        view.setPadding(0, 0, 0, 0);
        return WindowInsets.CONSUMED;
    }
}
