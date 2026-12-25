package com.android.systemui.volume.panel.ui.layout;

import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelState;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultComponentsLayoutManager implements ComponentsLayoutManager {
    private final String bottomBar;
    private final Collection<String> footerComponents;
    private final Collection<String> headerComponents;

    public DefaultComponentsLayoutManager(String str, Collection<String> collection, Collection<String> collection2) {
        this.bottomBar = str;
        this.headerComponents = collection;
        this.footerComponents = collection2;
    }

    @Override // com.android.systemui.volume.panel.ui.layout.ComponentsLayoutManager
    public ComponentsLayout layout(VolumePanelState volumePanelState, Collection<ComponentState> collection) {
        Object next;
        Collection<ComponentState> collection2 = collection;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection2) {
            ComponentState componentState = (ComponentState) obj;
            if (!this.headerComponents.contains(componentState.getKey()) && !this.footerComponents.contains(componentState.getKey()) && !Intrinsics.areEqual(componentState.getKey(), this.bottomBar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : collection2) {
            if (this.headerComponents.contains(((ComponentState) obj2).getKey())) {
                arrayList2.add(obj2);
            }
        }
        DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1 defaultComponentsLayoutManager$layout$$inlined$sortedBy$1 = new DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1(0);
        defaultComponentsLayoutManager$layout$$inlined$sortedBy$1.this$0 = this;
        VarHandle.storeStoreFence();
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, defaultComponentsLayoutManager$layout$$inlined$sortedBy$1);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : collection2) {
            if (this.footerComponents.contains(((ComponentState) obj3).getKey())) {
                arrayList3.add(obj3);
            }
        }
        DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1 defaultComponentsLayoutManager$layout$$inlined$sortedBy$12 = new DefaultComponentsLayoutManager$layout$$inlined$sortedBy$1(1);
        defaultComponentsLayoutManager$layout$$inlined$sortedBy$12.this$0 = this;
        VarHandle.storeStoreFence();
        List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(arrayList3, defaultComponentsLayoutManager$layout$$inlined$sortedBy$12);
        List listSortedWith3 = CollectionsKt___CollectionsKt.sortedWith(arrayList, new DefaultComponentsLayoutManager$layout$$inlined$sortedBy$3());
        Iterator<T> it = collection2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((ComponentState) next).getKey(), this.bottomBar)) {
                break;
            }
        }
        ComponentState componentState2 = (ComponentState) next;
        if (componentState2 != null) {
            return new ComponentsLayout(listSortedWith, listSortedWith3, listSortedWith2, componentState2);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("VolumePanelComponents.BOTTOM_BAR must be present in the default components layout.");
        return null;
    }
}
