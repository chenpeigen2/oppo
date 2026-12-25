package com.android.wm.shell.pip.tv;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.PictureInPictureParams;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Insets;
import android.util.Size;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.SizeSpecSource;
import com.heytap.accessory.constant.AFConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipBoundsState extends PipBoundsState {
    private static final String KEY_LAST_PIP_GRAVITY = "last_user_pip_gravity";
    public static final int ORIENTATION_HORIZONTAL = 2;
    public static final int ORIENTATION_UNDETERMINED = 0;
    public static final int ORIENTATION_VERTICAL = 1;
    private static final String TV_PIP_PREFS = "tv_pip_preferences";
    private final Context mContext;
    private int mDefaultGravity;
    private float mDesiredTvExpandedAspectRatio;
    private boolean mIsRtl;
    private final boolean mIsTvExpandedPipSupported;
    private boolean mIsTvPipExpanded;

    @NonNull
    private Insets mPipMenuPermanentDecorInsets;

    @NonNull
    private Insets mPipMenuTemporaryDecorInsets;
    private int mPreviousCollapsedGravity;

    @Nullable
    private Size mTvExpandedSize;
    private int mTvFixedPipOrientation;
    private int mTvPipGravity;
    private boolean mTvPipManuallyCollapsed;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Orientation {
    }

    public TvPipBoundsState(@NonNull Context context, @NonNull SizeSpecSource sizeSpecSource, @NonNull PipDisplayLayoutState pipDisplayLayoutState) {
        super(context, sizeSpecSource, pipDisplayLayoutState);
        Insets insets = Insets.NONE;
        this.mPipMenuPermanentDecorInsets = insets;
        this.mPipMenuTemporaryDecorInsets = insets;
        this.mContext = context;
        updateDefaultGravity();
        int i = context.getSharedPreferences(TV_PIP_PREFS, 0).getInt(KEY_LAST_PIP_GRAVITY, this.mDefaultGravity);
        this.mTvPipGravity = i;
        this.mPreviousCollapsedGravity = i;
        this.mIsTvExpandedPipSupported = context.getPackageManager().hasSystemFeature("android.software.expanded_picture_in_picture");
    }

    private void updateDefaultGravity() {
        boolean z = ListPopupWindow$$ExternalSyntheticOutline0.m(this.mContext) == 1;
        this.mDefaultGravity = (z ? 3 : 5) | 80;
        if (this.mIsRtl != z) {
            int i = this.mPreviousCollapsedGravity;
            int i2 = i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
            if ((i & 5) == 5) {
                this.mPreviousCollapsedGravity = i2 | 3;
            } else if ((i & 3) == 3) {
                this.mPreviousCollapsedGravity = 5 | i2;
            }
        }
        this.mIsRtl = z;
    }

    public int getDefaultGravity() {
        return this.mDefaultGravity;
    }

    public float getDesiredTvExpandedAspectRatio() {
        return this.mDesiredTvExpandedAspectRatio;
    }

    @NonNull
    public Insets getPipMenuPermanentDecorInsets() {
        return this.mPipMenuPermanentDecorInsets;
    }

    @NonNull
    public Insets getPipMenuTemporaryDecorInsets() {
        return this.mPipMenuTemporaryDecorInsets;
    }

    @Nullable
    public Size getTvExpandedSize() {
        return this.mTvExpandedSize;
    }

    public int getTvFixedPipOrientation() {
        return this.mTvFixedPipOrientation;
    }

    public int getTvPipGravity() {
        return this.mTvPipGravity;
    }

    public int getTvPipPreviousCollapsedGravity() {
        return this.mPreviousCollapsedGravity;
    }

    public boolean isTvExpandedPipSupported() {
        return this.mIsTvExpandedPipSupported;
    }

    public boolean isTvPipExpanded() {
        return this.mIsTvPipExpanded;
    }

    public boolean isTvPipManuallyCollapsed() {
        return this.mTvPipManuallyCollapsed;
    }

    @Override // com.android.wm.shell.common.pip.PipBoundsState
    public void onConfigurationChanged() {
        super.onConfigurationChanged();
        updateDefaultGravity();
    }

    public void resetTvPipState() {
        this.mTvFixedPipOrientation = 0;
        int i = this.mContext.getSharedPreferences(TV_PIP_PREFS, 0).getInt(KEY_LAST_PIP_GRAVITY, this.mDefaultGravity);
        this.mTvPipGravity = i;
        this.mPreviousCollapsedGravity = i;
        this.mIsTvPipExpanded = false;
        this.mTvPipManuallyCollapsed = false;
    }

    @Override // com.android.wm.shell.common.pip.PipBoundsState
    public void setBoundsStateForEntry(ComponentName componentName, ActivityInfo activityInfo, PictureInPictureParams pictureInPictureParams, PipBoundsAlgorithm pipBoundsAlgorithm) {
        super.setBoundsStateForEntry(componentName, activityInfo, pictureInPictureParams, pipBoundsAlgorithm);
        if (pictureInPictureParams == null) {
            return;
        }
        setDesiredTvExpandedAspectRatio(pictureInPictureParams.getExpandedAspectRatioFloat(), true);
    }

    public void setDesiredTvExpandedAspectRatio(float f, boolean z) {
        int i;
        if (!z && (i = this.mTvFixedPipOrientation) != 0) {
            if ((f <= 1.0f || i != 2) && ((f > 1.0f || i != 1) && f != 0.0f)) {
                return;
            }
            this.mDesiredTvExpandedAspectRatio = f;
            return;
        }
        resetTvPipState();
        this.mDesiredTvExpandedAspectRatio = f;
        if (f != 0.0f) {
            if (f > 1.0f) {
                this.mTvFixedPipOrientation = 2;
            } else {
                this.mTvFixedPipOrientation = 1;
            }
        }
    }

    public void setPipMenuPermanentDecorInsets(@NonNull Insets insets) {
        this.mPipMenuPermanentDecorInsets = insets;
    }

    public void setPipMenuTemporaryDecorInsets(@NonNull Insets insets) {
        this.mPipMenuTemporaryDecorInsets = insets;
    }

    public void setTvExpandedSize(@Nullable Size size) {
        this.mTvExpandedSize = size;
    }

    public void setTvPipExpanded(boolean z) {
        this.mIsTvPipExpanded = z;
    }

    public void setTvPipGravity(int i) {
        if (i == this.mTvPipGravity) {
            return;
        }
        this.mTvPipGravity = i;
        if (this.mIsTvExpandedPipSupported && this.mDesiredTvExpandedAspectRatio != 0.0f && !this.mTvPipManuallyCollapsed) {
            int i2 = i & 7;
            int i3 = i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
            int i4 = this.mPreviousCollapsedGravity;
            i = getTvFixedPipOrientation() == 2 ? i3 | (i4 & 7) : i2 | (i4 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        }
        this.mContext.getSharedPreferences(TV_PIP_PREFS, 0).edit().putInt(KEY_LAST_PIP_GRAVITY, i).apply();
    }

    public void setTvPipManuallyCollapsed(boolean z) {
        this.mTvPipManuallyCollapsed = z;
    }

    public void setTvPipPreviousCollapsedGravity(int i) {
        this.mPreviousCollapsedGravity = i;
    }
}
