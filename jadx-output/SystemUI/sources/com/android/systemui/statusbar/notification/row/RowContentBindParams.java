package com.android.systemui.statusbar.notification.row;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RowContentBindParams {
    public int mContentViews;
    public int mDirtyContentViews;
    public int mRedactionType;
    public boolean mUseMinimized;
    public boolean mViewsNeedReinflation;

    public int getContentViews() {
        return this.mContentViews;
    }

    public int getDirtyContentViews() {
        return this.mDirtyContentViews;
    }

    public int getRedactionType() {
        return this.mRedactionType;
    }

    public final void markContentViewsFreeable(int i) {
        int i2 = this.mContentViews;
        int i3 = i & i2;
        this.mContentViews = i2 & (~i3);
        this.mDirtyContentViews = i3 | this.mDirtyContentViews;
    }

    public final void requireContentViews(int i) {
        int i2 = this.mContentViews;
        int i3 = i & (~i2);
        this.mContentViews = i2 | i3;
        this.mDirtyContentViews = i3 | this.mDirtyContentViews;
    }

    public void setNeedsReinflation(boolean z) {
        this.mViewsNeedReinflation = z;
        this.mDirtyContentViews = this.mContentViews | this.mDirtyContentViews;
    }

    public void setRedactionType(int i) {
        this.mRedactionType = i;
    }

    public void setUseMinimized(boolean z) {
        if (this.mUseMinimized != z) {
            this.mDirtyContentViews |= 3;
        }
        this.mUseMinimized = z;
    }

    public final String toString() {
        return String.format("RowContentBindParams[mContentViews=%x mDirtyContentViews=%x mUseMinimized=%b mViewsNeedReinflation=%b]", Integer.valueOf(this.mContentViews), Integer.valueOf(this.mDirtyContentViews), Boolean.valueOf(this.mUseMinimized), Boolean.valueOf(this.mViewsNeedReinflation));
    }
}
