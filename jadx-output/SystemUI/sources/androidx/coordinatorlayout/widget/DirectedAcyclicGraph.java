package androidx.coordinatorlayout.widget;

import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools$SimplePool;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.HashSet;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DirectedAcyclicGraph {
    public SimpleArrayMap mGraph;
    public Pools$SimplePool mListPool;
    public ArrayList mSortResult;
    public HashSet mSortTmpMarked;

    private ArrayList<Object> getEmptyList() {
        ArrayList<Object> arrayList = (ArrayList) this.mListPool.acquire();
        return arrayList == null ? new ArrayList<>() : arrayList;
    }

    public final void addEdge(Object obj, Object obj2) {
        SimpleArrayMap simpleArrayMap = this.mGraph;
        if (!simpleArrayMap.containsKey(obj) || !simpleArrayMap.containsKey(obj2)) {
            Path$$ExternalSyntheticBUOutline0.m("All nodes must be present in the graph before being added as an edge");
            return;
        }
        ArrayList<Object> emptyList = (ArrayList) simpleArrayMap.get(obj);
        if (emptyList == null) {
            emptyList = getEmptyList();
            simpleArrayMap.put(obj, emptyList);
        }
        emptyList.add(obj2);
    }

    public final void dfs(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            a$$ExternalSyntheticBUOutline0.m("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) this.mGraph.get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                dfs(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public ArrayList<Object> getSortedList() {
        this.mSortResult.clear();
        this.mSortTmpMarked.clear();
        SimpleArrayMap simpleArrayMap = this.mGraph;
        int i = simpleArrayMap.size;
        for (int i2 = 0; i2 < i; i2++) {
            dfs(simpleArrayMap.keyAt(i2), this.mSortResult, this.mSortTmpMarked);
        }
        return this.mSortResult;
    }
}
