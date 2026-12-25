package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ColorProtection extends Protection {
    public int mColor;
    public final ColorDrawable mDrawable;
    public boolean mHasColor;

    public ColorProtection(int i, int i2) {
        super(i);
        this.mDrawable = new ColorDrawable();
        this.mColor = 0;
        setColor(i2);
    }

    private void setColorInner(int i) {
        if (this.mColor != i) {
            this.mColor = i;
            this.mDrawable.setColor(i);
            setDrawable(this.mDrawable);
        }
    }

    @Override // androidx.core.view.insets.Protection
    public final void dispatchColorHint(int i) {
        if (this.mHasColor) {
            return;
        }
        setColorInner(i);
    }

    public int getColor() {
        return this.mColor;
    }

    public void setColor(int i) {
        this.mHasColor = true;
        setColorInner(i);
    }
}
