package com.android.wm.shell.common.pip;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Size;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PhoneSizeSpecSource implements SizeSpecSource, PipDisplayLayoutState.DisplayIdListener {
    private Context context;
    private int mDefaultMinSize;
    private float mOptimizedAspectRatio;
    private int mOverridableMinSize;
    private Size mOverrideMinSize;
    private final PipDisplayLayoutState pipDisplayLayoutState;
    private float DEFAULT_OPTIMIZED_ASPECT_RATIO = 0.5625f;
    private float mSystemPreferredDefaultSizePercent = 0.6f;
    private float mSystemPreferredMinimumSizePercent = 0.5f;
    private float mSquareDisplayThresholdForSystemPreferredSize = 0.95f;
    private float mSystemPreferredDefaultSizePercentForSquareDisplay = 0.5f;
    private float mSystemPreferredMinimumSizePercentForSquareDisplay = 0.4f;

    public PhoneSizeSpecSource(Context context, PipDisplayLayoutState pipDisplayLayoutState) {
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

    private final boolean getMIsSquareDisplay() {
        return ((float) Math.min(this.pipDisplayLayoutState.getDisplayLayout().width(), this.pipDisplayLayoutState.getDisplayLayout().height())) / ((float) Math.max(this.pipDisplayLayoutState.getDisplayLayout().width(), this.pipDisplayLayoutState.getDisplayLayout().height())) > this.mSquareDisplayThresholdForSystemPreferredSize;
    }

    private final float getMPreferredDefaultSizePercent() {
        return getMIsSquareDisplay() ? this.mSystemPreferredDefaultSizePercentForSquareDisplay : this.mSystemPreferredDefaultSizePercent;
    }

    private final float getMPreferredMinimumSizePercent() {
        return getMIsSquareDisplay() ? this.mSystemPreferredMinimumSizePercentForSquareDisplay : this.mSystemPreferredMinimumSizePercent;
    }

    private final void reloadResources() {
        Resources resources = this.context.getResources();
        this.mDefaultMinSize = resources.getDimensionPixelSize(R.dimen.default_minimal_size_pip_resizable_task);
        this.mOverridableMinSize = resources.getDimensionPixelSize(R.dimen.overridable_minimal_size_pip_resizable_task);
        this.mSystemPreferredDefaultSizePercent = resources.getFloat(R.dimen.config_pipSystemPreferredDefaultSizePercent);
        this.mSystemPreferredMinimumSizePercent = resources.getFloat(R.dimen.config_pipSystemPreferredMinimumSizePercent);
        this.mSquareDisplayThresholdForSystemPreferredSize = resources.getFloat(R.dimen.config_pipSquareDisplayThresholdForSystemPreferredSize);
        this.mSystemPreferredDefaultSizePercentForSquareDisplay = resources.getFloat(R.dimen.config_pipSystemPreferredDefaultSizePercentForSquareDisplay);
        this.mSystemPreferredMinimumSizePercentForSquareDisplay = resources.getFloat(R.dimen.config_pipSystemPreferredMinimumSizePercentForSquareDisplay);
        float f = resources.getFloat(R.dimen.config_pipLargeScreenOptimizedAspectRatio);
        if (f > 1.0f) {
            f = this.DEFAULT_OPTIMIZED_ASPECT_RATIO;
        }
        this.mOptimizedAspectRatio = f;
    }

    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(strM + "mOverrideMinSize=" + this.mOverrideMinSize);
        printWriter.println(strM + "mOverridableMinSize=" + this.mOverridableMinSize);
        printWriter.println(strM + "mDefaultMinSize=" + this.mDefaultMinSize);
        printWriter.println(strM + "mDefaultSizePercent=" + getMPreferredDefaultSizePercent());
        printWriter.println(strM + "mMinimumSizePercent=" + getMPreferredMinimumSizePercent());
        printWriter.println(strM + "mOptimizedAspectRatio=" + this.mOptimizedAspectRatio);
    }

    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    public Size getDefaultSize(float f) {
        Size minSize = getMinSize(f);
        if (this.mOverrideMinSize != null) {
            return minSize;
        }
        int iMax = Math.max(Math.round(getMaxSize(f).getWidth() * getMPreferredDefaultSizePercent()), minSize.getWidth());
        return new Size(iMax, Math.round(iMax / f));
    }

    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    public Size getMaxSize(float f) {
        int iRound;
        Rect insetBounds = this.pipDisplayLayoutState.getInsetBounds();
        Rect displayBounds = this.pipDisplayLayoutState.getDisplayBounds();
        int iMin = Math.min(displayBounds.width() - ((displayBounds.width() - insetBounds.right) + insetBounds.left), displayBounds.height() - ((displayBounds.height() - insetBounds.bottom) + insetBounds.top));
        float f2 = this.mOptimizedAspectRatio;
        if (f >= f2 && f <= 1.0f / f2) {
            float f3 = iMin;
            iMin = Math.min(Math.round((((f - f2) * f3) / (1.0f + f)) + (f2 * f3)), iMin);
            iRound = Math.round(iMin / f);
        } else if (f > 1.0f) {
            iRound = Math.round(iMin / f);
        } else {
            iMin = Math.round(iMin * f);
            iRound = iMin;
        }
        return new Size(iMin, iRound);
    }

    @Override // com.android.wm.shell.common.pip.SizeSpecSource
    public Size getMinSize(float f) {
        int iRound;
        int iMax;
        if (this.mOverrideMinSize != null) {
            Size sizeAdjustOverrideMinSizeToAspectRatio = adjustOverrideMinSizeToAspectRatio(f);
            sizeAdjustOverrideMinSizeToAspectRatio.getClass();
            return sizeAdjustOverrideMinSizeToAspectRatio;
        }
        Size maxSize = getMaxSize(f);
        int iRound2 = Math.round(maxSize.getWidth() * getMPreferredMinimumSizePercent());
        int iRound3 = Math.round(maxSize.getHeight() * getMPreferredMinimumSizePercent());
        int i = this.mDefaultMinSize;
        if (f > 1.0f) {
            iMax = Math.max(iRound3, i);
            iRound = Math.round(iMax * f);
        } else {
            int iMax2 = Math.max(iRound2, i);
            int iRound4 = Math.round(iMax2 / f);
            iRound = iMax2;
            iMax = iRound4;
        }
        return new Size(iRound, iMax);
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
        if (Intrinsics.areEqual(size, this.mOverrideMinSize)) {
            Size sizeAdjustOverrideMinSizeToAspectRatio = adjustOverrideMinSizeToAspectRatio(f);
            sizeAdjustOverrideMinSizeToAspectRatio.getClass();
            return sizeAdjustOverrideMinSizeToAspectRatio;
        }
        float width = size.getWidth() / getMaxSize(size.getWidth() / size.getHeight()).getWidth();
        Size maxSize = getMaxSize(f);
        int iRound = Math.round(maxSize.getWidth() * width);
        int iRound2 = Math.round(maxSize.getHeight() * width);
        int overrideMinEdgeSize = this.mOverrideMinSize == null ? this.mDefaultMinSize : getOverrideMinEdgeSize();
        if (iRound < overrideMinEdgeSize && f <= 1.0f) {
            iRound2 = Math.round(overrideMinEdgeSize / f);
            iRound = overrideMinEdgeSize;
        } else if (iRound2 < overrideMinEdgeSize && f > 1.0f) {
            iRound = Math.round(overrideMinEdgeSize * f);
            iRound2 = overrideMinEdgeSize;
        }
        return new Size(iRound, iRound2);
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
