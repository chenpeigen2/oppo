package dagger.internal;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SetBuilder {
    public List contributions;

    public static SetBuilder newSetBuilder(int i) {
        SetBuilder setBuilder = new SetBuilder();
        setBuilder.contributions = new ArrayList(i);
        VarHandle.storeStoreFence();
        return setBuilder;
    }

    public final void add(Object obj) {
        List list = this.contributions;
        obj.getClass();
        list.add(obj);
    }

    public final void addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        this.contributions.addAll(collection);
    }

    public final Set build() {
        return this.contributions.isEmpty() ? Collections.EMPTY_SET : ((ArrayList) this.contributions).size() == 1 ? Collections.singleton(((ArrayList) this.contributions).get(0)) : Collections.unmodifiableSet(new HashSet(this.contributions));
    }
}
