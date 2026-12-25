package com.android.wm.shell.windowdecor;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.windowdecor.DragPositioningCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DragPositioningCallbackUtility {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public class ChangeBoundsResult {
        public boolean boundsChanged;
        public boolean violatingSizeConstraints;

        public void reset() {
            this.boundsChanged = false;
            this.violatingSizeConstraints = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DragEventListener {
        void onDragMove(int i);

        default void onDragResizeEnded(int i, @NonNull DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger, @NonNull DesktopModeEventLogger.Companion.InputMethod inputMethod, @NonNull Rect rect) {
        }

        default void onDragResizeStarted(int i, @NonNull DesktopModeEventLogger.Companion.ResizeTrigger resizeTrigger, @NonNull DesktopModeEventLogger.Companion.InputMethod inputMethod, @NonNull Rect rect) {
        }
    }

    public static PointF calculateDelta(float f, float f2, PointF pointF) {
        return new PointF(f - pointF.x, f2 - pointF.y);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void changeBounds(int r13, android.graphics.Rect r14, android.graphics.Rect r15, android.graphics.Rect r16, android.graphics.PointF r17, com.android.wm.shell.common.DisplayController r18, com.android.wm.shell.windowdecor.WindowDecorationWrapper r19, boolean r20, com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.ChangeBoundsResult r21) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.changeBounds(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect, android.graphics.PointF, com.android.wm.shell.common.DisplayController, com.android.wm.shell.windowdecor.WindowDecorationWrapper, boolean, com.android.wm.shell.windowdecor.DragPositioningCallbackUtility$ChangeBoundsResult):void");
    }

    private static float getDefaultMinHeight(DisplayController displayController, WindowDecorationWrapper windowDecorationWrapper, boolean z) {
        return isSizeConstraintForDesktopModeEnabled(z) ? WindowDecoration.loadDimensionPixelSize(windowDecorationWrapper.getDecorWindowContext().getResources(), R.dimen.desktop_mode_minimum_window_height) : getDefaultMinSize(displayController, windowDecorationWrapper);
    }

    private static float getDefaultMinSize(DisplayController displayController, WindowDecorationWrapper windowDecorationWrapper) {
        return windowDecorationWrapper.getTaskInfo().defaultMinSize * displayController.getDisplayLayout(windowDecorationWrapper.getTaskInfo().displayId).densityDpi() * 0.00625f;
    }

    private static float getDefaultMinWidth(DisplayController displayController, WindowDecorationWrapper windowDecorationWrapper, boolean z) {
        return isSizeConstraintForDesktopModeEnabled(z) ? WindowDecoration.loadDimensionPixelSize(windowDecorationWrapper.getDecorWindowContext().getResources(), R.dimen.desktop_mode_minimum_window_width) : getDefaultMinSize(displayController, windowDecorationWrapper);
    }

    @DragPositioningCallback.InputMethodType
    public static int getInputMethodFromMotionEvent(@Nullable MotionEvent motionEvent) {
        int toolType;
        if (motionEvent != null && (toolType = motionEvent.getToolType(motionEvent.findPointerIndex(motionEvent.getPointerId(0)))) != 0) {
            if (toolType != 1) {
                int i = 2;
                if (toolType != 2) {
                    i = 3;
                    if (toolType != 3) {
                        return 0;
                    }
                }
                return i;
            }
            int source = motionEvent.getSource();
            if (source == 8194) {
                return 4;
            }
            if (source == 4098) {
                return 1;
            }
        }
        return 0;
    }

    private static float getMinHeight(DisplayController displayController, WindowDecorationWrapper windowDecorationWrapper, boolean z) {
        return Math.max(windowDecorationWrapper.getTaskInfo().minHeight, getDefaultMinHeight(displayController, windowDecorationWrapper, z));
    }

    private static float getMinWidth(DisplayController displayController, WindowDecorationWrapper windowDecorationWrapper, boolean z) {
        return Math.max(windowDecorationWrapper.getTaskInfo().minWidth, getDefaultMinWidth(displayController, windowDecorationWrapper, z));
    }

    private static boolean isExceedingPinnedLayerConstraint(int i, int i2) {
        return ((double) i) > ((double) i2) * 0.7d;
    }

    private static boolean isSizeConstraintForDesktopModeEnabled(boolean z) {
        return z && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_SIZE_CONSTRAINTS.isTrue();
    }

    public static boolean isViolatingHeightConstraints(int i, int i2, Rect rect, DisplayController displayController, WindowDecorationWrapper windowDecorationWrapper, boolean z) {
        boolean z2 = i - i2 > 0;
        return ((float) i) < getMinHeight(displayController, windowDecorationWrapper, z) ? !z2 : isSizeConstraintForDesktopModeEnabled(z) && i > rect.height() && z2;
    }

    public static boolean isViolatingWidthConstraints(int i, int i2, Rect rect, DisplayController displayController, WindowDecorationWrapper windowDecorationWrapper, boolean z) {
        boolean z2 = i - i2 > 0;
        return ((float) i) < getMinWidth(displayController, windowDecorationWrapper, z) ? !z2 : isSizeConstraintForDesktopModeEnabled(z) && i > rect.width() && z2;
    }

    public static void setPositionOnDrag(WindowDecorationWrapper windowDecorationWrapper, Rect rect, Rect rect2, PointF pointF, SurfaceControl.Transaction transaction, float f, float f2) {
        updateTaskBounds(rect, rect2, pointF, f, f2);
        transaction.setPosition(windowDecorationWrapper.getTaskSurface(), rect.left, rect.top);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean snapTaskBoundsIfNecessary(android.graphics.Rect r5, android.graphics.Rect r6) {
        /*
            int r0 = r6.width()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r5.left
            int r2 = r6.left
            r3 = 1
            if (r0 >= r2) goto L15
            int r2 = r2 - r0
            r5.offset(r2, r1)
        L13:
            r0 = r3
            goto L1f
        L15:
            int r2 = r6.right
            if (r0 <= r2) goto L1e
            int r2 = r2 - r0
            r5.offset(r2, r1)
            goto L13
        L1e:
            r0 = r1
        L1f:
            int r2 = r5.top
            int r4 = r6.top
            if (r2 >= r4) goto L2a
            int r4 = r4 - r2
            r5.offset(r1, r4)
            return r3
        L2a:
            int r6 = r6.bottom
            if (r2 <= r6) goto L33
            int r6 = r6 - r2
            r5.offset(r1, r6)
            return r3
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.snapTaskBoundsIfNecessary(android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static void updateTaskBounds(Rect rect, Rect rect2, PointF pointF, float f, float f2) {
        float f3 = f - pointF.x;
        float f4 = f2 - pointF.y;
        rect.set(rect2);
        rect.offset((int) f3, (int) f4);
    }
}
