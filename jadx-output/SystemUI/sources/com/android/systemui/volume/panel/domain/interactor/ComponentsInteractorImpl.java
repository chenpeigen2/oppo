package com.android.systemui.volume.panel.domain.interactor;

import com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria;
import com.android.systemui.volume.panel.shared.VolumePanelLogger;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import javax.inject.Provider;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ComponentsInteractorImpl implements ComponentsInteractor {
    private final Flow components;
    private final Map<String, Provider> criteriaByKey;
    private final VolumePanelLogger logger;

    public ComponentsInteractorImpl(Collection<String> collection, Provider provider, CoroutineScope coroutineScope, VolumePanelLogger volumePanelLogger, Map<String, Provider> map) {
        this.logger = volumePanelLogger;
        this.criteriaByKey = map;
        Collection<String> collection2 = collection;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10));
        for (String str : collection2) {
            Provider provider2 = this.criteriaByKey.get(str);
            if (provider2 == null) {
                provider2 = provider;
            }
            Flow flowOnEach = FlowKt.onEach(FlowKt.conflate(FlowKt.distinctUntilChanged(((ComponentAvailabilityCriteria) provider2.get()).isAvailable())), new ComponentsInteractorImpl$components$1$1(this, str, null));
            ComponentsInteractorImpl$components$lambda$1$$inlined$map$1 componentsInteractorImpl$components$lambda$1$$inlined$map$1 = new ComponentsInteractorImpl$components$lambda$1$$inlined$map$1();
            componentsInteractorImpl$components$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = flowOnEach;
            componentsInteractorImpl$components$lambda$1$$inlined$map$1.$componentKey$inlined = str;
            VarHandle.storeStoreFence();
            arrayList.add(componentsInteractorImpl$components$lambda$1$$inlined$map$1);
        }
        Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(arrayList).toArray(new Flow[0]);
        ComponentsInteractorImpl$special$$inlined$combine$1 componentsInteractorImpl$special$$inlined$combine$1 = new ComponentsInteractorImpl$special$$inlined$combine$1();
        componentsInteractorImpl$special$$inlined$combine$1.$flowArray$inlined = flowArr;
        VarHandle.storeStoreFence();
        this.components = FlowKt.filterNotNull(FlowKt.stateIn(componentsInteractorImpl$special$$inlined$combine$1, coroutineScope, SharingStarted.Companion.getEagerly(), null));
    }

    @Override // com.android.systemui.volume.panel.domain.interactor.ComponentsInteractor
    public Flow getComponents() {
        return this.components;
    }
}
