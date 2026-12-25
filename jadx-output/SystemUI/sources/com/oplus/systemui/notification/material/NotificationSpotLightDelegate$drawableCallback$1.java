package com.oplus.systemui.notification.material;

import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationSpotLightDelegate$drawableCallback$1 implements Drawable.Callback {
    public /* synthetic */ NotificationSpotLightDelegate this$0;

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        View view = this.this$0.sessionHost;
        if (view != null) {
            view.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        View view = this.this$0.sessionHost;
        if (view != null) {
            view.scheduleDrawable(drawable, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        View view = this.this$0.sessionHost;
        if (view != null) {
            view.unscheduleDrawable(drawable, runnable);
        }
    }
}
