package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class PropertyReference2 extends PropertyReference implements KProperty2 {
    @Override // kotlin.jvm.internal.CallableReference
    public final KCallable computeReflected() {
        Reflection.factory.getClass();
        return this;
    }

    @Override // kotlin.reflect.KProperty2
    public final Object getDelegate(Object obj, Object obj2) {
        return ((KProperty2) getReflected()).getDelegate(obj, obj2);
    }

    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.KProperty, kotlin.reflect.KMutableProperty
    public KProperty2.Getter getGetter() {
        ((KProperty2) getReflected()).getGetter();
        return null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((PropertyReference2Impl) this).getGetter();
        throw null;
    }

    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.KProperty, kotlin.reflect.KMutableProperty
    public /* bridge */ /* synthetic */ KProperty.Getter getGetter() {
        getGetter();
        return null;
    }
}
