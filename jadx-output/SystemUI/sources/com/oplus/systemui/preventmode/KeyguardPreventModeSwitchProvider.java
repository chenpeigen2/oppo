package com.oplus.systemui.preventmode;

import android.content.Context;
import com.android.settingslib.drawer.SwitchController;
import com.android.settingslib.drawer.SwitchesProvider;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardPreventModeSwitchProvider extends SwitchesProvider {
    @Override // com.android.settingslib.drawer.SwitchesProvider
    public List<SwitchController> createSwitchControllers() {
        Context applicationContext;
        ArrayList arrayList = new ArrayList();
        Context context = getContext();
        if (context != null && (applicationContext = context.getApplicationContext()) != null) {
            arrayList.add(new KeyguardPreventModeSwitchController(applicationContext));
        }
        return arrayList;
    }
}
