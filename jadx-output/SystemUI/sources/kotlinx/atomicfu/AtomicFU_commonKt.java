package kotlinx.atomicfu;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AtomicFU_commonKt {
    public static final <T> AtomicArray atomicArrayOfNulls(int i) {
        return new AtomicArray(i);
    }

    public static final boolean getAndUpdate(AtomicBoolean atomicBoolean, Function1 function1) {
        boolean value;
        do {
            value = atomicBoolean.getValue();
        } while (!atomicBoolean.compareAndSet(value, ((Boolean) function1.invoke(Boolean.valueOf(value))).booleanValue()));
        return value;
    }

    public static final Void loop(AtomicBoolean atomicBoolean, Function1 function1) {
        while (true) {
            function1.invoke(Boolean.valueOf(atomicBoolean.getValue()));
        }
    }

    public static final void update(AtomicBoolean atomicBoolean, Function1 function1) {
        boolean value;
        do {
            value = atomicBoolean.getValue();
        } while (!atomicBoolean.compareAndSet(value, ((Boolean) function1.invoke(Boolean.valueOf(value))).booleanValue()));
    }

    public static final boolean updateAndGet(AtomicBoolean atomicBoolean, Function1 function1) {
        boolean value;
        boolean zBooleanValue;
        do {
            value = atomicBoolean.getValue();
            zBooleanValue = ((Boolean) function1.invoke(Boolean.valueOf(value))).booleanValue();
        } while (!atomicBoolean.compareAndSet(value, zBooleanValue));
        return zBooleanValue;
    }

    public static final <T> Void loop(AtomicRef atomicRef, Function1 function1) {
        while (true) {
            function1.invoke(atomicRef.getValue());
        }
    }

    public static final Void loop(AtomicInt atomicInt, Function1 function1) {
        while (true) {
            function1.invoke(Integer.valueOf(atomicInt.getValue()));
        }
    }

    public static final Void loop(AtomicLong atomicLong, Function1 function1) {
        while (true) {
            function1.invoke(Long.valueOf(atomicLong.getValue()));
        }
    }

    public static final <T> T getAndUpdate(AtomicRef atomicRef, Function1 function1) {
        T t;
        do {
            t = (T) atomicRef.getValue();
        } while (!atomicRef.compareAndSet(t, function1.invoke(t)));
        return t;
    }

    public static final <T> void update(AtomicRef atomicRef, Function1 function1) {
        Object value;
        do {
            value = atomicRef.getValue();
        } while (!atomicRef.compareAndSet(value, function1.invoke(value)));
    }

    public static final <T> T updateAndGet(AtomicRef atomicRef, Function1 function1) {
        Object value;
        T t;
        do {
            value = atomicRef.getValue();
            t = (T) function1.invoke(value);
        } while (!atomicRef.compareAndSet(value, t));
        return t;
    }

    public static final int getAndUpdate(AtomicInt atomicInt, Function1 function1) {
        int value;
        do {
            value = atomicInt.getValue();
        } while (!atomicInt.compareAndSet(value, ((Number) function1.invoke(Integer.valueOf(value))).intValue()));
        return value;
    }

    public static final void update(AtomicInt atomicInt, Function1 function1) {
        int value;
        do {
            value = atomicInt.getValue();
        } while (!atomicInt.compareAndSet(value, ((Number) function1.invoke(Integer.valueOf(value))).intValue()));
    }

    public static final int updateAndGet(AtomicInt atomicInt, Function1 function1) {
        int value;
        int iIntValue;
        do {
            value = atomicInt.getValue();
            iIntValue = ((Number) function1.invoke(Integer.valueOf(value))).intValue();
        } while (!atomicInt.compareAndSet(value, iIntValue));
        return iIntValue;
    }

    public static final long getAndUpdate(AtomicLong atomicLong, Function1 function1) {
        long value;
        do {
            value = atomicLong.getValue();
        } while (!atomicLong.compareAndSet(value, ((Number) function1.invoke(Long.valueOf(value))).longValue()));
        return value;
    }

    public static final void update(AtomicLong atomicLong, Function1 function1) {
        long value;
        do {
            value = atomicLong.getValue();
        } while (!atomicLong.compareAndSet(value, ((Number) function1.invoke(Long.valueOf(value))).longValue()));
    }

    public static final long updateAndGet(AtomicLong atomicLong, Function1 function1) {
        long value;
        long jLongValue;
        do {
            value = atomicLong.getValue();
            jLongValue = ((Number) function1.invoke(Long.valueOf(value))).longValue();
        } while (!atomicLong.compareAndSet(value, jLongValue));
        return jLongValue;
    }
}
