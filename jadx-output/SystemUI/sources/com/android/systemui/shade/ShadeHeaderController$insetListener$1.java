package com.android.systemui.shade;

import android.content.res.Resources;
import android.view.View;
import android.view.WindowInsets;
import androidx.constraintlayout.motion.widget.MotionLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeHeaderController$insetListener$1 implements View.OnApplyWindowInsetsListener {
    public /* synthetic */ ShadeHeaderController this$0;

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        WindowInsets windowInsets2 = new WindowInsets(windowInsets);
        if (windowInsets2.equals(this.this$0.lastInsets)) {
            return windowInsets;
        }
        this.this$0.updateConstraintsForInsets((MotionLayout) view, windowInsets);
        this.this$0.lastInsets = windowInsets2;
        return view.onApplyWindowInsets(windowInsets);
    }
}
