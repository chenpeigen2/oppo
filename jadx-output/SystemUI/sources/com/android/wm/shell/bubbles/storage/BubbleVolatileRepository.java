package com.android.wm.shell.bubbles.storage;

import android.content.pm.LauncherApps;
import android.os.UserHandle;
import android.util.SparseArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.bubbles.ShortcutKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BubbleVolatileRepository {
    private final LauncherApps launcherApps;
    private SparseArray<List<BubbleEntity>> entitiesByUser = new SparseArray<>();
    private int capacity = 16;

    public BubbleVolatileRepository(LauncherApps launcherApps) {
        this.launcherApps = launcherApps;
    }

    private final void cache(List<BubbleEntity> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            BubbleEntity bubbleEntity = (BubbleEntity) obj;
            ShortcutKey shortcutKey = new ShortcutKey(bubbleEntity.getUserId(), bubbleEntity.getPackageName());
            Object arrayList = linkedHashMap.get(shortcutKey);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(shortcutKey, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ShortcutKey shortcutKey2 = (ShortcutKey) entry.getKey();
            List list2 = (List) entry.getValue();
            LauncherApps launcherApps = this.launcherApps;
            String pkg = shortcutKey2.getPkg();
            List list3 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList2.add(((BubbleEntity) it.next()).getShortcutId());
            }
            launcherApps.cacheShortcuts(pkg, arrayList2, UserHandle.of(shortcutKey2.getUserId()), 1);
        }
    }

    @VisibleForTesting
    public static /* synthetic */ void getCapacity$annotations() {
    }

    private final synchronized boolean removeBubblesForUserWithParent(final int i, int i2) {
        if (this.entitiesByUser.get(i2) == null) {
            return false;
        }
        return this.entitiesByUser.get(i2).removeIf(new Predicate() { // from class: com.android.wm.shell.bubbles.storage.BubbleVolatileRepository.removeBubblesForUserWithParent.1
            @Override // java.util.function.Predicate
            public final boolean test(BubbleEntity bubbleEntity) {
                return bubbleEntity.getUserId() == i;
            }
        });
    }

    private final void uncache(List<BubbleEntity> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            BubbleEntity bubbleEntity = (BubbleEntity) obj;
            ShortcutKey shortcutKey = new ShortcutKey(bubbleEntity.getUserId(), bubbleEntity.getPackageName());
            Object arrayList = linkedHashMap.get(shortcutKey);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(shortcutKey, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ShortcutKey shortcutKey2 = (ShortcutKey) entry.getKey();
            List list2 = (List) entry.getValue();
            LauncherApps launcherApps = this.launcherApps;
            String pkg = shortcutKey2.getPkg();
            List list3 = list2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                arrayList2.add(((BubbleEntity) it.next()).getShortcutId());
            }
            launcherApps.uncacheShortcuts(pkg, arrayList2, UserHandle.of(shortcutKey2.getUserId()), 1);
        }
    }

    public final synchronized void addBubbles(int i, List<BubbleEntity> list) {
        try {
            if (list.isEmpty()) {
                return;
            }
            List<BubbleEntity> entities = getEntities(i);
            List listTakeLast = CollectionsKt___CollectionsKt.takeLast(list, this.capacity);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listTakeLast) {
                final BubbleEntity bubbleEntity = (BubbleEntity) obj;
                if (!entities.removeIf(new Predicate() { // from class: com.android.wm.shell.bubbles.storage.BubbleVolatileRepository$addBubbles$uniqueBubbles$1$1
                    @Override // java.util.function.Predicate
                    public final boolean test(BubbleEntity bubbleEntity2) {
                        return Intrinsics.areEqual(bubbleEntity.getKey(), bubbleEntity2.getKey());
                    }
                })) {
                    arrayList.add(obj);
                }
            }
            int size = (entities.size() + listTakeLast.size()) - this.capacity;
            if (size > 0) {
                uncache(CollectionsKt___CollectionsKt.take(entities, size));
                entities = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.drop(entities, size));
            }
            entities.addAll(listTakeLast);
            this.entitiesByUser.put(i, entities);
            cache(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized SparseArray<List<BubbleEntity>> getBubbles() {
        SparseArray<List<BubbleEntity>> sparseArray;
        sparseArray = new SparseArray<>();
        int size = this.entitiesByUser.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.entitiesByUser.keyAt(i);
            List<BubbleEntity> listValueAt = this.entitiesByUser.valueAt(i);
            listValueAt.getClass();
            sparseArray.put(iKeyAt, CollectionsKt___CollectionsKt.toList(listValueAt));
        }
        return sparseArray;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    public final synchronized List<BubbleEntity> getEntities(int i) {
        List<BubbleEntity> arrayList;
        arrayList = this.entitiesByUser.get(i);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.entitiesByUser.put(i, arrayList);
        }
        return arrayList;
    }

    public final synchronized void removeBubbles(int i, List<BubbleEntity> list) {
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                final BubbleEntity bubbleEntity = (BubbleEntity) obj;
                if (getEntities(i).removeIf(new Predicate() { // from class: com.android.wm.shell.bubbles.storage.BubbleVolatileRepository$removeBubbles$1$1
                    @Override // java.util.function.Predicate
                    public final boolean test(BubbleEntity bubbleEntity2) {
                        return Intrinsics.areEqual(bubbleEntity.getKey(), bubbleEntity2.getKey());
                    }
                })) {
                    arrayList.add(obj);
                }
            }
            uncache(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean removeBubblesForUser(int i, int i2) {
        if (i2 != -1) {
            return removeBubblesForUserWithParent(i, i2);
        }
        List<BubbleEntity> list = this.entitiesByUser.get(i);
        this.entitiesByUser.remove(i);
        return list != null;
    }

    public final synchronized boolean sanitizeBubbles(final List<Integer> list) {
        int size = this.entitiesByUser.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.entitiesByUser.keyAt(i);
            boolean zContains = list.contains(Integer.valueOf(iKeyAt));
            SparseArray<List<BubbleEntity>> sparseArray = this.entitiesByUser;
            if (!zContains) {
                sparseArray.remove(iKeyAt);
                return true;
            }
            if (sparseArray.get(iKeyAt) != null) {
                return this.entitiesByUser.get(iKeyAt).removeIf(new Predicate() { // from class: com.android.wm.shell.bubbles.storage.BubbleVolatileRepository.sanitizeBubbles.1
                    @Override // java.util.function.Predicate
                    public final boolean test(BubbleEntity bubbleEntity) {
                        return !list.contains(Integer.valueOf(bubbleEntity.getUserId()));
                    }
                });
            }
        }
        return false;
    }

    public final void setCapacity(int i) {
        this.capacity = i;
    }
}
