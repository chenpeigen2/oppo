package com.android.systemui.qs.tiles.impl.custom.data.repository;

import android.content.ComponentName;
import android.os.UserHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CustomTileDefaultsRepository {
    Flow defaults(UserHandle userHandle);

    void requestNewDefaults(UserHandle userHandle, ComponentName componentName, boolean z);
}
