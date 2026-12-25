package com.android.settingslib.metadata;

import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FixedArrayMap {
    private final Object[] array;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OrderedInitializer {
        private final Object[] array;
        public int index;

        public OrderedInitializer(Object[] objArr) {
            this.array = objArr;
        }

        public final int getSize$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata() {
            return this.array.length;
        }

        public final boolean isDone() {
            return this.index == this.array.length;
        }

        public final void put(Comparable<Object> comparable, Object obj) {
            Object[] objArr = this.array;
            int i = this.index;
            int i2 = i + 1;
            this.index = i2;
            objArr[i] = comparable;
            this.index = i + 2;
            objArr[i2] = obj;
        }

        public final void verify$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata() {
            if (!isDone()) {
                Path$$ExternalSyntheticBUOutline0.m$1(TextFieldBuffer$$ExternalSyntheticOutline0.m(this.index / 2, getSize$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata() / 2, "Missing items: ", " / "));
                return;
            }
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(2, getSize$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata()), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                return;
            }
            while (true) {
                Object[] objArr = this.array;
                int i = first - 2;
                if (((Comparable) objArr[i]).compareTo((Comparable) objArr[first]) >= 0) {
                    Object[] objArr2 = this.array;
                    throw new IllegalStateException(objArr2[i] + " >= " + objArr2[first]);
                }
                if (first == last) {
                    return;
                } else {
                    first += step;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.metadata.FixedArrayMap$forEachAsync$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FixedArrayMap.this.forEachAsync(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.metadata.FixedArrayMap$forEachKeyAsync$1, reason: invalid class name and case insensitive filesystem */
    final class C11701 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C11701(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FixedArrayMap.this.forEachKeyAsync(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.metadata.FixedArrayMap$merge$2, reason: invalid class name */
    public final class AnonymousClass2 implements Consumer {
        public /* synthetic */ FixedArrayMap $other;
        public /* synthetic */ FixedArrayMap this$0;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            OrderedInitializer orderedInitializer = (OrderedInitializer) obj;
            int i = 0;
            int i2 = 0;
            while (!orderedInitializer.isDone()) {
                Comparable<Object> comparable = i < this.this$0.array.length ? (Comparable) this.this$0.array[i] : null;
                Comparable<Object> comparable2 = i2 < this.$other.array.length ? (Comparable) this.$other.array[i2] : null;
                int iCompareTo = comparable == null ? 1 : comparable2 == null ? -1 : comparable.compareTo(comparable2);
                if (iCompareTo < 0) {
                    comparable.getClass();
                    orderedInitializer.put(comparable, this.this$0.array[i + 1]);
                } else {
                    comparable2.getClass();
                    orderedInitializer.put(comparable2, this.$other.array[i2 + 1]);
                    i2 += 2;
                    if (iCompareTo == 0) {
                    }
                }
                i += 2;
            }
        }
    }

    public FixedArrayMap(int i, Consumer<OrderedInitializer> consumer) {
        Object[] objArr = new Object[i * 2];
        this.array = objArr;
        OrderedInitializer orderedInitializer = new OrderedInitializer(objArr);
        consumer.accept(orderedInitializer);
        orderedInitializer.verify$frameworks__base__packages__SettingsLib__Metadata__android_common__SettingsLibMetadata();
    }

    public final void forEach(Function2 function2) {
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, this.array.length - 1, 2);
        if (progressionLastElement < 0) {
            return;
        }
        while (true) {
            Object[] objArr = this.array;
            function2.invoke((Comparable) objArr[i], objArr[i + 1]);
            if (i == progressionLastElement) {
                return;
            } else {
                i += 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r9 >= 0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object forEachAsync(kotlin.jvm.functions.Function3 r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.settingslib.metadata.FixedArrayMap.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.settingslib.metadata.FixedArrayMap$forEachAsync$1 r0 = (com.android.settingslib.metadata.FixedArrayMap.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.metadata.FixedArrayMap$forEachAsync$1 r0 = new com.android.settingslib.metadata.FixedArrayMap$forEachAsync$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            int r8 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            r8 = r4
            goto L63
        L33:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object[] r9 = r7.array
            int r9 = r9.length
            int r9 = r9 + (-1)
            r2 = 0
            r4 = 2
            int r9 = kotlin.internal.ProgressionUtilKt.getProgressionLastElement(r2, r9, r4)
            if (r9 < 0) goto L68
        L4a:
            java.lang.Object[] r4 = r7.array
            r5 = r4[r2]
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r6 = r2 + 1
            r4 = r4[r6]
            r0.L$0 = r8
            r0.I$0 = r2
            r0.I$1 = r9
            r0.label = r3
            java.lang.Object r4 = r8.invoke(r5, r4, r0)
            if (r4 != r1) goto L63
            return r1
        L63:
            if (r2 == r9) goto L68
            int r2 = r2 + 2
            goto L4a
        L68:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.metadata.FixedArrayMap.forEachAsync(kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void forEachKey(Function1 function1) {
        int i = 0;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, this.array.length - 1, 2);
        if (progressionLastElement < 0) {
            return;
        }
        while (true) {
            function1.invoke((Comparable) this.array[i]);
            if (i == progressionLastElement) {
                return;
            } else {
                i += 2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r7 >= 0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005c -> B:19:0x005f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object forEachKeyAsync(kotlin.jvm.functions.Function2 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.settingslib.metadata.FixedArrayMap.C11701
            if (r0 == 0) goto L13
            r0 = r7
            com.android.settingslib.metadata.FixedArrayMap$forEachKeyAsync$1 r0 = (com.android.settingslib.metadata.FixedArrayMap.C11701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.settingslib.metadata.FixedArrayMap$forEachKeyAsync$1 r0 = new com.android.settingslib.metadata.FixedArrayMap$forEachKeyAsync$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L33
            int r6 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r4 = r0.L$0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r4
            goto L5f
        L33:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object[] r7 = r5.array
            int r7 = r7.length
            int r7 = r7 + (-1)
            r2 = 0
            r4 = 2
            int r7 = kotlin.internal.ProgressionUtilKt.getProgressionLastElement(r2, r7, r4)
            if (r7 < 0) goto L64
        L4a:
            java.lang.Object[] r4 = r5.array
            r4 = r4[r2]
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            r0.L$0 = r6
            r0.I$0 = r2
            r0.I$1 = r7
            r0.label = r3
            java.lang.Object r4 = r6.invoke(r4, r0)
            if (r4 != r1) goto L5f
            return r1
        L5f:
            if (r2 == r7) goto L64
            int r2 = r2 + 2
            goto L4a
        L64:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.metadata.FixedArrayMap.forEachKeyAsync(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object get(Comparable<Object> comparable) {
        int length = this.array.length / 2;
        int i = 0;
        while (i < length) {
            int i2 = (i + length) >>> 1;
            int i3 = i2 * 2;
            int iCompareTo = ((Comparable) this.array[i3]).compareTo(comparable);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return this.array[i3 + 1];
                }
                length = i2;
            }
        }
        return null;
    }

    public final int getSize() {
        return this.array.length / 2;
    }

    public final FixedArrayMap merge(FixedArrayMap fixedArrayMap) {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        FixedArrayMap$$ExternalSyntheticLambda0 fixedArrayMap$$ExternalSyntheticLambda0 = new FixedArrayMap$$ExternalSyntheticLambda0();
        fixedArrayMap$$ExternalSyntheticLambda0.f$0 = this;
        fixedArrayMap$$ExternalSyntheticLambda0.f$1 = ref$IntRef;
        VarHandle.storeStoreFence();
        fixedArrayMap.forEachKey(fixedArrayMap$$ExternalSyntheticLambda0);
        int size = getSize() + ref$IntRef.element;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$other = fixedArrayMap;
        VarHandle.storeStoreFence();
        return new FixedArrayMap(size, anonymousClass2);
    }

    public FixedArrayMap() {
        this.array = new Object[0];
    }
}
