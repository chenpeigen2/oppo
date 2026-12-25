package androidx.leanback.widget;

import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ItemAlignmentFacet {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ItemAlignmentDef {
        public boolean mAlignToBaseline;
        public int mFocusViewId;
        public int mOffset;
        public float mOffsetPercent;
        public boolean mOffsetWithPadding;
        public int mViewId;

        public final int getItemAlignmentFocusViewId() {
            int i = this.mFocusViewId;
            return i != -1 ? i : this.mViewId;
        }

        public final int getItemAlignmentOffset() {
            return this.mOffset;
        }

        public final float getItemAlignmentOffsetPercent() {
            return this.mOffsetPercent;
        }

        public final int getItemAlignmentViewId() {
            return this.mViewId;
        }

        public final void setAlignedToTextViewBaseline(boolean z) {
            this.mAlignToBaseline = z;
        }

        public final void setItemAlignmentFocusViewId(int i) {
            this.mFocusViewId = i;
        }

        public final void setItemAlignmentOffset(int i) {
            this.mOffset = i;
        }

        public final void setItemAlignmentOffsetPercent(float f) {
            if ((f < 0.0f || f > 100.0f) && f != -1.0f) {
                Path$$ExternalSyntheticBUOutline0.m$1();
            } else {
                this.mOffsetPercent = f;
            }
        }

        public final void setItemAlignmentOffsetWithPadding(boolean z) {
            this.mOffsetWithPadding = z;
        }

        public final void setItemAlignmentViewId(int i) {
            this.mViewId = i;
        }
    }
}
