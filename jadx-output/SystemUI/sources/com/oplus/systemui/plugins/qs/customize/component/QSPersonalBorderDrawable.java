package com.oplus.systemui.plugins.qs.customize.component;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.android.systemui.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class QSPersonalBorderDrawable extends Drawable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "QSPersonalBorderDrawable";
    private final GradientDrawable borderDrawable;
    private final Context context;
    public int leftRightBorderMargin;
    private final Lazy qsBounds$delegate = LazyKt__LazyJVMKt.lazy(new QSPersonalBorderDrawable$$ExternalSyntheticLambda0());
    public final int strokeWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public QSPersonalBorderDrawable(Context context, GradientDrawable gradientDrawable) {
        this.context = context;
        this.borderDrawable = gradientDrawable;
        this.strokeWidth = context.getResources().getDimensionPixelSize(R.dimen.qs_edit_personal_stroke_width);
    }

    private final Rect getQsBounds() {
        return (Rect) this.qsBounds$delegate.getValue();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.borderDrawable.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.borderDrawable.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        getQsBounds().set(rect);
        updateBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.borderDrawable.setAlpha(i);
        invalidateSelf();
    }

    public final void setBorderColor(int i) {
        this.borderDrawable.setStroke(this.strokeWidth, i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.borderDrawable.setColorFilter(colorFilter);
    }

    public final void updateBounds() {
        this.borderDrawable.setBounds(new Rect(getQsBounds().left + this.leftRightBorderMargin, getQsBounds().top, getQsBounds().right - this.leftRightBorderMargin, getQsBounds().bottom));
    }
}
