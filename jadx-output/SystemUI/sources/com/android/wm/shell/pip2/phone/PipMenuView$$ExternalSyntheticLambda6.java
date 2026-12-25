package com.android.wm.shell.pip2.phone;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipMenuView$$ExternalSyntheticLambda6 implements Icon.OnDrawableLoadedListener {
    public /* synthetic */ PipMenuActionView f$0;

    @Override // android.graphics.drawable.Icon.OnDrawableLoadedListener
    public final void onDrawableLoaded(Drawable drawable) {
        PipMenuView.lambda$updateActionViews$5(this.f$0, drawable);
    }
}
