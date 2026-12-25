package androidx.window.reflection;

import android.util.Log;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ReflectionUtils {
    public static final ReflectionUtils INSTANCE = new ReflectionUtils();

    private ReflectionUtils() {
    }

    public static final boolean validateReflection$window(String str, Function0 function0) {
        try {
            boolean zBooleanValue = ((Boolean) function0.invoke()).booleanValue();
            if (!zBooleanValue) {
                Log.e("ReflectionGuard", str);
            }
            return zBooleanValue;
        } catch (ClassNotFoundException unused) {
            Log.e("ReflectionGuard", "ClassNotFound: " + str);
            return false;
        } catch (NoSuchFieldException unused2) {
            Log.e("ReflectionGuard", "NoSuchField: " + str);
            return false;
        } catch (NoSuchMethodException unused3) {
            Log.e("ReflectionGuard", "NoSuchMethod: " + str);
            return false;
        }
    }

    public final boolean checkIsPresent$window(Function0 function0) {
        try {
            function0.invoke();
            return true;
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
            return false;
        }
    }

    public final boolean doesReturn$window(Method method, KClass kClass) {
        return doesReturn$window(method, JvmClassMappingKt.getJavaClass(kClass));
    }

    public final boolean isPublic$window(Constructor<?> constructor) {
        return Modifier.isPublic(constructor.getModifiers());
    }

    public final boolean validateImplementation$window(Class<?> cls, Class<?> cls2) throws SecurityException {
        for (Method method : cls2.getMethods()) {
            String str = cls.getName() + '#' + method.getName() + " is not valid";
            ReflectionUtils$$ExternalSyntheticLambda0 reflectionUtils$$ExternalSyntheticLambda0 = new ReflectionUtils$$ExternalSyntheticLambda0();
            reflectionUtils$$ExternalSyntheticLambda0.f$0 = cls;
            reflectionUtils$$ExternalSyntheticLambda0.f$1 = method;
            VarHandle.storeStoreFence();
            if (!validateReflection$window(str, reflectionUtils$$ExternalSyntheticLambda0)) {
                return false;
            }
        }
        return true;
    }

    public final boolean doesReturn$window(Method method, Class<?> cls) {
        return method.getReturnType().equals(cls);
    }

    public final boolean isPublic$window(Method method) {
        return Modifier.isPublic(method.getModifiers());
    }

    public final boolean isPublic$window(Field field) {
        return Modifier.isPublic(field.getModifiers());
    }
}
