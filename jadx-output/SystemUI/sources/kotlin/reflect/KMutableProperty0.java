package kotlin.reflect;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface KMutableProperty0 extends KProperty0, KMutableProperty {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public interface Setter extends KMutableProperty.Setter, Function1 {
    }

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ Object call(Object... objArr);

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ Object callBy(Map map);

    @Override // kotlin.reflect.KProperty0
    /* synthetic */ Object get();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable, kotlin.reflect.KAnnotatedElement
    /* synthetic */ List getAnnotations();

    @Override // kotlin.reflect.KProperty0
    /* synthetic */ Object getDelegate();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KMutableProperty
    /* synthetic */ KProperty.Getter getGetter();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KMutableProperty
    /* synthetic */ KProperty0.Getter getGetter();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ String getName();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ List getParameters();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ KType getReturnType();

    @Override // kotlin.reflect.KMutableProperty
    /* synthetic */ KMutableProperty.Setter getSetter();

    @Override // kotlin.reflect.KMutableProperty
    Setter getSetter();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ List getTypeParameters();

    @Override // kotlin.reflect.KProperty0, kotlin.reflect.KProperty, kotlin.reflect.KCallable
    /* synthetic */ KVisibility getVisibility();

    void set(Object obj);
}
