package io.grpc;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class ServiceProviders {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: io.grpc.ServiceProviders$1, reason: invalid class name */
    public final class AnonymousClass1 implements Comparator {
        public /* synthetic */ PriorityAccessor val$priorityAccessor;

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int priority = this.val$priorityAccessor.getPriority(obj) - this.val$priorityAccessor.getPriority(obj2);
            return priority != 0 ? priority : obj.getClass().getName().compareTo(obj2.getClass().getName());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PriorityAccessor {
        int getPriority(Object obj);

        boolean isAvailable(Object obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList, java.util.List] */
    public static List loadAll(Class cls, Iterable iterable, ClassLoader classLoader, PriorityAccessor priorityAccessor) throws ClassNotFoundException {
        ?? Load;
        try {
            Class.forName("android.app.Application", false, classLoader);
            Load = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                Class cls2 = (Class) it.next();
                Object objNewInstance = null;
                try {
                    Class[] clsArr = new Class[0];
                    objNewInstance = cls2.asSubclass(cls).getConstructor(null).newInstance(null);
                } catch (ClassCastException unused) {
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", cls2.getName(), th), th);
                }
                if (objNewInstance != null) {
                    Load.add(objNewInstance);
                }
            }
        } catch (Exception unused2) {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(cls, classLoader);
            Load = !serviceLoaderLoad.iterator().hasNext() ? ServiceLoader.load(cls) : serviceLoaderLoad;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : Load) {
            if (priorityAccessor.isAvailable(obj)) {
                arrayList.add(obj);
            }
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.val$priorityAccessor = priorityAccessor;
        VarHandle.storeStoreFence();
        Collections.sort(arrayList, Collections.reverseOrder(anonymousClass1));
        return Collections.unmodifiableList(arrayList);
    }
}
