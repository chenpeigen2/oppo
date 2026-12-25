package com.oplus.systemui.volume.subDisplay;

import android.graphics.Rect;
import android.view.View;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.AccessibilityManagerWrapper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Collections;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumeDialogImplSubDisplay$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ VolumeDialogImplSubDisplay$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        boolean z = false;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = (VolumeDialogImplSubDisplay) obj;
                volumeDialogImplSubDisplay.mShowA11yStream = volumeDialogImplSubDisplay.mAccessibilityMgr.mAccessibilityManager.isAccessibilityVolumeStreamActive();
                break;
            case 1:
                VolumeDialogImplSubDisplay volumeDialogImplSubDisplay2 = (VolumeDialogImplSubDisplay) obj;
                AccessibilityManagerWrapper accessibilityManagerWrapper = volumeDialogImplSubDisplay2.mAccessibilityMgr;
                if (accessibilityManagerWrapper != null && accessibilityManagerWrapper.mAccessibilityManager.isAccessibilityVolumeStreamActive()) {
                    z = true;
                }
                if (LogUtil.getNormalDebug()) {
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_VOLUME, "VolumeDialogImplSubDisplay", RowView$$ExternalSyntheticOutline0.m("onA11yServicesStateChanged#isA11yStreamActive=", ", mShowA11yStream=", z), volumeDialogImplSubDisplay2.mShowA11yStream);
                }
                if (z != volumeDialogImplSubDisplay2.mShowA11yStream) {
                    volumeDialogImplSubDisplay2.mControllerCallbackH.onAccessibilityModeChanged(Boolean.valueOf(z));
                    break;
                }
                break;
            default:
                View view = (View) obj;
                view.setSystemGestureExclusionRects(Collections.singletonList(new Rect(0, 0, view.getWidth(), view.getHeight())));
                break;
        }
    }
}
