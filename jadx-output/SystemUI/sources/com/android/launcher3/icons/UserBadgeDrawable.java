package com.android.launcher3.icons;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import androidx.core.graphics.ColorUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class UserBadgeDrawable extends DrawableWrapper {
    public final int mBaseColor;
    public final int mBgColor;
    public final Paint mPaint;

    public UserBadgeDrawable(Drawable drawable, int i, int i2) {
        super(drawable);
        this.mPaint = new Paint(1);
        mutate();
        this.mBgColor = i;
        this.mBaseColor = i2;
        setTint(i2);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int iSave = canvas.save();
        canvas.translate(bounds.left, bounds.top);
        canvas.scale(bounds.width() / 24.0f, bounds.height() / 24.0f);
        this.mPaint.setColor(ColorUtils.setAlphaComponent(285212672, (int) (Color.valueOf(285212672).alpha() * getAlpha())));
        canvas.drawCircle(12.0f, 12.25f, 11.5f, this.mPaint);
        Paint paint = this.mPaint;
        int i = this.mBgColor;
        paint.setColor(ColorUtils.setAlphaComponent(i, (int) (Color.valueOf(i).alpha() * getAlpha())));
        canvas.drawCircle(12.0f, 12.0f, 11.0f, this.mPaint);
        canvas.restoreToCount(iSave);
        super.draw(canvas);
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        Drawable.ConstantState constantState = getDrawable().getConstantState();
        int i = this.mBgColor;
        int i2 = this.mBaseColor;
        MyConstantState myConstantState = new MyConstantState();
        myConstantState.mBase = constantState;
        myConstantState.mBgColor = i;
        myConstantState.mBaseColor = i2;
        VarHandle.storeStoreFence();
        return myConstantState;
    }

    @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(GraphicsUtils.getColorMultipliedFilter(this.mBaseColor, colorFilter));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MyConstantState extends Drawable.ConstantState {
        public Drawable.ConstantState mBase;
        public int mBaseColor;
        public int mBgColor;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mBase.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable() {
            return new UserBadgeDrawable(this.mBase.newDrawable(), this.mBgColor, this.mBaseColor);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources) {
            return new UserBadgeDrawable(this.mBase.newDrawable(resources), this.mBgColor, this.mBaseColor);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
            return new UserBadgeDrawable(this.mBase.newDrawable(resources, theme), this.mBgColor, this.mBaseColor);
        }
    }
}
