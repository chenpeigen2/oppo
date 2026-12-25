package com.android.systemui.statusbar.core;

import com.android.systemui.display.data.repository.PerDisplayStore;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface StatusBarInitializerStore extends PerDisplayStore {
    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    /* synthetic */ Object forDisplay(int i);

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    /* synthetic */ Object getDefaultDisplay();
}
