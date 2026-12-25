package androidx.window.core;

import android.annotation.SuppressLint;
import android.util.Pair;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@SuppressLint({"BanUncheckedReflection"})
/* loaded from: classes5.dex */
public final class PredicateAdapter {
    private final ClassLoader loader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    abstract class BaseHandler<T> implements InvocationHandler {
        private final KClass clazz;

        public BaseHandler(KClass kClass) {
            this.clazz = kClass;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (isTest(method, objArr)) {
                return Boolean.valueOf(invokeTest(obj, KClasses.cast(this.clazz, objArr != null ? objArr[0] : null)));
            }
            if (isEquals(method, objArr)) {
                Object obj2 = objArr != null ? objArr[0] : null;
                obj2.getClass();
                return Boolean.valueOf(obj == obj2);
            }
            if (isHashCode(method, objArr)) {
                return Integer.valueOf(hashCode());
            }
            if (isToString(method, objArr)) {
                return toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }

        public abstract boolean invokeTest(Object obj, T t);

        public final boolean isEquals(Method method, Object[] objArr) {
            return Intrinsics.areEqual(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1;
        }

        public final boolean isHashCode(Method method, Object[] objArr) {
            return Intrinsics.areEqual(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null;
        }

        public final boolean isTest(Method method, Object[] objArr) {
            return Intrinsics.areEqual(method.getName(), "test") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1;
        }

        public final boolean isToString(Method method, Object[] objArr) {
            return Intrinsics.areEqual(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class PairPredicateStubHandler<T, U> extends BaseHandler<Pair<?, ?>> {
        private final KClass clazzT;
        private final KClass clazzU;
        private final Function2 predicate;

        public PairPredicateStubHandler(KClass kClass, KClass kClass2, Function2 function2) {
            super(Reflection.getOrCreateKotlinClass(Pair.class));
            this.clazzT = kClass;
            this.clazzU = kClass2;
            this.predicate = function2;
        }

        public final int hashCode() {
            return this.predicate.hashCode();
        }

        @Override // androidx.window.core.PredicateAdapter.BaseHandler
        public boolean invokeTest(Object obj, Pair<?, ?> pair) {
            return ((Boolean) this.predicate.invoke(KClasses.cast(this.clazzT, pair.first), KClasses.cast(this.clazzU, pair.second))).booleanValue();
        }

        public String toString() {
            return this.predicate.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class PredicateStubHandler<T> extends BaseHandler<T> {
        private final Function1 predicate;

        public PredicateStubHandler(KClass kClass, Function1 function1) {
            super(kClass);
            this.predicate = function1;
        }

        public final int hashCode() {
            return this.predicate.hashCode();
        }

        @Override // androidx.window.core.PredicateAdapter.BaseHandler
        public boolean invokeTest(Object obj, T t) {
            return ((Boolean) this.predicate.invoke(t)).booleanValue();
        }

        public String toString() {
            return this.predicate.toString();
        }
    }

    public PredicateAdapter(ClassLoader classLoader) {
        this.loader = classLoader;
    }

    public final <T, U> Object buildPairPredicate(KClass kClass, KClass kClass2, Function2 function2) {
        PairPredicateStubHandler pairPredicateStubHandler = new PairPredicateStubHandler(kClass, kClass2, function2);
        ClassLoader classLoader = this.loader;
        return Proxy.newProxyInstance(classLoader, new Class[]{classLoader.loadClass("java.util.function.Predicate")}, pairPredicateStubHandler);
    }

    public final <T> Object buildPredicate(KClass kClass, Function1 function1) {
        PredicateStubHandler predicateStubHandler = new PredicateStubHandler(kClass, function1);
        ClassLoader classLoader = this.loader;
        return Proxy.newProxyInstance(classLoader, new Class[]{classLoader.loadClass("java.util.function.Predicate")}, predicateStubHandler);
    }

    public final Class<?> predicateClassOrNull$window() {
        try {
            return this.loader.loadClass("java.util.function.Predicate");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
