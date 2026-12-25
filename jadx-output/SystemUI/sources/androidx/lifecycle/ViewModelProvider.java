package androidx.lifecycle;

import android.app.Application;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.ViewModelInitializer;
import androidx.lifecycle.viewmodel.internal.JvmViewModelProviders;
import androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl;
import androidx.lifecycle.viewmodel.internal.ViewModelProviders;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class ViewModelProvider {
    public static final Companion Companion = new Companion();
    public static final CreationExtras.Key VIEW_MODEL_KEY = new ViewModelProvider$special$$inlined$Key$1(0);
    private final ViewModelProviderImpl impl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class OnRequeryFactory {
        public void onRequery(ViewModel viewModel) {
        }
    }

    public ViewModelProvider(ViewModelStoreOwner viewModelStoreOwner) {
        this(viewModelStoreOwner.getViewModelStore(), ViewModelStoreOwnerDefaults.getViewModelProviderFactory(viewModelStoreOwner), ViewModelStoreOwnerDefaults.getViewModelCreationExtras(viewModelStoreOwner));
    }

    public static final ViewModelProvider create(ViewModelStore viewModelStore, Factory factory, CreationExtras creationExtras) {
        return Companion.create(viewModelStore, factory, creationExtras);
    }

    public final <T extends ViewModel> T get(KClass kClass) {
        return (T) this.impl.getViewModel$lifecycle_viewmodel(kClass, ViewModelProviders.INSTANCE.getDefaultKey$lifecycle_viewmodel(kClass));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class AndroidViewModelFactory extends NewInstanceFactory {
        private static AndroidViewModelFactory _instance;
        private final Application application;
        public static final Companion Companion = new Companion();
        public static final CreationExtras.Key APPLICATION_KEY = new ViewModelProvider$special$$inlined$Key$1(1);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final AndroidViewModelFactory getInstance(Application application) {
                if (AndroidViewModelFactory._instance == null) {
                    AndroidViewModelFactory._instance = new AndroidViewModelFactory(application);
                }
                AndroidViewModelFactory androidViewModelFactory = AndroidViewModelFactory._instance;
                androidViewModelFactory.getClass();
                return androidViewModelFactory;
            }
        }

        public AndroidViewModelFactory(Application application, int i) {
            this.application = application;
        }

        public static final AndroidViewModelFactory getInstance(Application application) {
            return Companion.getInstance(application);
        }

        public final ViewModel create(Class cls, Application application) {
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return super.create(cls);
            }
            try {
                ViewModel viewModel = (ViewModel) cls.getConstructor(Application.class).newInstance(application);
                viewModel.getClass();
                return viewModel;
            } catch (IllegalAccessException e) {
                Internal$$ExternalSyntheticBUOutline0.m("Cannot create an instance of ", (Object) cls, (Throwable) e);
                return null;
            } catch (InstantiationException e2) {
                Internal$$ExternalSyntheticBUOutline0.m("Cannot create an instance of ", (Object) cls, (Throwable) e2);
                return null;
            } catch (NoSuchMethodException e3) {
                Internal$$ExternalSyntheticBUOutline0.m("Cannot create an instance of ", (Object) cls, (Throwable) e3);
                return null;
            } catch (InvocationTargetException e4) {
                Internal$$ExternalSyntheticBUOutline0.m("Cannot create an instance of ", (Object) cls, (Throwable) e4);
                return null;
            }
        }

        public AndroidViewModelFactory(Application application) {
            this(application, 0);
        }

        @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> cls) {
            Application application = this.application;
            if (application != null) {
                return (T) create(cls, application);
            }
            Expressions$28$$ExternalSyntheticBUOutline0.m("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }

        @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
            if (this.application != null) {
                return (T) create(cls);
            }
            Application application = (Application) creationExtras.get(APPLICATION_KEY);
            if (application != null) {
                return (T) create(cls, application);
            }
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return (T) super.create(cls);
            }
            Path$$ExternalSyntheticBUOutline0.m("CreationExtras must have an application by `APPLICATION_KEY`");
            return null;
        }
    }

    public static final ViewModelProvider create(ViewModelStoreOwner viewModelStoreOwner, Factory factory, CreationExtras creationExtras) {
        return Companion.create(viewModelStoreOwner, factory, creationExtras);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();

            public final Factory from(ViewModelInitializer... viewModelInitializerArr) {
                return ViewModelProviders.INSTANCE.createInitializerFactory$lifecycle_viewmodel((ViewModelInitializer[]) Arrays.copyOf(viewModelInitializerArr, viewModelInitializerArr.length));
            }
        }

        static Factory from(ViewModelInitializer... viewModelInitializerArr) {
            return Companion.from(viewModelInitializerArr);
        }

        default <T extends ViewModel> T create(KClass kClass, CreationExtras creationExtras) {
            return (T) create(JvmClassMappingKt.getJavaClass(kClass), creationExtras);
        }

        default <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
            return (T) create(cls);
        }

        default <T extends ViewModel> T create(Class<T> cls) {
            return (T) ViewModelProviders.INSTANCE.unsupportedCreateViewModel$lifecycle_viewmodel();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class NewInstanceFactory implements Factory {
        public static final Companion Companion = new Companion();
        public static final CreationExtras.Key VIEW_MODEL_KEY = ViewModelProvider.VIEW_MODEL_KEY;
        private static NewInstanceFactory _instance;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static /* synthetic */ void getInstance$annotations() {
            }

            public final NewInstanceFactory getInstance() {
                if (NewInstanceFactory._instance == null) {
                    NewInstanceFactory._instance = new NewInstanceFactory();
                }
                NewInstanceFactory newInstanceFactory = NewInstanceFactory._instance;
                newInstanceFactory.getClass();
                return newInstanceFactory;
            }
        }

        public static final NewInstanceFactory getInstance() {
            return Companion.getInstance();
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(KClass kClass, CreationExtras creationExtras) {
            return (T) create(JvmClassMappingKt.getJavaClass(kClass), creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
            return (T) create(cls);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public <T extends ViewModel> T create(Class<T> cls) {
            return (T) JvmViewModelProviders.INSTANCE.createViewModel(cls);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ViewModelProvider create(ViewModelStoreOwner viewModelStoreOwner, Factory factory, CreationExtras creationExtras) {
            return new ViewModelProvider(viewModelStoreOwner.getViewModelStore(), factory, creationExtras);
        }

        public final ViewModelProvider create(ViewModelStore viewModelStore, Factory factory, CreationExtras creationExtras) {
            return new ViewModelProvider(viewModelStore, factory, creationExtras);
        }
    }

    public <T extends ViewModel> T get(Class<T> cls) {
        return (T) get(JvmClassMappingKt.getKotlinClass(cls));
    }

    public final <T extends ViewModel> T get(String str, KClass kClass) {
        return (T) this.impl.getViewModel$lifecycle_viewmodel(kClass, str);
    }

    public <T extends ViewModel> T get(String str, Class<T> cls) {
        return (T) this.impl.getViewModel$lifecycle_viewmodel(JvmClassMappingKt.getKotlinClass(cls), str);
    }

    public ViewModelProvider(ViewModelStore viewModelStore, Factory factory, CreationExtras creationExtras) {
        this.impl = new ViewModelProviderImpl(viewModelStore, factory, creationExtras);
    }

    public ViewModelProvider(ViewModelStore viewModelStore, Factory factory) {
        this(viewModelStore, factory, CreationExtras.Empty.INSTANCE);
    }

    public ViewModelProvider(ViewModelStoreOwner viewModelStoreOwner, Factory factory) {
        this(viewModelStoreOwner.getViewModelStore(), factory, ViewModelStoreOwnerDefaults.getViewModelCreationExtras(viewModelStoreOwner));
    }
}
