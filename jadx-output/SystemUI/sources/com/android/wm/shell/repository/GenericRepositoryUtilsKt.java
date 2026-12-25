package com.android.wm.shell.repository;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class GenericRepositoryUtilsKt {
    public static final <Key, Item> void iterate(GenericRepository<Key, Item> genericRepository, Function2 function2, Function1 function1) {
        Iterator<T> it = genericRepository.find(function2).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public static /* synthetic */ void iterate$default(GenericRepository genericRepository, Function2 function2, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function2 = new GenericRepositoryUtilsKt$$ExternalSyntheticLambda0();
        }
        iterate(genericRepository, function2, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean iterate$lambda$0(Object obj, Object obj2) {
        return true;
    }
}
