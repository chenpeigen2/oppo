package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.UserHandle;
import android.view.Display;
import android.view.InsetsState;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.WindowDecorLinearLayout;
import com.android.wm.shell.windowdecor.common.ExclusionRegionListener;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WindowDecorationWrapper {
    private final CaptionWindowDecoration captionWindowDecoration;
    private final DefaultWindowDecoration defaultWindowDecor;
    private final DesktopModeWindowDecoration desktopWindowDecor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        /* JADX WARN: Multi-variable type inference failed */
        public final WindowDecorationWrapper fromCaptionDecoration(CaptionWindowDecoration captionWindowDecoration) {
            return new WindowDecorationWrapper(null, 0 == true ? 1 : 0, captionWindowDecoration, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final WindowDecorationWrapper fromDefaultDecoration(DefaultWindowDecoration defaultWindowDecoration) {
            return new WindowDecorationWrapper(null, defaultWindowDecoration, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final WindowDecorationWrapper fromDesktopDecoration(DesktopModeWindowDecoration desktopModeWindowDecoration) {
            return new WindowDecorationWrapper(desktopModeWindowDecoration, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ WindowDecorationWrapper(DesktopModeWindowDecoration desktopModeWindowDecoration, DefaultWindowDecoration defaultWindowDecoration, CaptionWindowDecoration captionWindowDecoration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : desktopModeWindowDecoration, (i & 2) != 0 ? null : defaultWindowDecoration, (i & 4) != 0 ? null : captionWindowDecoration);
    }

    private final CaptionWindowDecoration requireCaptionWindowDecor() {
        CaptionWindowDecoration captionWindowDecoration = this.captionWindowDecoration;
        if (captionWindowDecoration != null) {
            return captionWindowDecoration;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("expected non-null caption window decor");
        return null;
    }

    private final DefaultWindowDecoration requireDefaultWindowDecor() {
        DefaultWindowDecoration defaultWindowDecoration = this.defaultWindowDecor;
        if (defaultWindowDecoration != null) {
            return defaultWindowDecoration;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("expected non-null default window decor");
        return null;
    }

    private final DesktopModeWindowDecoration requireDesktopWindowDecor() {
        DesktopModeWindowDecoration desktopModeWindowDecoration = this.desktopWindowDecor;
        if (desktopModeWindowDecoration != null) {
            return desktopModeWindowDecoration;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("expected non-null desktop window decor");
        return null;
    }

    public final void addCaptionInset(WindowContainerTransaction windowContainerTransaction) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().addCaptionInset(windowContainerTransaction);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().addCaptionInset(windowContainerTransaction);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void addDragResizeListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().addDragResizeListener(dragEventListener);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().addDragResizeListener(dragEventListener);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void checkTouchEvent(MotionEvent motionEvent) {
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor != null) {
                requireDesktopWindowDecor().checkTouchEvent(motionEvent);
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
            }
        }
    }

    public final boolean checkTouchEventInCaption(MotionEvent motionEvent) {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().checkTouchEventInCaption(motionEvent);
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().checkTouchEventInCaption(motionEvent);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        return false;
    }

    public final boolean checkTouchEventInCustomizableRegion(MotionEvent motionEvent) {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().checkTouchEventInCustomizableRegion(motionEvent);
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().checkTouchEventInCustomizableRegion(motionEvent);
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().checkTouchEventInCustomizableRegion(motionEvent);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        return false;
    }

    public final boolean checkTouchEventInFocusedCaptionHandle(MotionEvent motionEvent) {
        if (this.defaultWindowDecor != null) {
            return false;
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().checkTouchEventInFocusedCaptionHandle(motionEvent);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        return false;
    }

    public final void close() {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().close();
            return;
        }
        if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().close();
        } else if (this.captionWindowDecoration != null) {
            requireCaptionWindowDecor().close();
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        }
    }

    public final void disposeStatusBarInputLayer() {
        if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().disposeStatusBarInputLayer();
        } else {
            if (this.defaultWindowDecor != null) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final Context getDecorWindowContext() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getDecorWindowContext();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mDecorWindowContext;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mDecorWindowContext;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        return null;
    }

    public final Display getDisplay() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getDisplay();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mDisplay;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mDisplay;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        return null;
    }

    public final Region getExclusionRegion() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getExclusionRegion();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mExclusionRegion;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mExclusionRegion;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        return null;
    }

    public final HandleMenuController getHandleMenuController() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getHandleMenuController();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor();
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        return null;
    }

    public final boolean getHasGlobalFocus() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getHasGlobalFocus();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mHasGlobalFocus;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mHasGlobalFocus;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        return false;
    }

    public final boolean getIsDragging() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().isDragging();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().getIsDragging();
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        return false;
    }

    public final LayoutMenuController getLayoutMenuController() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getLayoutMenuController();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor();
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        return null;
    }

    public final ManageWindowsMenuController getManageWindowsMenuController() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getManageWindowsMenuController();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor();
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        return null;
    }

    public final PinnedLayerController getPinnedLayerController() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getPinnedLayerController();
        }
        if (this.desktopWindowDecor != null || this.captionWindowDecoration != null) {
            return null;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        return null;
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getTaskInfo();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().mTaskInfo;
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mTaskInfo;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        return null;
    }

    public final SurfaceControl getTaskSurface() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getTaskSurface();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().getLeash();
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().getLeash();
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        return null;
    }

    public final UserHandle getUser() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getUser();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().getUser();
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mUserContext.getUser();
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        return null;
    }

    public final Rect getValidDragArea() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getLastValidDragArea();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().getLastValidDragArea();
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().calculateValidDragArea();
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        return null;
    }

    public final void handleDragInterrupted() {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().handleDragInterrupted();
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().handleDragInterrupted();
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void hideResizeVeil() {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().hideResizeVeil();
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().hideResizeVeil();
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final boolean isBrowserSessionAvailable() {
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().isBrowserSessionAvailable();
        }
        return false;
    }

    public final boolean isCapturedLinkAvailable() {
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().isCapturedLinkAvailable();
        }
        return false;
    }

    public final boolean isFocused() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().getHasGlobalFocus();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().isFocused();
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().mHasGlobalFocus;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        return false;
    }

    public final boolean isHandlingDragResize() {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().isHandlingDragResize();
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().isHandlingDragResize();
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().isHandlingDragResize();
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        return false;
    }

    public final void onExclusionRegionChanged(Region region) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().onExclusionRegionChanged(region);
            return;
        }
        if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().onExclusionRegionChanged(region);
        } else if (this.captionWindowDecoration != null) {
            requireCaptionWindowDecor().onExclusionRegionChanged(region);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        }
    }

    public final void onInsetsStateChanged(InsetsState insetsState) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().onInsetsStateChanged(insetsState);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().onInsetsStateChanged(insetsState);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void onKeyguardStateChanged(boolean z, boolean z2) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().onKeyguardStateChanged(z, z2);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().onKeyguardStateChanged(z, z2);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z, boolean z2, boolean z3, Region region, boolean z4, SurfaceControl surfaceControl) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().relayout(runningTaskInfo, transaction, transaction2, z, z2, z3, region, z4, surfaceControl);
            return;
        }
        if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().relayout(runningTaskInfo, transaction, transaction2, z, z2, z3, region, z4, surfaceControl);
        } else if (this.captionWindowDecoration != null) {
            requireCaptionWindowDecor().relayout(runningTaskInfo, transaction, transaction2, z, z2, z3, region, z4);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        }
    }

    public final void removeDragResizeListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().removeDragResizeListener(dragEventListener);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().removeDragResizeListener(dragEventListener);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void requestFocusMaximizeButton() {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().a11yFocusMaximizeButton();
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().a11yFocusMaximizeButton();
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void setAnimatingTaskResizeOrReposition(boolean z) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().setAnimatingTaskResizeOrReposition(z);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().setAnimatingTaskResizeOrReposition(z);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void setCaptionListeners(View.OnClickListener onClickListener, WindowDecorLinearLayout.GestureInterceptor gestureInterceptor, View.OnLongClickListener onLongClickListener, View.OnGenericMotionListener onGenericMotionListener) {
        if (this.defaultWindowDecor != null) {
            DefaultWindowDecoration defaultWindowDecorationRequireDefaultWindowDecor = requireDefaultWindowDecor();
            if (onLongClickListener == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null long click listener");
                return;
            } else if (onGenericMotionListener != null) {
                defaultWindowDecorationRequireDefaultWindowDecor.setListeners(gestureInterceptor, onLongClickListener, onGenericMotionListener);
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null generic motion listener");
                return;
            }
        }
        if (this.desktopWindowDecor == null) {
            if (this.captionWindowDecoration != null) {
                requireCaptionWindowDecor().setCaptionListeners(onClickListener, gestureInterceptor);
                return;
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
                return;
            }
        }
        DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = requireDesktopWindowDecor();
        if (onLongClickListener == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null long click listener");
        } else if (onGenericMotionListener != null) {
            desktopModeWindowDecorationRequireDesktopWindowDecor.setCaptionListeners(gestureInterceptor, onLongClickListener, onGenericMotionListener);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null generic motion listener");
        }
    }

    public final void setDragPositioningCallback(TaskPositioner taskPositioner) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().setDragPositioningCallback(taskPositioner);
            return;
        }
        if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().setDragPositioningCallback(taskPositioner);
        } else if (this.captionWindowDecoration != null) {
            requireCaptionWindowDecor().setDragPositioningCallback(taskPositioner);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        }
    }

    public final void setExclusionRegionListener(ExclusionRegionListener exclusionRegionListener) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().setExclusionRegionListener(exclusionRegionListener);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().setExclusionRegionListener(exclusionRegionListener);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void setIsDragging(boolean z) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().setDragging(z);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().setIsDragging(z);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void setTaskDragResizer(TaskPositioner taskPositioner) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().setTaskDragResizer(taskPositioner);
            return;
        }
        if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().setTaskDragResizer(taskPositioner);
        } else if (this.captionWindowDecoration != null) {
            requireCaptionWindowDecor().setTaskDragResizer(taskPositioner);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        }
    }

    public final boolean shouldResizeListenerHandleEvent(MotionEvent motionEvent, Point point) {
        if (this.defaultWindowDecor != null) {
            return requireDefaultWindowDecor().shouldResizeListenerHandleEvent(motionEvent, point);
        }
        if (this.desktopWindowDecor != null) {
            return requireDesktopWindowDecor().shouldResizeListenerHandleEvent(motionEvent, point);
        }
        if (this.captionWindowDecoration != null) {
            return requireCaptionWindowDecor().shouldResizeListenerHandleEvent(motionEvent, point);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        return false;
    }

    public final void showResizeVeil(SurfaceControl.Transaction transaction, Rect rect) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().showResizeVeil(transaction, rect);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().showResizeVeil(transaction, rect);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final boolean updateAppToWebEducationRequestTimestamp(long j) {
        if (this.desktopWindowDecor == null) {
            return false;
        }
        Boolean boolUpdateAppToWebEducationRequestTimestamp = requireDesktopWindowDecor().updateAppToWebEducationRequestTimestamp(Long.valueOf(j));
        boolUpdateAppToWebEducationRequestTimestamp.getClass();
        return boolUpdateAppToWebEducationRequestTimestamp.booleanValue();
    }

    public final void updateDisabledResizingEdge(DragResizeWindowGeometry.DisabledEdge disabledEdge, boolean z) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().updateDisabledResizingEdge(disabledEdge, z);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().updateDisabledResizingEdge(disabledEdge, z);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void updateHoverAndPressStatus(MotionEvent motionEvent) {
        if (this.defaultWindowDecor == null) {
            if (this.desktopWindowDecor != null) {
                requireDesktopWindowDecor().updateHoverAndPressStatus(motionEvent);
            } else {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
            }
        }
    }

    public final void updateResizeVeil(SurfaceControl.Transaction transaction, Rect rect) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().updateResizeVeil(transaction, rect);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().updateResizeVeil(transaction, rect);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    private WindowDecorationWrapper(DesktopModeWindowDecoration desktopModeWindowDecoration, DefaultWindowDecoration defaultWindowDecoration, CaptionWindowDecoration captionWindowDecoration) {
        this.desktopWindowDecor = desktopModeWindowDecoration;
        this.defaultWindowDecor = defaultWindowDecoration;
        this.captionWindowDecoration = captionWindowDecoration;
    }

    public /* synthetic */ WindowDecorationWrapper(DesktopModeWindowDecoration desktopModeWindowDecoration, DefaultWindowDecoration defaultWindowDecoration, CaptionWindowDecoration captionWindowDecoration, DefaultConstructorMarker defaultConstructorMarker) {
        this(desktopModeWindowDecoration, defaultWindowDecoration, captionWindowDecoration);
    }

    public final void showResizeVeil(Rect rect) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().showResizeVeil(rect);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().showResizeVeil(rect);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void updateResizeVeil(Rect rect) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().updateResizeVeil(rect);
        } else if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().updateResizeVeil(rect);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null default or desktop window decoration");
        }
    }

    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Region region) {
        if (this.defaultWindowDecor != null) {
            requireDefaultWindowDecor().relayout(runningTaskInfo, z, region);
            return;
        }
        if (this.desktopWindowDecor != null) {
            requireDesktopWindowDecor().relayout(runningTaskInfo, z, region);
        } else if (this.captionWindowDecoration != null) {
            requireCaptionWindowDecor().relayout(runningTaskInfo, z, region);
        } else {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected Non-null window decoration");
        }
    }
}
