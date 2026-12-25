package com.oplus.systemui.volume.utils.spotlight;

import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusVolumeButtonSpotLightHelper$spotLightCallback$1 implements Drawable.Callback {
    public /* synthetic */ OplusVolumeButtonSpotLightHelper this$0;

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.this$0.scheduleInvalidateOnAnimation();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        this.this$0.host.scheduleDrawable(drawable, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        this.this$0.host.unscheduleDrawable(drawable, runnable);
    }
}
