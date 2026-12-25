package androidx.savedstate;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SavedStateReader {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static Bundle m4700constructorimpl(Bundle bundle) {
        return bundle;
    }

    /* renamed from: contains-impl, reason: not valid java name */
    public static final boolean m4701containsimpl(Bundle bundle, String str) {
        return bundle.containsKey(str);
    }

    /* renamed from: contentDeepEquals-impl, reason: not valid java name */
    public static final boolean m4702contentDeepEqualsimpl(Bundle bundle, Bundle bundle2) {
        return SavedStateReaderKt__SavedStateReader_androidKt.contentDeepEquals$SavedStateReaderKt__SavedStateReader_androidKt(bundle, bundle2);
    }

    /* renamed from: contentDeepToString-impl, reason: not valid java name */
    public static final String m4703contentDeepToStringimpl(Bundle bundle) {
        int size = bundle.size();
        if (size > 429496729) {
            size = 429496729;
        }
        StringBuilder sb = new StringBuilder((size * 5) + 2);
        SavedStateReaderKt__SavedStateReader_androidKt.contentDeepToString$SavedStateReaderKt__SavedStateReader_androidKt(bundle, sb, new ArrayList());
        return sb.toString();
    }

    /* renamed from: getBinder-impl, reason: not valid java name */
    public static final IBinder m4704getBinderimpl(Bundle bundle, String str) {
        IBinder binder = bundle.getBinder(str);
        if (binder != null) {
            return binder;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getBinderOrNull-impl, reason: not valid java name */
    public static final IBinder m4705getBinderOrNullimpl(Bundle bundle, String str) {
        return bundle.getBinder(str);
    }

    /* renamed from: getBoolean-impl, reason: not valid java name */
    public static final boolean m4706getBooleanimpl(Bundle bundle, String str) {
        boolean z = bundle.getBoolean(str, false);
        if (z || !bundle.getBoolean(str, true)) {
            return z;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getBooleanArray-impl, reason: not valid java name */
    public static final boolean[] m4707getBooleanArrayimpl(Bundle bundle, String str) {
        boolean[] booleanArray = bundle.getBooleanArray(str);
        if (booleanArray != null) {
            return booleanArray;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getBooleanArrayOrNull-impl, reason: not valid java name */
    public static final boolean[] m4708getBooleanArrayOrNullimpl(Bundle bundle, String str) {
        return bundle.getBooleanArray(str);
    }

    /* renamed from: getBooleanOrNull-impl, reason: not valid java name */
    public static final Boolean m4709getBooleanOrNullimpl(Bundle bundle, String str) {
        boolean z = bundle.getBoolean(str, false);
        if (z || !bundle.getBoolean(str, true)) {
            return Boolean.valueOf(z);
        }
        return null;
    }

    /* renamed from: getChar-impl, reason: not valid java name */
    public static final char m4710getCharimpl(Bundle bundle, String str) {
        char c = bundle.getChar(str, (char) 0);
        if (c == 0 && bundle.getChar(str, (char) 65535) == 65535) {
            throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
        }
        return c;
    }

    /* renamed from: getCharArray-impl, reason: not valid java name */
    public static final char[] m4711getCharArrayimpl(Bundle bundle, String str) {
        char[] charArray = bundle.getCharArray(str);
        if (charArray != null) {
            return charArray;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getCharArrayOrNull-impl, reason: not valid java name */
    public static final char[] m4712getCharArrayOrNullimpl(Bundle bundle, String str) {
        return bundle.getCharArray(str);
    }

    /* renamed from: getCharOrNull-impl, reason: not valid java name */
    public static final Character m4713getCharOrNullimpl(Bundle bundle, String str) {
        char c = bundle.getChar(str, (char) 0);
        if (c == 0 && bundle.getChar(str, (char) 65535) == 65535) {
            return null;
        }
        return Character.valueOf(c);
    }

    /* renamed from: getCharSequence-impl, reason: not valid java name */
    public static final CharSequence m4714getCharSequenceimpl(Bundle bundle, String str) {
        CharSequence charSequence = bundle.getCharSequence(str);
        if (charSequence != null) {
            return charSequence;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getCharSequenceArray-impl, reason: not valid java name */
    public static final CharSequence[] m4715getCharSequenceArrayimpl(Bundle bundle, String str) {
        CharSequence[] charSequenceArray = bundle.getCharSequenceArray(str);
        if (charSequenceArray != null) {
            return charSequenceArray;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getCharSequenceArrayOrNull-impl, reason: not valid java name */
    public static final CharSequence[] m4716getCharSequenceArrayOrNullimpl(Bundle bundle, String str) {
        return bundle.getCharSequenceArray(str);
    }

    /* renamed from: getCharSequenceList-impl, reason: not valid java name */
    public static final List<CharSequence> m4717getCharSequenceListimpl(Bundle bundle, String str) {
        ArrayList<CharSequence> charSequenceArrayList = bundle.getCharSequenceArrayList(str);
        if (charSequenceArrayList != null) {
            return charSequenceArrayList;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getCharSequenceListOrNull-impl, reason: not valid java name */
    public static final List<CharSequence> m4718getCharSequenceListOrNullimpl(Bundle bundle, String str) {
        return bundle.getCharSequenceArrayList(str);
    }

    /* renamed from: getCharSequenceOrNull-impl, reason: not valid java name */
    public static final CharSequence m4719getCharSequenceOrNullimpl(Bundle bundle, String str) {
        return bundle.getCharSequence(str);
    }

    /* renamed from: getDouble-impl, reason: not valid java name */
    public static final double m4720getDoubleimpl(Bundle bundle, String str) {
        double d = bundle.getDouble(str, Double.MIN_VALUE);
        if (d == Double.MIN_VALUE && bundle.getDouble(str, Double.MAX_VALUE) == Double.MAX_VALUE) {
            throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
        }
        return d;
    }

    /* renamed from: getDoubleArray-impl, reason: not valid java name */
    public static final double[] m4721getDoubleArrayimpl(Bundle bundle, String str) {
        double[] doubleArray = bundle.getDoubleArray(str);
        if (doubleArray != null) {
            return doubleArray;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getDoubleArrayOrNull-impl, reason: not valid java name */
    public static final double[] m4722getDoubleArrayOrNullimpl(Bundle bundle, String str) {
        return bundle.getDoubleArray(str);
    }

    /* renamed from: getDoubleOrNull-impl, reason: not valid java name */
    public static final Double m4723getDoubleOrNullimpl(Bundle bundle, String str) {
        double d = bundle.getDouble(str, Double.MIN_VALUE);
        if (d == Double.MIN_VALUE && bundle.getDouble(str, Double.MAX_VALUE) == Double.MAX_VALUE) {
            return null;
        }
        return Double.valueOf(d);
    }

    /* renamed from: getFloat-impl, reason: not valid java name */
    public static final float m4724getFloatimpl(Bundle bundle, String str) {
        float f = bundle.getFloat(str, Float.MIN_VALUE);
        if (f == Float.MIN_VALUE && bundle.getFloat(str, Float.MAX_VALUE) == Float.MAX_VALUE) {
            throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
        }
        return f;
    }

    /* renamed from: getFloatArray-impl, reason: not valid java name */
    public static final float[] m4725getFloatArrayimpl(Bundle bundle, String str) {
        float[] floatArray = bundle.getFloatArray(str);
        if (floatArray != null) {
            return floatArray;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getFloatArrayOrNull-impl, reason: not valid java name */
    public static final float[] m4726getFloatArrayOrNullimpl(Bundle bundle, String str) {
        return bundle.getFloatArray(str);
    }

    /* renamed from: getFloatOrNull-impl, reason: not valid java name */
    public static final Float m4727getFloatOrNullimpl(Bundle bundle, String str) {
        float f = bundle.getFloat(str, Float.MIN_VALUE);
        if (f == Float.MIN_VALUE && bundle.getFloat(str, Float.MAX_VALUE) == Float.MAX_VALUE) {
            return null;
        }
        return Float.valueOf(f);
    }

    /* renamed from: getInt-impl, reason: not valid java name */
    public static final int m4728getIntimpl(Bundle bundle, String str) {
        int i = bundle.getInt(str, Integer.MIN_VALUE);
        if (i == Integer.MIN_VALUE && bundle.getInt(str, Integer.MAX_VALUE) == Integer.MAX_VALUE) {
            throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
        }
        return i;
    }

    /* renamed from: getIntArray-impl, reason: not valid java name */
    public static final int[] m4729getIntArrayimpl(Bundle bundle, String str) {
        int[] intArray = bundle.getIntArray(str);
        if (intArray != null) {
            return intArray;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getIntArrayOrNull-impl, reason: not valid java name */
    public static final int[] m4730getIntArrayOrNullimpl(Bundle bundle, String str) {
        return bundle.getIntArray(str);
    }

    /* renamed from: getIntList-impl, reason: not valid java name */
    public static final List<Integer> m4731getIntListimpl(Bundle bundle, String str) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getIntListOrNull-impl, reason: not valid java name */
    public static final List<Integer> m4732getIntListOrNullimpl(Bundle bundle, String str) {
        return bundle.getIntegerArrayList(str);
    }

    /* renamed from: getIntOrNull-impl, reason: not valid java name */
    public static final Integer m4733getIntOrNullimpl(Bundle bundle, String str) {
        int i = bundle.getInt(str, Integer.MIN_VALUE);
        if (i == Integer.MIN_VALUE && bundle.getInt(str, Integer.MAX_VALUE) == Integer.MAX_VALUE) {
            return null;
        }
        return Integer.valueOf(i);
    }

    /* renamed from: getJavaSerializable-impl, reason: not valid java name */
    public static final <T extends Serializable> T m4734getJavaSerializableimpl(Bundle bundle, String str, KClass kClass) {
        T t = (T) bundle.getSerializable(str, JvmClassMappingKt.getJavaClass(kClass));
        if (t != null) {
            return t;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getJavaSerializableOrNull-impl, reason: not valid java name */
    public static final <T extends Serializable> T m4735getJavaSerializableOrNullimpl(Bundle bundle, String str, KClass kClass) {
        return (T) bundle.getSerializable(str, JvmClassMappingKt.getJavaClass(kClass));
    }

    /* renamed from: getLong-impl, reason: not valid java name */
    public static final long m4736getLongimpl(Bundle bundle, String str) {
        long j = bundle.getLong(str, Long.MIN_VALUE);
        if (j == Long.MIN_VALUE && bundle.getLong(str, Long.MAX_VALUE) == Long.MAX_VALUE) {
            throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
        }
        return j;
    }

    /* renamed from: getLongArray-impl, reason: not valid java name */
    public static final long[] m4737getLongArrayimpl(Bundle bundle, String str) {
        long[] longArray = bundle.getLongArray(str);
        if (longArray != null) {
            return longArray;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getLongArrayOrNull-impl, reason: not valid java name */
    public static final long[] m4738getLongArrayOrNullimpl(Bundle bundle, String str) {
        return bundle.getLongArray(str);
    }

    /* renamed from: getLongOrNull-impl, reason: not valid java name */
    public static final Long m4739getLongOrNullimpl(Bundle bundle, String str) {
        long j = bundle.getLong(str, Long.MIN_VALUE);
        if (j == Long.MIN_VALUE && bundle.getLong(str, Long.MAX_VALUE) == Long.MAX_VALUE) {
            return null;
        }
        return Long.valueOf(j);
    }

    /* renamed from: getParcelable-impl, reason: not valid java name */
    public static final <T extends Parcelable> T m4740getParcelableimpl(Bundle bundle, String str, KClass kClass) {
        T t = (T) bundle.getParcelable(str, JvmClassMappingKt.getJavaClass(kClass));
        if (t != null) {
            return t;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> T[] m4741getParcelableArrayimpl(Bundle bundle, String str, KClass kClass) {
        T[] tArr = (T[]) m4742getParcelableArrayOrNullimpl(bundle, str, kClass);
        if (tArr != null) {
            return tArr;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getParcelableArrayOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> T[] m4742getParcelableArrayOrNullimpl(Bundle bundle, String str, KClass kClass) {
        T[] tArr = (T[]) ((Parcelable[]) bundle.getParcelableArray(str, JvmClassMappingKt.getJavaClass(kClass)));
        if (tArr != null) {
            return tArr;
        }
        return null;
    }

    /* renamed from: getParcelableList-impl, reason: not valid java name */
    public static final <T extends Parcelable> List<T> m4743getParcelableListimpl(Bundle bundle, String str, KClass kClass) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(str, JvmClassMappingKt.getJavaClass(kClass));
        if (parcelableArrayList != null) {
            return parcelableArrayList;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getParcelableListOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> List<T> m4744getParcelableListOrNullimpl(Bundle bundle, String str, KClass kClass) {
        return bundle.getParcelableArrayList(str, JvmClassMappingKt.getJavaClass(kClass));
    }

    /* renamed from: getParcelableOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> T m4745getParcelableOrNullimpl(Bundle bundle, String str, KClass kClass) {
        return (T) bundle.getParcelable(str, JvmClassMappingKt.getJavaClass(kClass));
    }

    /* renamed from: getSavedState-impl, reason: not valid java name */
    public static final Bundle m4746getSavedStateimpl(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getSavedStateArray-impl, reason: not valid java name */
    public static final Bundle[] m4747getSavedStateArrayimpl(Bundle bundle, String str) {
        return (Bundle[]) m4741getParcelableArrayimpl(bundle, str, Reflection.getOrCreateKotlinClass(Bundle.class));
    }

    /* renamed from: getSavedStateArrayOrNull-impl, reason: not valid java name */
    public static final Bundle[] m4748getSavedStateArrayOrNullimpl(Bundle bundle, String str) {
        return (Bundle[]) m4742getParcelableArrayOrNullimpl(bundle, str, Reflection.getOrCreateKotlinClass(Bundle.class));
    }

    /* renamed from: getSavedStateList-impl, reason: not valid java name */
    public static final List<Bundle> m4749getSavedStateListimpl(Bundle bundle, String str) {
        return m4743getParcelableListimpl(bundle, str, Reflection.getOrCreateKotlinClass(Bundle.class));
    }

    /* renamed from: getSavedStateListOrNull-impl, reason: not valid java name */
    public static final List<Bundle> m4750getSavedStateListOrNullimpl(Bundle bundle, String str) {
        return m4744getParcelableListOrNullimpl(bundle, str, Reflection.getOrCreateKotlinClass(Bundle.class));
    }

    /* renamed from: getSavedStateOrNull-impl, reason: not valid java name */
    public static final Bundle m4751getSavedStateOrNullimpl(Bundle bundle, String str) {
        return bundle.getBundle(str);
    }

    /* renamed from: getSize-impl, reason: not valid java name */
    public static final Size m4752getSizeimpl(Bundle bundle, String str) {
        Size size = bundle.getSize(str);
        if (size != null) {
            return size;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getSizeF-impl, reason: not valid java name */
    public static final SizeF m4753getSizeFimpl(Bundle bundle, String str) {
        SizeF sizeF = bundle.getSizeF(str);
        if (sizeF != null) {
            return sizeF;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getSizeFOrNull-impl, reason: not valid java name */
    public static final SizeF m4754getSizeFOrNullimpl(Bundle bundle, String str) {
        return bundle.getSizeF(str);
    }

    /* renamed from: getSizeOrNull-impl, reason: not valid java name */
    public static final Size m4755getSizeOrNullimpl(Bundle bundle, String str) {
        return bundle.getSize(str);
    }

    /* renamed from: getSparseParcelableArray-impl, reason: not valid java name */
    public static final <T extends Parcelable> SparseArray<T> m4756getSparseParcelableArrayimpl(Bundle bundle, String str, KClass kClass) {
        SparseArray<T> sparseArrayM4757getSparseParcelableArrayOrNullimpl = m4757getSparseParcelableArrayOrNullimpl(bundle, str, kClass);
        if (sparseArrayM4757getSparseParcelableArrayOrNullimpl != null) {
            return sparseArrayM4757getSparseParcelableArrayOrNullimpl;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getSparseParcelableArrayOrNull-impl, reason: not valid java name */
    public static final <T extends Parcelable> SparseArray<T> m4757getSparseParcelableArrayOrNullimpl(Bundle bundle, String str, KClass kClass) {
        return bundle.getSparseParcelableArray(str, JvmClassMappingKt.getJavaClass(kClass));
    }

    /* renamed from: getString-impl, reason: not valid java name */
    public static final String m4758getStringimpl(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getStringArray-impl, reason: not valid java name */
    public static final String[] m4759getStringArrayimpl(Bundle bundle, String str) {
        String[] stringArray = bundle.getStringArray(str);
        if (stringArray != null) {
            return stringArray;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getStringArrayOrNull-impl, reason: not valid java name */
    public static final String[] m4760getStringArrayOrNullimpl(Bundle bundle, String str) {
        return bundle.getStringArray(str);
    }

    /* renamed from: getStringList-impl, reason: not valid java name */
    public static final List<String> m4761getStringListimpl(Bundle bundle, String str) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
        if (stringArrayList != null) {
            return stringArrayList;
        }
        throw SavedStateReader$$ExternalSyntheticOutline0.m(str);
    }

    /* renamed from: getStringListOrNull-impl, reason: not valid java name */
    public static final List<String> m4762getStringListOrNullimpl(Bundle bundle, String str) {
        return bundle.getStringArrayList(str);
    }

    /* renamed from: getStringOrNull-impl, reason: not valid java name */
    public static final String m4763getStringOrNullimpl(Bundle bundle, String str) {
        return bundle.getString(str);
    }

    /* renamed from: isNull-impl, reason: not valid java name */
    public static final boolean m4764isNullimpl(Bundle bundle, String str) {
        return m4701containsimpl(bundle, str) && bundle.get(str) == null;
    }

    /* renamed from: toMap-impl, reason: not valid java name */
    public static final Map<String, Object> m4765toMapimpl(Bundle bundle) {
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            mapCreateMapBuilder.put(str, bundle.get(str));
        }
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }
}
