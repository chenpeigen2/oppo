package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.compose.animation.scene.ElementKt$$ExternalSyntheticBUOutline0;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.data.model.AppData;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BundleCoordinator$bundleCountUpdater$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BundleCoordinator$bundleCountUpdater$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        int size = 0;
        BundleEntry bundleEntry = (BundleEntry) obj;
        switch (this.$r8$classId) {
            case 0:
                BundleRepository bundleRepository = bundleEntry.getBundleRepository();
                for (ListEntry listEntry : bundleEntry.getChildren()) {
                    if (listEntry instanceof NotificationEntry) {
                        size++;
                    } else if (!(listEntry instanceof GroupEntry)) {
                        ElementKt$$ExternalSyntheticBUOutline0.m("bundleCountUpdater: Unexpected ListEntry type: ", Reflection.getOrCreateKotlinClass(listEntry.getClass()).getSimpleName(), " found in bundle (key: ", bundleEntry.getKey(), ")");
                        break;
                    } else {
                        size += ((GroupEntry) listEntry).getChildren().size();
                    }
                }
                bundleRepository.setNumberOfChildren(Integer.valueOf(size));
                break;
            default:
                ArrayList arrayList = new ArrayList();
                BundleCoordinator$bundleAppDataUpdater$1.onBeforeRenderList$lambda$5$collectAppData(arrayList, bundleEntry, bundleEntry.getChildren());
                MutableStateFlow appDataList = bundleEntry.getBundleRepository().getAppDataList();
                ArrayList arrayList2 = new ArrayList();
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((AppData) obj2).getTimeAddedToBundle() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size3 = arrayList2.size();
                while (size < size3) {
                    Object obj3 = arrayList2.get(size);
                    size++;
                    AppData appData = (AppData) obj3;
                    Pair pair = new Pair(appData.getPackageName(), appData.getUser());
                    Object arrayList3 = linkedHashMap.get(pair);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap.put(pair, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (it2.hasNext()) {
                            long timeAddedToBundle = ((AppData) next).getTimeAddedToBundle();
                            do {
                                Object next2 = it2.next();
                                long timeAddedToBundle2 = ((AppData) next2).getTimeAddedToBundle();
                                if (timeAddedToBundle < timeAddedToBundle2) {
                                    next = next2;
                                    timeAddedToBundle = timeAddedToBundle2;
                                }
                            } while (it2.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    AppData appData2 = (AppData) next;
                    if (appData2 != null) {
                        arrayList4.add(appData2);
                    }
                }
                appDataList.setValue(arrayList4);
                break;
        }
        return Unit.INSTANCE;
    }
}
