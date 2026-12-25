package com.oplus.systemui.statusbar.phone;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StartSideContainerController$applyWindowInsetsListener$1 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ StartSideContainerController this$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (this.this$0.updateDisplayParameters()) {
            this.this$0.updateStartSideContainerLayout();
        }
        return view.onApplyWindowInsets(windowInsets);
    }
}
