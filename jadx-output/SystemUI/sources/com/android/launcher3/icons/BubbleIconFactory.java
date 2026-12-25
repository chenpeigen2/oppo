package com.android.launcher3.icons;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.util.UserIconInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BubbleIconFactory extends BaseIconFactory {
    public final BaseIconFactory mBadgeFactory;
    public final int mRingColor;
    public final int mRingWidth;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public class CircularAdaptiveIcon extends AdaptiveIconDrawable {
        public final Path mPath;

        public CircularAdaptiveIcon(Drawable drawable, Drawable drawable2) {
            super(drawable, drawable2);
            this.mPath = new Path();
        }

        @Override // android.graphics.drawable.AdaptiveIconDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            int iSave = canvas.save();
            canvas.clipPath(getIconMask());
            Drawable background = getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            Drawable foreground = getForeground();
            if (foreground != null) {
                foreground.draw(canvas);
            }
            canvas.restoreToCount(iSave);
        }

        @Override // android.graphics.drawable.AdaptiveIconDrawable
        public Path getIconMask() {
            this.mPath.reset();
            Rect bounds = getBounds();
            this.mPath.addOval(bounds.left, bounds.top, bounds.right, bounds.bottom, Path.Direction.CW);
            return this.mPath;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class CircularRingDrawable extends CircularAdaptiveIcon {
        public final Drawable mDr;
        public final Rect mInnerBounds;

        public CircularRingDrawable(Drawable drawable) {
            super(null, null);
            this.mInnerBounds = new Rect();
            this.mDr = drawable;
        }

        @Override // com.android.launcher3.icons.BubbleIconFactory.CircularAdaptiveIcon, android.graphics.drawable.AdaptiveIconDrawable, android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            int iSave = canvas.save();
            canvas.clipPath(getIconMask());
            canvas.drawColor(BubbleIconFactory.this.mRingColor);
            this.mInnerBounds.set(getBounds());
            Rect rect = this.mInnerBounds;
            int i = BubbleIconFactory.this.mRingWidth;
            rect.inset(i, i);
            Rect rect2 = this.mInnerBounds;
            canvas.translate(rect2.left, rect2.top);
            this.mDr.setBounds(0, 0, this.mInnerBounds.width(), this.mInnerBounds.height());
            this.mDr.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    public BubbleIconFactory(Context context, int i, int i2, int i3, int i4) {
        super(context, context.getResources().getConfiguration().densityDpi, i);
        this.mRingColor = i3;
        this.mRingWidth = i4;
        this.mBadgeFactory = new BaseIconFactory(context, context.getResources().getConfiguration().densityDpi, i2);
    }

    public final BitmapInfo getBadgeBitmap(Drawable drawable, UserIconInfo userIconInfo, boolean z) {
        if (drawable instanceof AdaptiveIconDrawable) {
            AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) drawable;
            drawable = new CircularAdaptiveIcon(adaptiveIconDrawable.getBackground(), adaptiveIconDrawable.getForeground());
        }
        if (z) {
            drawable = new CircularRingDrawable(drawable);
        }
        return this.mBadgeFactory.createBadgedIconBitmap(drawable, new BaseIconFactory.IconOptions().setBitmapGenerationMode(1).setWrapNonAdaptiveIcon(false).setUser(userIconInfo));
    }
}
