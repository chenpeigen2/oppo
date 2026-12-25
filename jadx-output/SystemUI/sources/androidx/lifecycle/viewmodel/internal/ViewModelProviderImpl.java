package androidx.lifecycle.viewmodel.internal;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import kotlin.reflect.KClass;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewModelProviderImpl {
    private final CreationExtras defaultExtras;
    private final ViewModelProvider.Factory factory;
    private final SynchronizedObject lock = new SynchronizedObject();
    private final ViewModelStore store;

    public ViewModelProviderImpl(ViewModelStore viewModelStore, ViewModelProvider.Factory factory, CreationExtras creationExtras) {
        this.store = viewModelStore;
        this.factory = factory;
        this.defaultExtras = creationExtras;
    }

    public final <T extends ViewModel> T getViewModel$lifecycle_viewmodel(KClass kClass, String str) {
        T t;
        synchronized (this.lock) {
            try {
                t = (T) this.store.get(str);
                if (kClass.isInstance(t)) {
                    Object obj = this.factory;
                    if (obj instanceof ViewModelProvider.OnRequeryFactory) {
                        t.getClass();
                        ((ViewModelProvider.OnRequeryFactory) obj).onRequery(t);
                    }
                } else {
                    MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(this.defaultExtras);
                    mutableCreationExtras.set(ViewModelProvider.VIEW_MODEL_KEY, str);
                    t = (T) ViewModelProviderImpl_androidKt.createViewModel(this.factory, kClass, mutableCreationExtras);
                    this.store.put(str, t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }
}
