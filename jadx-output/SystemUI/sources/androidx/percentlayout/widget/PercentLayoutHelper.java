package androidx.percentlayout.widget;

import android.view.ViewGroup;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PercentLayoutHelper {
    public final PercentFrameLayout mHost;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PercentLayoutInfo {
        public float aspectRatio;
        public float widthPercent = -1.0f;
        public float heightPercent = -1.0f;
        public float leftMarginPercent = -1.0f;
        public float topMarginPercent = -1.0f;
        public float rightMarginPercent = -1.0f;
        public float bottomMarginPercent = -1.0f;
        public float startMarginPercent = -1.0f;
        public float endMarginPercent = -1.0f;
        public final PercentMarginLayoutParams mPreservedParams = new PercentMarginLayoutParams(0, 0);

        public final void fillLayoutParams(ViewGroup.LayoutParams layoutParams, int i, int i2) {
            int i3 = layoutParams.width;
            PercentMarginLayoutParams percentMarginLayoutParams = this.mPreservedParams;
            ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).width = i3;
            int i4 = layoutParams.height;
            ((ViewGroup.MarginLayoutParams) percentMarginLayoutParams).height = i4;
            boolean z = false;
            boolean z2 = (percentMarginLayoutParams.mIsWidthComputedFromAspectRatio || i3 == 0) && this.widthPercent < 0.0f;
            if ((percentMarginLayoutParams.mIsHeightComputedFromAspectRatio || i4 == 0) && this.heightPercent < 0.0f) {
                z = true;
            }
            float f = this.widthPercent;
            if (f >= 0.0f) {
                layoutParams.width = Math.round(i * f);
            }
            float f2 = this.heightPercent;
            if (f2 >= 0.0f) {
                layoutParams.height = Math.round(i2 * f2);
            }
            float f3 = this.aspectRatio;
            if (f3 >= 0.0f) {
                if (z2) {
                    layoutParams.width = Math.round(layoutParams.height * f3);
                    percentMarginLayoutParams.mIsWidthComputedFromAspectRatio = true;
                }
                if (z) {
                    layoutParams.height = Math.round(layoutParams.width / this.aspectRatio);
                    percentMarginLayoutParams.mIsHeightComputedFromAspectRatio = true;
                }
            }
        }

        public final String toString() {
            return String.format("PercentLayoutInformation width: %f height %f, margins (%f, %f,  %f, %f, %f, %f)", Float.valueOf(this.widthPercent), Float.valueOf(this.heightPercent), Float.valueOf(this.leftMarginPercent), Float.valueOf(this.topMarginPercent), Float.valueOf(this.rightMarginPercent), Float.valueOf(this.bottomMarginPercent), Float.valueOf(this.startMarginPercent), Float.valueOf(this.endMarginPercent));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PercentLayoutParams {
        PercentLayoutInfo getPercentLayoutInfo();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PercentMarginLayoutParams extends ViewGroup.MarginLayoutParams {
        public boolean mIsHeightComputedFromAspectRatio;
        public boolean mIsWidthComputedFromAspectRatio;
    }

    public PercentLayoutHelper(PercentFrameLayout percentFrameLayout) {
        this.mHost = percentFrameLayout;
    }
}
