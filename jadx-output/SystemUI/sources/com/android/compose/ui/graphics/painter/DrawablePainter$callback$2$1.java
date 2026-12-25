package com.android.compose.ui.graphics.painter;

import android.graphics.drawable.Drawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DrawablePainter$callback$2$1 implements Drawable.Callback {
    public /* synthetic */ DrawablePainter this$0;

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        this.this$0.setDrawInvalidateTick(this.this$0.getDrawInvalidateTick() + 1);
        DrawablePainter drawablePainter = this.this$0;
        drawablePainter.m5115setDrawableIntrinsicSizeuvyYCjk(DrawablePainterKt.access$getIntrinsicSize(drawablePainter.getDrawable()));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        DrawablePainterKt.getMAIN_HANDLER().postAtTime(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        DrawablePainterKt.getMAIN_HANDLER().removeCallbacks(runnable);
    }
}
