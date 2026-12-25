package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.view.View;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.oplus.systemui.volume.utils.material.VolumeBgBlurChainLog;
import com.oplus.systemui.volume.view.OplusVolumeDialogView;
import com.oplus.systemui.volume.view.OplusVolumeDialogView$initODICaptionsH$1;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VolumePlatformBlurSession {
    private final Context context;
    public boolean engineAcquired;
    private final Host host;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Host {
        View dialogView();

        void forEachBarBlurHost(Function1 function1);
    }

    public VolumePlatformBlurSession(Context context, Host host) {
        this.context = context;
        this.host = host;
    }

    public final boolean activeBlurService() {
        boolean z = false;
        if (!VolumeBlurManager.isVolumePlatformBlurEnabled(this.context)) {
            return false;
        }
        if (this.engineAcquired) {
            return true;
        }
        if (!VolumeBlurManager.activateVolumePlatformBlurEngine(this.context)) {
            VolumeBgBlurChainLog.Phase phase = VolumeBgBlurChainLog.Phase.CREATE;
            View viewDialogView = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).dialogView();
            OplusVolumeDialogView.CustomDialog volumeDialog = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getVolumeDialog();
            VolumeBgBlurChainLog.log$default(phase, "VolumePlatformBlurSession.prepareEngine", viewDialogView, VolumeBgBlurChainLog.SURFACE_ENGINE, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("activateFailed showing=", " expanded=", volumeDialog != null && volumeDialog.isShowing(), ((OplusVolumeDialogView$initODICaptionsH$1) ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.volumeBgBlurHost).isExpanded()), 32);
            return false;
        }
        this.engineAcquired = true;
        VolumeBlurManager.setVolumeSliderBlurWanted(true);
        VolumeBgBlurChainLog.Phase phase2 = VolumeBgBlurChainLog.Phase.CREATE;
        View viewDialogView2 = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).dialogView();
        OplusVolumeDialogView.CustomDialog volumeDialog2 = ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.getVolumeDialog();
        if (volumeDialog2 != null && volumeDialog2.isShowing()) {
            z = true;
        }
        VolumeBgBlurChainLog.log$default(phase2, "VolumePlatformBlurSession.prepareEngine", viewDialogView2, VolumeBgBlurChainLog.SURFACE_ENGINE, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("acquireEngine showing=", " expanded=", z, ((OplusVolumeDialogView$initODICaptionsH$1) ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.volumeBgBlurHost).isExpanded()), 32);
        return true;
    }

    public final void clearResources(boolean z) {
        VolumeBgBlurChainLog.Phase phase = VolumeBgBlurChainLog.Phase.RELEASE;
        VolumeBgBlurChainLog.log$default(phase, "VolumePlatformBlurSession.clearResources", ((OplusVolumeDialogView$initODICaptionsH$1) this.host).dialogView(), VolumeBgBlurChainLog.SURFACE_ENGINE, PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("panel=true bars=true expectDetach=", " platform=", z, VolumeBlurManager.isVolumePlatformBlurEnabled(this.context)), 32);
        VolumeBlurManager.setVolumeSliderBlurWanted(false);
        if (this.engineAcquired) {
            this.engineAcquired = false;
            VolumeBlurManager.setVolumePlatformBlurActive(false);
            VolumeBgBlurChainLog.log$default(phase, "VolumePlatformBlurSession.releaseEngine", ((OplusVolumeDialogView$initODICaptionsH$1) this.host).dialogView(), VolumeBgBlurChainLog.SURFACE_ENGINE, "reason=clearResources", 32);
        }
        boolean zIsVolumePlatformBlurEnabled = VolumeBlurManager.isVolumePlatformBlurEnabled(this.context);
        Host host = this.host;
        if (zIsVolumePlatformBlurEnabled) {
            VolumeBlurManager.releaseVolumePlatformAutoBlur(((OplusVolumeDialogView$initODICaptionsH$1) host).dialogView());
        } else {
            View viewDialogView = ((OplusVolumeDialogView$initODICaptionsH$1) host).dialogView();
            if (viewDialogView != null) {
                viewDialogView.setBackground(null);
            }
        }
        ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.blurHostHelper.clearPanelBackgroundCache();
        boolean zIsVolumePlatformBlurEnabled2 = VolumeBlurManager.isVolumePlatformBlurEnabled(this.context);
        if (zIsVolumePlatformBlurEnabled2) {
            ((OplusVolumeDialogView$initODICaptionsH$1) this.host).forEachBarBlurHost(new VolumePlatformBlurSession$$ExternalSyntheticLambda0());
        }
        VolumeBlurManager.barPanelBottomAmount = 0.0f;
        ((OplusVolumeDialogView$initODICaptionsH$1) this.host).this$0.blurHostHelper.onBarBackgroundsCleared(zIsVolumePlatformBlurEnabled2);
    }
}
