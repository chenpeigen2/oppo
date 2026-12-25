package com.android.systemui.controls.management;

import android.service.controls.Control;
import android.text.TextUtils;
import android.util.ArrayMap;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.controls.ControlStatus;
import com.android.systemui.controls.controller.ControlInfo;
import com.android.systemui.controls.management.ControlsModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AllModel implements ControlsModel {
    private final List<ControlStatus> controls;
    private final ControlsModel.ControlsModelCallback controlsModelCallback;
    private final List<ElementWrapper> elements;
    private final CharSequence emptyZoneString;
    private final List<String> favoriteIds;
    public boolean modified;
    private final Void moveHelper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OrderedMap implements Map, KMutableMap {
        private final Map<Object, Object> map;
        private final List<Object> orderedKeys = new ArrayList();

        public OrderedMap(Map<Object, Object> map) {
            this.map = map;
        }

        @Override // java.util.Map
        public final void clear() {
            this.orderedKeys.clear();
            this.map.clear();
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            return this.map.containsKey(obj);
        }

        @Override // java.util.Map
        public final boolean containsValue(Object obj) {
            return this.map.containsValue(obj);
        }

        @Override // java.util.Map
        public final /* bridge */ Set entrySet() {
            return getEntries();
        }

        @Override // java.util.Map
        public Object get(Object obj) {
            return this.map.get(obj);
        }

        public Set<Map.Entry<Object, Object>> getEntries() {
            return this.map.entrySet();
        }

        public Set<Object> getKeys() {
            return this.map.keySet();
        }

        public final List<Object> getOrderedKeys() {
            return this.orderedKeys;
        }

        public int getSize() {
            return this.map.size();
        }

        public Collection<Object> getValues() {
            return this.map.values();
        }

        @Override // java.util.Map
        public final boolean isEmpty() {
            return this.map.isEmpty();
        }

        @Override // java.util.Map
        public final /* bridge */ Set keySet() {
            return getKeys();
        }

        @Override // java.util.Map
        public Object put(Object obj, Object obj2) {
            if (!this.map.containsKey(obj)) {
                this.orderedKeys.add(obj);
            }
            return this.map.put(obj, obj2);
        }

        @Override // java.util.Map
        public void putAll(Map<Object, Object> map) {
            this.map.putAll(map);
        }

        @Override // java.util.Map
        public Object remove(Object obj) {
            Object objRemove = this.map.remove(obj);
            if (objRemove != null) {
                this.orderedKeys.remove(obj);
            }
            return objRemove;
        }

        @Override // java.util.Map
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.Map
        public final /* bridge */ Collection values() {
            return getValues();
        }
    }

    public AllModel(List<ControlStatus> list, List<String> list2, CharSequence charSequence, ControlsModel.ControlsModelCallback controlsModelCallback) {
        this.controls = list;
        this.emptyZoneString = charSequence;
        this.controlsModelCallback = controlsModelCallback;
        HashSet hashSet = new HashSet();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(((ControlStatus) it.next()).getControl().getControlId());
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (hashSet.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        this.favoriteIds = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        List<ControlStatus> list3 = this.controls;
        OrderedMap orderedMap = new OrderedMap(new ArrayMap());
        for (Object obj2 : list3) {
            String zone = ((ControlStatus) obj2).getControl().getZone();
            zone = zone == null ? "" : zone;
            Object arrayList2 = orderedMap.get(zone);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                orderedMap.put(zone, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<Object> it2 = orderedMap.getOrderedKeys().iterator();
        Sequence sequence = null;
        while (it2.hasNext()) {
            CharSequence charSequence2 = (CharSequence) it2.next();
            Sequence map = SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence((Iterable) MapsKt__MapsKt.getValue(orderedMap, charSequence2)), new AllModel$$ExternalSyntheticLambda0());
            if (TextUtils.isEmpty(charSequence2)) {
                sequence = map;
            } else {
                charSequence2.getClass();
                arrayList3.add(new ZoneNameWrapper(charSequence2));
                CollectionsKt__MutableCollectionsKt.addAll(arrayList3, map);
            }
        }
        if (sequence != null) {
            if (orderedMap.getSize() != 1) {
                arrayList3.add(new ZoneNameWrapper(this.emptyZoneString));
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, sequence);
        }
        this.elements = arrayList3;
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public /* bridge */ /* synthetic */ void attachAdapter(RecyclerView.Adapter adapter) {
        super.attachAdapter(adapter);
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public void changeFavoriteStatus(String str, boolean z) {
        Object next;
        ControlStatus controlStatus;
        Iterator<T> it = getElements().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ElementWrapper elementWrapper = (ElementWrapper) next;
            if ((elementWrapper instanceof ControlStatusWrapper) && Intrinsics.areEqual(((ControlStatusWrapper) elementWrapper).getControlStatus().getControl().getControlId(), str)) {
                break;
            }
        }
        ControlStatusWrapper controlStatusWrapper = (ControlStatusWrapper) next;
        if (controlStatusWrapper == null || (controlStatus = controlStatusWrapper.getControlStatus()) == null || z != controlStatus.getFavorite()) {
            List<String> list = this.favoriteIds;
            if (z ? list.add(str) : list.remove(str)) {
                if (!this.modified) {
                    this.modified = true;
                    this.controlsModelCallback.onFirstChange();
                }
                this.controlsModelCallback.onChange();
            }
            if (controlStatusWrapper != null) {
                controlStatusWrapper.getControlStatus().setFavorite(z);
            }
        }
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public List<ElementWrapper> getElements() {
        return this.elements;
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public List<ControlInfo> getFavorites() {
        Object next;
        List<String> list = this.favoriteIds;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Iterator<T> it = this.controls.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((ControlStatus) next).getControl().getControlId(), str)) {
                    break;
                }
            }
            ControlStatus controlStatus = (ControlStatus) next;
            Control control = controlStatus != null ? controlStatus.getControl() : null;
            ControlInfo controlInfoFromControl = control != null ? ControlInfo.Companion.fromControl(control) : null;
            if (controlInfoFromControl != null) {
                arrayList.add(controlInfoFromControl);
            }
        }
        return arrayList;
    }

    @Override // com.android.systemui.controls.management.ControlsModel
    public /* bridge */ /* synthetic */ ControlsModel.MoveHelper getMoveHelper() {
        return (ControlsModel.MoveHelper) m5686getMoveHelper();
    }

    /* renamed from: getMoveHelper, reason: collision with other method in class */
    public Void m5686getMoveHelper() {
        return this.moveHelper;
    }
}
