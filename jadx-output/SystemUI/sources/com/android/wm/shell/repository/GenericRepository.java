package com.android.wm.shell.repository;

import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface GenericRepository<Key, Item> {
    static /* synthetic */ boolean executeOn$default(GenericRepository genericRepository, Object obj, boolean z, Function1 function1, int i, Object obj2) {
        if (obj2 != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: executeOn");
            return false;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return genericRepository.executeOn(obj, z, function1);
    }

    static /* synthetic */ boolean insert$default(GenericRepository genericRepository, Object obj, Object obj2, boolean z, int i, Object obj3) {
        if (obj3 != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: insert");
            return false;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return genericRepository.insert((GenericRepository) obj, obj2, z);
    }

    boolean delete(Key key);

    void dump();

    default boolean executeOn(Key key, boolean z, Function1 function1) {
        Item itemFind = find((GenericRepository<Key, Item>) key);
        return itemFind != null ? ((Boolean) function1.invoke(itemFind)).booleanValue() : z;
    }

    Item find(Key key);

    List<Item> find(Function2 function2);

    boolean insert(Key key, Item item, boolean z);

    boolean insert(Key key, Function0 function0, boolean z);

    boolean update(Key key, Function1 function1);

    static /* synthetic */ boolean insert$default(GenericRepository genericRepository, Object obj, Function0 function0, boolean z, int i, Object obj2) {
        if (obj2 != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: insert");
            return false;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return genericRepository.insert((GenericRepository) obj, function0, z);
    }
}
