package com.android.settingslib.drawer;

import com.android.settingslib.drawer.EntryController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SwitchController extends EntryController implements ProviderSwitch {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MetaData extends EntryController.MetaData {
    }

    @Override // com.android.settingslib.drawer.EntryController
    public String getKey() {
        return getSwitchKey();
    }

    public abstract String getSwitchKey();

    public abstract boolean isChecked();

    public abstract void onCheckedChanged(boolean z);
}
