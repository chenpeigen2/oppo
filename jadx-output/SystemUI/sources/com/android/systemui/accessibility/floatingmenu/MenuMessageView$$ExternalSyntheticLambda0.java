package com.android.systemui.accessibility.floatingmenu;

import android.content.res.Resources;
import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class MenuMessageView$$ExternalSyntheticLambda0 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ MenuMessageView f$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) throws Resources.NotFoundException {
        MenuMessageView menuMessageView = this.f$0;
        Resources resources = menuMessageView.getResources();
        Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) menuMessageView.getLayoutParams();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.accessibility_floating_menu_message_margin);
        layoutParams.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, insets.bottom + dimensionPixelSize);
        menuMessageView.setLayoutParams(layoutParams);
        return windowInsets;
    }
}
