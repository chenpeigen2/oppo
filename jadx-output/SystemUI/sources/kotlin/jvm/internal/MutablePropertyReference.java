package kotlin.jvm.internal;

import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class MutablePropertyReference extends PropertyReference implements KMutableProperty {
    @Override // kotlin.jvm.internal.PropertyReference, kotlin.reflect.KProperty, kotlin.reflect.KMutableProperty
    public abstract /* synthetic */ KProperty.Getter getGetter();

    @Override // kotlin.reflect.KMutableProperty
    public abstract /* synthetic */ KMutableProperty.Setter getSetter();
}
