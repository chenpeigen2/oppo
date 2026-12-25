package com.google.gson.internal;

import com.google.gson.JsonIOException;
import com.google.gson.internal.reflect.ReflectionHelper;
import com.google.gson.reflect.TypeToken;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialBrightness;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialCursorHelper$parseRowData$instanceCreator$1;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ConstructorConstructor {
    public Map instanceCreators;
    public List reflectionFilters;
    public boolean useJdkUnsafe;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.ConstructorConstructor$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements ObjectConstructor {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Type val$type;
        public /* synthetic */ OplusPictorialCursorHelper$parseRowData$instanceCreator$1 val$typeCreator;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public final Object construct() {
            switch (this.$r8$classId) {
            }
            return new PictorialBrightness(0, 0, 0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.ConstructorConstructor$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements ObjectConstructor {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ String val$exceptionMessage;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public final Object construct() {
            switch (this.$r8$classId) {
                case 0:
                    throw new JsonIOException(this.val$exceptionMessage);
                case 1:
                    throw new JsonIOException(this.val$exceptionMessage);
                default:
                    throw new JsonIOException(this.val$exceptionMessage);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.ConstructorConstructor$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 implements ObjectConstructor {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Type val$type;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public final Object construct() {
            switch (this.$r8$classId) {
                case 0:
                    Type type = this.val$type;
                    if (!(type instanceof ParameterizedType)) {
                        ConstructorConstructor$5$$ExternalSyntheticBUOutline0.m(this.val$type.toString(), "Invalid EnumSet type: ");
                        break;
                    } else {
                        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                        if (!(type2 instanceof Class)) {
                            ConstructorConstructor$5$$ExternalSyntheticBUOutline0.m(this.val$type.toString(), "Invalid EnumSet type: ");
                            break;
                        } else {
                            break;
                        }
                    }
                default:
                    Type type3 = this.val$type;
                    if (!(type3 instanceof ParameterizedType)) {
                        ConstructorConstructor$5$$ExternalSyntheticBUOutline0.m(this.val$type.toString(), "Invalid EnumMap type: ");
                        break;
                    } else {
                        Type type4 = ((ParameterizedType) type3).getActualTypeArguments()[0];
                        if (!(type4 instanceof Class)) {
                            ConstructorConstructor$5$$ExternalSyntheticBUOutline0.m(this.val$type.toString(), "Invalid EnumMap type: ");
                            break;
                        } else {
                            break;
                        }
                    }
            }
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.ConstructorConstructor$9, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass9 implements ObjectConstructor {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object val$constructor;

        public /* synthetic */ AnonymousClass9(int i) {
            this.$r8$classId = i;
        }

        @Override // com.google.gson.internal.ObjectConstructor
        public final Object construct() {
            switch (this.$r8$classId) {
                case 0:
                    try {
                        return ((Constructor) this.val$constructor).newInstance(null);
                    } catch (IllegalAccessException e) {
                        ReflectionHelper.RecordHelper recordHelper = ReflectionHelper.RECORD_HELPER;
                        Status$$ExternalSyntheticBUOutline0.m("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
                        return null;
                    } catch (InstantiationException e2) {
                        throw new RuntimeException("Failed to invoke constructor '" + ReflectionHelper.constructorToString((Constructor) this.val$constructor) + "' with no args", e2);
                    } catch (InvocationTargetException e3) {
                        Status$$ExternalSyntheticBUOutline0.m("Failed to invoke constructor '" + ReflectionHelper.constructorToString((Constructor) this.val$constructor) + "' with no args", e3.getCause());
                        return null;
                    }
                default:
                    try {
                        return UnsafeAllocator.INSTANCE.newInstance((Class) this.val$constructor);
                    } catch (Exception e4) {
                        throw new RuntimeException("Unable to create instance of " + ((Class) this.val$constructor) + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e4);
                    }
            }
        }
    }

    public static String checkInstantiable(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ObjectConstructor get(TypeToken typeToken) throws NoSuchMethodException, SecurityException {
        AnonymousClass5 anonymousClass5;
        String str;
        AnonymousClass9 anonymousClass9;
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        OplusPictorialCursorHelper$parseRowData$instanceCreator$1 oplusPictorialCursorHelper$parseRowData$instanceCreator$1 = (OplusPictorialCursorHelper$parseRowData$instanceCreator$1) this.instanceCreators.get(type);
        final int i = 0;
        if (oplusPictorialCursorHelper$parseRowData$instanceCreator$1 != null) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.val$typeCreator = oplusPictorialCursorHelper$parseRowData$instanceCreator$1;
            anonymousClass1.val$type = type;
            VarHandle.storeStoreFence();
            return anonymousClass1;
        }
        OplusPictorialCursorHelper$parseRowData$instanceCreator$1 oplusPictorialCursorHelper$parseRowData$instanceCreator$12 = (OplusPictorialCursorHelper$parseRowData$instanceCreator$1) this.instanceCreators.get(rawType);
        final int i2 = 1;
        if (oplusPictorialCursorHelper$parseRowData$instanceCreator$12 != null) {
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(i2);
            anonymousClass12.val$typeCreator = oplusPictorialCursorHelper$parseRowData$instanceCreator$12;
            anonymousClass12.val$type = type;
            VarHandle.storeStoreFence();
            return anonymousClass12;
        }
        ObjectConstructor objectConstructor = null;
        if (EnumSet.class.isAssignableFrom(rawType)) {
            anonymousClass5 = new AnonymousClass5(i);
            anonymousClass5.val$type = type;
            VarHandle.storeStoreFence();
        } else if (rawType == EnumMap.class) {
            anonymousClass5 = new AnonymousClass5(i2);
            anonymousClass5.val$type = type;
            VarHandle.storeStoreFence();
        } else {
            anonymousClass5 = null;
        }
        if (anonymousClass5 != null) {
            return anonymousClass5;
        }
        ReflectionAccessFilterHelper.getFilterResult(this.reflectionFilters);
        final int i3 = 2;
        if (Modifier.isAbstract(rawType.getModifiers())) {
            anonymousClass9 = null;
        } else {
            try {
                Class[] clsArr = new Class[0];
                Constructor declaredConstructor = rawType.getDeclaredConstructor(null);
                ReflectionHelper.RecordHelper recordHelper = ReflectionHelper.RECORD_HELPER;
                try {
                    declaredConstructor.setAccessible(true);
                    str = null;
                } catch (Exception e) {
                    str = "Failed making constructor '" + ReflectionHelper.constructorToString(declaredConstructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e.getMessage();
                }
                if (str != null) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(i3);
                    anonymousClass3.val$exceptionMessage = str;
                    VarHandle.storeStoreFence();
                    anonymousClass9 = anonymousClass3;
                } else {
                    AnonymousClass9 anonymousClass92 = new AnonymousClass9(i);
                    anonymousClass92.val$constructor = declaredConstructor;
                    VarHandle.storeStoreFence();
                    anonymousClass9 = anonymousClass92;
                }
            } catch (NoSuchMethodException unused) {
            }
        }
        if (anonymousClass9 != null) {
            return anonymousClass9;
        }
        if (Collection.class.isAssignableFrom(rawType)) {
            if (SortedSet.class.isAssignableFrom(rawType)) {
                objectConstructor = new ObjectConstructor() { // from class: com.google.gson.internal.ConstructorConstructor.10
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object construct() {
                        switch (i) {
                            case 0:
                                return new TreeSet();
                            case 1:
                                return new LinkedHashSet();
                            case 2:
                                return new ArrayDeque();
                            case 3:
                                return new ArrayList();
                            case 4:
                                return new ConcurrentSkipListMap();
                            case 5:
                                return new ConcurrentHashMap();
                            case 6:
                                return new TreeMap();
                            case 7:
                                return new LinkedHashMap();
                            default:
                                return new LinkedTreeMap();
                        }
                    }
                };
            } else if (Set.class.isAssignableFrom(rawType)) {
                objectConstructor = new ObjectConstructor() { // from class: com.google.gson.internal.ConstructorConstructor.10
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object construct() {
                        switch (i2) {
                            case 0:
                                return new TreeSet();
                            case 1:
                                return new LinkedHashSet();
                            case 2:
                                return new ArrayDeque();
                            case 3:
                                return new ArrayList();
                            case 4:
                                return new ConcurrentSkipListMap();
                            case 5:
                                return new ConcurrentHashMap();
                            case 6:
                                return new TreeMap();
                            case 7:
                                return new LinkedHashMap();
                            default:
                                return new LinkedTreeMap();
                        }
                    }
                };
            } else if (Queue.class.isAssignableFrom(rawType)) {
                objectConstructor = new ObjectConstructor() { // from class: com.google.gson.internal.ConstructorConstructor.10
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object construct() {
                        switch (i3) {
                            case 0:
                                return new TreeSet();
                            case 1:
                                return new LinkedHashSet();
                            case 2:
                                return new ArrayDeque();
                            case 3:
                                return new ArrayList();
                            case 4:
                                return new ConcurrentSkipListMap();
                            case 5:
                                return new ConcurrentHashMap();
                            case 6:
                                return new TreeMap();
                            case 7:
                                return new LinkedHashMap();
                            default:
                                return new LinkedTreeMap();
                        }
                    }
                };
            } else {
                final int i4 = 3;
                objectConstructor = new ObjectConstructor() { // from class: com.google.gson.internal.ConstructorConstructor.10
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object construct() {
                        switch (i4) {
                            case 0:
                                return new TreeSet();
                            case 1:
                                return new LinkedHashSet();
                            case 2:
                                return new ArrayDeque();
                            case 3:
                                return new ArrayList();
                            case 4:
                                return new ConcurrentSkipListMap();
                            case 5:
                                return new ConcurrentHashMap();
                            case 6:
                                return new TreeMap();
                            case 7:
                                return new LinkedHashMap();
                            default:
                                return new LinkedTreeMap();
                        }
                    }
                };
            }
        } else if (Map.class.isAssignableFrom(rawType)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(rawType)) {
                final int i5 = 4;
                objectConstructor = new ObjectConstructor() { // from class: com.google.gson.internal.ConstructorConstructor.10
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object construct() {
                        switch (i5) {
                            case 0:
                                return new TreeSet();
                            case 1:
                                return new LinkedHashSet();
                            case 2:
                                return new ArrayDeque();
                            case 3:
                                return new ArrayList();
                            case 4:
                                return new ConcurrentSkipListMap();
                            case 5:
                                return new ConcurrentHashMap();
                            case 6:
                                return new TreeMap();
                            case 7:
                                return new LinkedHashMap();
                            default:
                                return new LinkedTreeMap();
                        }
                    }
                };
            } else if (ConcurrentMap.class.isAssignableFrom(rawType)) {
                final int i6 = 5;
                objectConstructor = new ObjectConstructor() { // from class: com.google.gson.internal.ConstructorConstructor.10
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object construct() {
                        switch (i6) {
                            case 0:
                                return new TreeSet();
                            case 1:
                                return new LinkedHashSet();
                            case 2:
                                return new ArrayDeque();
                            case 3:
                                return new ArrayList();
                            case 4:
                                return new ConcurrentSkipListMap();
                            case 5:
                                return new ConcurrentHashMap();
                            case 6:
                                return new TreeMap();
                            case 7:
                                return new LinkedHashMap();
                            default:
                                return new LinkedTreeMap();
                        }
                    }
                };
            } else if (SortedMap.class.isAssignableFrom(rawType)) {
                final int i7 = 6;
                objectConstructor = new ObjectConstructor() { // from class: com.google.gson.internal.ConstructorConstructor.10
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object construct() {
                        switch (i7) {
                            case 0:
                                return new TreeSet();
                            case 1:
                                return new LinkedHashSet();
                            case 2:
                                return new ArrayDeque();
                            case 3:
                                return new ArrayList();
                            case 4:
                                return new ConcurrentSkipListMap();
                            case 5:
                                return new ConcurrentHashMap();
                            case 6:
                                return new TreeMap();
                            case 7:
                                return new LinkedHashMap();
                            default:
                                return new LinkedTreeMap();
                        }
                    }
                };
            } else if (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(new TypeToken(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) {
                final int i8 = 8;
                objectConstructor = new ObjectConstructor() { // from class: com.google.gson.internal.ConstructorConstructor.10
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object construct() {
                        switch (i8) {
                            case 0:
                                return new TreeSet();
                            case 1:
                                return new LinkedHashSet();
                            case 2:
                                return new ArrayDeque();
                            case 3:
                                return new ArrayList();
                            case 4:
                                return new ConcurrentSkipListMap();
                            case 5:
                                return new ConcurrentHashMap();
                            case 6:
                                return new TreeMap();
                            case 7:
                                return new LinkedHashMap();
                            default:
                                return new LinkedTreeMap();
                        }
                    }
                };
            } else {
                final int i9 = 7;
                objectConstructor = new ObjectConstructor() { // from class: com.google.gson.internal.ConstructorConstructor.10
                    @Override // com.google.gson.internal.ObjectConstructor
                    public final Object construct() {
                        switch (i9) {
                            case 0:
                                return new TreeSet();
                            case 1:
                                return new LinkedHashSet();
                            case 2:
                                return new ArrayDeque();
                            case 3:
                                return new ArrayList();
                            case 4:
                                return new ConcurrentSkipListMap();
                            case 5:
                                return new ConcurrentHashMap();
                            case 6:
                                return new TreeMap();
                            case 7:
                                return new LinkedHashMap();
                            default:
                                return new LinkedTreeMap();
                        }
                    }
                };
            }
        }
        if (objectConstructor != null) {
            return objectConstructor;
        }
        String strCheckInstantiable = checkInstantiable(rawType);
        if (strCheckInstantiable != null) {
            AnonymousClass3 anonymousClass32 = new AnonymousClass3(i);
            anonymousClass32.val$exceptionMessage = strCheckInstantiable;
            VarHandle.storeStoreFence();
            return anonymousClass32;
        }
        if (this.useJdkUnsafe) {
            AnonymousClass9 anonymousClass93 = new AnonymousClass9(i2);
            anonymousClass93.val$constructor = rawType;
            VarHandle.storeStoreFence();
            return anonymousClass93;
        }
        String str2 = "Unable to create instance of " + rawType + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        AnonymousClass3 anonymousClass33 = new AnonymousClass3(i2);
        anonymousClass33.val$exceptionMessage = str2;
        VarHandle.storeStoreFence();
        return anonymousClass33;
    }

    public final String toString() {
        return this.instanceCreators.toString();
    }
}
