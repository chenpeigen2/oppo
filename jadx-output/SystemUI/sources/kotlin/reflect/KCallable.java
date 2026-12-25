package kotlin.reflect;

import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface KCallable extends KAnnotatedElement {
    Object call(Object... objArr);

    Object callBy(Map<Object, ? extends Object> map);

    @Override // kotlin.reflect.KAnnotatedElement
    /* synthetic */ List getAnnotations();

    String getName();

    List<Object> getParameters();

    KType getReturnType();

    List<Object> getTypeParameters();

    KVisibility getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();
}
