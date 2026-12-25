package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DeviceEntryFaceAuthRepositoryKt {
    public static final DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1 access$andAllFlows(List list, String str, TableLogBuffer tableLogBuffer) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add((Flow) ((Pair) it.next()).getFirst());
        }
        Flow[] flowArr = (Flow[]) CollectionsKt___CollectionsKt.toList(arrayList).toArray(new Flow[0]);
        DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1 deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1 = new DeviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1();
        deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1.$flowArray$inlined = flowArr;
        deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1.$tableLogBuffer$inlined = tableLogBuffer;
        deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1.$combinedLoggingInfo$inlined = str;
        deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1.$this_andAllFlows$inlined = list;
        VarHandle.storeStoreFence();
        return deviceEntryFaceAuthRepositoryKt$andAllFlows$$inlined$combine$1;
    }

    public static final DeviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1 access$isFalse(Flow flow) {
        DeviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1 deviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1 = new DeviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1();
        deviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return deviceEntryFaceAuthRepositoryKt$isFalse$$inlined$map$1;
    }
}
