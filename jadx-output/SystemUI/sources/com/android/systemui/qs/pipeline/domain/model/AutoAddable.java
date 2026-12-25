package com.android.systemui.qs.pipeline.domain.model;

import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AutoAddable {
    Flow autoAddSignal(int i);

    AutoAddTracking getAutoAddTracking();

    String getDescription();
}
