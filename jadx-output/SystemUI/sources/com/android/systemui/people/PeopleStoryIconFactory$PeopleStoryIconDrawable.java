package com.android.systemui.people;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.core.graphics.drawable.RoundedBitmapDrawable21;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PeopleStoryIconFactory$PeopleStoryIconDrawable extends Drawable {
    public RoundedBitmapDrawable21 mAvatar;
    public Drawable mBadgeIcon;
    public float mDensity;
    public float mFullIconSize;
    public int mIconSize;
    public Paint mPriorityRingPaint;
    public boolean mShowImportantRing;
    public boolean mShowStoryRing;
    public Paint mStoryPaint;

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Rect bounds = getBounds();
        float fMin = Math.min(bounds.height(), bounds.width()) / this.mFullIconSize;
        int i2 = (int) (this.mDensity * 2.0f);
        float f = i2;
        this.mPriorityRingPaint.setStrokeWidth(f);
        this.mStoryPaint.setStrokeWidth(f);
        int i3 = (int) (this.mFullIconSize * fMin);
        int i4 = i3 - (i2 * 2);
        if (this.mAvatar != null) {
            int i5 = i4 + i2;
            if (this.mShowStoryRing) {
                float f2 = i3 / 2;
                canvas.drawCircle(f2, f2, (i4 - i2) / 2, this.mStoryPaint);
                int i6 = i2 + i2;
                i = i2 + i6;
                i5 -= i6;
            } else {
                i = i2;
            }
            this.mAvatar.setBounds(i, i, i5, i5);
            this.mAvatar.draw(canvas);
        } else {
            Log.w("PeopleStoryIconFactory", "Null avatar icon");
        }
        int iMin = Math.min((int) (this.mDensity * 40.0f), (int) (i4 / 2.4d));
        if (this.mBadgeIcon == null) {
            Log.w("PeopleStoryIconFactory", "Null badge icon");
            return;
        }
        int i7 = i3 - iMin;
        if (this.mShowImportantRing) {
            float f3 = (iMin / 2) + i7;
            canvas.drawCircle(f3, f3, (iMin - i2) / 2, this.mPriorityRingPaint);
            i7 += i2;
            i3 -= i2;
        }
        this.mBadgeIcon.setBounds(i7, i7, i3, i3);
        this.mBadgeIcon.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mIconSize;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mIconSize;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        RoundedBitmapDrawable21 roundedBitmapDrawable21 = this.mAvatar;
        if (roundedBitmapDrawable21 != null) {
            roundedBitmapDrawable21.setColorFilter(colorFilter);
        }
        Drawable drawable = this.mBadgeIcon;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }
}
