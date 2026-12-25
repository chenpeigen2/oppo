package kotlin.collections;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.SortedSet;
import java.util.TreeSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ArraysKt___ArraysJvmKt extends ArraysKt__ArraysKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.ArraysKt___ArraysJvmKt$asList$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 extends AbstractList implements RandomAccess {
        public /* synthetic */ byte[] $this_asList;

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            if (!(obj instanceof Byte)) {
                return false;
            }
            return ArraysKt___ArraysKt.contains(this.$this_asList, ((Number) obj).byteValue());
        }

        @Override // java.util.List
        public final Object get(int i) {
            return Byte.valueOf(this.$this_asList[i]);
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.$this_asList.length;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Byte)) {
                return -1;
            }
            return ArraysKt___ArraysKt.indexOf(this.$this_asList, ((Number) obj).byteValue());
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return this.$this_asList.length == 0;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof Byte)) {
                return -1;
            }
            return ArraysKt___ArraysKt.lastIndexOf(this.$this_asList, ((Number) obj).byteValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.ArraysKt___ArraysJvmKt$asList$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 extends AbstractList implements RandomAccess {
        public /* synthetic */ short[] $this_asList;

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            if (!(obj instanceof Short)) {
                return false;
            }
            return ArraysKt___ArraysKt.contains(this.$this_asList, ((Number) obj).shortValue());
        }

        @Override // java.util.List
        public final Object get(int i) {
            return Short.valueOf(this.$this_asList[i]);
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.$this_asList.length;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Short)) {
                return -1;
            }
            return ArraysKt___ArraysKt.indexOf(this.$this_asList, ((Number) obj).shortValue());
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return this.$this_asList.length == 0;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof Short)) {
                return -1;
            }
            return ArraysKt___ArraysKt.lastIndexOf(this.$this_asList, ((Number) obj).shortValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.ArraysKt___ArraysJvmKt$asList$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 extends AbstractList implements RandomAccess {
        public /* synthetic */ int[] $this_asList;

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            if (!(obj instanceof Integer)) {
                return false;
            }
            return ArraysKt___ArraysKt.contains(this.$this_asList, ((Number) obj).intValue());
        }

        @Override // java.util.List
        public final Object get(int i) {
            return Integer.valueOf(this.$this_asList[i]);
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.$this_asList.length;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ArraysKt___ArraysKt.indexOf(this.$this_asList, ((Number) obj).intValue());
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return this.$this_asList.length == 0;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ArraysKt___ArraysKt.lastIndexOf(this.$this_asList, ((Number) obj).intValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.ArraysKt___ArraysJvmKt$asList$4, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass4 extends AbstractList implements RandomAccess {
        public /* synthetic */ long[] $this_asList;

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            if (!(obj instanceof Long)) {
                return false;
            }
            return ArraysKt___ArraysKt.contains(this.$this_asList, ((Number) obj).longValue());
        }

        @Override // java.util.List
        public final Object get(int i) {
            return Long.valueOf(this.$this_asList[i]);
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.$this_asList.length;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Long)) {
                return -1;
            }
            return ArraysKt___ArraysKt.indexOf(this.$this_asList, ((Number) obj).longValue());
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return this.$this_asList.length == 0;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof Long)) {
                return -1;
            }
            return ArraysKt___ArraysKt.lastIndexOf(this.$this_asList, ((Number) obj).longValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.ArraysKt___ArraysJvmKt$asList$5, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass5 extends AbstractList implements RandomAccess {
        public /* synthetic */ float[] $this_asList;

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            if (!(obj instanceof Float)) {
                return false;
            }
            float fFloatValue = ((Number) obj).floatValue();
            for (float f : this.$this_asList) {
                if (Float.floatToIntBits(f) == Float.floatToIntBits(fFloatValue)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List
        public final Object get(int i) {
            return Float.valueOf(this.$this_asList[i]);
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.$this_asList.length;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Float)) {
                return -1;
            }
            float fFloatValue = ((Number) obj).floatValue();
            float[] fArr = this.$this_asList;
            int length = fArr.length;
            for (int i = 0; i < length; i++) {
                if (Float.floatToIntBits(fArr[i]) == Float.floatToIntBits(fFloatValue)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return this.$this_asList.length == 0;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof Float)) {
                return -1;
            }
            float fFloatValue = ((Number) obj).floatValue();
            float[] fArr = this.$this_asList;
            int length = fArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (Float.floatToIntBits(fArr[length]) == Float.floatToIntBits(fFloatValue)) {
                        return length;
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
            return -1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.ArraysKt___ArraysJvmKt$asList$6, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass6 extends AbstractList implements RandomAccess {
        public /* synthetic */ double[] $this_asList;

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            if (!(obj instanceof Double)) {
                return false;
            }
            double dDoubleValue = ((Number) obj).doubleValue();
            for (double d : this.$this_asList) {
                if (Double.doubleToLongBits(d) == Double.doubleToLongBits(dDoubleValue)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List
        public final Object get(int i) {
            return Double.valueOf(this.$this_asList[i]);
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.$this_asList.length;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Double)) {
                return -1;
            }
            double dDoubleValue = ((Number) obj).doubleValue();
            double[] dArr = this.$this_asList;
            int length = dArr.length;
            for (int i = 0; i < length; i++) {
                if (Double.doubleToLongBits(dArr[i]) == Double.doubleToLongBits(dDoubleValue)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return this.$this_asList.length == 0;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof Double)) {
                return -1;
            }
            double dDoubleValue = ((Number) obj).doubleValue();
            double[] dArr = this.$this_asList;
            int length = dArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    if (Double.doubleToLongBits(dArr[length]) == Double.doubleToLongBits(dDoubleValue)) {
                        return length;
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
            return -1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.ArraysKt___ArraysJvmKt$asList$7, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass7 extends AbstractList implements RandomAccess {
        public /* synthetic */ boolean[] $this_asList;

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            if (!(obj instanceof Boolean)) {
                return false;
            }
            return ArraysKt___ArraysKt.contains(this.$this_asList, ((Boolean) obj).booleanValue());
        }

        @Override // java.util.List
        public final Object get(int i) {
            return Boolean.valueOf(this.$this_asList[i]);
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.$this_asList.length;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Boolean)) {
                return -1;
            }
            return ArraysKt___ArraysKt.indexOf(this.$this_asList, ((Boolean) obj).booleanValue());
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return this.$this_asList.length == 0;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof Boolean)) {
                return -1;
            }
            return ArraysKt___ArraysKt.lastIndexOf(this.$this_asList, ((Boolean) obj).booleanValue());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.collections.ArraysKt___ArraysJvmKt$asList$8, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass8 extends AbstractList implements RandomAccess {
        public /* synthetic */ char[] $this_asList;

        @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(Object obj) {
            if (!(obj instanceof Character)) {
                return false;
            }
            return ArraysKt___ArraysKt.contains(this.$this_asList, ((Character) obj).charValue());
        }

        @Override // java.util.List
        public final Object get(int i) {
            return Character.valueOf(this.$this_asList[i]);
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        public int getSize() {
            return this.$this_asList.length;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int indexOf(Object obj) {
            if (!(obj instanceof Character)) {
                return -1;
            }
            return ArraysKt___ArraysKt.indexOf(this.$this_asList, ((Character) obj).charValue());
        }

        @Override // kotlin.collections.AbstractCollection, java.util.Collection
        public final boolean isEmpty() {
            return this.$this_asList.length == 0;
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public final int lastIndexOf(Object obj) {
            if (!(obj instanceof Character)) {
                return -1;
            }
            return ArraysKt___ArraysKt.lastIndexOf(this.$this_asList, ((Character) obj).charValue());
        }
    }

    public static final List<Byte> asList(byte[] bArr) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$this_asList = bArr;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final <T> int binarySearch(T[] tArr, T t, Comparator<? super T> comparator, int i, int i2) {
        return Arrays.binarySearch(tArr, i, i2, t, comparator);
    }

    public static <T> T[] copyInto(T[] tArr, T[] tArr2, int i, int i2, int i3) {
        System.arraycopy(tArr, i2, tArr2, i, i3 - i2);
        return tArr2;
    }

    public static /* synthetic */ Object[] copyInto$default(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        return copyInto(objArr, objArr2, i, i2, i3);
    }

    public static <T> T[] copyOfRange(T[] tArr, int i, int i2) {
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i2, tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i, i2);
    }

    public static <T> void fill(T[] tArr, T t, int i, int i2) {
        Arrays.fill(tArr, i, i2, t);
    }

    public static final <R> List<R> filterIsInstance(Object[] objArr, Class<R> cls) {
        return (List) filterIsInstanceTo(objArr, new ArrayList(), cls);
    }

    public static final <C extends Collection<? super R>, R> C filterIsInstanceTo(Object[] objArr, C c, Class<R> cls) {
        for (Object obj : objArr) {
            if (cls.isInstance(obj)) {
                c.add(obj);
            }
        }
        return c;
    }

    public static final byte[] plus(byte[] bArr, Collection<Byte> collection) {
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, collection.size() + length);
        Iterator<Byte> it = collection.iterator();
        while (it.hasNext()) {
            bArrCopyOf[length] = it.next().byteValue();
            length++;
        }
        return bArrCopyOf;
    }

    public static void sort(int[] iArr) {
        if (iArr.length > 1) {
            Arrays.sort(iArr);
        }
    }

    public static <T> void sortWith(T[] tArr, Comparator<? super T> comparator) {
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }

    public static final <T extends Comparable<? super T>> SortedSet<T> toSortedSet(T[] tArr) {
        return (SortedSet) ArraysKt___ArraysKt.toCollection(tArr, new TreeSet());
    }

    public static final Byte[] toTypedArray(byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            bArr2[i] = Byte.valueOf(bArr[i]);
        }
        return bArr2;
    }

    public static void fill(byte[] bArr, byte b, int i, int i2) {
        Arrays.fill(bArr, i, i2, b);
    }

    public static final <T> int binarySearch(T[] tArr, T t, int i, int i2) {
        return Arrays.binarySearch(tArr, i, i2, t);
    }

    public static byte[] copyInto(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    public static void fill(short[] sArr, short s, int i, int i2) {
        Arrays.fill(sArr, i, i2, s);
    }

    public static final int binarySearch(byte[] bArr, byte b, int i, int i2) {
        return Arrays.binarySearch(bArr, i, i2, b);
    }

    public static final short[] copyInto(short[] sArr, short[] sArr2, int i, int i2, int i3) {
        System.arraycopy(sArr, i2, sArr2, i, i3 - i2);
        return sArr2;
    }

    public static void fill(int[] iArr, int i, int i2, int i3) {
        Arrays.fill(iArr, i2, i3, i);
    }

    public static final int binarySearch(short[] sArr, short s, int i, int i2) {
        return Arrays.binarySearch(sArr, i, i2, s);
    }

    public static int[] copyInto(int[] iArr, int[] iArr2, int i, int i2, int i3) {
        System.arraycopy(iArr, i2, iArr2, i, i3 - i2);
        return iArr2;
    }

    public static void fill(long[] jArr, long j, int i, int i2) {
        Arrays.fill(jArr, i, i2, j);
    }

    public static final int binarySearch(int[] iArr, int i, int i2, int i3) {
        return Arrays.binarySearch(iArr, i2, i3, i);
    }

    public static long[] copyInto(long[] jArr, long[] jArr2, int i, int i2, int i3) {
        System.arraycopy(jArr, i2, jArr2, i, i3 - i2);
        return jArr2;
    }

    public static final void fill(float[] fArr, float f, int i, int i2) {
        Arrays.fill(fArr, i, i2, f);
    }

    public static final void sort(long[] jArr) {
        if (jArr.length > 1) {
            Arrays.sort(jArr);
        }
    }

    public static <T> void sortWith(T[] tArr, Comparator<? super T> comparator, int i, int i2) {
        Arrays.sort(tArr, i, i2, comparator);
    }

    public static final int binarySearch(long[] jArr, long j, int i, int i2) {
        return Arrays.binarySearch(jArr, i, i2, j);
    }

    public static float[] copyInto(float[] fArr, float[] fArr2, int i, int i2, int i3) {
        System.arraycopy(fArr, i2, fArr2, i, i3 - i2);
        return fArr2;
    }

    public static byte[] copyOfRange(byte[] bArr, int i, int i2) {
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i2, bArr.length);
        return Arrays.copyOfRange(bArr, i, i2);
    }

    public static final void fill(double[] dArr, double d, int i, int i2) {
        Arrays.fill(dArr, i, i2, d);
    }

    public static final void sort(byte[] bArr) {
        if (bArr.length > 1) {
            Arrays.sort(bArr);
        }
    }

    public static final int binarySearch(float[] fArr, float f, int i, int i2) {
        return Arrays.binarySearch(fArr, i, i2, f);
    }

    public static final double[] copyInto(double[] dArr, double[] dArr2, int i, int i2, int i3) {
        System.arraycopy(dArr, i2, dArr2, i, i3 - i2);
        return dArr2;
    }

    public static final void fill(boolean[] zArr, boolean z, int i, int i2) {
        Arrays.fill(zArr, i, i2, z);
    }

    public static final void sort(short[] sArr) {
        if (sArr.length > 1) {
            Arrays.sort(sArr);
        }
    }

    public static <T> List<T> asList(T[] tArr) {
        return Arrays.asList(tArr);
    }

    public static final int binarySearch(double[] dArr, double d, int i, int i2) {
        return Arrays.binarySearch(dArr, i, i2, d);
    }

    public static final boolean[] copyInto(boolean[] zArr, boolean[] zArr2, int i, int i2, int i3) {
        System.arraycopy(zArr, i2, zArr2, i, i3 - i2);
        return zArr2;
    }

    public static short[] copyOfRange(short[] sArr, int i, int i2) {
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i2, sArr.length);
        return Arrays.copyOfRange(sArr, i, i2);
    }

    public static void fill(char[] cArr, char c, int i, int i2) {
        Arrays.fill(cArr, i, i2, c);
    }

    public static final void sort(double[] dArr) {
        if (dArr.length > 1) {
            Arrays.sort(dArr);
        }
    }

    public static final List<Short> asList(short[] sArr) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_asList = sArr;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }

    public static final int binarySearch(char[] cArr, char c, int i, int i2) {
        return Arrays.binarySearch(cArr, i, i2, c);
    }

    public static char[] copyInto(char[] cArr, char[] cArr2, int i, int i2, int i3) {
        System.arraycopy(cArr, i2, cArr2, i, i3 - i2);
        return cArr2;
    }

    public static final void sort(float[] fArr) {
        if (fArr.length > 1) {
            Arrays.sort(fArr);
        }
    }

    public static final SortedSet<Byte> toSortedSet(byte[] bArr) {
        return (SortedSet) ArraysKt___ArraysKt.toCollection(bArr, new TreeSet());
    }

    public static int[] copyOfRange(int[] iArr, int i, int i2) {
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i2, iArr.length);
        return Arrays.copyOfRange(iArr, i, i2);
    }

    public static final void sort(char[] cArr) {
        if (cArr.length > 1) {
            Arrays.sort(cArr);
        }
    }

    public static final SortedSet<Short> toSortedSet(short[] sArr) {
        return (SortedSet) ArraysKt___ArraysKt.toCollection(sArr, new TreeSet());
    }

    public static final <T> void sort(T[] tArr) {
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    public static final SortedSet<Integer> toSortedSet(int[] iArr) {
        return (SortedSet) ArraysKt___ArraysKt.toCollection(iArr, new TreeSet());
    }

    public static long[] copyOfRange(long[] jArr, int i, int i2) {
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i2, jArr.length);
        return Arrays.copyOfRange(jArr, i, i2);
    }

    public static final <T extends Comparable<? super T>> void sort(T[] tArr, int i, int i2) {
        Arrays.sort(tArr, i, i2);
    }

    public static final SortedSet<Long> toSortedSet(long[] jArr) {
        return (SortedSet) ArraysKt___ArraysKt.toCollection(jArr, new TreeSet());
    }

    public static List<Integer> asList(int[] iArr) {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$this_asList = iArr;
        VarHandle.storeStoreFence();
        return anonymousClass3;
    }

    public static final void sort(byte[] bArr, int i, int i2) {
        Arrays.sort(bArr, i, i2);
    }

    public static final SortedSet<Float> toSortedSet(float[] fArr) {
        return (SortedSet) ArraysKt___ArraysKt.toCollection(fArr, new TreeSet());
    }

    public static float[] copyOfRange(float[] fArr, int i, int i2) {
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i2, fArr.length);
        return Arrays.copyOfRange(fArr, i, i2);
    }

    public static final void sort(short[] sArr, int i, int i2) {
        Arrays.sort(sArr, i, i2);
    }

    public static final SortedSet<Double> toSortedSet(double[] dArr) {
        return (SortedSet) ArraysKt___ArraysKt.toCollection(dArr, new TreeSet());
    }

    public static void sort(int[] iArr, int i, int i2) {
        Arrays.sort(iArr, i, i2);
    }

    public static final SortedSet<Boolean> toSortedSet(boolean[] zArr) {
        return (SortedSet) ArraysKt___ArraysKt.toCollection(zArr, new TreeSet());
    }

    public static final double[] copyOfRange(double[] dArr, int i, int i2) {
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i2, dArr.length);
        return Arrays.copyOfRange(dArr, i, i2);
    }

    public static final void sort(long[] jArr, int i, int i2) {
        Arrays.sort(jArr, i, i2);
    }

    public static final SortedSet<Character> toSortedSet(char[] cArr) {
        return (SortedSet) ArraysKt___ArraysKt.toCollection(cArr, new TreeSet());
    }

    public static final Short[] toTypedArray(short[] sArr) {
        Short[] shArr = new Short[sArr.length];
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            shArr[i] = Short.valueOf(sArr[i]);
        }
        return shArr;
    }

    public static final List<Long> asList(long[] jArr) {
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.$this_asList = jArr;
        VarHandle.storeStoreFence();
        return anonymousClass4;
    }

    public static final void sort(float[] fArr, int i, int i2) {
        Arrays.sort(fArr, i, i2);
    }

    public static final <T> SortedSet<T> toSortedSet(T[] tArr, Comparator<? super T> comparator) {
        return (SortedSet) ArraysKt___ArraysKt.toCollection(tArr, new TreeSet(comparator));
    }

    public static /* synthetic */ void copyInto$default(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        copyInto(iArr, iArr2, i, 0, i2);
    }

    public static final boolean[] copyOfRange(boolean[] zArr, int i, int i2) {
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i2, zArr.length);
        return Arrays.copyOfRange(zArr, i, i2);
    }

    public static final void sort(double[] dArr, int i, int i2) {
        Arrays.sort(dArr, i, i2);
    }

    public static final void sort(char[] cArr, int i, int i2) {
        Arrays.sort(cArr, i, i2);
    }

    public static final Integer[] toTypedArray(int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        return numArr;
    }

    public static final char[] copyOfRange(char[] cArr, int i, int i2) {
        ArraysKt__ArraysJVMKt.copyOfRangeToIndexCheck(i2, cArr.length);
        return Arrays.copyOfRange(cArr, i, i2);
    }

    public static final <T> void sort(T[] tArr, int i, int i2) {
        Arrays.sort(tArr, i, i2);
    }

    public static final List<Float> asList(float[] fArr) {
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.$this_asList = fArr;
        VarHandle.storeStoreFence();
        return anonymousClass5;
    }

    public static /* synthetic */ float[] copyInto$default(int i, int i2, float[] fArr, float[] fArr2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return copyInto(fArr, fArr2, i, 0, (i2 & 8) != 0 ? fArr.length : 6);
    }

    public static final Long[] toTypedArray(long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            lArr[i] = Long.valueOf(jArr[i]);
        }
        return lArr;
    }

    public static final List<Double> asList(double[] dArr) {
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.$this_asList = dArr;
        VarHandle.storeStoreFence();
        return anonymousClass6;
    }

    public static Float[] toTypedArray(float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            fArr2[i] = Float.valueOf(fArr[i]);
        }
        return fArr2;
    }

    public static final Double[] toTypedArray(double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            dArr2[i] = Double.valueOf(dArr[i]);
        }
        return dArr2;
    }

    public static final List<Boolean> asList(boolean[] zArr) {
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.$this_asList = zArr;
        VarHandle.storeStoreFence();
        return anonymousClass7;
    }

    public static final Boolean[] toTypedArray(boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            boolArr[i] = Boolean.valueOf(zArr[i]);
        }
        return boolArr;
    }

    public static final List<Character> asList(char[] cArr) {
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.$this_asList = cArr;
        VarHandle.storeStoreFence();
        return anonymousClass8;
    }

    public static final byte[] plus(byte[] bArr, byte b) {
        int length = bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + 1);
        bArrCopyOf[length] = b;
        return bArrCopyOf;
    }

    public static final Character[] toTypedArray(char[] cArr) {
        Character[] chArr = new Character[cArr.length];
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            chArr[i] = Character.valueOf(cArr[i]);
        }
        return chArr;
    }

    public static final short[] plus(short[] sArr, short s) {
        int length = sArr.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, length + 1);
        sArrCopyOf[length] = s;
        return sArrCopyOf;
    }

    public static int[] plus(int[] iArr, int i) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i;
        return iArrCopyOf;
    }

    public static long[] plus(long[] jArr, long j) {
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + 1);
        jArrCopyOf[length] = j;
        return jArrCopyOf;
    }

    public static final float[] plus(float[] fArr, float f) {
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + 1);
        fArrCopyOf[length] = f;
        return fArrCopyOf;
    }

    public static final double[] plus(double[] dArr, double d) {
        int length = dArr.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, length + 1);
        dArrCopyOf[length] = d;
        return dArrCopyOf;
    }

    public static final boolean[] plus(boolean[] zArr, boolean z) {
        int length = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + 1);
        zArrCopyOf[length] = z;
        return zArrCopyOf;
    }

    public static final char[] plus(char[] cArr, char c) {
        int length = cArr.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, length + 1);
        cArrCopyOf[length] = c;
        return cArrCopyOf;
    }

    public static final <T> T[] plus(T[] tArr, Collection<? extends T> collection) {
        int length = tArr.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, collection.size() + length);
        Iterator<? extends T> it = collection.iterator();
        while (it.hasNext()) {
            tArr2[length] = it.next();
            length++;
        }
        return tArr2;
    }

    public static <T> T[] plus(T[] tArr, T t) {
        int length = tArr.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + 1);
        tArr2[length] = t;
        return tArr2;
    }

    public static final short[] plus(short[] sArr, Collection<Short> collection) {
        int length = sArr.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, collection.size() + length);
        Iterator<Short> it = collection.iterator();
        while (it.hasNext()) {
            sArrCopyOf[length] = it.next().shortValue();
            length++;
        }
        return sArrCopyOf;
    }

    public static final int[] plus(int[] iArr, Collection<Integer> collection) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, collection.size() + length);
        Iterator<Integer> it = collection.iterator();
        while (it.hasNext()) {
            iArrCopyOf[length] = it.next().intValue();
            length++;
        }
        return iArrCopyOf;
    }

    public static final long[] plus(long[] jArr, Collection<Long> collection) {
        int length = jArr.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, collection.size() + length);
        Iterator<Long> it = collection.iterator();
        while (it.hasNext()) {
            jArrCopyOf[length] = it.next().longValue();
            length++;
        }
        return jArrCopyOf;
    }

    public static final float[] plus(float[] fArr, Collection<Float> collection) {
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, collection.size() + length);
        Iterator<Float> it = collection.iterator();
        while (it.hasNext()) {
            fArrCopyOf[length] = it.next().floatValue();
            length++;
        }
        return fArrCopyOf;
    }

    public static final double[] plus(double[] dArr, Collection<Double> collection) {
        int length = dArr.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, collection.size() + length);
        Iterator<Double> it = collection.iterator();
        while (it.hasNext()) {
            dArrCopyOf[length] = it.next().doubleValue();
            length++;
        }
        return dArrCopyOf;
    }

    public static final boolean[] plus(boolean[] zArr, Collection<Boolean> collection) {
        int length = zArr.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, collection.size() + length);
        Iterator<Boolean> it = collection.iterator();
        while (it.hasNext()) {
            zArrCopyOf[length] = it.next().booleanValue();
            length++;
        }
        return zArrCopyOf;
    }

    public static final char[] plus(char[] cArr, Collection<Character> collection) {
        int length = cArr.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, collection.size() + length);
        Iterator<Character> it = collection.iterator();
        while (it.hasNext()) {
            cArrCopyOf[length] = it.next().charValue();
            length++;
        }
        return cArrCopyOf;
    }

    public static <T> T[] plus(T[] tArr, T[] tArr2) {
        int length = tArr.length;
        int length2 = tArr2.length;
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, length + length2);
        System.arraycopy(tArr2, 0, tArr3, length, length2);
        return tArr3;
    }

    public static byte[] plus(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
        return bArrCopyOf;
    }

    public static final short[] plus(short[] sArr, short[] sArr2) {
        int length = sArr.length;
        int length2 = sArr2.length;
        short[] sArrCopyOf = Arrays.copyOf(sArr, length + length2);
        System.arraycopy(sArr2, 0, sArrCopyOf, length, length2);
        return sArrCopyOf;
    }

    public static int[] plus(int[] iArr, int[] iArr2) {
        int length = iArr.length;
        int length2 = iArr2.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(iArr2, 0, iArrCopyOf, length, length2);
        return iArrCopyOf;
    }

    public static long[] plus(long[] jArr, long[] jArr2) {
        int length = jArr.length;
        int length2 = jArr2.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
        System.arraycopy(jArr2, 0, jArrCopyOf, length, length2);
        return jArrCopyOf;
    }

    public static final float[] plus(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        int length2 = fArr2.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
        System.arraycopy(fArr2, 0, fArrCopyOf, length, length2);
        return fArrCopyOf;
    }

    public static final double[] plus(double[] dArr, double[] dArr2) {
        int length = dArr.length;
        int length2 = dArr2.length;
        double[] dArrCopyOf = Arrays.copyOf(dArr, length + length2);
        System.arraycopy(dArr2, 0, dArrCopyOf, length, length2);
        return dArrCopyOf;
    }

    public static final boolean[] plus(boolean[] zArr, boolean[] zArr2) {
        int length = zArr.length;
        int length2 = zArr2.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
        System.arraycopy(zArr2, 0, zArrCopyOf, length, length2);
        return zArrCopyOf;
    }

    public static final char[] plus(char[] cArr, char[] cArr2) {
        int length = cArr.length;
        int length2 = cArr2.length;
        char[] cArrCopyOf = Arrays.copyOf(cArr, length + length2);
        System.arraycopy(cArr2, 0, cArrCopyOf, length, length2);
        return cArrCopyOf;
    }
}
