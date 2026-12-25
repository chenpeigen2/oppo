package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Reflection;
import kotlin.text.CharsKt__CharJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewModelStore {
    private final Map<Object, ViewModel> map = new LinkedHashMap();

    public final void clear() {
        Map map = MapsKt__MapsKt.toMap(this.map);
        this.map.clear();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((ViewModel) it.next()).clear$lifecycle_viewmodel();
        }
    }

    public final ViewModel get(Object obj) {
        return this.map.get(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends ViewModel> T getOrPut(Object obj, Function0 function0) {
        Map<Object, ViewModel> map = this.map;
        Object objInvoke = map.get(obj);
        if (objInvoke == null) {
            objInvoke = function0.invoke();
            map.put(obj, objInvoke);
        }
        return (T) objInvoke;
    }

    public final Set<Object> keys() {
        return CollectionsKt___CollectionsKt.toSet(this.map.keySet());
    }

    public final void put(Object obj, ViewModel viewModel) {
        ViewModel viewModelPut = this.map.put(obj, viewModel);
        if (viewModelPut != null) {
            viewModelPut.clear$lifecycle_viewmodel();
        }
    }

    public String toString() {
        String simpleName = Reflection.getOrCreateKotlinClass(ViewModelStore.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "ViewModelStore";
        }
        int iHashCode = hashCode();
        CharsKt__CharJVMKt.checkRadix(16);
        return simpleName + '@' + Integer.toString(iHashCode, 16) + "(keys=" + keys() + ')';
    }
}
