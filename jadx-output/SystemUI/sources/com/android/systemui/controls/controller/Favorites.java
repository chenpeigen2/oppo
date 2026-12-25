package com.android.systemui.controls.controller;

import android.content.ComponentName;
import android.service.controls.Control;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Favorites {
    public static final Favorites INSTANCE = new Favorites();
    private static Map<ComponentName, ? extends List<StructureInfo>> favMap = MapsKt__MapsKt.emptyMap();

    public static void clear() {
        favMap = MapsKt__MapsKt.emptyMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean addFavorite(android.content.ComponentName r4, java.lang.CharSequence r5, com.android.systemui.controls.controller.ControlInfo r6) {
        /*
            r3 = this;
            java.util.List r0 = r3.getControlsForComponent(r4)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L14
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L14
            goto L34
        L14:
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r0.next()
            com.android.systemui.controls.controller.ControlInfo r1 = (com.android.systemui.controls.controller.ControlInfo) r1
            java.lang.String r1 = r1.getControlId()
            java.lang.String r2 = r6.getControlId()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L18
            r3 = 0
            return r3
        L34:
            java.util.Map<android.content.ComponentName, ? extends java.util.List<com.android.systemui.controls.controller.StructureInfo>> r0 = com.android.systemui.controls.controller.Favorites.favMap
            java.lang.Object r0 = r0.get(r4)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L62
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L44:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r0.next()
            r2 = r1
            com.android.systemui.controls.controller.StructureInfo r2 = (com.android.systemui.controls.controller.StructureInfo) r2
            java.lang.CharSequence r2 = r2.getStructure()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r2 == 0) goto L44
            goto L5d
        L5c:
            r1 = 0
        L5d:
            com.android.systemui.controls.controller.StructureInfo r1 = (com.android.systemui.controls.controller.StructureInfo) r1
            if (r1 == 0) goto L62
            goto L6b
        L62:
            com.android.systemui.controls.controller.StructureInfo r1 = new com.android.systemui.controls.controller.StructureInfo
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            r1.<init>(r4, r5, r0)
        L6b:
            java.util.List r4 = r1.getControls()
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.List r4 = kotlin.collections.CollectionsKt___CollectionsKt.plus(r4, r6)
            com.android.systemui.controls.controller.StructureInfo r4 = com.android.systemui.controls.controller.StructureInfo.copy$default(r1, r4)
            r3.replaceControls(r4)
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.controls.controller.Favorites.addFavorite(android.content.ComponentName, java.lang.CharSequence, com.android.systemui.controls.controller.ControlInfo):boolean");
    }

    public final List<StructureInfo> getAllStructures() {
        Map<ComponentName, ? extends List<StructureInfo>> map = favMap;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<ComponentName, ? extends List<StructureInfo>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, it.next().getValue());
        }
        return arrayList;
    }

    public final List<ControlInfo> getControlsForComponent(ComponentName componentName) {
        List<StructureInfo> structuresForComponent = getStructuresForComponent(componentName);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = structuresForComponent.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((StructureInfo) it.next()).getControls());
        }
        return arrayList;
    }

    public final List<ControlInfo> getControlsForStructure(StructureInfo structureInfo) {
        Object next;
        List<ControlInfo> controls;
        Iterator<T> it = getStructuresForComponent(structureInfo.getComponentName()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((StructureInfo) next).getStructure(), structureInfo.getStructure())) {
                break;
            }
        }
        StructureInfo structureInfo2 = (StructureInfo) next;
        return (structureInfo2 == null || (controls = structureInfo2.getControls()) == null) ? CollectionsKt__CollectionsKt.emptyList() : controls;
    }

    public final List<StructureInfo> getStructuresForComponent(ComponentName componentName) {
        List<StructureInfo> list = favMap.get(componentName);
        return list == null ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    public final void load(List<StructureInfo> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            ComponentName componentName = ((StructureInfo) obj).getComponentName();
            Object arrayList = linkedHashMap.get(componentName);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(componentName, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        favMap = linkedHashMap;
    }

    public final boolean removeStructures(ComponentName componentName) {
        Map<ComponentName, ? extends List<StructureInfo>> mutableMap = MapsKt__MapsKt.toMutableMap(favMap);
        boolean z = mutableMap.remove(componentName) != null;
        favMap = mutableMap;
        return z;
    }

    public final void replaceControls(StructureInfo structureInfo) {
        Map<ComponentName, ? extends List<StructureInfo>> mutableMap = MapsKt__MapsKt.toMutableMap(favMap);
        ArrayList arrayList = new ArrayList();
        ComponentName componentName = structureInfo.getComponentName();
        boolean z = false;
        for (StructureInfo structureInfo2 : getStructuresForComponent(componentName)) {
            if (Intrinsics.areEqual(structureInfo2.getStructure(), structureInfo.getStructure())) {
                z = true;
                structureInfo2 = structureInfo;
            }
            if (!structureInfo2.getControls().isEmpty()) {
                arrayList.add(structureInfo2);
            }
        }
        if (!z && !structureInfo.getControls().isEmpty()) {
            arrayList.add(structureInfo);
        }
        mutableMap.put(componentName, arrayList);
        favMap = mutableMap;
    }

    public final boolean updateControls(ComponentName componentName, List<Control> list) {
        Pair pair;
        List<Control> list2 = list;
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Object obj : list2) {
            linkedHashMap.put(((Control) obj).getControlId(), obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        boolean z = false;
        for (StructureInfo structureInfo : getStructuresForComponent(componentName)) {
            for (ControlInfo controlInfoCopy : structureInfo.getControls()) {
                Control control = (Control) linkedHashMap.get(controlInfoCopy.getControlId());
                if (control != null) {
                    if (!Intrinsics.areEqual(control.getTitle(), controlInfoCopy.getControlTitle()) || !Intrinsics.areEqual(control.getSubtitle(), controlInfoCopy.getControlSubtitle()) || control.getDeviceType() != controlInfoCopy.getDeviceType()) {
                        controlInfoCopy = controlInfoCopy.copy(controlInfoCopy.controlId, control.getTitle(), control.getSubtitle(), control.getDeviceType());
                        z = true;
                    }
                    CharSequence structure = control.getStructure();
                    if (structure == null) {
                        structure = "";
                    }
                    if (!Intrinsics.areEqual(structureInfo.getStructure(), structure)) {
                        z = true;
                    }
                    pair = new Pair(structure, controlInfoCopy);
                } else {
                    pair = new Pair(structureInfo.getStructure(), controlInfoCopy);
                }
                CharSequence charSequence = (CharSequence) pair.component1();
                ControlInfo controlInfo = (ControlInfo) pair.component2();
                Object arrayList = linkedHashMap2.get(charSequence);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap2.put(charSequence, arrayList);
                }
                ((List) arrayList).add(controlInfo);
            }
        }
        if (!z) {
            return false;
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            arrayList2.add(new StructureInfo(componentName, (CharSequence) entry.getKey(), (List) entry.getValue()));
        }
        Map<ComponentName, ? extends List<StructureInfo>> mutableMap = MapsKt__MapsKt.toMutableMap(favMap);
        mutableMap.put(componentName, arrayList2);
        favMap = mutableMap;
        return true;
    }
}
