package com.android.systemui.locationbutton.ui.view;

import android.content.Context;
import android.widget.FrameLayout;
import com.android.systemui.compose.ComposeInitializer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LocationButtonRootView extends FrameLayout {
    public LocationButtonRootView(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ComposeInitializer.INSTANCE.onAttachedToWindow(this, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ComposeInitializer.INSTANCE.onDetachedFromWindow(this);
    }
}
