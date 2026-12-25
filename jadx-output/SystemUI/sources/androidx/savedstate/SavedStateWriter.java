package androidx.savedstate;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SavedStateWriter {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static Bundle m4766constructorimpl(Bundle bundle) {
        return bundle;
    }

    /* renamed from: putAll-impl, reason: not valid java name */
    public static final void m4767putAllimpl(Bundle bundle, Bundle bundle2) {
        bundle.putAll(bundle2);
    }

    /* renamed from: putBinder-impl, reason: not valid java name */
    public static final void m4768putBinderimpl(Bundle bundle, String str, IBinder iBinder) {
        bundle.putBinder(str, iBinder);
    }

    /* renamed from: putBoolean-impl, reason: not valid java name */
    public static final void m4769putBooleanimpl(Bundle bundle, String str, boolean z) {
        bundle.putBoolean(str, z);
    }

    /* renamed from: putBooleanArray-impl, reason: not valid java name */
    public static final void m4770putBooleanArrayimpl(Bundle bundle, String str, boolean[] zArr) {
        bundle.putBooleanArray(str, zArr);
    }

    /* renamed from: putChar-impl, reason: not valid java name */
    public static final void m4771putCharimpl(Bundle bundle, String str, char c) {
        bundle.putChar(str, c);
    }

    /* renamed from: putCharArray-impl, reason: not valid java name */
    public static final void m4772putCharArrayimpl(Bundle bundle, String str, char[] cArr) {
        bundle.putCharArray(str, cArr);
    }

    /* renamed from: putCharSequence-impl, reason: not valid java name */
    public static final void m4773putCharSequenceimpl(Bundle bundle, String str, CharSequence charSequence) {
        bundle.putCharSequence(str, charSequence);
    }

    /* renamed from: putCharSequenceArray-impl, reason: not valid java name */
    public static final void m4774putCharSequenceArrayimpl(Bundle bundle, String str, CharSequence[] charSequenceArr) {
        bundle.putCharSequenceArray(str, charSequenceArr);
    }

    /* renamed from: putCharSequenceList-impl, reason: not valid java name */
    public static final void m4775putCharSequenceListimpl(Bundle bundle, String str, List<? extends CharSequence> list) {
        bundle.putCharSequenceArrayList(str, SavedStateWriterKt.toArrayListUnsafe(list));
    }

    /* renamed from: putDouble-impl, reason: not valid java name */
    public static final void m4776putDoubleimpl(Bundle bundle, String str, double d) {
        bundle.putDouble(str, d);
    }

    /* renamed from: putDoubleArray-impl, reason: not valid java name */
    public static final void m4777putDoubleArrayimpl(Bundle bundle, String str, double[] dArr) {
        bundle.putDoubleArray(str, dArr);
    }

    /* renamed from: putFloat-impl, reason: not valid java name */
    public static final void m4778putFloatimpl(Bundle bundle, String str, float f) {
        bundle.putFloat(str, f);
    }

    /* renamed from: putFloatArray-impl, reason: not valid java name */
    public static final void m4779putFloatArrayimpl(Bundle bundle, String str, float[] fArr) {
        bundle.putFloatArray(str, fArr);
    }

    /* renamed from: putInt-impl, reason: not valid java name */
    public static final void m4780putIntimpl(Bundle bundle, String str, int i) {
        bundle.putInt(str, i);
    }

    /* renamed from: putIntArray-impl, reason: not valid java name */
    public static final void m4781putIntArrayimpl(Bundle bundle, String str, int[] iArr) {
        bundle.putIntArray(str, iArr);
    }

    /* renamed from: putIntList-impl, reason: not valid java name */
    public static final void m4782putIntListimpl(Bundle bundle, String str, List<Integer> list) {
        bundle.putIntegerArrayList(str, SavedStateWriterKt.toArrayListUnsafe(list));
    }

    /* renamed from: putJavaSerializable-impl, reason: not valid java name */
    public static final <T extends Serializable> void m4783putJavaSerializableimpl(Bundle bundle, String str, T t) {
        bundle.putSerializable(str, t);
    }

    /* renamed from: putLong-impl, reason: not valid java name */
    public static final void m4784putLongimpl(Bundle bundle, String str, long j) {
        bundle.putLong(str, j);
    }

    /* renamed from: putLongArray-impl, reason: not valid java name */
    public static final void m4785putLongArrayimpl(Bundle bundle, String str, long[] jArr) {
        bundle.putLongArray(str, jArr);
    }

    /* renamed from: putNull-impl, reason: not valid java name */
    public static final void m4786putNullimpl(Bundle bundle, String str) {
        bundle.putString(str, null);
    }

    /* renamed from: putParcelable-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m4787putParcelableimpl(Bundle bundle, String str, T t) {
        bundle.putParcelable(str, t);
    }

    /* renamed from: putParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m4788putParcelableArrayimpl(Bundle bundle, String str, T[] tArr) {
        bundle.putParcelableArray(str, tArr);
    }

    /* renamed from: putParcelableList-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m4789putParcelableListimpl(Bundle bundle, String str, List<? extends T> list) {
        bundle.putParcelableArrayList(str, SavedStateWriterKt.toArrayListUnsafe(list));
    }

    /* renamed from: putSavedState-impl, reason: not valid java name */
    public static final void m4790putSavedStateimpl(Bundle bundle, String str, Bundle bundle2) {
        bundle.putBundle(str, bundle2);
    }

    /* renamed from: putSavedStateArray-impl, reason: not valid java name */
    public static final void m4791putSavedStateArrayimpl(Bundle bundle, String str, Bundle[] bundleArr) {
        m4788putParcelableArrayimpl(bundle, str, bundleArr);
    }

    /* renamed from: putSavedStateList-impl, reason: not valid java name */
    public static final void m4792putSavedStateListimpl(Bundle bundle, String str, List<Bundle> list) {
        m4789putParcelableListimpl(bundle, str, list);
    }

    /* renamed from: putSize-impl, reason: not valid java name */
    public static final void m4793putSizeimpl(Bundle bundle, String str, Size size) {
        bundle.putSize(str, size);
    }

    /* renamed from: putSizeF-impl, reason: not valid java name */
    public static final void m4794putSizeFimpl(Bundle bundle, String str, SizeF sizeF) {
        bundle.putSizeF(str, sizeF);
    }

    /* renamed from: putSparseParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> void m4795putSparseParcelableArrayimpl(Bundle bundle, String str, SparseArray<T> sparseArray) {
        bundle.putSparseParcelableArray(str, sparseArray);
    }

    /* renamed from: putString-impl, reason: not valid java name */
    public static final void m4796putStringimpl(Bundle bundle, String str, String str2) {
        bundle.putString(str, str2);
    }

    /* renamed from: putStringArray-impl, reason: not valid java name */
    public static final void m4797putStringArrayimpl(Bundle bundle, String str, String[] strArr) {
        bundle.putStringArray(str, strArr);
    }

    /* renamed from: putStringList-impl, reason: not valid java name */
    public static final void m4798putStringListimpl(Bundle bundle, String str, List<String> list) {
        bundle.putStringArrayList(str, SavedStateWriterKt.toArrayListUnsafe(list));
    }

    /* renamed from: remove-impl, reason: not valid java name */
    public static final void m4799removeimpl(Bundle bundle, String str) {
        bundle.remove(str);
    }
}
