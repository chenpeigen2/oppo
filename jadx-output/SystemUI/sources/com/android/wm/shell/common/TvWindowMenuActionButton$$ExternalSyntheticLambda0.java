package com.android.wm.shell.common;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvWindowMenuActionButton$$ExternalSyntheticLambda0 implements Icon.OnDrawableLoadedListener {
    public /* synthetic */ TvWindowMenuActionButton f$0;
    public /* synthetic */ Icon f$1;

    @Override // android.graphics.drawable.Icon.OnDrawableLoadedListener
    public final void onDrawableLoaded(Drawable drawable) {
        this.f$0.lambda$setImageIconAsync$0(this.f$1, drawable);
    }
}
