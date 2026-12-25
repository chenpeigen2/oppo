package io.grpc.internal;

import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class LongCounterFactory {
    public static LongCounter create() {
        RuntimeException runtimeException = ReflectionLongAdderCounter.initializationException;
        if (runtimeException != null) {
            AtomicLongCounter atomicLongCounter = new AtomicLongCounter();
            atomicLongCounter.counter = new AtomicLong();
            VarHandle.storeStoreFence();
            return atomicLongCounter;
        }
        ReflectionLongAdderCounter reflectionLongAdderCounter = new ReflectionLongAdderCounter();
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            reflectionLongAdderCounter.instance = ReflectionLongAdderCounter.defaultConstructor.newInstance(null);
            VarHandle.storeStoreFence();
            return reflectionLongAdderCounter;
        } catch (IllegalAccessException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
            return null;
        } catch (InstantiationException e2) {
            Status$$ExternalSyntheticBUOutline0.m(e2);
            return null;
        } catch (InvocationTargetException e3) {
            Status$$ExternalSyntheticBUOutline0.m(e3);
            return null;
        }
    }
}
