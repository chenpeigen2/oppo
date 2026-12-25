package com.oplus.systemui.statusbar.phone.workfile;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import com.android.systemui.shared.system.TaskStackChangeListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OPWLBHelperImpl$mTaskListener$1 implements TaskStackChangeListener {
    public /* synthetic */ OPWLBHelperImpl this$0;

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onTaskCreated(int i, ComponentName componentName) throws PackageManager.NameNotFoundException {
        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
        if (OPWLBHelperImpl.access$isPopUpEnabled(oPWLBHelperImpl)) {
            OPWLBHelperImpl.access$checkAndShowPopup(oPWLBHelperImpl, i);
        }
    }

    @Override // com.android.systemui.shared.system.TaskStackChangeListener
    public final void onTaskMovedToFront(int i) throws PackageManager.NameNotFoundException {
        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
        if (OPWLBHelperImpl.access$isPopUpEnabled(oPWLBHelperImpl)) {
            OPWLBHelperImpl.access$checkAndShowPopup(oPWLBHelperImpl, i);
        }
    }
}
