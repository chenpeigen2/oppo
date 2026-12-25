package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Size;
import android.view.MotionEvent;
import com.android.wm.shell.R;
import com.android.wm.shell.windowdecor.DragPositioningCallback;
import java.util.Objects;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DragResizeWindowGeometry {
    private final DisabledEdge mDisabledEdge;

    @NonNull
    private final TaskCorners mFineTaskCorners;

    @NonNull
    private final TaskCorners mLargeTaskCorners;
    private final int mResizeHandleEdgeInset;
    private final int mResizeHandleEdgeOutset;
    private final int mTaskCornerRadius;

    @NonNull
    final TaskEdges mTaskEdges;
    private final Size mTaskSize;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum DisabledEdge {
        LEFT,
        RIGHT,
        NONE
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class TaskCorners {
        private final int mCornerSize;

        @NonNull
        private final Rect mLeftBottomCornerBounds;

        @NonNull
        private final Rect mLeftTopCornerBounds;

        @NonNull
        private final Rect mRightBottomCornerBounds;

        @NonNull
        private final Rect mRightTopCornerBounds;

        public TaskCorners(@NonNull Size size, int i) {
            this.mCornerSize = i;
            int i2 = i / 2;
            int i3 = -i2;
            this.mLeftTopCornerBounds = new Rect(i3, i3, i2, i2);
            this.mRightTopCornerBounds = new Rect(size.getWidth() - i2, i3, size.getWidth() + i2, i2);
            this.mLeftBottomCornerBounds = new Rect(i3, size.getHeight() - i2, i2, size.getHeight() + i2);
            this.mRightBottomCornerBounds = new Rect(size.getWidth() - i2, size.getHeight() - i2, size.getWidth() + i2, size.getHeight() + i2);
        }

        @DragPositioningCallback.CtrlType
        public int calculateCornersCtrlType(float f, float f2) {
            int i = (int) f;
            int i2 = (int) f2;
            if (this.mLeftTopCornerBounds.contains(i, i2)) {
                return 5;
            }
            if (this.mLeftBottomCornerBounds.contains(i, i2)) {
                return 9;
            }
            if (this.mRightTopCornerBounds.contains(i, i2)) {
                return 6;
            }
            return this.mRightBottomCornerBounds.contains(i, i2) ? 10 : 0;
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskCorners) {
                TaskCorners taskCorners = (TaskCorners) obj;
                if (this.mCornerSize == taskCorners.mCornerSize && this.mLeftTopCornerBounds.equals(taskCorners.mLeftTopCornerBounds) && this.mRightTopCornerBounds.equals(taskCorners.mRightTopCornerBounds) && this.mLeftBottomCornerBounds.equals(taskCorners.mLeftBottomCornerBounds) && this.mRightBottomCornerBounds.equals(taskCorners.mRightBottomCornerBounds)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.mCornerSize), this.mLeftTopCornerBounds, this.mRightTopCornerBounds, this.mLeftBottomCornerBounds, this.mRightBottomCornerBounds);
        }

        public String toString() {
            return "TaskCorners of size " + this.mCornerSize + " for the top left " + this.mLeftTopCornerBounds + " top right " + this.mRightTopCornerBounds + " bottom left " + this.mLeftBottomCornerBounds + " bottom right " + this.mRightBottomCornerBounds;
        }

        public void union(Region region) {
            region.union(this.mRightTopCornerBounds);
            region.union(this.mRightBottomCornerBounds);
            region.union(this.mLeftTopCornerBounds);
            region.union(this.mLeftBottomCornerBounds);
        }
    }

    public DragResizeWindowGeometry(int i, @NonNull Size size, int i2, int i3, int i4, int i5, DisabledEdge disabledEdge) {
        this.mTaskCornerRadius = i;
        this.mTaskSize = size;
        this.mResizeHandleEdgeOutset = i2;
        this.mResizeHandleEdgeInset = i3;
        this.mDisabledEdge = disabledEdge;
        this.mLargeTaskCorners = new TaskCorners(size, i5);
        this.mFineTaskCorners = new TaskCorners(size, i4);
        this.mTaskEdges = new TaskEdges(size, i2, i3, disabledEdge, 0);
    }

    private Point calculateCenterForCornerRadius(@DragPositioningCallback.CtrlType int i) {
        int width;
        int i2;
        int height;
        int i3;
        if (i == 5) {
            width = this.mTaskCornerRadius;
            i2 = width;
        } else if (i != 6) {
            if (i == 9) {
                width = this.mTaskCornerRadius;
                height = this.mTaskSize.getHeight();
                i3 = this.mTaskCornerRadius;
            } else {
                if (i != 10) {
                    Regex$$ExternalSyntheticBUOutline0.m(Integer.toHexString(i), "ctrlType should be complex, but it's 0x");
                    return null;
                }
                width = this.mTaskSize.getWidth() - this.mTaskCornerRadius;
                height = this.mTaskSize.getHeight();
                i3 = this.mTaskCornerRadius;
            }
            i2 = height - i3;
        } else {
            int width2 = this.mTaskSize.getWidth();
            i2 = this.mTaskCornerRadius;
            width = width2 - i2;
        }
        return new Point(width, i2);
    }

    @DragPositioningCallback.CtrlType
    private int calculateEdgeResizeCtrlType(float f, float f2) {
        int i = f < ((float) this.mTaskCornerRadius) ? 1 : 0;
        int width = this.mTaskSize.getWidth();
        int i2 = this.mTaskCornerRadius;
        if (f > width - i2) {
            i |= 2;
        }
        if (f2 < i2) {
            i |= 4;
        }
        if (f2 > this.mTaskSize.getHeight() - this.mTaskCornerRadius) {
            i |= 8;
        }
        if ((i & 3) != 0 && (i & 12) != 0) {
            return checkDistanceFromCenter(i, f, f2);
        }
        int i3 = this.mResizeHandleEdgeInset;
        if (f <= i3 || f2 <= i3 || f >= this.mTaskSize.getWidth() - this.mResizeHandleEdgeInset || f2 >= this.mTaskSize.getHeight() - this.mResizeHandleEdgeInset) {
            return i;
        }
        return 0;
    }

    @DragPositioningCallback.CtrlType
    private int checkDistanceFromCenter(@DragPositioningCallback.CtrlType int i, float f, float f2) {
        Point pointCalculateCenterForCornerRadius = calculateCenterForCornerRadius(i);
        double dHypot = Math.hypot(f - pointCalculateCenterForCornerRadius.x, f2 - pointCalculateCenterForCornerRadius.y);
        int i2 = this.mTaskCornerRadius;
        if (dHypot >= this.mResizeHandleEdgeOutset + i2 || dHypot < i2) {
            return 0;
        }
        return i;
    }

    public static int getFineResizeCornerSize(@NonNull Resources resources) {
        return resources.getDimensionPixelSize(R.dimen.freeform_resize_corner);
    }

    public static int getLargeResizeCornerSize(@NonNull Resources resources) {
        return resources.getDimensionPixelSize(R.dimen.desktop_mode_corner_resize_large);
    }

    public static int getResizeEdgeHandleSize(@NonNull Resources resources) {
        return resources.getDimensionPixelSize(R.dimen.freeform_edge_handle_outset);
    }

    public static int getResizeHandleEdgeInset(@NonNull Resources resources) {
        return resources.getDimensionPixelSize(R.dimen.freeform_edge_handle_inset);
    }

    public static boolean isEdgeResizePermitted(@NonNull MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 2 || motionEvent.getToolType(0) == 3 || (motionEvent.isFromSource(8194) && motionEvent.getToolType(0) == 1);
    }

    public static boolean isEventFromTouchscreen(@NonNull MotionEvent motionEvent) {
        return (motionEvent.getSource() & 4098) == 4098;
    }

    private boolean isInCornerBounds(TaskCorners taskCorners, float f, float f2) {
        return taskCorners.calculateCornersCtrlType(f, f2) != 0;
    }

    private boolean isInEdgeResizeBounds(float f, float f2) {
        return calculateEdgeResizeCtrlType(f, f2) != 0;
    }

    @DragPositioningCallback.CtrlType
    public int calculateCtrlType(boolean z, boolean z2, float f, float f2) {
        int iCalculateCornersCtrlType = z ? this.mLargeTaskCorners.calculateCornersCtrlType(f, f2) : this.mFineTaskCorners.calculateCornersCtrlType(f, f2);
        return (iCalculateCornersCtrlType == 0 && z2) ? calculateEdgeResizeCtrlType(f, f2) : iCalculateCornersCtrlType;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof DragResizeWindowGeometry) {
            DragResizeWindowGeometry dragResizeWindowGeometry = (DragResizeWindowGeometry) obj;
            if (this.mTaskCornerRadius == dragResizeWindowGeometry.mTaskCornerRadius && this.mTaskSize.equals(dragResizeWindowGeometry.mTaskSize) && this.mResizeHandleEdgeOutset == dragResizeWindowGeometry.mResizeHandleEdgeOutset && this.mResizeHandleEdgeInset == dragResizeWindowGeometry.mResizeHandleEdgeInset && this.mFineTaskCorners.equals(dragResizeWindowGeometry.mFineTaskCorners) && this.mLargeTaskCorners.equals(dragResizeWindowGeometry.mLargeTaskCorners) && this.mTaskEdges.equals(dragResizeWindowGeometry.mTaskEdges)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public Size getTaskSize() {
        return this.mTaskSize;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.mTaskCornerRadius), this.mTaskSize, Integer.valueOf(this.mResizeHandleEdgeOutset), Integer.valueOf(this.mResizeHandleEdgeInset), this.mFineTaskCorners, this.mLargeTaskCorners, this.mTaskEdges);
    }

    public boolean shouldHandleEvent(@NonNull MotionEvent motionEvent, @NonNull Point point) {
        float x = motionEvent.getX(0) + point.x;
        float y = motionEvent.getY(0) + point.y;
        boolean zIsInCornerBounds = isEventFromTouchscreen(motionEvent) ? isInCornerBounds(this.mLargeTaskCorners, x, y) : isInCornerBounds(this.mFineTaskCorners, x, y);
        return (zIsInCornerBounds || !isEdgeResizePermitted(motionEvent)) ? zIsInCornerBounds : isInEdgeResizeBounds(x, y);
    }

    public void union(@NonNull Region region) {
        this.mTaskEdges.union(region);
        this.mLargeTaskCorners.union(region);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class TaskEdges {

        @NonNull
        private final Rect mBottomEdgeBounds;

        @NonNull
        private final DisabledEdge mDisabledEdge;

        @NonNull
        private final Rect mLeftEdgeBounds;

        @NonNull
        private final Region mRegion;

        @NonNull
        private final Rect mRightEdgeBounds;

        @NonNull
        private final Rect mTopEdgeBounds;

        private TaskEdges(@NonNull Size size, int i, int i2, DisabledEdge disabledEdge) {
            this.mDisabledEdge = disabledEdge;
            int i3 = -i;
            this.mTopEdgeBounds = new Rect(i3, i3, size.getWidth() + i, i2);
            this.mLeftEdgeBounds = new Rect(i3, 0, i2, size.getHeight());
            this.mRightEdgeBounds = new Rect(size.getWidth() - i2, 0, size.getWidth() + i, size.getHeight());
            this.mBottomEdgeBounds = new Rect(i3, size.getHeight() - i2, size.getWidth() + i, size.getHeight() + i);
            Region region = new Region();
            this.mRegion = region;
            union(region);
        }

        private boolean contains(int i, int i2) {
            return this.mRegion.contains(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void union(Region region) {
            if (this.mDisabledEdge != DisabledEdge.RIGHT) {
                region.union(this.mRightEdgeBounds);
            }
            if (this.mDisabledEdge != DisabledEdge.LEFT) {
                region.union(this.mLeftEdgeBounds);
            }
            region.union(this.mTopEdgeBounds);
            region.union(this.mBottomEdgeBounds);
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            if (obj instanceof TaskEdges) {
                TaskEdges taskEdges = (TaskEdges) obj;
                if (this.mTopEdgeBounds.equals(taskEdges.mTopEdgeBounds) && this.mLeftEdgeBounds.equals(taskEdges.mLeftEdgeBounds) && this.mRightEdgeBounds.equals(taskEdges.mRightEdgeBounds) && this.mBottomEdgeBounds.equals(taskEdges.mBottomEdgeBounds) && this.mDisabledEdge.equals(taskEdges.mDisabledEdge)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.mTopEdgeBounds, this.mLeftEdgeBounds, this.mRightEdgeBounds, this.mBottomEdgeBounds);
        }

        public String toString() {
            return "TaskEdges for the top " + this.mTopEdgeBounds + " left " + this.mLeftEdgeBounds + " right " + this.mRightEdgeBounds + " bottom " + this.mBottomEdgeBounds;
        }

        public /* synthetic */ TaskEdges(Size size, int i, int i2, DisabledEdge disabledEdge, int i3) {
            this(size, i, i2, disabledEdge);
        }
    }
}
