package com.android.systemui.controls.settings;

import com.android.systemui.plugins.ActivityStarter;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsSettingsDialogManagerImpl$turnOnSettingSecurely$action$1 implements ActivityStarter.OnDismissAction {
    public /* synthetic */ Function0 $onComplete;
    public /* synthetic */ List $settings;
    public /* synthetic */ ControlsSettingsDialogManagerImpl this$0;

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public final boolean onDismiss() {
        List list = this.$settings;
        ControlsSettingsDialogManagerImpl controlsSettingsDialogManagerImpl = this.this$0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            controlsSettingsDialogManagerImpl.secureSettings.putIntForUser((String) it.next(), 1, controlsSettingsDialogManagerImpl.userTracker.getUserId());
        }
        this.$onComplete.invoke();
        return true;
    }
}
