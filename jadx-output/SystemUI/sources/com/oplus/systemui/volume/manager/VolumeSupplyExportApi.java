package com.oplus.systemui.volume.manager;

import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeSupplyExportApi {
    public static final VolumeSupplyExportApi INSTANCE = new VolumeSupplyExportApi();
    private static final String TAG = "VolumeSupplyExportApi";
    private static KeyguardStateController mKeyguardStateController;
    private static OplusVolumeDialogImpl mOplusVolumeDialogImpl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class VolumePanelResult {
        private final String message;
        public final boolean success;

        public VolumePanelResult(boolean z, String str) {
            this.success = z;
            this.message = str;
        }

        public final String component2() {
            return this.message;
        }

        public final VolumePanelResult copy(boolean z, String str) {
            return new VolumePanelResult(z, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VolumePanelResult)) {
                return false;
            }
            VolumePanelResult volumePanelResult = (VolumePanelResult) obj;
            return this.success == volumePanelResult.success && Intrinsics.areEqual(this.message, volumePanelResult.message);
        }

        public final String getMessage() {
            return this.message;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public final int hashCode() {
            int iHashCode = Boolean.hashCode(this.success) * 31;
            String str = this.message;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "VolumePanelResult(success=" + this.success + ", message=" + this.message + ")";
        }
    }

    public static final void dismissVolumeDialog() {
        OplusVolumeDialogImpl oplusVolumeDialogImpl = mOplusVolumeDialogImpl;
        if (oplusVolumeDialogImpl == null) {
            LogUtil.w$default(LogUtil.TAG_VOLUME, TAG, "dismissVolumeDialog: OplusVolumeDialogImpl is null", null, 8);
        } else {
            LogUtil.i$default(LogUtil.TAG_VOLUME, TAG, "dismissVolumeDialog reason=2", null, 8);
            oplusVolumeDialogImpl.dismiss(2);
        }
    }

    private final KeyguardStateController getKeyguardStateController() {
        if (mKeyguardStateController == null) {
            mKeyguardStateController = (KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class);
        }
        return mKeyguardStateController;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.oplus.systemui.volume.manager.VolumeSupplyExportApi.VolumePanelResult showVolumePanel(int r9) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.volume.manager.VolumeSupplyExportApi.showVolumePanel(int):com.oplus.systemui.volume.manager.VolumeSupplyExportApi$VolumePanelResult");
    }

    public final boolean getVolumeDialogIsExpand() {
        OplusVolumeDialogImpl oplusVolumeDialogImpl = mOplusVolumeDialogImpl;
        if (oplusVolumeDialogImpl == null) {
            return false;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            Log.d("SystemUi--Volume", "VolumeSupplyExportApi-->".concat(" getVolumeDialog mExpanded = " + oplusVolumeDialogImpl.getExpandedState()));
        }
        return oplusVolumeDialogImpl.getExpandedState().booleanValue();
    }

    public final void notifyVolumeDialogIsExpandChanged() {
        KeyguardStateController keyguardStateController = getKeyguardStateController();
        if (keyguardStateController == null || !keyguardStateController.isVisible()) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_VOLUME, TAG, " notifyVolumeDialogIsExpandChanged ", null, 8);
        ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).updateFingerprintListeningState(2);
    }

    public final void setOplusVolumeDialogImpl(OplusVolumeDialogImpl oplusVolumeDialogImpl) {
        mOplusVolumeDialogImpl = oplusVolumeDialogImpl;
    }
}
