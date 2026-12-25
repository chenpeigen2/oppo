package com.oplus.pip2;

import android.app.TaskInfo;
import android.content.ComponentName;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemProperties;
import android.util.ArraySet;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionUtils;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipController;
import com.android.wm.shell.pip2.phone.PipScheduler;
import com.android.wm.shell.pip2.phone.PipTransition$$ExternalSyntheticLambda1;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.transition.Transitions;
import com.google.android.collect.Sets;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.pip.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusPipShellExt implements Transitions.TransitionObserver {
    public static final Set EXPAND_PIP_ACTIVE_PKG = Sets.newArraySet(new String[]{"tv.accedo.airtel.wynk"});
    public static volatile OplusPipShellExt sOplusPipShellExt;
    public Rect mCachedUserPipBounds;
    public ComponentName mCachedUserPipComponent;
    public int mCachedUserPipRotation;
    public ArraySet mLeashRotationTransitions;
    public PipTransition$$ExternalSyntheticLambda1 mPipAnimationOngoing;
    public PipBoundsAlgorithm mPipBoundsAlgorithm;
    public PipBoundsState mPipBoundsState;
    public PipController mPipController;
    public PipScheduler mPipScheduler;
    public PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    public PipTransitionState mPipTransitionState;
    public volatile IBinder mRecentToPipTransition;
    public PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    public Transitions mTransitions;

    public static OplusPipShellExt getInstance() {
        if (sOplusPipShellExt == null) {
            synchronized (OplusPipShellExt.class) {
                try {
                    if (sOplusPipShellExt == null) {
                        OplusPipShellExt oplusPipShellExt = new OplusPipShellExt();
                        SystemProperties.getBoolean("ro.oplus.lightos", false);
                        oplusPipShellExt.mLeashRotationTransitions = new ArraySet();
                        oplusPipShellExt.mCachedUserPipBounds = new Rect();
                        oplusPipShellExt.mCachedUserPipRotation = -1;
                        VarHandle.storeStoreFence();
                        sOplusPipShellExt = oplusPipShellExt;
                    }
                } finally {
                }
            }
        }
        return sOplusPipShellExt;
    }

    public static boolean interceptEnterPip(TransitionRequestInfo transitionRequestInfo) {
        return (transitionRequestInfo == null || transitionRequestInfo.getTriggerTask() == null || transitionRequestInfo.getRemoteTransition() == null || !FlexibleTaskTransitionUtils.SYSUI_PLUGIN_DEBUG_NAME.equals(transitionRequestInfo.getRemoteTransition().getDebugName())) ? false : true;
    }

    public static long pipSession(TaskInfo taskInfo) {
        try {
            Bundle bundleOplusExtraBundle = FlexibleUtils.oplusExtraBundle(taskInfo);
            if (bundleOplusExtraBundle != null && bundleOplusExtraBundle.containsKey("oplus.pip.session_id")) {
                long j = bundleOplusExtraBundle.getLong("oplus.pip.session_id", 0L);
                if (j != 0 && j != Long.MIN_VALUE) {
                    return j;
                }
                LogUtil.logE("OplusPipShellExt", "pipSession invalid taskId=" + taskInfo.taskId + " session=" + j);
                return 0L;
            }
            StringBuilder sb = new StringBuilder("pipSession unavailable taskId=");
            sb.append(taskInfo.taskId);
            sb.append(" reason=");
            sb.append(bundleOplusExtraBundle == null ? "extra_unavailable" : "key_missing");
            LogUtil.logE("OplusPipShellExt", sb.toString());
            return 0L;
        } catch (Exception e) {
            LogUtil.logE("OplusPipShellExt", "pipSession read failed taskId=" + taskInfo.taskId + " exception=" + e);
            return 0L;
        }
    }

    public final void handleExitingPipOnTransitionAbort(TransitionInfo transitionInfo) {
        if (transitionInfo != null && this.mPipTransitionState.getState() == 8) {
            int type = transitionInfo.getType();
            if (type == 1001 || type == 1002) {
                LogUtil.logD("OplusPipShellExt", "handleExitingPipOnTransitionAbort: reset EXITING_PIP to EXITED_PIP, transition #" + transitionInfo.getDebugId());
                this.mPipTransitionState.setState(9);
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
        PipTransitionState pipTransitionState;
        if (this.mLeashRotationTransitions.contains(iBinder)) {
            if (this.mPipController != null && (pipTransitionState = this.mPipTransitionState) != null && pipTransitionState.isInFixedRotation()) {
                LogUtil.logD("OplusPipShellExt", "leash rotation done, reuse PipController display-change refresh");
                this.mPipController.refreshPipBoundsAfterDisplayRotated();
            }
            this.mLeashRotationTransitions.remove(iBinder);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        if (this.mLeashRotationTransitions.remove(iBinder)) {
            this.mLeashRotationTransitions.add(iBinder2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
    
        if (com.android.wm.shell.shared.TransitionUtil.hasDisplayChange(r4) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        if (r2.mPipTransitionState.isInFixedRotation() == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008f, code lost:
    
        if (r2.mPipTransitionState.isEnterPipScheduled() != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0097, code lost:
    
        if (r2.mPipTransitionState.isInPip() == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0099, code lost:
    
        r4 = com.android.wm.shell.pip2.phone.transition.PipTransitionUtils.getPipChange(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009d, code lost:
    
        if (r4 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a0, code lost:
    
        r4 = r4.getEndAbsBounds();
        r5 = r2.mPipBoundsState.getDisplayBounds();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        if (r5.contains(r4) != false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ba, code lost:
    
        if (r5.contains(r2.mPipBoundsState.getBounds()) == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTransitionReady(android.os.IBinder r3, android.window.TransitionInfo r4, android.view.SurfaceControl.Transaction r5, android.view.SurfaceControl.Transaction r6) {
        /*
            r2 = this;
            if (r3 == 0) goto Lc1
            if (r4 != 0) goto L6
            goto Lc1
        L6:
            int r5 = r4.getFlags()
            r5 = r5 & 128(0x80, float:1.8E-43)
            r6 = 1
            if (r5 == 0) goto L10
            goto L26
        L10:
            com.android.wm.shell.transition.Transitions r5 = r2.mTransitions
            if (r5 == 0) goto L2c
            com.android.wm.shell.recents.RecentsTransitionHandler r5 = r5.getRecentsTransitionHandler()
            if (r5 == 0) goto L2c
            com.android.wm.shell.transition.Transitions r5 = r2.mTransitions
            com.android.wm.shell.recents.RecentsTransitionHandler r5 = r5.getRecentsTransitionHandler()
            com.android.wm.shell.recents.RecentsTransitionHandler$RecentsController r5 = r5.getRecentController(r3)
            if (r5 == 0) goto L2c
        L26:
            com.android.wm.shell.pip2.phone.PipTransitionState r5 = r2.mPipTransitionState
            r5.setIsRecentAnimating(r6)
            goto L42
        L2c:
            com.android.wm.shell.pip2.phone.PipTransitionState r5 = r2.mPipTransitionState
            boolean r5 = r5.isRecentAnimating()
            if (r5 == 0) goto L42
            int r5 = r4.getType()
            r0 = 10
            if (r5 == r0) goto L42
            com.android.wm.shell.pip2.phone.PipTransitionState r5 = r2.mPipTransitionState
            r0 = 0
            r5.setIsRecentAnimating(r0)
        L42:
            int r5 = com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0.m(r4, r6)
        L46:
            if (r5 < 0) goto L7b
            java.util.List r6 = r4.getChanges()
            java.lang.Object r6 = r6.get(r5)
            android.window.TransitionInfo$Change r6 = (android.window.TransitionInfo.Change) r6
            int r0 = r6.getMode()
            r1 = 6
            if (r0 != r1) goto L78
            android.window.WindowContainerToken r0 = r6.getParent()
            if (r0 != 0) goto L78
            r0 = 32
            boolean r0 = r6.hasFlags(r0)
            if (r0 != 0) goto L78
            int r0 = r6.getStartRotation()
            int r6 = r6.getEndRotation()
            if (r0 == r6) goto L78
            boolean r5 = com.android.wm.shell.shared.TransitionUtil.hasDisplayChange(r4)
            if (r5 != 0) goto L7b
            goto Lbc
        L78:
            int r5 = r5 + (-1)
            goto L46
        L7b:
            boolean r5 = com.android.wm.shell.shared.TransitionUtil.hasDisplayChange(r4)
            if (r5 == 0) goto Lc1
            com.android.wm.shell.pip2.phone.PipTransitionState r5 = r2.mPipTransitionState
            boolean r5 = r5.isInFixedRotation()
            if (r5 == 0) goto Lc1
            com.android.wm.shell.pip2.phone.PipTransitionState r5 = r2.mPipTransitionState
            boolean r5 = r5.isEnterPipScheduled()
            if (r5 != 0) goto L99
            com.android.wm.shell.pip2.phone.PipTransitionState r5 = r2.mPipTransitionState
            boolean r5 = r5.isInPip()
            if (r5 == 0) goto Lc1
        L99:
            android.window.TransitionInfo$Change r4 = com.android.wm.shell.pip2.phone.transition.PipTransitionUtils.getPipChange(r4)
            if (r4 != 0) goto La0
            goto Lc1
        La0:
            android.graphics.Rect r4 = r4.getEndAbsBounds()
            com.android.wm.shell.common.pip.PipBoundsState r5 = r2.mPipBoundsState
            android.graphics.Rect r5 = r5.getDisplayBounds()
            boolean r4 = r5.contains(r4)
            if (r4 != 0) goto Lc1
            com.android.wm.shell.common.pip.PipBoundsState r4 = r2.mPipBoundsState
            android.graphics.Rect r4 = r4.getBounds()
            boolean r4 = r5.contains(r4)
            if (r4 == 0) goto Lc1
        Lbc:
            android.util.ArraySet r2 = r2.mLeashRotationTransitions
            r2.add(r3)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pip2.OplusPipShellExt.onTransitionReady(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction):void");
    }

    public void setPipController(PipController pipController) {
        this.mPipController = pipController;
    }

    public void setRecentToPipTransition(IBinder iBinder) {
        this.mRecentToPipTransition = iBinder;
    }
}
