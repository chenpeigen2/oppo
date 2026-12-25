package androidx.window.reflection;

import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ReflectionUtils$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Class f$0;
    public /* synthetic */ Method f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException, SecurityException {
        Class cls = this.f$0;
        Method method = this.f$1;
        ReflectionUtils reflectionUtils = ReflectionUtils.INSTANCE;
        String name = method.getName();
        Class<?>[] parameterTypes = method.getParameterTypes();
        Method method2 = cls.getMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        ReflectionUtils reflectionUtils2 = ReflectionUtils.INSTANCE;
        method2.getClass();
        return Boolean.valueOf(reflectionUtils2.isPublic$window(method2) && reflectionUtils2.doesReturn$window(method2, method.getReturnType()));
    }
}
