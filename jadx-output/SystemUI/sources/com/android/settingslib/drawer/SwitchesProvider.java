package com.android.settingslib.drawer;

import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Deprecated
/* loaded from: classes3.dex */
public abstract class SwitchesProvider extends EntriesProvider {
    @Override // com.android.settingslib.drawer.EntriesProvider
    public List<? extends EntryController> createEntryControllers() {
        return createSwitchControllers();
    }

    public abstract List<SwitchController> createSwitchControllers();
}
