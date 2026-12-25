package com.android.wm.shell.pip2.phone.transition;

import android.graphics.Rect;
import android.os.IBinder;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.Transitions;
import com.oplus.pip.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipDisplayChangeObserver implements Transitions.TransitionObserver {
    private static final String TAG = "PipDisplayChangeObserver";
    private final ArrayMap<IBinder, TransitionInfo> mDisplayChangeTransitions = new ArrayMap<>();
    private final PipBoundsState mPipBoundsState;
    private final PipTransitionState mPipTransitionState;

    public PipDisplayChangeObserver(PipTransitionState pipTransitionState, PipBoundsState pipBoundsState) {
        this.mPipTransitionState = pipTransitionState;
        this.mPipBoundsState = pipBoundsState;
    }

    private void onDisplayChangeFinished(TransitionInfo transitionInfo) {
        this.mPipTransitionState.setIsDisplayChangeScheduled(false);
        TransitionInfo.Change pipChange = PipTransitionUtils.getPipChange(transitionInfo);
        if (pipChange == null || !this.mPipTransitionState.isInPip()) {
            return;
        }
        Rect endAbsBounds = pipChange.getEndAbsBounds();
        Rect displayBounds = this.mPipBoundsState.getDisplayBounds();
        if (displayBounds.contains(endAbsBounds) || !displayBounds.contains(this.mPipBoundsState.getBounds())) {
            this.mPipBoundsState.setBounds(endAbsBounds);
            this.mPipTransitionState.setState(7);
            return;
        }
        LogUtil.logD(TAG, "Ignore stale PiP display-change bounds endBounds=" + endAbsBounds + " displayBounds=" + displayBounds + " currentBounds=" + this.mPipBoundsState.getBounds());
    }

    private void onDisplayChangeStarting(TransitionInfo transitionInfo) {
        this.mPipTransitionState.setIsDisplayChangeScheduled(false);
        if (PipTransitionUtils.getPipChange(transitionInfo) == null || !this.mPipTransitionState.isPipStateIdle()) {
            return;
        }
        this.mPipTransitionState.lambda$postState$0(5, CommunalWidgetHost$$ExternalSyntheticOutline0.m(0, ""));
    }

    public ArrayMap<IBinder, TransitionInfo> getDisplayChangeTransitions() {
        return this.mDisplayChangeTransitions;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(IBinder iBinder, boolean z) {
        if (this.mDisplayChangeTransitions.containsKey(iBinder)) {
            onDisplayChangeFinished(this.mDisplayChangeTransitions.get(iBinder));
            this.mDisplayChangeTransitions.remove(iBinder);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        if (this.mDisplayChangeTransitions.containsKey(iBinder)) {
            onDisplayChangeFinished(this.mDisplayChangeTransitions.get(iBinder));
            this.mDisplayChangeTransitions.remove(iBinder);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (TransitionUtil.hasDisplayChange(transitionInfo)) {
            this.mDisplayChangeTransitions.put(iBinder, transitionInfo);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionStarting(IBinder iBinder) {
        if (this.mDisplayChangeTransitions.containsKey(iBinder)) {
            onDisplayChangeStarting(this.mDisplayChangeTransitions.get(iBinder));
        }
    }
}
