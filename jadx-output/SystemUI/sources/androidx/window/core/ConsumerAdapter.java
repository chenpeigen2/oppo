package androidx.window.core;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import androidx.window.reflection.WindowExtensionsConstants;
import java.lang.invoke.VarHandle;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@SuppressLint({"BanUncheckedReflection"})
/* loaded from: classes5.dex */
public final class ConsumerAdapter {
    private final ClassLoader loader;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ConsumerHandler<T> implements InvocationHandler {
        private final KClass clazz;
        private final Function1 consumer;

        public ConsumerHandler(KClass kClass, Function1 function1) {
            this.clazz = kClass;
            this.consumer = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            if (Intrinsics.areEqual(method.getName(), "accept") && objArr != null && objArr.length == 1) {
                invokeAccept(KClasses.cast(this.clazz, objArr != null ? objArr[0] : null));
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(method.getName(), "equals") && method.getReturnType().equals(Boolean.TYPE) && objArr != null && objArr.length == 1) {
                return Boolean.valueOf(obj == (objArr != null ? objArr[0] : null));
            }
            if (Intrinsics.areEqual(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(this.consumer.hashCode());
            }
            if (Intrinsics.areEqual(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return this.consumer.toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }

        public final void invokeAccept(T t) {
            this.consumer.invoke(t);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Subscription {
        void dispose();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.window.core.ConsumerAdapter$createSubscription$1, reason: invalid class name */
    public final class AnonymousClass1 implements Subscription {
        public /* synthetic */ Object $javaConsumer;
        public /* synthetic */ Object $obj;
        public /* synthetic */ Method $removeMethod;

        @Override // androidx.window.core.ConsumerAdapter.Subscription
        public final void dispose() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.$removeMethod.invoke(this.$obj, this.$javaConsumer);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.window.core.ConsumerAdapter$createSubscription$2, reason: invalid class name */
    public final class AnonymousClass2 implements Subscription {
        public /* synthetic */ Object $javaConsumer;
        public /* synthetic */ Object $obj;
        public /* synthetic */ Method $removeMethod;

        @Override // androidx.window.core.ConsumerAdapter.Subscription
        public final void dispose() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.$removeMethod.invoke(this.$obj, this.$javaConsumer);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.window.core.ConsumerAdapter$createSubscriptionNoActivity$1, reason: invalid class name and case insensitive filesystem */
    public final class C11371 implements Subscription {
        public /* synthetic */ Object $javaConsumer;
        public /* synthetic */ Object $obj;
        public /* synthetic */ Method $removeMethod;

        @Override // androidx.window.core.ConsumerAdapter.Subscription
        public final void dispose() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            this.$removeMethod.invoke(this.$obj, this.$javaConsumer);
        }
    }

    public ConsumerAdapter(ClassLoader classLoader) {
        this.loader = classLoader;
    }

    public final <T> void addConsumer(Object obj, KClass kClass, String str, Function1 function1) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        obj.getClass().getMethod(str, unsafeConsumerClass()).invoke(obj, buildConsumer(kClass, function1));
    }

    public final Object buildConsumer(KClass kClass, Function1 function1) {
        return Proxy.newProxyInstance(this.loader, new Class[]{unsafeConsumerClass()}, new ConsumerHandler(kClass, function1));
    }

    public final Class<?> consumerClassOrNull$window() {
        try {
            return unsafeConsumerClass();
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public final <T> void createConsumer(Object obj, KClass kClass, String str, Activity activity, Function1 function1) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        obj.getClass().getMethod(str, Activity.class, unsafeConsumerClass()).invoke(obj, activity, buildConsumer(kClass, function1));
    }

    public final <T> Subscription createSubscription(Object obj, KClass kClass, String str, String str2, Activity activity, Function1 function1) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object objBuildConsumer = buildConsumer(kClass, function1);
        obj.getClass().getMethod(str, Activity.class, unsafeConsumerClass()).invoke(obj, activity, objBuildConsumer);
        Method method = obj.getClass().getMethod(str2, unsafeConsumerClass());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$removeMethod = method;
        anonymousClass1.$obj = obj;
        anonymousClass1.$javaConsumer = objBuildConsumer;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public final <T> Subscription createSubscriptionNoActivity(Object obj, KClass kClass, String str, String str2, Function1 function1) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object objBuildConsumer = buildConsumer(kClass, function1);
        obj.getClass().getMethod(str, unsafeConsumerClass()).invoke(obj, objBuildConsumer);
        Method method = obj.getClass().getMethod(str2, unsafeConsumerClass());
        C11371 c11371 = new C11371();
        c11371.$removeMethod = method;
        c11371.$obj = obj;
        c11371.$javaConsumer = objBuildConsumer;
        VarHandle.storeStoreFence();
        return c11371;
    }

    public final Class unsafeConsumerClass() {
        return this.loader.loadClass(WindowExtensionsConstants.JAVA_CONSUMER);
    }

    public final <T> Subscription createSubscription(Object obj, KClass kClass, String str, String str2, Context context, Function1 function1) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object objBuildConsumer = buildConsumer(kClass, function1);
        obj.getClass().getMethod(str, Context.class, unsafeConsumerClass()).invoke(obj, context, objBuildConsumer);
        Method method = obj.getClass().getMethod(str2, unsafeConsumerClass());
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$removeMethod = method;
        anonymousClass2.$obj = obj;
        anonymousClass2.$javaConsumer = objBuildConsumer;
        VarHandle.storeStoreFence();
        return anonymousClass2;
    }
}
