package kotlinx.coroutines.internal;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.atomicfu.AtomicArray;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicFU_commonKt;
import kotlinx.atomicfu.AtomicLong;
import kotlinx.atomicfu.AtomicRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockFreeTaskQueueCore {
    public static final Companion Companion = new Companion();
    public static final Symbol REMOVE_FROZEN = new Symbol("REMOVE_FROZEN");
    private final AtomicRef _next = AtomicFU.atomic((Object) null);
    private final AtomicLong _state = AtomicFU.atomic(0L);
    private final AtomicArray array;
    public final int capacity;
    public final int mask;
    public final boolean singleConsumer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final <T> T withState(long j, Function2 function2) {
            return (T) function2.invoke(Integer.valueOf((int) (1073741823 & j)), Integer.valueOf((int) ((j & 1152921503533105152L) >> 30)));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Placeholder {
        public int index;
    }

    public LockFreeTaskQueueCore(int i, boolean z) {
        this.capacity = i;
        this.singleConsumer = z;
        int i2 = i - 1;
        this.mask = i2;
        this.array = AtomicFU_commonKt.atomicArrayOfNulls(i);
        if (i2 > 1073741823) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            throw null;
        }
        if ((i & i2) == 0) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
        throw null;
    }

    public final int addLast(Object obj) {
        AtomicLong atomicLong = this._state;
        while (true) {
            long value = atomicLong.getValue();
            if ((3458764513820540928L & value) != 0) {
                Companion.getClass();
                return (2305843009213693952L & value) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & value);
            int i2 = (int) ((1152921503533105152L & value) >> 30);
            int i3 = this.mask;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            if (this.singleConsumer || this.array.get(i2 & i3).getValue() == null) {
                AtomicLong atomicLong2 = this._state;
                Companion.getClass();
                if (atomicLong2.compareAndSet(value, (((i2 + 1) & 1073741823) << 30) | ((-1152921503533105153L) & value))) {
                    this.array.get(i2 & i3).setValue(obj);
                    while ((this._state.getValue() & 1152921504606846976L) != 0) {
                        this = this.next();
                        AtomicArray atomicArray = this.array;
                        int i4 = this.mask & i2;
                        Object value2 = atomicArray.get(i4).getValue();
                        if ((value2 instanceof Placeholder) && ((Placeholder) value2).index == i2) {
                            this.array.get(i4).setValue(obj);
                        } else {
                            this = null;
                        }
                        if (this == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i5 = this.capacity;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean close() {
        long value;
        AtomicLong atomicLong = this._state;
        do {
            value = atomicLong.getValue();
            if ((value & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & value) != 0) {
                return false;
            }
        } while (!atomicLong.compareAndSet(value, 2305843009213693952L | value));
        return true;
    }

    public final int getSize() {
        long value = this._state.getValue();
        return 1073741823 & (((int) ((value & 1152921503533105152L) >> 30)) - ((int) (1073741823 & value)));
    }

    public final boolean isEmpty() {
        long value = this._state.getValue();
        return ((int) (1073741823 & value)) == ((int) ((value & 1152921503533105152L) >> 30));
    }

    public final <R> List<R> map(Function1 function1) {
        ArrayList arrayList = new ArrayList(this.capacity);
        long value = this._state.getValue();
        int i = (int) (1073741823 & value);
        int i2 = (int) ((value & 1152921503533105152L) >> 30);
        while (true) {
            int i3 = this.mask;
            if ((i & i3) == (i2 & i3)) {
                return arrayList;
            }
            Object value2 = this.array.get(i3 & i).getValue();
            if (value2 != null && !(value2 instanceof Placeholder)) {
                arrayList.add(function1.invoke(value2));
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Object, kotlinx.coroutines.internal.LockFreeTaskQueueCore$Placeholder] */
    public final LockFreeTaskQueueCore next() {
        long value;
        AtomicLong atomicLong = this._state;
        while (true) {
            value = atomicLong.getValue();
            if ((value & 1152921504606846976L) != 0) {
                break;
            }
            long j = 1152921504606846976L | value;
            if (atomicLong.compareAndSet(value, j)) {
                value = j;
                break;
            }
        }
        AtomicRef atomicRef = this._next;
        while (true) {
            LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) atomicRef.getValue();
            if (lockFreeTaskQueueCore != null) {
                return lockFreeTaskQueueCore;
            }
            AtomicRef atomicRef2 = this._next;
            LockFreeTaskQueueCore lockFreeTaskQueueCore2 = new LockFreeTaskQueueCore(this.capacity * 2, this.singleConsumer);
            int i = (int) (1073741823 & value);
            int i2 = (int) ((1152921503533105152L & value) >> 30);
            while (true) {
                int i3 = this.mask;
                int i4 = i & i3;
                if (i4 != (i3 & i2)) {
                    Object value2 = this.array.get(i4).getValue();
                    if (value2 == 0) {
                        value2 = new Placeholder();
                        value2.index = i;
                        VarHandle.storeStoreFence();
                    }
                    lockFreeTaskQueueCore2.array.get(lockFreeTaskQueueCore2.mask & i).setValue(value2);
                    i++;
                }
            }
            AtomicLong atomicLong2 = lockFreeTaskQueueCore2._state;
            Companion.getClass();
            atomicLong2.setValue((-1152921504606846977L) & value);
            atomicRef2.compareAndSet(null, lockFreeTaskQueueCore2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object removeFirstOrNull() {
        /*
            r24 = this;
            r0 = r24
            kotlinx.atomicfu.AtomicLong r1 = r0._state
        L4:
            long r2 = r1.getValue()
            r4 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r6 = r2 & r4
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L15
            kotlinx.coroutines.internal.Symbol r0 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.REMOVE_FROZEN
            return r0
        L15:
            r6 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r10 = r2 & r6
            int r10 = (int) r10
            r11 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r11 = r11 & r2
            r13 = 30
            long r11 = r11 >> r13
            int r11 = (int) r11
            int r12 = r0.mask
            r11 = r11 & r12
            r12 = r12 & r10
            r13 = 0
            if (r11 != r12) goto L2d
            goto L42
        L2d:
            kotlinx.atomicfu.AtomicArray r11 = r0.array
            kotlinx.atomicfu.AtomicRef r11 = r11.get(r12)
            java.lang.Object r11 = r11.getValue()
            boolean r14 = r0.singleConsumer
            if (r11 != 0) goto L3e
            if (r14 == 0) goto L4
            goto L42
        L3e:
            boolean r15 = r11 instanceof kotlinx.coroutines.internal.LockFreeTaskQueueCore.Placeholder
            if (r15 == 0) goto L43
        L42:
            return r13
        L43:
            int r10 = r10 + 1
            r15 = 1073741823(0x3fffffff, float:1.9999999)
            r10 = r10 & r15
            kotlinx.atomicfu.AtomicLong r15 = r0._state
            kotlinx.coroutines.internal.LockFreeTaskQueueCore$Companion r16 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.Companion
            r16.getClass()
            r16 = -1073741824(0xffffffffc0000000, double:NaN)
            long r18 = r2 & r16
            r20 = r4
            long r4 = (long) r10
            r22 = r6
            long r6 = r18 | r4
            boolean r2 = r15.compareAndSet(r2, r6)
            if (r2 == 0) goto L6c
            kotlinx.atomicfu.AtomicArray r0 = r0.array
            kotlinx.atomicfu.AtomicRef r0 = r0.get(r12)
            r0.setValue(r13)
            return r11
        L6c:
            if (r14 == 0) goto L4
            r2 = r0
        L6f:
            kotlinx.atomicfu.AtomicLong r3 = r2._state
        L71:
            long r0 = r3.getValue()
            long r6 = r0 & r22
            int r6 = (int) r6
            long r14 = r0 & r20
            int r7 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r7 == 0) goto L84
            kotlinx.coroutines.internal.LockFreeTaskQueueCore r0 = r2.next()
            r2 = r0
            goto La1
        L84:
            kotlinx.atomicfu.AtomicLong r7 = r2._state
            kotlinx.coroutines.internal.LockFreeTaskQueueCore$Companion r10 = kotlinx.coroutines.internal.LockFreeTaskQueueCore.Companion
            r10.getClass()
            long r14 = r0 & r16
            long r14 = r14 | r4
            boolean r0 = r7.compareAndSet(r0, r14)
            if (r0 == 0) goto L71
            kotlinx.atomicfu.AtomicArray r0 = r2.array
            int r1 = r2.mask
            r1 = r1 & r6
            kotlinx.atomicfu.AtomicRef r0 = r0.get(r1)
            r0.setValue(r13)
            r2 = r13
        La1:
            if (r2 != 0) goto L6f
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.LockFreeTaskQueueCore.removeFirstOrNull():java.lang.Object");
    }
}
