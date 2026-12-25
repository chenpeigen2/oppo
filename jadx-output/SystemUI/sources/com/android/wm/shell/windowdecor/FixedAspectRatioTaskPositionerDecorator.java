package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.graphics.PointF;
import android.graphics.Rect;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.windowdecor.DragPositioningCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FixedAspectRatioTaskPositionerDecorator extends AbstractTaskPositionerDecorator {
    private int edgeResizeCtrlType;
    private boolean isTaskPortrait;
    private final Rect lastRepositionedBounds;
    private final PointF lastValidPoint;
    private int originalCtrlType;
    private float startingAspectRatio;
    private final PointF startingPoint;
    private final WindowDecorationWrapper windowDecoration;

    public FixedAspectRatioTaskPositionerDecorator(WindowDecorationWrapper windowDecorationWrapper, TaskPositioner taskPositioner) {
        super(taskPositioner);
        this.windowDecoration = windowDecorationWrapper;
        this.lastRepositionedBounds = new Rect();
        this.startingPoint = new PointF();
        this.lastValidPoint = new PointF();
    }

    private final Rect dragAdjustedEnd(int i, float f, float f2) {
        return Math.abs(f2 - this.lastValidPoint.y) < Math.abs(f - this.lastValidPoint.x) ? super.onDragPositioningEnd(i, getScaledChangeForX(f2), f2) : super.onDragPositioningEnd(i, f, getScaledChangeForY(f));
    }

    private final Rect dragAdjustedMove(int i, float f, float f2) {
        float fAbs = Math.abs(f - this.lastValidPoint.x);
        float fAbs2 = Math.abs(f2 - this.lastValidPoint.y);
        PointF pointF = this.lastValidPoint;
        if (fAbs2 < fAbs) {
            pointF.set(getScaledChangeForX(f2), f2);
            return super.onDragPositioningMove(i, getScaledChangeForX(f2), f2);
        }
        pointF.set(f, getScaledChangeForY(f));
        return super.onDragPositioningMove(i, f, getScaledChangeForY(f));
    }

    private final float getScaledChangeForX(float f) {
        float f2 = f - this.startingPoint.y;
        boolean z = this.isTaskPortrait;
        float f3 = this.startingAspectRatio;
        float f4 = z ? f2 / f3 : f2 * f3;
        return (isBottomRightOrTopLeftCorner(this.originalCtrlType) || isBottomRightOrTopLeftCorner(this.edgeResizeCtrlType)) ? this.startingPoint.x + f4 : this.startingPoint.x - f4;
    }

    private final float getScaledChangeForY(float f) {
        float f2 = f - this.startingPoint.x;
        boolean z = this.isTaskPortrait;
        float f3 = this.startingAspectRatio;
        float f4 = z ? f2 * f3 : f2 / f3;
        return (isBottomRightOrTopLeftCorner(this.originalCtrlType) || isBottomRightOrTopLeftCorner(this.edgeResizeCtrlType)) ? this.startingPoint.y + f4 : this.startingPoint.y - f4;
    }

    private final boolean isBottomRightOrTopLeftCorner(@DragPositioningCallback.CtrlType int i) {
        return i == 10 || i == 5;
    }

    private final boolean isResizing(@DragPositioningCallback.CtrlType int i) {
        return ((i & 4) == 0 && (i & 8) == 0 && (i & 1) == 0 && (i & 2) == 0) ? false : true;
    }

    private final boolean requiresFixedAspectRatio() {
        return isResizing(this.originalCtrlType) && !this.windowDecoration.getTaskInfo().isResizeable;
    }

    @VisibleForTesting
    public final Rect getBounds(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo.configuration.windowConfiguration.getBounds();
    }

    @Override // com.android.wm.shell.windowdecor.AbstractTaskPositionerDecorator, com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningEnd(int i, float f, float f2) {
        if (!requiresFixedAspectRatio()) {
            return super.onDragPositioningEnd(i, f, f2);
        }
        PointF pointF = this.lastValidPoint;
        float f3 = pointF.x;
        float f4 = f - f3;
        float f5 = pointF.y;
        float f6 = f2 - f5;
        switch (this.originalCtrlType) {
            case 5:
            case 10:
                if ((f4 > 0.0f && f6 > 0.0f) || (f4 < 0.0f && f6 < 0.0f)) {
                    break;
                } else {
                    break;
                }
                break;
            case 6:
            case 9:
                if ((f4 > 0.0f && f6 < 0.0f) || (f4 < 0.0f && f6 > 0.0f)) {
                    break;
                } else {
                    break;
                }
        }
        return super.onDragPositioningEnd(i, f, f2);
    }

    @Override // com.android.wm.shell.windowdecor.AbstractTaskPositionerDecorator, com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningMove(int i, float f, float f2) {
        if (!requiresFixedAspectRatio()) {
            return super.onDragPositioningMove(i, f, f2);
        }
        PointF pointF = this.lastValidPoint;
        float f3 = f - pointF.x;
        float f4 = f2 - pointF.y;
        switch (this.originalCtrlType) {
            case 1:
            case 2:
                float scaledChangeForY = getScaledChangeForY(f);
                this.lastValidPoint.set(f, scaledChangeForY);
                this.lastRepositionedBounds.set(super.onDragPositioningMove(i, f, scaledChangeForY));
                break;
            case 4:
            case 8:
                float scaledChangeForX = getScaledChangeForX(f2);
                this.lastValidPoint.set(scaledChangeForX, f2);
                this.lastRepositionedBounds.set(super.onDragPositioningMove(i, scaledChangeForX, f2));
                break;
            case 5:
            case 10:
                if ((f3 > 0.0f && f4 > 0.0f) || (f3 < 0.0f && f4 < 0.0f)) {
                    this.lastRepositionedBounds.set(dragAdjustedMove(i, f, f2));
                    break;
                }
                break;
            case 6:
            case 9:
                if ((f3 > 0.0f && f4 < 0.0f) || (f3 < 0.0f && f4 > 0.0f)) {
                    this.lastRepositionedBounds.set(dragAdjustedMove(i, f, f2));
                    break;
                }
                break;
        }
        return this.lastRepositionedBounds;
    }

    @Override // com.android.wm.shell.windowdecor.AbstractTaskPositionerDecorator, com.android.wm.shell.windowdecor.DragPositioningCallback
    public Rect onDragPositioningStart(@DragPositioningCallback.CtrlType int i, int i2, float f, float f2, @DragPositioningCallback.InputMethodType int i3) {
        Rect rectOnDragPositioningStart;
        this.originalCtrlType = i;
        if (!requiresFixedAspectRatio()) {
            return super.onDragPositioningStart(this.originalCtrlType, i2, f, f2, i3);
        }
        this.lastRepositionedBounds.set(getBounds(this.windowDecoration.getTaskInfo()));
        this.startingPoint.set(f, f2);
        this.lastValidPoint.set(f, f2);
        int iWidth = this.lastRepositionedBounds.width();
        int iHeight = this.lastRepositionedBounds.height();
        this.startingAspectRatio = DesktopModeUtils.calculateAspectRatio(this.windowDecoration.getTaskInfo());
        this.isTaskPortrait = iWidth <= iHeight;
        Rect rect = this.lastRepositionedBounds;
        int i4 = this.originalCtrlType;
        if (i4 == 1 || i4 == 2) {
            int i5 = i4 + (f2 < ((float) ((iHeight / 2) + rect.top)) ? 4 : 8);
            this.edgeResizeCtrlType = i5;
            rectOnDragPositioningStart = super.onDragPositioningStart(i5, i2, f, f2, i3);
        } else if (i4 == 4 || i4 == 8) {
            int i6 = i4 + (f >= ((float) ((iWidth / 2) + rect.left)) ? 2 : 1);
            this.edgeResizeCtrlType = i6;
            rectOnDragPositioningStart = super.onDragPositioningStart(i6, i2, f, f2, i3);
        } else {
            this.edgeResizeCtrlType = 0;
            rectOnDragPositioningStart = super.onDragPositioningStart(i4, i2, f, f2, i3);
        }
        rect.set(rectOnDragPositioningStart);
        return this.lastRepositionedBounds;
    }
}
