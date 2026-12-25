package com.oplus.systemui.volume;

import android.view.accessibility.AccessibilityManager;
import com.oplus.systemui.volume.OplusVolumeDialogImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusVolumeDialogImpl$$ExternalSyntheticLambda3 implements AccessibilityManager.AccessibilityServicesStateChangeListener {
    public /* synthetic */ OplusVolumeDialogImpl f$0;

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener
    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        OplusVolumeDialogImpl oplusVolumeDialogImpl = this.f$0;
        OplusVolumeDialogImpl.H h = oplusVolumeDialogImpl.mHandler;
        OplusVolumeDialogImpl$$ExternalSyntheticLambda0 oplusVolumeDialogImpl$$ExternalSyntheticLambda0 = new OplusVolumeDialogImpl$$ExternalSyntheticLambda0(4);
        oplusVolumeDialogImpl$$ExternalSyntheticLambda0.f$0 = oplusVolumeDialogImpl;
        VarHandle.storeStoreFence();
        h.post(oplusVolumeDialogImpl$$ExternalSyntheticLambda0);
    }
}
