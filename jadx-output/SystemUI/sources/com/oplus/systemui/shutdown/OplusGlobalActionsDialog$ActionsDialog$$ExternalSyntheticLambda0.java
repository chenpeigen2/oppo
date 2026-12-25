package com.oplus.systemui.shutdown;

import android.view.View;
import android.view.WindowInsets;
import com.oplus.systemui.shutdown.OplusGlobalActionsDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusGlobalActionsDialog$ActionsDialog$$ExternalSyntheticLambda0 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ OplusGlobalActionsDialog.ActionsDialog f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        this.f$0.mContainer.setPadding(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        return WindowInsets.CONSUMED;
    }
}
