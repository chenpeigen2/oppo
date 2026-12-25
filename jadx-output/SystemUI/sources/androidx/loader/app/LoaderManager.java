package androidx.loader.app;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.loader.app.LoaderManagerImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LoaderManager {
    public static LoaderManagerImpl getInstance(LifecycleOwner lifecycleOwner) {
        ViewModelStore viewModelStore = ((ViewModelStoreOwner) lifecycleOwner).getViewModelStore();
        LoaderManagerImpl loaderManagerImpl = new LoaderManagerImpl();
        loaderManagerImpl.mLifecycleOwner = lifecycleOwner;
        LoaderManagerImpl.LoaderViewModel.AnonymousClass1 anonymousClass1 = LoaderManagerImpl.LoaderViewModel.FACTORY;
        loaderManagerImpl.mLoaderViewModel = (LoaderManagerImpl.LoaderViewModel) new ViewModelProvider(viewModelStore, LoaderManagerImpl.LoaderViewModel.FACTORY).get(LoaderManagerImpl.LoaderViewModel.class);
        VarHandle.storeStoreFence();
        return loaderManagerImpl;
    }
}
