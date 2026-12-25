package com.android.wm.shell.desktopmode;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Pair;
import android.view.Display;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import com.android.internal.policy.SystemBarUtils;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.split.SplitScreenUtils;
import com.android.wm.shell.shared.R;
import com.android.wm.shell.shared.annotations.ShellDesktopThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DesktopModeVisualIndicator {
    private final Context mContext;
    private IndicatorType mCurrentType;
    private final DisplayController mDisplayController;
    private final int mDisplayId;
    private final DragStartState mDragStartState;
    private boolean mIsReleased;
    private final SnapEventHandler mSnapEventHandler;
    private final List<Pair<Rect, IndicatorType>> mSortedRegions;
    private final boolean mUseSmallTabletRegions;
    private final VisualIndicatorViewContainer mVisualIndicatorViewContainer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum DragStartState {
        FROM_FREEFORM,
        FROM_SPLIT,
        FROM_FULLSCREEN,
        DRAGGED_INTENT;

        public static DragStartState getDragStartState(ActivityManager.RunningTaskInfo runningTaskInfo) {
            if (runningTaskInfo.getWindowingMode() == 1) {
                return FROM_FULLSCREEN;
            }
            if (runningTaskInfo.getWindowingMode() == 6) {
                return FROM_SPLIT;
            }
            if (runningTaskInfo.isFreeform()) {
                return FROM_FREEFORM;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean isDragToDesktopStartState(DragStartState dragStartState) {
            return dragStartState == FROM_FULLSCREEN || dragStartState == FROM_SPLIT;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum IndicatorType {
        NO_INDICATOR,
        TO_DESKTOP_INDICATOR,
        TO_FULLSCREEN_INDICATOR,
        TO_SPLIT_LEFT_INDICATOR,
        TO_SPLIT_RIGHT_INDICATOR,
        TO_BUBBLE_LEFT_INDICATOR,
        TO_BUBBLE_RIGHT_INDICATOR
    }

    public DesktopModeVisualIndicator(@ShellDesktopThread ShellExecutor shellExecutor, @ShellMainThread ShellExecutor shellExecutor2, SyncTransactionQueue syncTransactionQueue, ActivityManager.RunningTaskInfo runningTaskInfo, DisplayController displayController, Context context, SurfaceControl surfaceControl, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DragStartState dragStartState, @Nullable BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider, SnapEventHandler snapEventHandler, boolean z, boolean z2, int i) {
        this.mIsReleased = false;
        SurfaceControl.Builder builder = new SurfaceControl.Builder();
        if (!DragStartState.isDragToDesktopStartState(dragStartState)) {
            rootTaskDisplayAreaOrganizer.attachToDisplayArea(i, builder);
        }
        VisualIndicatorViewContainer visualIndicatorViewContainer = new VisualIndicatorViewContainer(shellExecutor, shellExecutor2, builder, syncTransactionQueue, bubbleDropTargetBoundsProvider, snapEventHandler);
        this.mVisualIndicatorViewContainer = visualIndicatorViewContainer;
        this.mDisplayId = i;
        this.mDisplayController = displayController;
        this.mContext = context;
        this.mCurrentType = IndicatorType.NO_INDICATOR;
        this.mDragStartState = dragStartState;
        this.mSnapEventHandler = snapEventHandler;
        Display display = displayController.getDisplay(i);
        DisplayLayout displayLayout = displayController.getDisplayLayout(i);
        visualIndicatorViewContainer.createView(context, display, displayLayout, runningTaskInfo, surfaceControl);
        this.mUseSmallTabletRegions = z;
        if (z) {
            this.mSortedRegions = initSmallTabletRegions(displayLayout, z2, i);
        } else {
            this.mSortedRegions = Collections.EMPTY_LIST;
        }
    }

    private int getBubbleRegionSize() {
        return this.mContext.getResources().getDimensionPixelSize(this.mUseSmallTabletRegions ? R.dimen.drag_zone_bubble_fold : R.dimen.drag_zone_bubble_tablet);
    }

    @NonNull
    private IndicatorType getIndicatorLargeTablet(int i, PointF pointF) throws Resources.NotFoundException {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
        IndicatorType indicatorType = this.mDragStartState == DragStartState.FROM_FREEFORM ? IndicatorType.NO_INDICATOR : IndicatorType.TO_DESKTOP_INDICATOR;
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.desktop_mode_transition_region_thickness);
        int desktopViewAppHeaderHeightPx = SystemBarUtils.getDesktopViewAppHeaderHeightPx(this.mContext);
        int transitionAreaTop = getTransitionAreaTop(desktopViewAppHeaderHeightPx);
        if (isSplitAllowedOnDisplay(i)) {
            float f = pointF.x;
            if (f < 0.0f && pointF.y >= transitionAreaTop) {
                return IndicatorType.TO_SPLIT_LEFT_INDICATOR;
            }
            if (f > displayLayout.width() && pointF.y >= transitionAreaTop) {
                return IndicatorType.TO_SPLIT_RIGHT_INDICATOR;
            }
        }
        Region regionCalculateFullscreenRegion = calculateFullscreenRegion(displayLayout, desktopViewAppHeaderHeightPx);
        Rect rectCalculateSplitLeftRegion = calculateSplitLeftRegion(displayLayout, dimensionPixelSize, desktopViewAppHeaderHeightPx);
        Rect rectCalculateSplitRightRegion = calculateSplitRightRegion(displayLayout, dimensionPixelSize, desktopViewAppHeaderHeightPx);
        int i2 = (int) pointF.x;
        int i3 = (int) pointF.y;
        if (regionCalculateFullscreenRegion.contains(i2, i3)) {
            indicatorType = IndicatorType.TO_FULLSCREEN_INDICATOR;
        }
        if (isSplitAllowedOnDisplay(i)) {
            if (rectCalculateSplitLeftRegion.contains(i2, i3)) {
                indicatorType = IndicatorType.TO_SPLIT_LEFT_INDICATOR;
            }
            if (rectCalculateSplitRightRegion.contains(i2, i3)) {
                indicatorType = IndicatorType.TO_SPLIT_RIGHT_INDICATOR;
            }
        }
        if (BubbleFlagHelper.enableBubbleToFullscreen() && this.mDragStartState == DragStartState.FROM_FULLSCREEN) {
            if (calculateBubbleLeftRegion(displayLayout).contains(i2, i3)) {
                return IndicatorType.TO_BUBBLE_LEFT_INDICATOR;
            }
            if (calculateBubbleRightRegion(displayLayout).contains(i2, i3)) {
                return IndicatorType.TO_BUBBLE_RIGHT_INDICATOR;
            }
        }
        return indicatorType;
    }

    @NonNull
    private IndicatorType getIndicatorSmallTablet(PointF pointF) {
        Iterator<Pair<Rect, IndicatorType>> it = this.mSortedRegions.iterator();
        while (it.hasNext()) {
            Pair<Rect, IndicatorType> next = it.next();
            if (!((Rect) next.first).isEmpty() && !((Rect) next.first).contains((int) pointF.x, (int) pointF.y)) {
            }
            return (IndicatorType) next.second;
        }
        return IndicatorType.NO_INDICATOR;
    }

    private int getTransitionAreaTop(int i) {
        return this.mDragStartState == DragStartState.FROM_FREEFORM ? this.mContext.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.desktop_mode_split_from_desktop_height) : -i;
    }

    private List<Pair<Rect, IndicatorType>> initSmallTabletRegions(DisplayLayout displayLayout, boolean z, int i) {
        int iOrdinal = this.mDragStartState.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? Collections.EMPTY_LIST : initSmallTabletRegionsFromFullscreen(displayLayout, z, i) : initSmallTabletRegionsFromSplit(displayLayout, z);
    }

    private List<Pair<Rect, IndicatorType>> initSmallTabletRegionsFromFullscreen(DisplayLayout displayLayout, boolean z, int i) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        if (BubbleFlagHelper.enableBubbleToFullscreen()) {
            arrayList.add(new Pair(calculateBubbleLeftRegion(displayLayout), IndicatorType.TO_BUBBLE_LEFT_INDICATOR));
            arrayList.add(new Pair(calculateBubbleRightRegion(displayLayout), IndicatorType.TO_BUBBLE_RIGHT_INDICATOR));
        }
        if (isSplitAllowedOnDisplay(i) && z) {
            int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.drag_zone_h_split_from_app_width_fold);
            arrayList.add(new Pair(calculateSplitLeftRegion(displayLayout, dimensionPixelSize, 0), IndicatorType.TO_SPLIT_LEFT_INDICATOR));
            arrayList.add(new Pair(calculateSplitRightRegion(displayLayout, dimensionPixelSize, 0), IndicatorType.TO_SPLIT_RIGHT_INDICATOR));
        }
        arrayList.add(new Pair(new Rect(), IndicatorType.TO_FULLSCREEN_INDICATOR));
        return arrayList;
    }

    private List<Pair<Rect, IndicatorType>> initSmallTabletRegionsFromSplit(DisplayLayout displayLayout, boolean z) throws Resources.NotFoundException {
        if (!z) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        if (BubbleFlagHelper.enableBubbleAnything()) {
            arrayList.add(new Pair(calculateBubbleLeftRegion(displayLayout), IndicatorType.TO_BUBBLE_LEFT_INDICATOR));
            arrayList.add(new Pair(calculateBubbleRightRegion(displayLayout), IndicatorType.TO_BUBBLE_RIGHT_INDICATOR));
        }
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.drag_zone_h_split_from_app_width_fold);
        arrayList.add(new Pair(calculateSplitLeftRegion(displayLayout, dimensionPixelSize, 0), IndicatorType.TO_SPLIT_LEFT_INDICATOR));
        arrayList.add(new Pair(calculateSplitRightRegion(displayLayout, dimensionPixelSize, 0), IndicatorType.TO_SPLIT_RIGHT_INDICATOR));
        arrayList.add(new Pair(new Rect(), IndicatorType.TO_FULLSCREEN_INDICATOR));
        return arrayList;
    }

    private static boolean isLeftRightSplit(Context context, DisplayController displayController, int i) {
        DisplayLayout displayLayout = displayController.getDisplayLayout(i);
        return SplitScreenUtils.isLeftRightSplit(SplitScreenUtils.allowLeftRightSplitInPortrait(context.getResources()), true, displayLayout != null && displayLayout.isLandscape(), i);
    }

    private boolean isSplitAllowedOnDisplay(int i) {
        return this.mDragStartState != DragStartState.FROM_FULLSCREEN || i == 0 || DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT_BUGFIX.isTrue();
    }

    public static boolean useSmallTabletRegions(DesktopState desktopState, DisplayController displayController, int i) {
        if (!desktopState.overridesShowAppHandle()) {
            return false;
        }
        Display display = displayController.getDisplay(i);
        DisplayLayout displayLayout = displayController.getDisplayLayout(i);
        return displayLayout != null && displayLayout.pxToDp(Integer.valueOf(display.getMaximumSizeDimension())) < 960.0f;
    }

    public Rect calculateBubbleLeftRegion(DisplayLayout displayLayout) {
        int bubbleRegionSize = getBubbleRegionSize();
        return new Rect(0, displayLayout.height() - bubbleRegionSize, bubbleRegionSize, displayLayout.height());
    }

    public Rect calculateBubbleRightRegion(DisplayLayout displayLayout) {
        int bubbleRegionSize = getBubbleRegionSize();
        return new Rect(displayLayout.width() - bubbleRegionSize, displayLayout.height() - bubbleRegionSize, displayLayout.width(), displayLayout.height());
    }

    public Region calculateFullscreenRegion(DisplayLayout displayLayout, int i) {
        Region region = new Region();
        DragStartState dragStartState = this.mDragStartState;
        DragStartState dragStartState2 = DragStartState.FROM_FREEFORM;
        int statusBarHeight = (dragStartState == dragStartState2 || dragStartState == DragStartState.DRAGGED_INTENT) ? SystemBarUtils.getStatusBarHeight(this.mContext) : displayLayout.stableInsets().top * 2;
        if (this.mDragStartState == dragStartState2) {
            float fWidth = (displayLayout.width() * this.mContext.getResources().getFloat(com.android.wm.shell.R.dimen.desktop_mode_fullscreen_region_scale)) / 2.0f;
            region.union(new Rect((int) ((displayLayout.width() / 2.0f) - fWidth), -32768, (int) ((displayLayout.width() / 2.0f) + fWidth), statusBarHeight));
        }
        DragStartState dragStartState3 = this.mDragStartState;
        if (dragStartState3 != DragStartState.FROM_FULLSCREEN && dragStartState3 != DragStartState.FROM_SPLIT && dragStartState3 != DragStartState.DRAGGED_INTENT) {
            return region;
        }
        region.union(new Rect(0, -32768, displayLayout.width(), statusBarHeight));
        return region;
    }

    @NonNull
    public IndicatorType calculateIndicatorType(int i, PointF pointF) {
        return this.mDisplayId != i ? IndicatorType.NO_INDICATOR : this.mUseSmallTabletRegions ? getIndicatorSmallTablet(pointF) : getIndicatorLargeTablet(i, pointF);
    }

    public Rect calculateSplitLeftRegion(DisplayLayout displayLayout, int i, int i2) {
        return new Rect(0, getTransitionAreaTop(i2), i, displayLayout.height());
    }

    public Rect calculateSplitRightRegion(DisplayLayout displayLayout, int i, int i2) {
        return new Rect(displayLayout.width() - i, getTransitionAreaTop(i2), displayLayout.width(), displayLayout.height());
    }

    public void fadeInIndicator() {
        if (this.mCurrentType == IndicatorType.NO_INDICATOR) {
            return;
        }
        this.mVisualIndicatorViewContainer.fadeInIndicator(this.mDisplayController.getDisplayLayout(this.mDisplayId), this.mCurrentType, this.mDisplayId);
    }

    public void fadeOutIndicator(@NonNull Runnable runnable) {
        this.mVisualIndicatorViewContainer.fadeOutIndicator(this.mDisplayController.getDisplayLayout(this.mDisplayId), this.mCurrentType, runnable, this.mDisplayId, this.mSnapEventHandler);
    }

    public int getDisplayId() {
        return this.mDisplayId;
    }

    public DragStartState getDragStartState() {
        return this.mDragStartState;
    }

    public Rect getIndicatorBounds() {
        return this.mVisualIndicatorViewContainer.getIndicatorBounds();
    }

    public void releaseVisualIndicator() {
        this.mIsReleased = true;
        this.mVisualIndicatorViewContainer.releaseVisualIndicator();
    }

    public void reparentLeash(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        this.mVisualIndicatorViewContainer.reparentLeash(transaction, surfaceControl);
    }

    @NonNull
    public IndicatorType updateIndicatorType(int i, PointF pointF) {
        IndicatorType indicatorTypeCalculateIndicatorType = calculateIndicatorType(i, pointF);
        updateIndicatorWithType(i, indicatorTypeCalculateIndicatorType);
        return indicatorTypeCalculateIndicatorType;
    }

    @NonNull
    public void updateIndicatorWithType(int i, IndicatorType indicatorType) {
        if (this.mIsReleased || this.mDragStartState == DragStartState.DRAGGED_INTENT) {
            return;
        }
        this.mVisualIndicatorViewContainer.transitionIndicator(i, this.mDisplayController, this.mCurrentType, indicatorType);
        this.mCurrentType = indicatorType;
    }

    public DesktopModeVisualIndicator(@ShellDesktopThread ShellExecutor shellExecutor, @ShellMainThread ShellExecutor shellExecutor2, SyncTransactionQueue syncTransactionQueue, ActivityManager.RunningTaskInfo runningTaskInfo, DisplayController displayController, Context context, SurfaceControl surfaceControl, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DragStartState dragStartState, @Nullable BubbleDropTargetBoundsProvider bubbleDropTargetBoundsProvider, SnapEventHandler snapEventHandler, int i) {
        this(shellExecutor, shellExecutor2, syncTransactionQueue, runningTaskInfo, displayController, context, surfaceControl, rootTaskDisplayAreaOrganizer, dragStartState, bubbleDropTargetBoundsProvider, snapEventHandler, useSmallTabletRegions(DesktopState.fromContext(context), displayController, i), isLeftRightSplit(context, displayController, i), i);
    }
}
