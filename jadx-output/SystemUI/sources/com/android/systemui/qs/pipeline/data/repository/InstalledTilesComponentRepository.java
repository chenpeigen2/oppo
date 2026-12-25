package com.android.systemui.qs.pipeline.data.repository;

import android.content.pm.ServiceInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface InstalledTilesComponentRepository {
    Flow getInstalledTilesComponents(int i);

    List<ServiceInfo> getInstalledTilesServiceInfos(int i);

    default Object reloadInstalledTilesComponent(Continuation continuation) {
        return Unit.INSTANCE;
    }
}
