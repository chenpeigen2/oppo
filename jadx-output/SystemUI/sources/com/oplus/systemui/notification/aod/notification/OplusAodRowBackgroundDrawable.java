package com.oplus.systemui.notification.aod.notification;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAodRowBackgroundDrawable extends ColorDrawable {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final Companion Companion = new Companion();
    private final Paint clearPaint;
    private final Lazy roundness$delegate;
    private final Path normalPath = new Path();
    private final Path decrease1pxPath = new Path();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusAodRowBackgroundDrawable(Context context) {
        OplusAodRowBackgroundDrawable$$ExternalSyntheticLambda0 oplusAodRowBackgroundDrawable$$ExternalSyntheticLambda0 = new OplusAodRowBackgroundDrawable$$ExternalSyntheticLambda0();
        oplusAodRowBackgroundDrawable$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this.roundness$delegate = LazyKt__LazyJVMKt.lazy(oplusAodRowBackgroundDrawable$$ExternalSyntheticLambda0);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.clearPaint = paint;
    }

    private final float getRoundness() {
        return ((Number) this.roundness$delegate.getValue()).floatValue();
    }

    @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (getAlpha() < 100) {
            canvas.drawPath(this.normalPath, this.clearPaint);
        } else {
            canvas.drawPath(this.decrease1pxPath, this.clearPaint);
        }
    }

    public final void initPath(Path path, boolean z) {
        path.reset();
        SmoothRoundExKt.addSmoothRoundRect$default(path, new RectF(getBounds().left, getBounds().top, getBounds().right, z ? getBounds().bottom - 1 : getBounds().bottom), getRoundness(), getRoundness(), false, 56);
        path.setFillType(Path.FillType.INVERSE_WINDING);
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        initPath(this.normalPath, false);
        initPath(this.decrease1pxPath, true);
    }
}
