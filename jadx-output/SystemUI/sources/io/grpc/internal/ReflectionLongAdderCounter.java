package io.grpc.internal;

import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ReflectionLongAdderCounter implements LongCounter {
    public static final Method addMethod;
    public static final Constructor defaultConstructor;
    public static final RuntimeException initializationException;
    public static final Logger logger = Logger.getLogger(ReflectionLongAdderCounter.class.getName());
    public static final Object[] one;
    public static final Method sumMethod;
    public Object instance;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    static {
        /*
            java.lang.Class<io.grpc.internal.ReflectionLongAdderCounter> r0 = io.grpc.internal.ReflectionLongAdderCounter.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            io.grpc.internal.ReflectionLongAdderCounter.logger = r0
            r0 = 0
            java.lang.String r1 = "java.util.concurrent.atomic.LongAdder"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L46
            java.lang.String r2 = "add"
            r3 = 1
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L46
            java.lang.Class r4 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L46
            r5 = 0
            r3[r5] = r4     // Catch: java.lang.Throwable -> L46
            java.lang.reflect.Method r2 = r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L46
            java.lang.String r3 = "sum"
            java.lang.Class[] r4 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L43
            java.lang.reflect.Method r3 = r1.getMethod(r3, r0)     // Catch: java.lang.Throwable -> L43
            java.lang.reflect.Constructor[] r1 = r1.getConstructors()     // Catch: java.lang.Throwable -> L3e
            int r4 = r1.length     // Catch: java.lang.Throwable -> L3e
        L2f:
            if (r5 >= r4) goto L40
            r6 = r1[r5]     // Catch: java.lang.Throwable -> L3e
            java.lang.Class[] r7 = r6.getParameterTypes()     // Catch: java.lang.Throwable -> L3e
            int r7 = r7.length     // Catch: java.lang.Throwable -> L3e
            if (r7 != 0) goto L3b
            goto L41
        L3b:
            int r5 = r5 + 1
            goto L2f
        L3e:
            r1 = move-exception
            goto L49
        L40:
            r6 = r0
        L41:
            r1 = r0
            goto L53
        L43:
            r1 = move-exception
            r3 = r0
            goto L49
        L46:
            r1 = move-exception
            r2 = r0
            r3 = r2
        L49:
            java.util.logging.Logger r4 = io.grpc.internal.ReflectionLongAdderCounter.logger
            java.util.logging.Level r5 = java.util.logging.Level.FINE
            java.lang.String r6 = "LongAdder can not be found via reflection, this is normal for JDK7 and below"
            r4.log(r5, r6, r1)
            r6 = r0
        L53:
            if (r1 != 0) goto L60
            if (r6 == 0) goto L60
            io.grpc.internal.ReflectionLongAdderCounter.defaultConstructor = r6
            io.grpc.internal.ReflectionLongAdderCounter.addMethod = r2
            io.grpc.internal.ReflectionLongAdderCounter.sumMethod = r3
            io.grpc.internal.ReflectionLongAdderCounter.initializationException = r0
            goto L6d
        L60:
            io.grpc.internal.ReflectionLongAdderCounter.defaultConstructor = r0
            io.grpc.internal.ReflectionLongAdderCounter.addMethod = r0
            io.grpc.internal.ReflectionLongAdderCounter.sumMethod = r0
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r1)
            io.grpc.internal.ReflectionLongAdderCounter.initializationException = r0
        L6d:
            r0 = 1
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            io.grpc.internal.ReflectionLongAdderCounter.one = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.ReflectionLongAdderCounter.<clinit>():void");
    }

    @Override // io.grpc.internal.LongCounter
    public final void add() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            addMethod.invoke(this.instance, one);
        } catch (IllegalAccessException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
        } catch (InvocationTargetException e2) {
            Status$$ExternalSyntheticBUOutline0.m(e2);
        }
    }

    @Override // io.grpc.internal.LongCounter
    public final long value() {
        try {
            return ((Long) sumMethod.invoke(this.instance, null)).longValue();
        } catch (IllegalAccessException unused) {
            throw new RuntimeException();
        } catch (InvocationTargetException unused2) {
            throw new RuntimeException();
        }
    }
}
