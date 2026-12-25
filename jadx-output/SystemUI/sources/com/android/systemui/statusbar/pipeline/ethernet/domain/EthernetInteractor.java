package com.android.systemui.statusbar.pipeline.ethernet.domain;

import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EthernetInteractor {
    private final Flow icon;

    public EthernetInteractor(ConnectivityRepository connectivityRepository) {
        StateFlow defaultConnections = connectivityRepository.getDefaultConnections();
        EthernetInteractor$special$$inlined$map$1 ethernetInteractor$special$$inlined$map$1 = new EthernetInteractor$special$$inlined$map$1();
        ethernetInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = defaultConnections;
        VarHandle.storeStoreFence();
        this.icon = ethernetInteractor$special$$inlined$map$1;
    }

    public final Flow getIcon() {
        return this.icon;
    }
}
