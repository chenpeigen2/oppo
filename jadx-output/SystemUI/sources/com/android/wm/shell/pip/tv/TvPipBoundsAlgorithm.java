package com.android.wm.shell.pip.tv;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.util.Size;
import android.view.Gravity;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipKeepClearAlgorithmInterface;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.SizeSpecSource;
import com.android.wm.shell.pip.tv.TvPipKeepClearAlgorithm;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.heytap.accessory.constant.AFConstants;
import java.util.Collections;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class TvPipBoundsAlgorithm extends PipBoundsAlgorithm {
    private static final String TAG = "TvPipBoundsAlgorithm";
    private int mFixedExpandedHeightInPx;
    private int mFixedExpandedWidthInPx;
    private final TvPipKeepClearAlgorithm mKeepClearAlgorithm;
    private final TvPipBoundsState mTvPipBoundsState;

    public TvPipBoundsAlgorithm(Context context, TvPipBoundsState tvPipBoundsState, PipSnapAlgorithm pipSnapAlgorithm, PipDisplayLayoutState pipDisplayLayoutState, SizeSpecSource sizeSpecSource) {
        super(context, tvPipBoundsState, pipSnapAlgorithm, new PipKeepClearAlgorithmInterface() { // from class: com.android.wm.shell.pip.tv.TvPipBoundsAlgorithm.1
        }, pipDisplayLayoutState, null, sizeSpecSource);
        this.mTvPipBoundsState = tvPipBoundsState;
        this.mKeepClearAlgorithm = new TvPipKeepClearAlgorithm();
        reloadResources(context);
    }

    private Size getPipSize() {
        if (this.mTvPipBoundsState.isTvExpandedPipSupported() && this.mTvPipBoundsState.isTvPipExpanded() && this.mTvPipBoundsState.getDesiredTvExpandedAspectRatio() != 0.0f) {
            return this.mTvPipBoundsState.getTvExpandedSize();
        }
        Rect normalBounds = getNormalBounds();
        return new Size(normalBounds.width(), normalBounds.height());
    }

    private TvPipKeepClearAlgorithm.Placement getTvPipPlacement(Set<Rect> set, Set<Rect> set2) {
        Size pipSize = getPipSize();
        Rect displayBounds = this.mTvPipBoundsState.getDisplayBounds();
        Size size = new Size(displayBounds.width(), displayBounds.height());
        Rect rect = new Rect();
        getInsetBounds(rect);
        this.mKeepClearAlgorithm.setGravity(this.mTvPipBoundsState.getTvPipGravity());
        this.mKeepClearAlgorithm.setScreenSize(size);
        this.mKeepClearAlgorithm.setMovementBounds(rect);
        this.mKeepClearAlgorithm.setStashOffset(this.mTvPipBoundsState.getStashOffset());
        this.mKeepClearAlgorithm.setPipPermanentDecorInsets(this.mTvPipBoundsState.getPipMenuPermanentDecorInsets());
        TvPipKeepClearAlgorithm.Placement placementCalculatePipPosition = this.mKeepClearAlgorithm.calculatePipPosition(pipSize, set, set2);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1982249062838448651L, 0L, String.valueOf(TAG), String.valueOf(size));
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3575406126586214451L, 4L, String.valueOf(TAG), Long.valueOf(this.mTvPipBoundsState.getStashOffset()));
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8620904909797573169L, 0L, String.valueOf(TAG), String.valueOf(rect.toShortString()));
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6353512126836884870L, 0L, String.valueOf(TAG), String.valueOf(pipSize));
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 64176895669845238L, 0L, String.valueOf(TAG), String.valueOf(Gravity.toString(this.mTvPipBoundsState.getTvPipGravity())));
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1610539941549033213L, 0L, String.valueOf(TAG), String.valueOf(set));
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2048204062194807318L, 0L, String.valueOf(TAG), String.valueOf(set2));
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 5407733145205160262L, 0L, String.valueOf(TAG), String.valueOf(placementCalculatePipPosition));
        }
        return placementCalculatePipPosition;
    }

    private void reloadResources(Context context) {
        Resources resources = context.getResources();
        this.mFixedExpandedHeightInPx = resources.getDimensionPixelSize(R.dimen.datepicker_list_year_label_size);
        this.mFixedExpandedWidthInPx = resources.getDimensionPixelSize(R.dimen.datepicker_selected_date_day_size);
        this.mKeepClearAlgorithm.setPipAreaPadding(resources.getDimensionPixelSize(com.android.wm.shell.R.dimen.pip_keep_clear_area_padding));
        this.mKeepClearAlgorithm.setMaxRestrictedDistanceFraction(resources.getFraction(com.android.wm.shell.R.fraction.config_pipMaxRestrictedMoveDistance, 1, 1));
    }

    public Rect adjustBoundsForTemporaryDecor(Rect rect) {
        Rect rect2 = new Rect(rect);
        Insets pipMenuTemporaryDecorInsets = this.mTvPipBoundsState.getPipMenuTemporaryDecorInsets();
        Insets insetsSubtract = Insets.subtract(Insets.NONE, pipMenuTemporaryDecorInsets);
        rect2.inset(pipMenuTemporaryDecorInsets);
        Gravity.apply(this.mTvPipBoundsState.getTvPipGravity(), rect2.width(), rect2.height(), rect, rect2);
        rect2.inset(insetsSubtract);
        return rect2;
    }

    @Override // com.android.wm.shell.common.pip.PipBoundsAlgorithm
    public Rect getAdjustedDestinationBounds(Rect rect, float f) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -424941268714376006L, 8L, String.valueOf(TAG), Double.valueOf(f));
        }
        return adjustBoundsForTemporaryDecor(getTvPipPlacement().getBounds());
    }

    @Override // com.android.wm.shell.common.pip.PipBoundsAlgorithm
    public Rect getEntryDestinationBounds() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8877402162543540268L, 0L, String.valueOf(TAG));
        }
        updateExpandedPipSize();
        boolean z = (!this.mTvPipBoundsState.isTvExpandedPipSupported() || this.mTvPipBoundsState.getDesiredTvExpandedAspectRatio() == 0.0f || this.mTvPipBoundsState.isTvPipManuallyCollapsed()) ? false : true;
        if (z) {
            updateGravityOnExpansionToggled(z);
        }
        this.mTvPipBoundsState.setTvPipExpanded(z);
        return adjustBoundsForTemporaryDecor(getTvPipPlacement().getBounds());
    }

    @Override // com.android.wm.shell.common.pip.PipBoundsAlgorithm
    public Rect getEntryDestinationBoundsIgnoringKeepClearAreas() {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1344507064759011255L, 0L, String.valueOf(TAG));
        }
        updateExpandedPipSize();
        boolean z = (!this.mTvPipBoundsState.isTvExpandedPipSupported() || this.mTvPipBoundsState.getDesiredTvExpandedAspectRatio() == 0.0f || this.mTvPipBoundsState.isTvPipManuallyCollapsed()) ? false : true;
        if (z) {
            updateGravityOnExpansionToggled(z);
        }
        this.mTvPipBoundsState.setTvPipExpanded(z);
        Set<Rect> set = Collections.EMPTY_SET;
        return adjustBoundsForTemporaryDecor(getTvPipPlacement(set, set).getUnstashedBounds());
    }

    @Override // com.android.wm.shell.common.pip.PipBoundsAlgorithm
    public void onConfigurationChanged(Context context) {
        super.onConfigurationChanged(context);
        reloadResources(context);
    }

    public void updateExpandedPipSize() {
        Size size;
        Size size2;
        DisplayLayout displayLayout = this.mTvPipBoundsState.getDisplayLayout();
        float desiredTvExpandedAspectRatio = this.mTvPipBoundsState.getDesiredTvExpandedAspectRatio();
        Insets pipMenuPermanentDecorInsets = this.mTvPipBoundsState.getPipMenuPermanentDecorInsets();
        if (desiredTvExpandedAspectRatio == 0.0f) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5719377071621326500L, 0L, String.valueOf(TAG));
                return;
            }
            return;
        }
        TvPipBoundsState tvPipBoundsState = this.mTvPipBoundsState;
        if (desiredTvExpandedAspectRatio < 1.0f) {
            if (tvPipBoundsState.getTvFixedPipOrientation() == 2) {
                size2 = this.mTvPipBoundsState.getTvExpandedSize();
            } else {
                int iHeight = ((displayLayout.height() - (this.mPipDisplayLayoutState.getScreenEdgeInsets().y * 2)) - pipMenuPermanentDecorInsets.top) - pipMenuPermanentDecorInsets.bottom;
                float f = this.mFixedExpandedWidthInPx / desiredTvExpandedAspectRatio;
                if (iHeight > f) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7241766390313896404L, 0L, String.valueOf(TAG));
                    }
                    size2 = new Size(this.mFixedExpandedWidthInPx, (int) f);
                } else {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2061400729754025684L, 0L, String.valueOf(TAG));
                    }
                    size = new Size(this.mFixedExpandedWidthInPx, iHeight);
                    size2 = size;
                }
            }
        } else if (tvPipBoundsState.getTvFixedPipOrientation() == 1) {
            size2 = this.mTvPipBoundsState.getTvExpandedSize();
        } else {
            int iWidth = ((displayLayout.width() - (this.mPipDisplayLayoutState.getScreenEdgeInsets().x * 2)) - pipMenuPermanentDecorInsets.left) - pipMenuPermanentDecorInsets.right;
            float f2 = this.mFixedExpandedHeightInPx * desiredTvExpandedAspectRatio;
            if (iWidth > f2) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -7241766390313896404L, 0L, String.valueOf(TAG));
                }
                size2 = new Size((int) f2, this.mFixedExpandedHeightInPx);
            } else {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2061400729754025684L, 0L, String.valueOf(TAG));
                }
                size = new Size(iWidth, this.mFixedExpandedHeightInPx);
                size2 = size;
            }
        }
        this.mTvPipBoundsState.setTvExpandedSize(size2);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4821347574933502103L, 20L, String.valueOf(TAG), Long.valueOf(size2.getWidth()), Long.valueOf(size2.getHeight()));
        }
    }

    public boolean updateGravity(int i) {
        int tvFixedPipOrientation;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2313627336943876071L, 4L, String.valueOf(TAG), Long.valueOf(i));
        }
        if (this.mTvPipBoundsState.isTvPipExpanded() && (((tvFixedPipOrientation = this.mTvPipBoundsState.getTvFixedPipOrientation()) == 1 && (i == 19 || i == 20)) || (tvFixedPipOrientation == 2 && (i == 22 || i == 21)))) {
            return false;
        }
        int tvPipGravity = this.mTvPipBoundsState.getTvPipGravity() & 7;
        int tvPipGravity2 = this.mTvPipBoundsState.getTvPipGravity() & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        switch (i) {
            case 19:
                tvPipGravity2 = 48;
                break;
            case 20:
                tvPipGravity2 = 80;
                break;
            case 21:
                tvPipGravity = 3;
                break;
            case 22:
                tvPipGravity = 5;
                break;
        }
        int i2 = tvPipGravity | tvPipGravity2;
        if (i2 == this.mTvPipBoundsState.getTvPipGravity()) {
            return false;
        }
        this.mTvPipBoundsState.setTvPipGravity(i2);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1262761920445204039L, 0L, String.valueOf(TAG), String.valueOf(Gravity.toString(i2)));
        }
        return true;
    }

    public void updateGravityOnExpansionToggled(boolean z) {
        int i;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 4504005341706205613L, 28L, String.valueOf(TAG), Boolean.valueOf(z), Long.valueOf(this.mTvPipBoundsState.getTvFixedPipOrientation()));
        }
        int tvPipGravity = this.mTvPipBoundsState.getTvPipGravity() & 7;
        int tvPipGravity2 = this.mTvPipBoundsState.getTvPipGravity() & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        int tvPipPreviousCollapsedGravity = this.mTvPipBoundsState.getTvPipPreviousCollapsedGravity() & 7;
        int tvPipPreviousCollapsedGravity2 = this.mTvPipBoundsState.getTvPipPreviousCollapsedGravity() & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
        TvPipBoundsState tvPipBoundsState = this.mTvPipBoundsState;
        if (z) {
            if (!tvPipBoundsState.isTvPipExpanded()) {
                TvPipBoundsState tvPipBoundsState2 = this.mTvPipBoundsState;
                tvPipBoundsState2.setTvPipPreviousCollapsedGravity(tvPipBoundsState2.getTvPipGravity());
            }
            i = this.mTvPipBoundsState.getTvFixedPipOrientation() == 2 ? tvPipGravity2 | 1 : tvPipGravity | 16;
        } else {
            i = tvPipBoundsState.getTvFixedPipOrientation() == 2 ? tvPipPreviousCollapsedGravity | tvPipGravity2 : tvPipGravity | tvPipPreviousCollapsedGravity2;
        }
        this.mTvPipBoundsState.setTvPipGravity(i);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -8899889560996071198L, 0L, String.valueOf(TAG), String.valueOf(Gravity.toString(i)));
        }
    }

    public TvPipKeepClearAlgorithm.Placement getTvPipPlacement() {
        return getTvPipPlacement(this.mTvPipBoundsState.getRestrictedKeepClearAreas(), this.mTvPipBoundsState.getUnrestrictedKeepClearAreas());
    }
}
