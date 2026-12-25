package com.android.wm.shell.transition;

import android.graphics.Rect;
import android.util.ArrayMap;
import android.util.RotationUtils;
import android.util.Slog;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.shared.CounterRotator;
import com.android.wm.shell.shared.TransitionUtil;
import com.oplus.splitscreen.observer.DisplayFoldObserver;
import com.oplus.transition.OplusAnimationController;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class CounterRotatorHelper {
    private static final String TAG = "CounterRotatorHelper";
    private int mLastRotationDelta;
    private final ArrayMap<WindowContainerToken, CounterRotator> mRotatorMap = new ArrayMap<>();
    private final Rect mLastDisplayBounds = new Rect();

    private static boolean isLandscapeBounds(Rect rect) {
        return rect != null && rect.width() > rect.height();
    }

    private static boolean isTabletOrUnfoldedLargeFold() {
        if (TransitionAnimationUtil.isTabletDevice()) {
            return true;
        }
        return (!TransitionAnimationUtil.isFoldDevice() || TransitionAnimationUtil.isFlipDevice() || DisplayFoldObserver.getInstance().mDisplayFolded) ? false : true;
    }

    private static boolean shouldSkipWindowingLayerUnrotate(TransitionInfo transitionInfo, TransitionInfo.Change change, TransitionInfo.Change change2, TransitionInfo.Change change3) {
        int layerId;
        if (isTabletOrUnfoldedLargeFold() && TransitionUtil.isOpeningType(transitionInfo.getType()) && OplusAnimationController.isRemoteFromSysUIQS(transitionInfo) && change.getMode() == 4 && change.getTaskInfo() != null && change.getTaskInfo().getWindowingMode() == 1 && isLandscapeBounds(change.getStartAbsBounds()) && change2 != null) {
            SurfaceControl leash = change2.getLeash();
            SurfaceControl leash2 = change3.getLeash();
            if (leash != null && leash2 != null && leash.isValid() && leash2.isValid() && (layerId = leash.getLayerId()) > 0 && layerId == leash2.getLayerId()) {
                return true;
            }
        }
        return false;
    }

    public void cleanUp(SurfaceControl.Transaction transaction) {
        int size = this.mRotatorMap.size();
        while (true) {
            size--;
            ArrayMap<WindowContainerToken, CounterRotator> arrayMap = this.mRotatorMap;
            if (size < 0) {
                arrayMap.clear();
                this.mLastRotationDelta = 0;
                return;
            }
            arrayMap.valueAt(size).cleanUp(transaction);
        }
    }

    public Rect getEndBoundsInStartRotation(TransitionInfo.Change change) {
        if (this.mLastRotationDelta == 0) {
            return change.getEndAbsBounds();
        }
        Rect rect = new Rect(change.getEndAbsBounds());
        RotationUtils.rotateBounds(rect, this.mLastDisplayBounds, this.mLastRotationDelta);
        return rect;
    }

    public void handleClosingChanges(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, TransitionInfo.Change change) {
        int iDeltaRotation = RotationUtils.deltaRotation(change.getStartRotation(), change.getEndRotation());
        Rect endAbsBounds = change.getEndAbsBounds();
        int iWidth = endAbsBounds.width();
        int iHeight = endAbsBounds.height();
        this.mLastRotationDelta = iDeltaRotation;
        this.mLastDisplayBounds.set(endAbsBounds);
        List changes = transitionInfo.getChanges();
        int size = changes.size();
        for (int i = size - 1; i >= 0; i--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) changes.get(i);
            WindowContainerToken parent = change2.getParent();
            if (TransitionUtil.isClosingType(change2.getMode()) && TransitionInfo.isIndependent(change2, transitionInfo) && parent != null && transitionInfo.getChange(parent) != null && transitionInfo.getChange(parent).getLeash() != null && transitionInfo.getChange(parent).getLeash().isValid()) {
                if (change2.getMode() == 2 && TransitionAnimationUtil.isCanvasTask(change2) && FlexibleTaskTransitionUtils.isForceFlexibleSeamlessTransition(transitionInfo) && change2.getStartRotation() != change2.getEndRotation()) {
                    transaction.hide(change2.getLeash());
                } else if (shouldSkipWindowingLayerUnrotate(transitionInfo, change2, transitionInfo.getChange(parent), change)) {
                    Slog.d(TAG, "skip Unrotate on windowing layer, change=" + change2);
                } else {
                    CounterRotator counterRotator = this.mRotatorMap.get(parent);
                    if (counterRotator == null) {
                        counterRotator = new CounterRotator();
                        counterRotator.setup(transaction, transitionInfo.getChange(parent).getLeash(), iDeltaRotation, iWidth, iHeight);
                        SurfaceControl surface = counterRotator.getSurface();
                        if (surface != null) {
                            transaction.setLayer(surface, (change2.getFlags() & 2) == 0 ? size - i : -1);
                        }
                        this.mRotatorMap.put(parent, counterRotator);
                    }
                    counterRotator.addChild(transaction, change2.getLeash());
                }
            }
        }
    }

    public boolean isRotated(TransitionInfo.Change change) {
        return this.mLastRotationDelta != 0 && this.mRotatorMap.containsKey(change.getParent());
    }
}
