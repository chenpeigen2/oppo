package androidx.leanback.widget;

import androidx.leanback.widget.ItemAlignmentFacet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ItemAlignment {
    public Axis horizontal;
    public Axis mMainAxis;
    public int mOrientation;
    public Axis vertical;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Axis extends ItemAlignmentFacet.ItemAlignmentDef {
        public final int mOrientation;

        public Axis(int i) {
            this.mViewId = -1;
            this.mFocusViewId = -1;
            this.mOffset = 0;
            this.mOffsetPercent = 50.0f;
            this.mOffsetWithPadding = false;
            this.mOrientation = i;
        }
    }

    public final int getOrientation() {
        return this.mOrientation;
    }

    public final void setOrientation(int i) {
        this.mOrientation = i;
        if (i == 0) {
            this.mMainAxis = this.horizontal;
        } else {
            this.mMainAxis = this.vertical;
        }
    }
}
