package androidx.car.app.serialization;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import androidx.car.app.annotations.CarProtocol;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.compat.XmlAnimatorParser_androidKt;
import androidx.core.app.Person;
import androidx.core.graphics.drawable.IconCompat;
import com.oplus.synergynotificationsdk.contants.Constants;
import com.oplus.systemui.qs.slider.detail.data.EarphoneController;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Bundler {
    public static final Map BUNDLED_TYPE_NAMES;
    public static final Map UNOBFUSCATED_TYPE_NAMES;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class CycleDetectedBundlerException extends TracedBundlerException {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Frame {
        public String mDisplay;
        public Object mObj;

        public Object getObj() {
            return this.mObj;
        }

        public final String toFlatString() {
            return "[" + this.mDisplay + ", " + Bundler.getUnobfuscatedClassName(this.mObj.getClass()) + "]";
        }

        public final String toString() {
            return toFlatString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Trace implements AutoCloseable {
        public final ArrayDeque mFrames;

        public Trace(Object obj, String str, ArrayDeque arrayDeque) {
            this.mFrames = arrayDeque;
            if (obj != null) {
                Frame frame = new Frame();
                frame.mObj = obj;
                frame.mDisplay = str;
                VarHandle.storeStoreFence();
                arrayDeque.addFirst(frame);
            }
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
            this.mFrames.removeFirst();
        }

        public final String toFlatString() {
            StringBuilder sb = new StringBuilder();
            int iMin = Math.min(this.mFrames.size(), 8);
            Iterator itDescendingIterator = this.mFrames.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                int i = iMin - 1;
                if (iMin <= 0) {
                    break;
                }
                sb.append(((Frame) itDescendingIterator.next()).toFlatString());
                iMin = i;
            }
            if (itDescendingIterator.hasNext()) {
                sb.append("[...]");
            }
            return sb.toString();
        }
    }

    static {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(Boolean.class, "bool");
        arrayMap.put(Byte.class, "byte");
        arrayMap.put(Short.class, "short");
        arrayMap.put(Integer.class, "int");
        arrayMap.put(Long.class, "long");
        arrayMap.put(Double.class, "double");
        arrayMap.put(Float.class, "float");
        arrayMap.put(String.class, "string");
        arrayMap.put(Parcelable.class, "parcelable");
        arrayMap.put(Map.class, "map");
        arrayMap.put(List.class, "list");
        arrayMap.put(IconCompat.class, "image");
        UNOBFUSCATED_TYPE_NAMES = arrayMap;
        ArrayMap arrayMap2 = new ArrayMap();
        arrayMap2.put(0, "primitive");
        arrayMap2.put(1, "iInterface");
        arrayMap2.put(9, "iBinder");
        arrayMap2.put(2, "map");
        arrayMap2.put(3, XmlAnimatorParser_androidKt.TagSet);
        arrayMap2.put(4, "list");
        arrayMap2.put(5, "object");
        arrayMap2.put(6, "image");
        BUNDLED_TYPE_NAMES = arrayMap2;
    }

    public static void deserializeCollection(Bundle bundle, Collection collection, Trace trace) throws TracedBundlerException {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("tag_value");
        if (parcelableArrayList == null) {
            throw new TracedBundlerException("Bundle is missing the collection", trace);
        }
        int size = parcelableArrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = parcelableArrayList.get(i);
            i++;
            collection.add(fromBundle((Bundle) ((Parcelable) obj), trace));
        }
    }

    public static Object deserializeEnum(Bundle bundle, Trace trace) throws TracedBundlerException {
        String string = bundle.getString("tag_value");
        if (string == null) {
            throw new TracedBundlerException(Bundler$$ExternalSyntheticOutline0.m("Missing enum name [", string, "]"), trace);
        }
        String string2 = bundle.getString("tag_class_name");
        if (string2 == null) {
            throw new TracedBundlerException(Bundler$$ExternalSyntheticOutline0.m("Missing enum className [", string2, "]"), trace);
        }
        try {
            return getClassOrSuperclassMethod(Class.forName(string2), "valueOf", trace).invoke(null, string);
        } catch (ClassNotFoundException e) {
            throw new TracedBundlerException(Bundler$$ExternalSyntheticOutline0.m("Enum class [", string2, "] not found"), trace, e);
        } catch (IllegalArgumentException e2) {
            throw new TracedBundlerException(CarZone$$ExternalSyntheticOutline0.m("Enum value [", string, "] does not exist in enum class [", string2, "]"), trace, e2);
        } catch (ReflectiveOperationException e3) {
            throw new TracedBundlerException(Bundler$$ExternalSyntheticOutline0.m("Enum of class [", string2, "] missing valueOf method"), trace, e3);
        }
    }

    public static Object deserializeIInterface(Bundle bundle, Trace trace) throws IllegalAccessException, TracedBundlerException, IllegalArgumentException, InvocationTargetException {
        IBinder binder = bundle.getBinder("tag_value");
        if (binder == null) {
            throw new TracedBundlerException("Bundle is missing the binder", trace);
        }
        String string = bundle.getString("tag_class_name");
        if (string == null) {
            throw new TracedBundlerException("Bundle is missing IInterface class name", trace);
        }
        try {
            Object objInvoke = getClassOrSuperclassMethod(Class.forName(string), "asInterface", trace).invoke(null, binder);
            if (objInvoke != null) {
                return objInvoke;
            }
            throw new TracedBundlerException("Failed to get interface from binder", trace);
        } catch (ClassNotFoundException e) {
            throw new TracedBundlerException("Binder for unknown IInterface: ".concat(string), trace, e);
        } catch (ReflectiveOperationException e2) {
            throw new TracedBundlerException("Method to create IInterface from a Binder is not accessible for interface: ".concat(string), trace, e2);
        }
    }

    public static Object deserializeMap(Bundle bundle, Trace trace) throws TracedBundlerException {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("tag_value");
        if (parcelableArrayList == null) {
            throw new TracedBundlerException("Bundle is missing the map", trace);
        }
        HashMap map = new HashMap();
        int size = parcelableArrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = parcelableArrayList.get(i);
            i++;
            Bundle bundle2 = (Bundle) ((Parcelable) obj);
            Bundle bundle3 = bundle2.getBundle("tag_1");
            Bundle bundle4 = bundle2.getBundle("tag_2");
            if (bundle3 == null) {
                throw new TracedBundlerException("Bundle is missing key", trace);
            }
            map.put(fromBundle(bundle3, trace), bundle4 == null ? null : fromBundle(bundle4, trace));
        }
        return map;
    }

    public static Object deserializeObject(Bundle bundle, Trace trace) throws IllegalAccessException, TracedBundlerException, NoSuchMethodException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String string = bundle.getString("tag_class_name");
        if (string == null) {
            throw new TracedBundlerException("Bundle is missing the class name", trace);
        }
        try {
            Class<?> cls = Class.forName(string);
            if (!cls.isAnnotationPresent(CarProtocol.class)) {
                throw new TracedBundlerException("Invalid class not marked as CarProtocol: ".concat(string), trace);
            }
            Class[] clsArr = new Class[0];
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(null);
            declaredConstructor.setAccessible(true);
            Object objNewInstance = declaredConstructor.newInstance(null);
            for (Field field : getFields(cls)) {
                field.setAccessible(true);
                String str = field.getDeclaringClass().getName() + field.getName();
                Object obj = bundle.get(str);
                if (obj == null) {
                    obj = bundle.get(str.replaceAll("androidx.core.graphics.drawable.IconCompat", "android.support.v4.graphics.drawable.IconCompat"));
                }
                if (obj instanceof Bundle) {
                    field.set(objNewInstance, fromBundle((Bundle) obj, trace));
                } else if (obj == null && Log.isLoggable("CarApp.Bun", 3)) {
                    Log.d("CarApp.Bun", "Value is null for field: " + field);
                }
            }
            return objNewInstance;
        } catch (ClassNotFoundException e) {
            throw new TracedBundlerException("Object for unknown class: ".concat(string), trace, e);
        } catch (IllegalArgumentException e2) {
            throw new TracedBundlerException("Failed to deserialize class: ".concat(string), trace, e2);
        } catch (NoSuchMethodException e3) {
            throw new TracedBundlerException("Object missing no args constructor: ".concat(string), trace, e3);
        } catch (ReflectiveOperationException e4) {
            throw new TracedBundlerException("Constructor or field is not accessible: ".concat(string), trace, e4);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(1:4)|5|(2:73|6)|9|10|71|64|68|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f6, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f7, code lost:
    
        r4.addSuppressed(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object fromBundle(android.os.Bundle r4, androidx.car.app.serialization.Bundler.Trace r5) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.car.app.serialization.Bundler.fromBundle(android.os.Bundle, androidx.car.app.serialization.Bundler$Trace):java.lang.Object");
    }

    public static Method getClassOrSuperclassMethod(Class cls, String str, Trace trace) throws TracedBundlerException, SecurityException {
        if (cls == null || cls == Object.class) {
            throw new TracedBundlerException("No method " + str + " in class " + cls, trace);
        }
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals(str)) {
                method.setAccessible(true);
                return method;
            }
        }
        return getClassOrSuperclassMethod(cls.getSuperclass(), str, trace);
    }

    public static List getFields(Class cls) {
        ArrayList arrayList = new ArrayList();
        if (cls != null && cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    arrayList.add(field);
                }
            }
            arrayList.addAll(getFields(cls.getSuperclass()));
        }
        return arrayList;
    }

    public static String getUnobfuscatedClassName(Class cls) {
        String str = (String) ((ArrayMap) UNOBFUSCATED_TYPE_NAMES).get(cls);
        if (str == null) {
            if (List.class.isAssignableFrom(cls)) {
                return "<List>";
            }
            if (Map.class.isAssignableFrom(cls)) {
                return "<Map>";
            }
            if (Set.class.isAssignableFrom(cls)) {
                return "<Set>";
            }
        }
        return str == null ? cls.getSimpleName() : str;
    }

    public static Bundle serializeCollection(Collection collection, Trace trace) {
        Bundle bundle = new Bundle(2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            arrayList.add(toBundle(it.next(), "<item " + i + ">", trace));
            i++;
        }
        bundle.putParcelableArrayList("tag_value", arrayList);
        return bundle;
    }

    public static Bundle serializeEnum(Object obj, Trace trace) throws TracedBundlerException {
        Bundle bundle = new Bundle(3);
        bundle.putInt("tag_class_type", 7);
        try {
            bundle.putString("tag_value", (String) getClassOrSuperclassMethod(obj.getClass(), EarphoneController.COLUMN_NAME, trace).invoke(obj, null));
            bundle.putString("tag_class_name", obj.getClass().getName());
            return bundle;
        } catch (ReflectiveOperationException e) {
            throw new TracedBundlerException("Enum missing name method", trace, e);
        }
    }

    public static Bundle serializeMap(Map map, Trace trace) {
        Bundle bundle = new Bundle(2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            Bundle bundle2 = new Bundle(2);
            bundle2.putBundle("tag_1", toBundle(entry.getKey(), "<key " + i + ">", trace));
            if (entry.getValue() != null) {
                bundle2.putBundle("tag_2", toBundle(entry.getValue(), "<value " + i + ">", trace));
            }
            i++;
            arrayList.add(bundle2);
        }
        bundle.putInt("tag_class_type", 2);
        bundle.putParcelableArrayList("tag_value", arrayList);
        return bundle;
    }

    public static Bundle serializeObject(Object obj, Trace trace) throws IllegalAccessException, TracedBundlerException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        String name = obj.getClass().getName();
        if (!obj.getClass().isAnnotationPresent(CarProtocol.class)) {
            throw new TracedBundlerException("Invalid class not marked as CarProtocol: ".concat(name), trace);
        }
        try {
            Class[] clsArr = new Class[0];
            obj.getClass().getDeclaredConstructor(null);
            List<Field> fields = getFields(obj.getClass());
            Bundle bundle = new Bundle(((ArrayList) fields).size() + 2);
            bundle.putInt("tag_class_type", 5);
            bundle.putString("tag_class_name", name);
            for (Field field : fields) {
                field.setAccessible(true);
                String strM = Bundler$$ExternalSyntheticOutline0.m(field.getDeclaringClass().getName(), field.getName());
                try {
                    Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        bundle.putParcelable(strM, toBundle(obj2, field.getName(), trace));
                    }
                } catch (IllegalAccessException e) {
                    throw new TracedBundlerException("Field is not accessible: ".concat(strM), trace, e);
                }
            }
            return bundle;
        } catch (NoSuchMethodException e2) {
            throw new TracedBundlerException("Class to deserialize is missing a no args constructor: ".concat(name), trace, e2);
        }
    }

    public static Bundle serializePerson(Person person) {
        person.getClass();
        Bundle bundle = new Bundle();
        bundle.putCharSequence(EarphoneController.COLUMN_NAME, person.mName);
        IconCompat iconCompat = person.mIcon;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.toBundle() : null);
        bundle.putString("uri", person.mUri);
        bundle.putString(Constants.KEY, person.mKey);
        bundle.putBoolean("isBot", person.mIsBot);
        bundle.putBoolean("isImportant", person.mIsImportant);
        bundle.putInt("tag_class_type", 10);
        return bundle;
    }

    public static Bundle serializePrimitive(Object obj, Trace trace) throws TracedBundlerException {
        Bundle bundle = new Bundle(2);
        bundle.putInt("tag_class_type", 0);
        if (obj instanceof Boolean) {
            bundle.putBoolean("tag_value", ((Boolean) obj).booleanValue());
            return bundle;
        }
        if (obj instanceof Byte) {
            bundle.putByte("tag_value", ((Byte) obj).byteValue());
            return bundle;
        }
        if (obj instanceof Character) {
            bundle.putChar("tag_value", ((Character) obj).charValue());
            return bundle;
        }
        if (obj instanceof Short) {
            bundle.putShort("tag_value", ((Short) obj).shortValue());
            return bundle;
        }
        if (obj instanceof Integer) {
            bundle.putInt("tag_value", ((Integer) obj).intValue());
            return bundle;
        }
        if (obj instanceof Long) {
            bundle.putLong("tag_value", ((Long) obj).longValue());
            return bundle;
        }
        if (obj instanceof Double) {
            bundle.putDouble("tag_value", ((Double) obj).doubleValue());
            return bundle;
        }
        if (obj instanceof Float) {
            bundle.putFloat("tag_value", ((Float) obj).floatValue());
            return bundle;
        }
        if (obj instanceof String) {
            bundle.putString("tag_value", (String) obj);
            return bundle;
        }
        if (!(obj instanceof Parcelable)) {
            throw new TracedBundlerException("Unsupported primitive type: ".concat(obj.getClass().getName()), trace);
        }
        bundle.putParcelable("tag_value", (Parcelable) obj);
        return bundle;
    }

    public static Bundle toBundle(Object obj, String str, Trace trace) throws CycleDetectedBundlerException {
        if (obj != null) {
            Iterator it = trace.mFrames.iterator();
            while (it.hasNext()) {
                if (((Frame) it.next()).getObj() == obj) {
                    throw new CycleDetectedBundlerException("Found cycle while bundling type ".concat(obj.getClass().getSimpleName()), trace);
                }
            }
        }
        Trace trace2 = new Trace(obj, str, trace.mFrames);
        try {
            if (obj == null) {
                throw new TracedBundlerException("Bundling of null object is not supported", trace2);
            }
            if (obj instanceof IconCompat) {
                Bundle bundle = new Bundle(2);
                bundle.putInt("tag_class_type", 6);
                bundle.putBundle("tag_value", ((IconCompat) obj).toBundle());
                trace2.close();
                return bundle;
            }
            if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Short) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof String) && !(obj instanceof Parcelable)) {
                if (obj instanceof IInterface) {
                    IInterface iInterface = (IInterface) obj;
                    Bundle bundle2 = new Bundle(3);
                    String name = iInterface.getClass().getName();
                    bundle2.putInt("tag_class_type", 1);
                    bundle2.putBinder("tag_value", iInterface.asBinder());
                    bundle2.putString("tag_class_name", name);
                    trace2.close();
                    return bundle2;
                }
                if (obj instanceof IBinder) {
                    Bundle bundle3 = new Bundle(2);
                    bundle3.putInt("tag_class_type", 9);
                    bundle3.putBinder("tag_value", (IBinder) obj);
                    trace2.close();
                    return bundle3;
                }
                if (obj instanceof Map) {
                    Bundle bundleSerializeMap = serializeMap((Map) obj, trace2);
                    trace2.close();
                    return bundleSerializeMap;
                }
                if (obj instanceof List) {
                    Bundle bundleSerializeCollection = serializeCollection((List) obj, trace2);
                    bundleSerializeCollection.putInt("tag_class_type", 4);
                    trace2.close();
                    return bundleSerializeCollection;
                }
                if (obj instanceof Set) {
                    Bundle bundleSerializeCollection2 = serializeCollection((Set) obj, trace2);
                    bundleSerializeCollection2.putInt("tag_class_type", 3);
                    trace2.close();
                    return bundleSerializeCollection2;
                }
                if (obj.getClass().isEnum()) {
                    Bundle bundleSerializeEnum = serializeEnum(obj, trace2);
                    trace2.close();
                    return bundleSerializeEnum;
                }
                if (obj instanceof Class) {
                    Bundle bundle4 = new Bundle(2);
                    bundle4.putInt("tag_class_type", 8);
                    bundle4.putString("tag_value", ((Class) obj).getName());
                    trace2.close();
                    return bundle4;
                }
                if (obj.getClass().isArray()) {
                    throw new TracedBundlerException("Object serializing contains an array, use a list or a set instead", trace2);
                }
                if (obj instanceof Person) {
                    Bundle bundleSerializePerson = serializePerson((Person) obj);
                    trace2.close();
                    return bundleSerializePerson;
                }
                Bundle bundleSerializeObject = serializeObject(obj, trace2);
                trace2.close();
                return bundleSerializeObject;
            }
            Bundle bundleSerializePrimitive = serializePrimitive(obj, trace2);
            trace2.close();
            return bundleSerializePrimitive;
        } catch (Throwable th) {
            try {
                trace2.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class TracedBundlerException extends BundlerException {
        /* JADX WARN: Illegal instructions before constructor call */
        public TracedBundlerException(String str, Trace trace) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, ", frames: ");
            sbM16m.append(trace.toFlatString());
            super(sbM16m.toString());
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public TracedBundlerException(String str, Trace trace, Throwable th) {
            StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, ", frames: ");
            sbM16m.append(trace.toFlatString());
            super(sbM16m.toString(), th);
        }
    }
}
