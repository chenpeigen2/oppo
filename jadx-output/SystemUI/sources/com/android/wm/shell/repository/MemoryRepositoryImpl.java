package com.android.wm.shell.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MemoryRepositoryImpl<Key, Item> implements GenericRepository<Key, Item> {
    private final Function1 logger;
    private Map<Key, Item> memoryStore;

    public MemoryRepositoryImpl(Function1 function1) {
        this.logger = function1;
        this.memoryStore = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String str) {
        return Unit.INSTANCE;
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean delete(Key key) {
        return this.memoryStore.remove(key) != null;
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public void dump() {
        this.logger.invoke("Repository dump: " + this.memoryStore);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public List<Item> find(Function2 function2) {
        Set<Map.Entry<Key, Item>> setEntrySet = this.memoryStore.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            Map.Entry entry = (Map.Entry) obj;
            if (((Boolean) function2.invoke(entry.getKey(), entry.getValue())).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((Map.Entry) obj2).getValue());
        }
        return arrayList2;
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean insert(Key key, Function0 function0, boolean z) {
        if (find((MemoryRepositoryImpl<Key, Item>) key) != null && !z) {
            return false;
        }
        this.memoryStore.put(key, function0.invoke());
        return true;
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean update(Key key, Function1 function1) {
        Item itemFind = find((MemoryRepositoryImpl<Key, Item>) key);
        if (itemFind != null) {
            return GenericRepository.insert$default((GenericRepository) this, (Object) key, function1.invoke(itemFind), false, 4, (Object) null);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MemoryRepositoryImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ MemoryRepositoryImpl(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new MemoryRepositoryImpl$$ExternalSyntheticLambda0() : function1);
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public boolean insert(Key key, Item item, boolean z) {
        if (find((MemoryRepositoryImpl<Key, Item>) key) != null && !z) {
            return false;
        }
        this.memoryStore.put(key, item);
        return true;
    }

    @Override // com.android.wm.shell.repository.GenericRepository
    public Item find(Key key) {
        return this.memoryStore.get(key);
    }
}
