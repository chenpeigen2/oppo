package com.android.wm.shell.common;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.SurfaceControl;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorSurface;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MultiDisplayDragMoveIndicatorController {
    private final DisplayController displayController;
    private final Map<Integer, Map<Integer, MultiDisplayDragMoveIndicatorSurface>> dragIndicators = new LinkedHashMap();
    private final MultiDisplayDragMoveIndicatorSurface.Factory indicatorSurfaceFactory;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final ShellDesktopState shellDesktopState;

    public MultiDisplayDragMoveIndicatorController(DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, MultiDisplayDragMoveIndicatorSurface.Factory factory, ShellDesktopState shellDesktopState) {
        this.displayController = displayController;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.indicatorSurfaceFactory = factory;
        this.shellDesktopState = shellDesktopState;
    }

    public final void disposeAllIndicators(SurfaceControl.Transaction transaction) {
        Iterator<T> it = this.dragIndicators.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Map) it.next()).values().iterator();
            while (it2.hasNext()) {
                ((MultiDisplayDragMoveIndicatorSurface) it2.next()).dispose(transaction);
            }
        }
        this.dragIndicators.clear();
    }

    public final void onDragEnd(int i, SurfaceControl.Transaction transaction) {
        Collection<MultiDisplayDragMoveIndicatorSurface> collectionValues;
        Map<Integer, MultiDisplayDragMoveIndicatorSurface> mapRemove = this.dragIndicators.remove(Integer.valueOf(i));
        if (mapRemove == null || (collectionValues = mapRemove.values()) == null) {
            return;
        }
        if (collectionValues.isEmpty()) {
            collectionValues = null;
        }
        if (collectionValues != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((MultiDisplayDragMoveIndicatorSurface) it.next()).dispose(transaction);
            }
        }
    }

    public final void onDragMove(RectF rectF, int i, int i2, SurfaceControl surfaceControl, ActivityManager.RunningTaskInfo runningTaskInfo, Set<Integer> set, SurfaceControl.Transaction transaction) {
        DisplayLayout displayLayout;
        Context displayContext;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = runningTaskInfo;
        DisplayLayout displayLayout2 = this.displayController.getDisplayLayout(i2);
        if (displayLayout2 != null) {
            int iDensityDpi = displayLayout2.densityDpi();
            Iterator<Integer> it = set.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                if (this.shellDesktopState.isEligibleWindowDropTarget(iIntValue) && (displayLayout = this.displayController.getDisplayLayout(iIntValue)) != null && (displayContext = this.displayController.getDisplayContext(iIntValue)) != null) {
                    MultiDisplayDragMoveIndicatorSurface.Visibility visibility = RectF.intersects(new RectF(rectF), displayLayout.globalBoundsDp()) ? iIntValue == i ? MultiDisplayDragMoveIndicatorSurface.Visibility.VISIBLE : MultiDisplayDragMoveIndicatorSurface.Visibility.TRANSLUCENT : MultiDisplayDragMoveIndicatorSurface.Visibility.INVISIBLE;
                    Map<Integer, MultiDisplayDragMoveIndicatorSurface> map = this.dragIndicators.get(Integer.valueOf(runningTaskInfo2.taskId));
                    if ((map != null && map.containsKey(Integer.valueOf(iIntValue))) || visibility != MultiDisplayDragMoveIndicatorSurface.Visibility.INVISIBLE) {
                        Rect rectConvertGlobalDpToLocalPxForRect = MultiDisplayDragMoveBoundsCalculator.convertGlobalDpToLocalPxForRect(rectF, displayLayout);
                        Map<Integer, Map<Integer, MultiDisplayDragMoveIndicatorSurface>> map2 = this.dragIndicators;
                        Integer numValueOf = Integer.valueOf(runningTaskInfo2.taskId);
                        Map<Integer, MultiDisplayDragMoveIndicatorSurface> linkedHashMap = map2.get(numValueOf);
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap<>();
                            map2.put(numValueOf, linkedHashMap);
                        }
                        Map<Integer, MultiDisplayDragMoveIndicatorSurface> map3 = linkedHashMap;
                        MultiDisplayDragMoveIndicatorSurface multiDisplayDragMoveIndicatorSurface = map3.get(Integer.valueOf(iIntValue));
                        if (multiDisplayDragMoveIndicatorSurface != null) {
                            multiDisplayDragMoveIndicatorSurface.relayout(rectConvertGlobalDpToLocalPxForRect, transaction, visibility);
                        } else {
                            MultiDisplayDragMoveIndicatorSurface multiDisplayDragMoveIndicatorSurfaceCreate = this.indicatorSurfaceFactory.create(displayContext, surfaceControl);
                            multiDisplayDragMoveIndicatorSurfaceCreate.show(transaction, runningTaskInfo2, this.rootTaskDisplayAreaOrganizer, iIntValue, rectConvertGlobalDpToLocalPxForRect, visibility, displayLayout.densityDpi() / iDensityDpi);
                            map3.put(Integer.valueOf(iIntValue), multiDisplayDragMoveIndicatorSurfaceCreate);
                            runningTaskInfo2 = runningTaskInfo;
                        }
                    }
                }
            }
        }
    }
}
