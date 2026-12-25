package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class UnsafeAllocator {
    public static final UnsafeAllocator INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.UnsafeAllocator$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 extends UnsafeAllocator {
        public /* synthetic */ Method val$allocateInstance;
        public /* synthetic */ Object val$unsafe;

        @Override // com.google.gson.internal.UnsafeAllocator
        public final Object newInstance(Class cls) {
            String strCheckInstantiable = ConstructorConstructor.checkInstantiable(cls);
            if (strCheckInstantiable == null) {
                return this.val$allocateInstance.invoke(this.val$unsafe, cls);
            }
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strCheckInstantiable));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.UnsafeAllocator$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass2 extends UnsafeAllocator {
        public /* synthetic */ int val$constructorId;
        public /* synthetic */ Method val$newInstance;

        @Override // com.google.gson.internal.UnsafeAllocator
        public final Object newInstance(Class cls) {
            String strCheckInstantiable = ConstructorConstructor.checkInstantiable(cls);
            if (strCheckInstantiable == null) {
                return this.val$newInstance.invoke(null, cls, Integer.valueOf(this.val$constructorId));
            }
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strCheckInstantiable));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.UnsafeAllocator$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass3 extends UnsafeAllocator {
        public /* synthetic */ Method val$newInstance;

        @Override // com.google.gson.internal.UnsafeAllocator
        public final Object newInstance(Class cls) {
            String strCheckInstantiable = ConstructorConstructor.checkInstantiable(cls);
            if (strCheckInstantiable == null) {
                return this.val$newInstance.invoke(null, cls, Object.class);
            }
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strCheckInstantiable));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.gson.internal.UnsafeAllocator$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass4 extends UnsafeAllocator {
        @Override // com.google.gson.internal.UnsafeAllocator
        public final Object newInstance(Class cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        AnonymousClass4 anonymousClass4;
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Method method = cls.getMethod("allocateInstance", Class.class);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.val$allocateInstance = method;
            anonymousClass1.val$unsafe = obj;
            VarHandle.storeStoreFence();
            anonymousClass4 = anonymousClass1;
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                    anonymousClass2.val$newInstance = declaredMethod2;
                    anonymousClass2.val$constructorId = iIntValue;
                    VarHandle.storeStoreFence();
                    anonymousClass4 = anonymousClass2;
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                    anonymousClass3.val$newInstance = declaredMethod3;
                    VarHandle.storeStoreFence();
                    anonymousClass4 = anonymousClass3;
                }
            } catch (Exception unused3) {
                anonymousClass4 = new AnonymousClass4();
            }
        }
        INSTANCE = anonymousClass4;
    }

    public abstract Object newInstance(Class cls);
}
