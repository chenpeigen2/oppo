package androidx.leanback.widget;

import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class WindowAlignment {
    public Axis horizontal;
    public Axis mMainAxis;
    public int mOrientation;
    public Axis mSecondAxis;
    public Axis vertical;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Axis {
        public int mMaxScroll;
        public int mMinScroll;
        public boolean mReversedFlow;
        public int mSize;
        public int mPreferredKeyLine = 2;
        public int mWindowAlignment = 3;
        public int mWindowAlignmentOffset = 0;
        public float mWindowAlignmentOffsetPercent = 50.0f;
        public int mMinEdge = Integer.MIN_VALUE;
        public int mMaxEdge = Integer.MAX_VALUE;

        public final int calculateKeyline() {
            boolean z = this.mReversedFlow;
            int i = this.mWindowAlignmentOffset;
            if (z) {
                int i2 = i >= 0 ? this.mSize - i : -i;
                float f = this.mWindowAlignmentOffsetPercent;
                return f != -1.0f ? i2 - ((int) ((this.mSize * f) / 100.0f)) : i2;
            }
            if (i < 0) {
                i += this.mSize;
            }
            float f2 = this.mWindowAlignmentOffsetPercent;
            return f2 != -1.0f ? i + ((int) ((this.mSize * f2) / 100.0f)) : i;
        }

        public int getClientSize() {
            return this.mSize;
        }

        public int getMaxScroll() {
            return this.mMaxScroll;
        }

        public int getMinScroll() {
            return this.mMinScroll;
        }

        public int getPaddingMax() {
            return 0;
        }

        public int getPaddingMin() {
            return 0;
        }

        public final int getScroll(int i) {
            int i2;
            int i3;
            int size = getSize();
            int iCalculateKeyline = calculateKeyline();
            int i4 = this.mMinEdge;
            boolean z = i4 == Integer.MIN_VALUE;
            int i5 = this.mMaxEdge;
            boolean z2 = i5 == Integer.MAX_VALUE;
            if (!z) {
                boolean z3 = this.mReversedFlow;
                int i6 = this.mWindowAlignment;
                if (z3 ? (i6 & 2) != 0 : (i6 & 1) != 0) {
                    if (i - i4 <= iCalculateKeyline) {
                        return (z2 || i4 <= (i3 = this.mMaxScroll)) ? i4 : i3;
                    }
                }
            }
            if (!z2) {
                int i7 = size - iCalculateKeyline;
                boolean z4 = this.mReversedFlow;
                int i8 = this.mWindowAlignment;
                if (z4 ? (i8 & 1) != 0 : (i8 & 2) != 0) {
                    if (i5 - i <= i7) {
                        int i9 = i5 - size;
                        return (z || i9 >= (i2 = this.mMinScroll)) ? i9 : i2;
                    }
                }
            }
            return i - iCalculateKeyline;
        }

        public int getSize() {
            return this.mSize;
        }

        public int getWindowAlignment() {
            return this.mWindowAlignment;
        }

        public int getWindowAlignmentOffset() {
            return this.mWindowAlignmentOffset;
        }

        public float getWindowAlignmentOffsetPercent() {
            return this.mWindowAlignmentOffsetPercent;
        }

        public void setPreferKeylineOverHighEdge(boolean z) {
            int i = this.mPreferredKeyLine;
            this.mPreferredKeyLine = z ? i | 2 : i & (-3);
        }

        public void setPreferKeylineOverLowEdge(boolean z) {
            int i = this.mPreferredKeyLine;
            this.mPreferredKeyLine = z ? i | 1 : i & (-2);
        }

        public void setReversedFlow(boolean z) {
            this.mReversedFlow = z;
        }

        public void setSize(int i) {
            this.mSize = i;
        }

        public void setWindowAlignment(int i) {
            this.mWindowAlignment = i;
        }

        public void setWindowAlignmentOffset(int i) {
            this.mWindowAlignmentOffset = i;
        }

        public void setWindowAlignmentOffsetPercent(float f) {
            if ((f < 0.0f || f > 100.0f) && f != -1.0f) {
                Path$$ExternalSyntheticBUOutline0.m$1();
            } else {
                this.mWindowAlignmentOffsetPercent = f;
            }
        }

        public final String toString() {
            return " min:" + this.mMinEdge + " " + this.mMinScroll + " max:" + this.mMaxEdge + " " + this.mMaxScroll;
        }

        public final void updateMinMax(int i, int i2, int i3, int i4) {
            this.mMinEdge = i;
            this.mMaxEdge = i2;
            int clientSize = getClientSize();
            int iCalculateKeyline = calculateKeyline();
            int i5 = this.mMinEdge;
            boolean z = i5 == Integer.MIN_VALUE;
            int i6 = this.mMaxEdge;
            boolean z2 = i6 == Integer.MAX_VALUE;
            if (!z) {
                boolean z3 = this.mReversedFlow;
                int i7 = this.mWindowAlignment;
                if (z3 ? (i7 & 2) == 0 : (i7 & 1) == 0) {
                    this.mMinScroll = i3 - iCalculateKeyline;
                } else {
                    this.mMinScroll = i5;
                }
            }
            if (!z2) {
                boolean z4 = this.mReversedFlow;
                int i8 = this.mWindowAlignment;
                if (z4 ? (i8 & 1) == 0 : (i8 & 2) == 0) {
                    this.mMaxScroll = i4 - iCalculateKeyline;
                } else {
                    this.mMaxScroll = i6 - clientSize;
                }
            }
            if (z2 || z) {
                return;
            }
            boolean z5 = this.mReversedFlow;
            int i9 = this.mWindowAlignment;
            if (z5) {
                if ((i9 & 1) != 0) {
                    if ((this.mPreferredKeyLine & 1) != 0) {
                        this.mMaxScroll = Math.max(this.mMaxScroll, i3 - iCalculateKeyline);
                    }
                    this.mMinScroll = Math.min(this.mMinScroll, this.mMaxScroll);
                    return;
                } else {
                    if ((i9 & 2) != 0) {
                        if ((this.mPreferredKeyLine & 2) != 0) {
                            this.mMinScroll = Math.min(this.mMinScroll, i4 - iCalculateKeyline);
                        }
                        this.mMaxScroll = Math.max(this.mMinScroll, this.mMaxScroll);
                        return;
                    }
                    return;
                }
            }
            if ((i9 & 1) != 0) {
                if ((this.mPreferredKeyLine & 1) != 0) {
                    this.mMinScroll = Math.min(this.mMinScroll, i4 - iCalculateKeyline);
                }
                this.mMaxScroll = Math.max(this.mMinScroll, this.mMaxScroll);
            } else if ((i9 & 2) != 0) {
                if ((this.mPreferredKeyLine & 2) != 0) {
                    this.mMaxScroll = Math.max(this.mMaxScroll, i3 - iCalculateKeyline);
                }
                this.mMinScroll = Math.min(this.mMinScroll, this.mMaxScroll);
            }
        }
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public void setOrientation(int i) {
        Axis axis = this.vertical;
        Axis axis2 = this.horizontal;
        this.mOrientation = i;
        if (i == 0) {
            this.mMainAxis = axis2;
            this.mSecondAxis = axis;
        } else {
            this.mMainAxis = axis;
            this.mSecondAxis = axis2;
        }
    }

    public final String toString() {
        return "horizontal=" + this.horizontal + "; vertical=" + this.vertical;
    }
}
