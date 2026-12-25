package com.android.wm.shell.common.pip;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Size;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LegacySizeSpecSource implements SizeSpecSource, PipDisplayLayoutState.DisplayIdListener {
    private Context context;
    private int mDefaultMinSize;
    private float mDefaultSizePercent;
    private float mMaxAspectRatioForMinSize;
    private float mMinAspectRatioForMinSize;
    private float mMinimumSizePercent;
    private int mOverridableMinSize;
    private Size mOverrideMinSize;
    private final PipDisplayLayoutState pipDisplayLayoutState;

    public LegacySizeSpecSource(Context context, PipDisplayLayoutState pipDisplayLayoutState) {
        this.context = context;
        this.pipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(this);
        reloadResources();
    }

    private final Size adjustOverrideMinSizeToAspectRatio(float f) {
        Size overrideMinSize = getOverrideMinSize();
        if (overrideMinSize == null) {
            return null;
        }
        return ((float) overrideMinSize.getWidth()) / ((float) overrideMinSize.getHeight()) > f ? new Size(overrideMinSize.getWidth(), (int) (overrideMinSize.getWidth() / f)) : new Size((int) (overrideMinSize.getHeight() * f), overrideMinSize.getHeight());
    }

    private final Rect getDisplayBounds() {
        return this.pipDisplayLayoutState.getDisplayBounds();
    }

    private final int getMinEdgeSize() {
        return this.mOverrideMinSize == null ? this.mDefaultMinSize : getOverrideMinEdgeSize();
    }

    private final void reloadResources() {
        Resources resources = this.context.getResources();
        this.mDefaultMinSize = resources.getDimensionPixelSize(R.dimen.default_minimal_size_pip_resizable_task);
        this.mOverridableMinSize = resources.getDimensionPixelSize(R.dimen.overridable_minimal_size_pip_resizable_task);
        this.mDefaultSizePercent = resources.getFloat(R.dimen.config_pictureInPictureDefaultSizePercent);
        this.mMinimumSizePercent = resources.getFraction(R.fraction.config_pipShortestEdgePercent, 1, 1);
        float f = resources.getFloat(R.dimen.config_pictureInPictureAspectRatioLimitForMinSize);
        this.mMaxAspectRatioForMinSize = f;
        this.mMinAspectRatioForMinSize = 1.0f / f;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.util.Size getDefaultSize(float r5) {
        /*
            r4 = this;
            android.util.Size r0 = r4.mOverrideMinSize
            if (r0 == 0) goto L9
            android.util.Size r4 = r4.getMinSize(r5)
            return r4
        L9:
            android.graphics.Rect r0 = r4.getDisplayBounds()
            int r0 = r0.width()
            android.graphics.Rect r1 = r4.getDisplayBounds()
            int r1 = r1.height()
            int r0 = java.lang.Math.min(r0, r1)
            int r1 = r4.getMinEdgeSize()
            float r1 = (float) r1
            float r0 = (float) r0
            float r2 = r4.mDefaultSizePercent
            float r0 = r0 * r2
            float r0 = java.lang.Math.max(r1, r0)
            int r0 = (int) r0
            float r1 = r4.mMinAspectRatioForMinSize
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 <= 0) goto L59
            float r4 = r4.mMaxAspectRatioForMinSize
            int r1 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r1 <= 0) goto L3a
            goto L59
        L3a:
            float r0 = (float) r0
            float r4 = r4 * r0
            float r4 = android.graphics.PointF.length(r4, r0)
            float r4 = r4 * r4
            float r0 = r5 * r5
            float r0 = r0 + r2
            float r4 = r4 / r0
            double r0 = (double) r4
            double r0 = java.lang.Math.sqrt(r0)
            long r0 = java.lang.Math.round(r0)
            int r0 = (int) r0
            float r4 = (float) r0
            float r4 = r4 * r5
            int r4 = java.lang.Math.round(r4)
        L55:
            r3 = r0
            r0 = r4
            r4 = r3
            goto L6b
        L59:
            int r4 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r4 > 0) goto L64
            float r4 = (float) r0
            float r4 = r4 / r5
            int r4 = java.lang.Math.round(r4)
            goto L6b
        L64:
            float r4 = (float) r0
            float r4 = r4 * r5
            int r4 = java.lang.Math.round(r4)
            goto L55
        L6b:
            android.util.Size r5 = new android.util.Size
            r5.<init>(r0, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.pip.LegacySizeSpecSource.getDefaultSize(float):android.util.Size");
    }

    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    public Size getMaxSize(float f) {
        Rect insetBounds = this.pipDisplayLayoutState.getInsetBounds();
        int iMin = Math.min(getDisplayBounds().width(), getDisplayBounds().height());
        int iWidth = (getDisplayBounds().width() - insetBounds.right) + insetBounds.left;
        int iHeight = (getDisplayBounds().height() - insetBounds.bottom) + insetBounds.top;
        if (f > 1.0f) {
            int iMax = Math.max(getDefaultSize(f).getWidth(), iMin - iWidth);
            return new Size(iMax, (int) (iMax / f));
        }
        int iMax2 = Math.max(getDefaultSize(f).getHeight(), iMin - iHeight);
        return new Size((int) (iMax2 * f), iMax2);
    }

    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    public Size getMinSize(float f) {
        int i;
        int iMin;
        if (this.mOverrideMinSize != null) {
            Size sizeAdjustOverrideMinSizeToAspectRatio = adjustOverrideMinSizeToAspectRatio(f);
            sizeAdjustOverrideMinSizeToAspectRatio.getClass();
            return sizeAdjustOverrideMinSizeToAspectRatio;
        }
        int iMin2 = Math.min(getDisplayBounds().width(), getDisplayBounds().height());
        if (f > 1.0f) {
            iMin = (int) Math.min(getDefaultSize(f).getWidth(), iMin2 * this.mMinimumSizePercent);
            i = (int) (iMin / f);
        } else {
            int iMin3 = (int) Math.min(getDefaultSize(f).getHeight(), iMin2 * this.mMinimumSizePercent);
            int i2 = (int) (iMin3 * f);
            i = iMin3;
            iMin = i2;
        }
        return new Size(iMin, i);
    }

    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    public Size getOverrideMinSize() {
        Size size = this.mOverrideMinSize;
        if (size == null) {
            return null;
        }
        if (size.getWidth() >= this.mOverridableMinSize && size.getHeight() >= this.mOverridableMinSize) {
            return size;
        }
        int i = this.mOverridableMinSize;
        return new Size(i, i);
    }

    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    public Size getSizeForAspectRatio(Size size, float f) {
        int iRound;
        int iMax = Math.max(getMinEdgeSize(), Math.min(size.getWidth(), size.getHeight()));
        if (f <= 1.0f) {
            iRound = Math.round(iMax / f);
        } else {
            iRound = iMax;
            iMax = Math.round(iMax * f);
        }
        return new Size(iMax, iRound);
    }

    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    public void onConfigurationChanged() {
        reloadResources();
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(Context context) {
        this.context = context;
        reloadResources();
    }

    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    public void setOverrideMinSize(Size size) {
        this.mOverrideMinSize = size;
    }
}
