package io.grpc;

import io.grpc.ServiceProviders;
import io.grpc.internal.PickFirstLoadBalancerProvider;
import io.grpc.util.SecretRoundRobinLoadBalancerProvider$Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LoadBalancerRegistry {
    public static LoadBalancerRegistry instance;
    public LinkedHashSet allProviders;
    public LinkedHashMap effectiveProviders;
    public static final Logger logger = Logger.getLogger(LoadBalancerRegistry.class.getName());
    public static final Iterable HARDCODED_CLASSES = getHardCodedClasses();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LoadBalancerPriorityAccessor implements ServiceProviders.PriorityAccessor {
        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final int getPriority(Object obj) {
            return ((LoadBalancerProvider) obj).getPriority();
        }

        @Override // io.grpc.ServiceProviders.PriorityAccessor
        public final boolean isAvailable(Object obj) {
            ((LoadBalancerProvider) obj).getClass();
            return true;
        }
    }

    public static synchronized LoadBalancerRegistry getDefaultRegistry() {
        try {
            if (instance == null) {
                List<LoadBalancerProvider> listLoadAll = ServiceProviders.loadAll(LoadBalancerProvider.class, HARDCODED_CLASSES, LoadBalancerProvider.class.getClassLoader(), new LoadBalancerPriorityAccessor());
                LoadBalancerRegistry loadBalancerRegistry = new LoadBalancerRegistry();
                loadBalancerRegistry.allProviders = new LinkedHashSet();
                loadBalancerRegistry.effectiveProviders = new LinkedHashMap();
                VarHandle.storeStoreFence();
                instance = loadBalancerRegistry;
                for (LoadBalancerProvider loadBalancerProvider : listLoadAll) {
                    logger.fine("Service loader found " + loadBalancerProvider);
                    LoadBalancerRegistry loadBalancerRegistry2 = instance;
                    synchronized (loadBalancerRegistry2) {
                        loadBalancerProvider.getClass();
                        loadBalancerRegistry2.allProviders.add(loadBalancerProvider);
                    }
                }
                instance.refreshProviderMap();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public static List<Class<?>> getHardCodedClasses() {
        ArrayList arrayList = new ArrayList();
        try {
            boolean z = PickFirstLoadBalancerProvider.enableNewPickFirst;
            arrayList.add(PickFirstLoadBalancerProvider.class);
        } catch (ClassNotFoundException e) {
            logger.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e);
        }
        try {
            int i = SecretRoundRobinLoadBalancerProvider$Provider.$r8$clinit;
            arrayList.add(SecretRoundRobinLoadBalancerProvider$Provider.class);
        } catch (ClassNotFoundException e2) {
            logger.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e2);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final synchronized LoadBalancerProvider getProvider(String str) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = this.effectiveProviders;
        str.getClass();
        return (LoadBalancerProvider) linkedHashMap.get(str);
    }

    public final synchronized void refreshProviderMap() {
        try {
            this.effectiveProviders.clear();
            Iterator it = this.allProviders.iterator();
            while (it.hasNext()) {
                LoadBalancerProvider loadBalancerProvider = (LoadBalancerProvider) it.next();
                String policyName = loadBalancerProvider.getPolicyName();
                LoadBalancerProvider loadBalancerProvider2 = (LoadBalancerProvider) this.effectiveProviders.get(policyName);
                if (loadBalancerProvider2 == null || loadBalancerProvider2.getPriority() < loadBalancerProvider.getPriority()) {
                    this.effectiveProviders.put(policyName, loadBalancerProvider);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
