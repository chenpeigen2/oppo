package com.oplus.systemui.volume.subDisplay;

import android.view.accessibility.AccessibilityManager;
import com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumeDialogImplSubDisplay$$ExternalSyntheticLambda1 implements AccessibilityManager.AccessibilityServicesStateChangeListener {
    public /* synthetic */ VolumeDialogImplSubDisplay f$0;

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener
    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.f$0;
        VolumeDialogImplSubDisplay.H h = volumeDialogImplSubDisplay.mHandler;
        VolumeDialogImplSubDisplay$$ExternalSyntheticLambda4 volumeDialogImplSubDisplay$$ExternalSyntheticLambda4 = new VolumeDialogImplSubDisplay$$ExternalSyntheticLambda4(1);
        volumeDialogImplSubDisplay$$ExternalSyntheticLambda4.f$0 = volumeDialogImplSubDisplay;
        VarHandle.storeStoreFence();
        h.post(volumeDialogImplSubDisplay$$ExternalSyntheticLambda4);
    }
}
