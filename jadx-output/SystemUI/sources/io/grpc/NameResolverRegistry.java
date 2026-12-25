package io.grpc;

import com.google.common.collect.ImmutableMap;
import io.grpc.ServiceProviders;
import io.grpc.internal.DnsNameResolverProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NameResolverRegistry {
    public static NameResolverRegistry instance;
    public static final Logger logger = Logger.getLogger(NameResolverRegistry.class.getName());
    public final LinkedHashSet allProviders = new LinkedHashSet();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NameResolverPriorityAccessor implements ServiceProviders.PriorityAccessor {
        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final int getPriority(Object obj) {
            ((NameResolverProvider) obj).getClass();
            return 5;
        }

        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final boolean isAvailable(Object obj) {
            ((NameResolverProvider) obj).getClass();
            return true;
        }
    }

    public NameResolverRegistry() {
        ImmutableMap.of();
    }

    public static synchronized NameResolverRegistry getDefaultRegistry() {
        try {
            if (instance == null) {
                List<NameResolverProvider> listLoadAll = ServiceProviders.loadAll(NameResolverProvider.class, getHardCodedClasses(), NameResolverProvider.class.getClassLoader(), new NameResolverPriorityAccessor());
                if (listLoadAll.isEmpty()) {
                    logger.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                instance = new NameResolverRegistry();
                for (NameResolverProvider nameResolverProvider : listLoadAll) {
                    logger.fine("Service loader found " + nameResolverProvider);
                    instance.addProvider(nameResolverProvider);
                }
                instance.refreshProviders();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public static List<Class<?>> getHardCodedClasses() {
        ArrayList arrayList = new ArrayList();
        try {
            boolean z = DnsNameResolverProvider.IS_ANDROID;
            arrayList.add(DnsNameResolverProvider.class);
        } catch (ClassNotFoundException e) {
            logger.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final synchronized void addProvider(NameResolverProvider nameResolverProvider) {
        nameResolverProvider.getClass();
        this.allProviders.add(nameResolverProvider);
    }

    public final synchronized void refreshProviders() {
        try {
            HashMap map = new HashMap();
            Iterator it = this.allProviders.iterator();
            char c = 0;
            while (it.hasNext()) {
                NameResolverProvider nameResolverProvider = (NameResolverProvider) it.next();
                String scheme = nameResolverProvider.getScheme();
                if (((NameResolverProvider) map.get(scheme)) == null) {
                    map.put(scheme, nameResolverProvider);
                }
                if (c < 5) {
                    nameResolverProvider.getScheme();
                    c = 5;
                }
            }
            ImmutableMap.copyOf((Map) map);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void register(NameResolverProvider nameResolverProvider) {
        addProvider(nameResolverProvider);
        refreshProviders();
    }
}
