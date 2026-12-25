package com.android.systemui.activity.data.repository;

import com.android.systemui.log.core.Logger;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ActivityManagerRepository {
    Flow createAppVisibilityFlow(int i, Logger logger, String str);

    Flow createIsAppVisibleFlow(int i, Logger logger, String str);
}
