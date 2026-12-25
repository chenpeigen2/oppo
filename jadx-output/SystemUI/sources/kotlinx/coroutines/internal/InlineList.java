package kotlinx.coroutines.internal;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class InlineList {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static <E> Object m11157constructorimpl(Object obj) {
        return obj;
    }

    /* renamed from: forEachReversed-impl, reason: not valid java name */
    public static final void m11158forEachReversedimpl(Object obj, Function1 function1) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof ArrayList)) {
            function1.invoke(obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                function1.invoke(arrayList.get(size));
            }
        }
    }

    /* renamed from: plus-FjFbRPM, reason: not valid java name */
    public static final Object m11159plusFjFbRPM(Object obj, Object obj2) {
        if (obj == null) {
            return m11157constructorimpl(obj2);
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return m11157constructorimpl(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return m11157constructorimpl(arrayList);
    }
}
