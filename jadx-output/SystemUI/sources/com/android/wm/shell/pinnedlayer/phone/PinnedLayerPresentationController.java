package com.android.wm.shell.pinnedlayer.phone;

import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Rect;
import android.util.Slog;
import android.util.SparseArray;
import android.window.TransitionRequestInfo;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PinnedLayerPresentationController {
    private static final Companion Companion = new Companion(null);
    private static final float MAX_SIZE_RATIO = 0.7f;
    private static final float MIN_SIZE_DP = 220.0f;
    private static final String TAG = "PinnedLayerDisplayAreaController";
    private final DesktopState desktopState;
    private final DisplayController displayController;
    private final int entryBoundsPadding;
    private final SparseArray<OverridableBounds> overriddenBounds = new SparseArray<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class DisplayCenter {
        private final float x;
        private final float y;

        public DisplayCenter(float f, float f2) {
            this.x = f;
            this.y = f2;
        }

        public static /* synthetic */ DisplayCenter copy$default(DisplayCenter displayCenter, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = displayCenter.x;
            }
            if ((i & 2) != 0) {
                f2 = displayCenter.y;
            }
            return displayCenter.copy(f, f2);
        }

        public final float component1() {
            return this.x;
        }

        public final float component2() {
            return this.y;
        }

        public final DisplayCenter copy(float f, float f2) {
            return new DisplayCenter(f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplayCenter)) {
                return false;
            }
            DisplayCenter displayCenter = (DisplayCenter) obj;
            return Float.compare(this.x, displayCenter.x) == 0 && Float.compare(this.y, displayCenter.y) == 0;
        }

        public final float getX() {
            return this.x;
        }

        public final float getY() {
            return this.y;
        }

        public int hashCode() {
            return Float.hashCode(this.y) + (Float.hashCode(this.x) * 31);
        }

        public String toString() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m("DisplayCenter(x=", this.x, ", y=", this.y, ")");
        }

        public final float xAxisDistanceTo(int i) {
            return Math.abs(i - this.x);
        }

        public final float yAxisDistanceTo(int i) {
            return Math.abs(i - this.y);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class DisplayDetails {
        private final Context context;
        private final DisplayLayout layout;

        public DisplayDetails(DisplayLayout displayLayout, Context context) {
            this.layout = displayLayout;
            this.context = context;
        }

        public static /* synthetic */ DisplayDetails copy$default(DisplayDetails displayDetails, DisplayLayout displayLayout, Context context, int i, Object obj) {
            if ((i & 1) != 0) {
                displayLayout = displayDetails.layout;
            }
            if ((i & 2) != 0) {
                context = displayDetails.context;
            }
            return displayDetails.copy(displayLayout, context);
        }

        public final DisplayLayout component1() {
            return this.layout;
        }

        public final Context component2() {
            return this.context;
        }

        public final DisplayDetails copy(DisplayLayout displayLayout, Context context) {
            return new DisplayDetails(displayLayout, context);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DisplayDetails)) {
                return false;
            }
            DisplayDetails displayDetails = (DisplayDetails) obj;
            return Intrinsics.areEqual(this.layout, displayDetails.layout) && Intrinsics.areEqual(this.context, displayDetails.context);
        }

        public final DisplayCenter getCenter() {
            Rect rectStableBounds = stableBounds();
            return new DisplayCenter(rectStableBounds.exactCenterX(), rectStableBounds.exactCenterY());
        }

        public final Context getContext() {
            return this.context;
        }

        public final DisplayLayout getLayout() {
            return this.layout;
        }

        public int hashCode() {
            return this.context.hashCode() + (this.layout.hashCode() * 31);
        }

        public final Rect stableBounds() {
            Rect rect = new Rect();
            this.layout.getStableBounds(rect);
            return rect;
        }

        public String toString() {
            return "DisplayDetails(layout=" + this.layout + ", context=" + this.context + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    final class OverridableBounds {
        private final Rect initBounds;
        private Rect overriddenBounds;

        public OverridableBounds(Rect rect) {
            this.initBounds = rect;
        }

        public final Rect getInitBounds() {
            return this.initBounds;
        }

        public final Rect getOverriddenBounds() {
            return this.overriddenBounds;
        }

        public final Rect resolvedBounds() {
            Rect rect = this.overriddenBounds;
            return rect == null ? this.initBounds : rect;
        }

        public final void setOverriddenBounds(Rect rect) {
            this.overriddenBounds = rect;
        }
    }

    public PinnedLayerPresentationController(Context context, DisplayController displayController, DesktopState desktopState) {
        this.displayController = displayController;
        this.desktopState = desktopState;
        this.entryBoundsPadding = context.getResources().getDimensionPixelSize(R.dimen.pinned_window_init_padding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OverridableBounds calculateNewTaskBounds$lambda$2(Rect rect) {
        return new OverridableBounds(rect);
    }

    private final Rect clampSizeToConstraints(Rect rect, DisplayDetails displayDetails) {
        DisplayLayout layout = displayDetails.getLayout();
        Context context = displayDetails.getContext();
        if (rect.width() <= 0 || rect.height() <= 0) {
            Slog.w(TAG, "Cannot get min/max bounds for task with empty or invalid bounds");
            return null;
        }
        float fWidth = rect.width();
        float fHeight = rect.height();
        float fM = RowView$$ExternalSyntheticOutline0.m(context, 1, MIN_SIZE_DP);
        float fWidth2 = layout.width() * MAX_SIZE_RATIO;
        float fHeight2 = layout.height() * MAX_SIZE_RATIO;
        float fMax = Math.max(fM / fWidth, fM / fHeight);
        float fMin = Math.min(fWidth2 / fWidth, fHeight2 / fHeight);
        if (fMax <= fMin) {
            fMin = RangesKt___RangesKt.coerceIn(1.0f, fMax, fMin);
        }
        int i = rect.left;
        int i2 = rect.top;
        return new Rect(i, i2, ((int) (fWidth * fMin)) + i, ((int) (fHeight * fMin)) + i2);
    }

    public static /* synthetic */ Rect clampToDisplay$default(PinnedLayerPresentationController pinnedLayerPresentationController, TaskInfo taskInfo, Rect rect, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = taskInfo.displayId;
        }
        return pinnedLayerPresentationController.clampToDisplay(taskInfo, rect, i);
    }

    private final void ensureNotOffscreen(Rect rect, DisplayDetails displayDetails) {
        Rect rectStableBounds = displayDetails.stableBounds();
        rect.offset(Math.max(rectStableBounds.left - rect.left, 0), 0);
        rect.offset(Math.min(rectStableBounds.right - rect.right, 0), 0);
        rect.offset(0, Math.max(rectStableBounds.top - rect.top, 0));
        rect.offset(0, Math.min(rectStableBounds.bottom - rect.bottom, 0));
        rect.intersect(rectStableBounds);
    }

    private final DisplayDetails getDisplayDetails(int i) {
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        Context displayContext = this.displayController.getDisplayContext(i);
        if (displayLayout != null && displayContext != null) {
            return new DisplayDetails(displayLayout, displayContext);
        }
        Slog.w(TAG, "Cannot get bounds for display " + i + ", layout or context not found");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> T getOrCompute(SparseArray<T> sparseArray, int i, Function0 function0) {
        if (!sparseArray.contains(i)) {
            sparseArray.put(i, function0.invoke());
        }
        return (T) sparseArray.get(i);
    }

    public static /* synthetic */ Rect getPinEntryDestinationBounds$default(PinnedLayerPresentationController pinnedLayerPresentationController, TaskInfo taskInfo, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = taskInfo.displayId;
        }
        return pinnedLayerPresentationController.getPinEntryDestinationBounds(taskInfo, i);
    }

    private final Rect resizeAndAdjustPosition(DisplayDetails displayDetails, Rect rect, Rect rect2) {
        Rect rect3 = new Rect(rect);
        DisplayCenter center = displayDetails.getCenter();
        int i = rect2.width() > rect.width() ? 1 : 0;
        int i2 = rect2.height() > rect.height() ? 1 : 0;
        int i3 = i ^ (center.xAxisDistanceTo(rect.left) < center.xAxisDistanceTo(rect.right) ? 1 : 0);
        int i4 = i2 ^ (center.yAxisDistanceTo(rect.top) < center.yAxisDistanceTo(rect.bottom) ? 1 : 0);
        Rect rect4 = new Rect(i3, i4, i3 ^ 1, i4 ^ 1);
        int iWidth = rect2.width() - rect.width();
        int iHeight = rect2.height() - rect.height();
        rect3.left -= rect4.left * iWidth;
        rect3.top -= rect4.top * iHeight;
        rect3.right = (iWidth * rect4.right) + rect3.right;
        rect3.bottom = (iHeight * rect4.bottom) + rect3.bottom;
        ensureNotOffscreen(rect3, displayDetails);
        return rect3;
    }

    public final Rect calculateNewTaskBounds(TaskInfo taskInfo, TransitionRequestInfo.RequestedLocation requestedLocation) {
        Rect bounds = taskInfo.configuration.windowConfiguration.getBounds();
        int displayId = requestedLocation.getDisplayId();
        int i = taskInfo.displayId;
        if (displayId != i) {
            Slog.d(TAG, "Requested location on different display, ignoring the requested bounds");
            return bounds;
        }
        DisplayDetails displayDetails = getDisplayDetails(i);
        if (displayDetails == null) {
            return null;
        }
        OverridableBounds overridableBounds = this.overriddenBounds.get(taskInfo.taskId);
        if (!Intrinsics.areEqual(bounds, overridableBounds != null ? overridableBounds.resolvedBounds() : null)) {
            this.overriddenBounds.remove(taskInfo.taskId);
        }
        SparseArray<OverridableBounds> sparseArray = this.overriddenBounds;
        int i2 = taskInfo.taskId;
        PinnedLayerPresentationController$$ExternalSyntheticLambda0 pinnedLayerPresentationController$$ExternalSyntheticLambda0 = new PinnedLayerPresentationController$$ExternalSyntheticLambda0();
        pinnedLayerPresentationController$$ExternalSyntheticLambda0.f$0 = bounds;
        VarHandle.storeStoreFence();
        OverridableBounds overridableBounds2 = (OverridableBounds) getOrCompute(sparseArray, i2, pinnedLayerPresentationController$$ExternalSyntheticLambda0);
        Rect rectClampSizeToConstraints = clampSizeToConstraints(requestedLocation.getBounds(), displayDetails);
        if (rectClampSizeToConstraints == null) {
            return null;
        }
        overridableBounds2.setOverriddenBounds(resizeAndAdjustPosition(displayDetails, overridableBounds2.getInitBounds(), rectClampSizeToConstraints));
        return overridableBounds2.getOverriddenBounds();
    }

    public final Rect clampToDisplay(TaskInfo taskInfo, Rect rect, int i) {
        Rect rectClampSizeToConstraints;
        DisplayDetails displayDetails = getDisplayDetails(i);
        if (displayDetails == null || (rectClampSizeToConstraints = clampSizeToConstraints(rect, displayDetails)) == null) {
            return null;
        }
        ensureNotOffscreen(rectClampSizeToConstraints, displayDetails);
        return rectClampSizeToConstraints;
    }

    public final Rect getPinEntryDestinationBounds(TaskInfo taskInfo, int i) {
        Rect rectClampSizeToConstraints;
        DisplayDetails displayDetails = getDisplayDetails(i);
        if (displayDetails == null || (rectClampSizeToConstraints = clampSizeToConstraints(taskInfo.configuration.windowConfiguration.getBounds(), displayDetails)) == null) {
            return null;
        }
        DisplayLayout layout = displayDetails.getLayout();
        Rect rectStableInsets = layout.stableInsets();
        int iWidth = (layout.width() - rectStableInsets.right) - this.entryBoundsPadding;
        int iHeight = (layout.height() - rectStableInsets.bottom) - this.entryBoundsPadding;
        Rect rect = new Rect(iWidth - rectClampSizeToConstraints.width(), iHeight - rectClampSizeToConstraints.height(), iWidth, iHeight);
        ensureNotOffscreen(rect, displayDetails);
        return rect;
    }

    public final boolean isTaskSupportedForPinning(TaskInfo taskInfo) {
        return (taskInfo.getWindowingMode() == 5) && this.desktopState.isDesktopModeSupportedOnDisplay(taskInfo.displayId);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
