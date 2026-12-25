package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewModelInitializer {
    private final KClass clazz;
    private final Function1 initializer;

    public ViewModelInitializer(KClass kClass, Function1 function1) {
        this.clazz = kClass;
        this.initializer = function1;
    }

    public final KClass getClazz$lifecycle_viewmodel() {
        return this.clazz;
    }

    public final Function1 getInitializer$lifecycle_viewmodel() {
        return this.initializer;
    }

    public ViewModelInitializer(Class<ViewModel> cls, Function1 function1) {
        this(JvmClassMappingKt.getKotlinClass(cls), function1);
    }
}
