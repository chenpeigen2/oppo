package com.android.wm.shell.pip2.phone;

import android.annotation.Nullable;
import android.app.TaskInfo;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Trace;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.MultiDisplayDragMoveBoundsCalculator;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipDisplayTransferHandler implements PipTransitionState.PipTransitionStateChangedListener {
    static final String ORIGIN_DISPLAY_ID_KEY = "origin_display_id";
    private static final String TAG = "PipDisplayTransferHandler";
    static final String TARGET_DISPLAY_ID_KEY = "target_display_id";
    private final Context mContext;
    private final DisplayController mDisplayController;
    private boolean mIsMirrorShown;
    private final PipBoundsAlgorithm mPipBoundsAlgorithm;
    private final PipBoundsState mPipBoundsState;
    private final PipDesktopState mPipDesktopState;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private PipResizeAnimatorSupplier mPipResizeAnimatorSupplier;
    private final PipScheduler mPipScheduler;
    private PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    private final PipTransitionState mPipTransitionState;
    private final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    private PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    int mTargetDisplayId;
    boolean mWaitingForDisplayTransfer;
    boolean mPipRemovedMidDisplayTransfer = false;
    ArrayMap<Integer, SurfaceControl> mOnDragMirrorPerDisplayId = new ArrayMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    interface PipResizeAnimatorSupplier {
        PipResizeAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, @Nullable SurfaceControl.Transaction transaction, @Nullable SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, int i, float f);
    }

    public PipDisplayTransferHandler(Context context, PipTransitionState pipTransitionState, PipScheduler pipScheduler, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, PipBoundsState pipBoundsState, DisplayController displayController, PipDisplayLayoutState pipDisplayLayoutState, PipBoundsAlgorithm pipBoundsAlgorithm, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipDesktopState pipDesktopState) {
        this.mContext = context;
        this.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        this.mPipScheduler = pipScheduler;
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mPipBoundsState = pipBoundsState;
        this.mDisplayController = displayController;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipDesktopState = pipDesktopState;
        this.mPipResizeAnimatorSupplier = new PipDisplayTransferHandler$$ExternalSyntheticLambda0();
    }

    private boolean canShowMirrorForDisplay(int i, int i2, DisplayLayout displayLayout, RectF rectF) {
        return i != i2 && RectF.intersects(rectF, displayLayout.globalBoundsDp()) && this.mDisplayController.isDisplayInTopology(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPipTransitionStateChanged$0(Rect rect) {
        if (this.mPipRemovedMidDisplayTransfer) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -614944987941553675L, 4L, TAG, Long.valueOf(this.mTargetDisplayId));
            }
            this.mPipScheduler.scheduleFinishPipBoundsChange(this.mPipBoundsState.getBounds());
            this.mPipBoundsState.setHasUserResizedPip(false);
            this.mWaitingForDisplayTransfer = false;
            this.mPipRemovedMidDisplayTransfer = false;
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5267307907399404687L, 4L, TAG, Long.valueOf(this.mTargetDisplayId));
        }
        this.mPipScheduler.scheduleFinishPipBoundsChange(rect);
        this.mPipTransitionState.setState(4);
        this.mPipBoundsState.setHasUserResizedPip(true);
        this.mWaitingForDisplayTransfer = false;
    }

    private void snapBoundsWithinMinMaxSize(Rect rect) {
        float snapFraction = this.mPipBoundsAlgorithm.getSnapAlgorithm().getSnapFraction(rect, this.mPipBoundsAlgorithm.getMovementBounds(rect), this.mPipBoundsState.getStashedState());
        Point minSize = this.mPipBoundsState.getMinSize();
        Point maxSize = this.mPipBoundsState.getMaxSize();
        int iWidth = rect.width();
        int iHeight = rect.height();
        if (rect.width() < minSize.x || rect.height() < minSize.y) {
            iWidth = minSize.x;
            iHeight = minSize.y;
        } else if (rect.width() > maxSize.x || rect.height() > maxSize.y) {
            iWidth = maxSize.x;
            iHeight = maxSize.y;
        }
        if (!this.mPipDesktopState.isFreeFloatingPipEnabled()) {
            rect.set(0, 0, iWidth, iHeight);
            this.mPipBoundsAlgorithm.getSnapAlgorithm().applySnapFraction(rect, this.mPipBoundsAlgorithm.getMovementBounds(rect), snapFraction, this.mPipBoundsState.getStashedState(), this.mPipBoundsState.getStashOffset(), this.mPipDisplayLayoutState.getDisplayBounds(), this.mPipDisplayLayoutState.getDisplayLayout().stableInsets());
        } else {
            int i = rect.left;
            int i2 = rect.top;
            rect.set(i, i2, iWidth + i, iHeight + i2);
        }
    }

    public boolean isMirrorShown() {
        return this.mIsMirrorShown;
    }

    public boolean isPipRemovedMidDisplayTransfer(TransitionInfo transitionInfo) {
        if (TransitionUtil.isClosingType(transitionInfo.getType()) && this.mWaitingForDisplayTransfer && this.mPipTransitionState.getPipTaskInfo() != null) {
            int i = this.mPipTransitionState.getPipTaskInfo().taskId;
            Iterator it = transitionInfo.getChanges().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                TransitionInfo.Change change = (TransitionInfo.Change) it.next();
                if (change.getTaskInfo() != null && change.getTaskInfo().taskId == i && TransitionUtil.isClosingMode(change.getMode())) {
                    this.mPipRemovedMidDisplayTransfer = true;
                    break;
                }
            }
        }
        return this.mPipRemovedMidDisplayTransfer;
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, @Nullable Bundle bundle) {
        if (i2 == 5) {
            if (bundle.containsKey(ORIGIN_DISPLAY_ID_KEY) && bundle.containsKey(TARGET_DISPLAY_ID_KEY)) {
                int i3 = bundle.getInt(ORIGIN_DISPLAY_ID_KEY);
                int i4 = bundle.getInt(TARGET_DISPLAY_ID_KEY);
                this.mTargetDisplayId = i4;
                if (i3 == i4) {
                    return;
                }
                this.mWaitingForDisplayTransfer = true;
                this.mPipScheduler.scheduleMoveToDisplay(i4, (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class));
                return;
            }
            return;
        }
        if (i2 != 6) {
            if (i2 != 9) {
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3459479120988418435L, 0L, TAG);
            }
            removeMirrors();
            return;
        }
        if (this.mWaitingForDisplayTransfer) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -21192042610607075L, 4L, TAG, Long.valueOf(this.mTargetDisplayId));
            }
            SurfaceControl pinnedTaskLeash = this.mPipTransitionState.getPinnedTaskLeash();
            TaskInfo pipTaskInfo = this.mPipTransitionState.getPipTaskInfo();
            TaskInfo pipCandidateTaskInfo = this.mPipTransitionState.getPipCandidateTaskInfo();
            int i5 = bundle.getInt("animating_bounds_change_duration", 0);
            SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) bundle.getParcelable("pip_start_tx", SurfaceControl.Transaction.class);
            SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) bundle.getParcelable("pip_finish_tx", SurfaceControl.Transaction.class);
            Rect rect = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
            Trace.instant(32L, "PipDisplayTransferHandler#changingPipBounds");
            this.mPipSurfaceTransactionHelper.round(transaction, pinnedTaskLeash, true).shadow(transaction, pinnedTaskLeash, true);
            this.mPipTransitionState.setState(8);
            this.mPipTransitionState.setState(9);
            this.mPipTransitionState.setPinnedTaskLeash(pinnedTaskLeash);
            this.mPipTransitionState.setPipTaskInfo(pipTaskInfo);
            this.mPipTransitionState.setPipCandidateTaskInfo(pipCandidateTaskInfo);
            PipResizeAnimator pipResizeAnimator = this.mPipResizeAnimatorSupplier.get(this.mContext, this.mPipSurfaceTransactionHelper, pinnedTaskLeash, transaction, transaction2, rect, this.mPipBoundsState.getBounds(), rect, i5, 0.0f);
            PipDisplayTransferHandler$$ExternalSyntheticLambda1 pipDisplayTransferHandler$$ExternalSyntheticLambda1 = new PipDisplayTransferHandler$$ExternalSyntheticLambda1();
            pipDisplayTransferHandler$$ExternalSyntheticLambda1.f$0 = this;
            pipDisplayTransferHandler$$ExternalSyntheticLambda1.f$1 = rect;
            VarHandle.storeStoreFence();
            pipResizeAnimator.setAnimationEndCallback(pipDisplayTransferHandler$$ExternalSyntheticLambda1);
            pipResizeAnimator.start();
        }
    }

    public void removeMirrors() {
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        Iterator<SurfaceControl> it = this.mOnDragMirrorPerDisplayId.values().iterator();
        while (it.hasNext()) {
            transaction.remove(it.next());
        }
        transaction.apply();
        this.mOnDragMirrorPerDisplayId.clear();
    }

    public void scheduleMovePipToDisplay(int i, int i2, Rect rect) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 649798471064894821L, 20L, TAG, Long.valueOf(i), Long.valueOf(i2));
        }
        this.mPipDisplayLayoutState.setDisplayId(i2);
        this.mPipDisplayLayoutState.setDisplayLayout(this.mDisplayController.getDisplayLayout(i2));
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.updateMinMaxSize(pipBoundsState.getAspectRatio());
        this.mPipBoundsState.setBounds(rect);
        this.mPipBoundsAlgorithm.snapToMovementBoundsEdge(rect, this.mDisplayController.getDisplayLayout(i2));
        snapBoundsWithinMinMaxSize(rect);
        Bundle bundle = new Bundle();
        bundle.putInt(ORIGIN_DISPLAY_ID_KEY, i);
        bundle.putInt(TARGET_DISPLAY_ID_KEY, i2);
        bundle.putParcelable("pip_dest_bounds", rect);
        this.mPipTransitionState.lambda$postState$0(5, bundle);
    }

    public void setPipResizeAnimatorSupplier(PipResizeAnimatorSupplier pipResizeAnimatorSupplier) {
        this.mPipResizeAnimatorSupplier = pipResizeAnimatorSupplier;
    }

    public void setSurfaceControlTransactionFactory(PipSurfaceTransactionHelper.SurfaceControlTransactionFactory surfaceControlTransactionFactory) {
        this.mSurfaceControlTransactionFactory = surfaceControlTransactionFactory;
    }

    public void setSurfaceTransactionHelper(PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
    }

    public void showDragMirrorOnConnectedDisplays(RectF rectF, int i) {
        SurfaceControl surfaceControlMirrorSurface;
        SurfaceControl.Transaction transaction = this.mSurfaceControlTransactionFactory.getTransaction();
        this.mIsMirrorShown = false;
        if (this.mDisplayController.isDisplayInTopology(i)) {
            for (int i2 : this.mRootTaskDisplayAreaOrganizer.getDisplayIds()) {
                DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i2);
                if (displayLayout != null) {
                    boolean zCanShowMirrorForDisplay = canShowMirrorForDisplay(i2, i, displayLayout, rectF);
                    ArrayMap<Integer, SurfaceControl> arrayMap = this.mOnDragMirrorPerDisplayId;
                    if (zCanShowMirrorForDisplay) {
                        if (arrayMap.containsKey(Integer.valueOf(i2))) {
                            surfaceControlMirrorSurface = this.mOnDragMirrorPerDisplayId.get(Integer.valueOf(i2));
                        } else {
                            surfaceControlMirrorSurface = SurfaceControl.mirrorSurface(this.mPipTransitionState.getPinnedTaskLeash());
                            this.mOnDragMirrorPerDisplayId.put(Integer.valueOf(i2), surfaceControlMirrorSurface);
                        }
                        this.mPipSurfaceTransactionHelper.setPipTransformations(surfaceControlMirrorSurface, transaction, this.mPipBoundsState.getBounds(), MultiDisplayDragMoveBoundsCalculator.convertGlobalDpToLocalPxForRect(rectF, displayLayout), 0.0f).setMirrorTransformations(transaction, surfaceControlMirrorSurface);
                        this.mRootTaskDisplayAreaOrganizer.reparentToDisplayArea(i2, surfaceControlMirrorSurface, transaction);
                        this.mIsMirrorShown = true;
                    } else if (arrayMap.containsKey(Integer.valueOf(i2))) {
                        transaction.hide(this.mOnDragMirrorPerDisplayId.get(Integer.valueOf(i2)));
                    }
                }
            }
            transaction.apply();
        }
    }
}
