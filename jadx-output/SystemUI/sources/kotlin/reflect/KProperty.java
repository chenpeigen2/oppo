package kotlin.reflect;

import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface KProperty extends KCallable {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface Getter extends KFunction {
    }

    @Override // kotlin.reflect.KCallable
    /* synthetic */ Object call(Object... objArr);

    @Override // kotlin.reflect.KCallable
    /* synthetic */ Object callBy(Map map);

    @Override // kotlin.reflect.KCallable, kotlin.reflect.KAnnotatedElement
    /* synthetic */ List getAnnotations();

    Getter getGetter();

    @Override // kotlin.reflect.KCallable
    /* synthetic */ String getName();

    @Override // kotlin.reflect.KCallable
    /* synthetic */ List getParameters();

    @Override // kotlin.reflect.KCallable
    /* synthetic */ KType getReturnType();

    @Override // kotlin.reflect.KCallable
    /* synthetic */ List getTypeParameters();

    @Override // kotlin.reflect.KCallable
    /* synthetic */ KVisibility getVisibility();
}
