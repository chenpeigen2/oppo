package com.android.systemui.controls.ui;

import android.content.ComponentName;
import com.android.systemui.plugins.ActivityStarter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsUiControllerImpl$startRemovingApp$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ CharSequence $appName;
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        ControlsUiControllerImpl.access$showAppRemovalDialog(this.this$0, this.$componentName, this.$appName);
        return true;
    }
}
