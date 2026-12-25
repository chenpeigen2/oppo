package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import kotlin.jvm.internal.Reflection;
import kotlin.text.CharsKt__CharJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SavedStateHandleSupport {
    public static final CreationExtras.Key DEFAULT_ARGS_KEY;
    public static final String SAVED_STATE_KEY = "androidx.lifecycle.internal.SavedStateHandlesProvider";
    public static final CreationExtras.Key SAVED_STATE_REGISTRY_OWNER_KEY;
    public static final String VIEWMODEL_KEY = "androidx.lifecycle.internal.SavedStateHandlesVM";
    public static final CreationExtras.Key VIEW_MODEL_STORE_OWNER_KEY;

    static {
        final int i = 0;
        SAVED_STATE_REGISTRY_OWNER_KEY = new CreationExtras.Key() { // from class: androidx.lifecycle.SavedStateHandleSupport$special$$inlined$Key$1
            public final String toString() {
                switch (i) {
                    case 0:
                        int iHashCode = hashCode();
                        CharsKt__CharJVMKt.checkRadix(16);
                        return "CreationExtras.Key@" + Integer.toString(iHashCode, 16) + '<' + Reflection.getOrCreateKotlinClass(SavedStateRegistryOwner.class).getSimpleName() + '>';
                    case 1:
                        int iHashCode2 = hashCode();
                        CharsKt__CharJVMKt.checkRadix(16);
                        return "CreationExtras.Key@" + Integer.toString(iHashCode2, 16) + '<' + Reflection.getOrCreateKotlinClass(ViewModelStoreOwner.class).getSimpleName() + '>';
                    default:
                        int iHashCode3 = hashCode();
                        CharsKt__CharJVMKt.checkRadix(16);
                        return "CreationExtras.Key@" + Integer.toString(iHashCode3, 16) + '<' + Reflection.getOrCreateKotlinClass(Bundle.class).getSimpleName() + '>';
                }
            }
        };
        final int i2 = 1;
        VIEW_MODEL_STORE_OWNER_KEY = new CreationExtras.Key() { // from class: androidx.lifecycle.SavedStateHandleSupport$special$$inlined$Key$1
            public final String toString() {
                switch (i2) {
                    case 0:
                        int iHashCode = hashCode();
                        CharsKt__CharJVMKt.checkRadix(16);
                        return "CreationExtras.Key@" + Integer.toString(iHashCode, 16) + '<' + Reflection.getOrCreateKotlinClass(SavedStateRegistryOwner.class).getSimpleName() + '>';
                    case 1:
                        int iHashCode2 = hashCode();
                        CharsKt__CharJVMKt.checkRadix(16);
                        return "CreationExtras.Key@" + Integer.toString(iHashCode2, 16) + '<' + Reflection.getOrCreateKotlinClass(ViewModelStoreOwner.class).getSimpleName() + '>';
                    default:
                        int iHashCode3 = hashCode();
                        CharsKt__CharJVMKt.checkRadix(16);
                        return "CreationExtras.Key@" + Integer.toString(iHashCode3, 16) + '<' + Reflection.getOrCreateKotlinClass(Bundle.class).getSimpleName() + '>';
                }
            }
        };
        final int i3 = 2;
        DEFAULT_ARGS_KEY = new CreationExtras.Key() { // from class: androidx.lifecycle.SavedStateHandleSupport$special$$inlined$Key$1
            public final String toString() {
                switch (i3) {
                    case 0:
                        int iHashCode = hashCode();
                        CharsKt__CharJVMKt.checkRadix(16);
                        return "CreationExtras.Key@" + Integer.toString(iHashCode, 16) + '<' + Reflection.getOrCreateKotlinClass(SavedStateRegistryOwner.class).getSimpleName() + '>';
                    case 1:
                        int iHashCode2 = hashCode();
                        CharsKt__CharJVMKt.checkRadix(16);
                        return "CreationExtras.Key@" + Integer.toString(iHashCode2, 16) + '<' + Reflection.getOrCreateKotlinClass(ViewModelStoreOwner.class).getSimpleName() + '>';
                    default:
                        int iHashCode3 = hashCode();
                        CharsKt__CharJVMKt.checkRadix(16);
                        return "CreationExtras.Key@" + Integer.toString(iHashCode3, 16) + '<' + Reflection.getOrCreateKotlinClass(Bundle.class).getSimpleName() + '>';
                }
            }
        };
    }

    public static final SavedStateHandle createSavedStateHandle(CreationExtras creationExtras) {
        SavedStateRegistryOwner savedStateRegistryOwner = (SavedStateRegistryOwner) creationExtras.get(SAVED_STATE_REGISTRY_OWNER_KEY);
        if (savedStateRegistryOwner == null) {
            Path$$ExternalSyntheticBUOutline0.m("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) creationExtras.get(VIEW_MODEL_STORE_OWNER_KEY);
        if (viewModelStoreOwner == null) {
            Path$$ExternalSyntheticBUOutline0.m("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) creationExtras.get(DEFAULT_ARGS_KEY);
        String str = (String) creationExtras.get(ViewModelProvider.VIEW_MODEL_KEY);
        if (str == null) {
            Path$$ExternalSyntheticBUOutline0.m("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        SavedStateHandlesProvider savedStateHandlesProvider = getSavedStateHandlesProvider(savedStateRegistryOwner);
        SavedStateHandlesVM savedStateHandlesVM = getSavedStateHandlesVM(viewModelStoreOwner);
        SavedStateHandle savedStateHandle = savedStateHandlesVM.getHandles().get(str);
        if (savedStateHandle != null) {
            return savedStateHandle;
        }
        SavedStateHandle savedStateHandleCreateHandle = SavedStateHandle.Companion.createHandle(savedStateHandlesProvider.consumeRestoredStateForKey(str), bundle);
        savedStateHandlesVM.getHandles().put(str, savedStateHandleCreateHandle);
        return savedStateHandleCreateHandle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends SavedStateRegistryOwner & ViewModelStoreOwner> void enableSavedStateHandles(T t) {
        Lifecycle.State currentState = t.getLifecycle().getCurrentState();
        if (currentState != Lifecycle.State.INITIALIZED && currentState != Lifecycle.State.CREATED) {
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m("Failed to enable `SavedStateHandle` for `", t, "`. The `Lifecycle.State` must be `INITIALIZED` or `CREATED`, but was `", currentState, "`. You must call `enableSavedStateHandles()` before the `Lifecycle.State` moves to `STARTED`.");
        } else if (t.getSavedStateRegistry().getSavedStateProvider(SAVED_STATE_KEY) == null) {
            SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(t.getSavedStateRegistry(), t);
            t.getSavedStateRegistry().registerSavedStateProvider(SAVED_STATE_KEY, savedStateHandlesProvider);
            t.getLifecycle().addObserver(new SavedStateHandleAttacher(savedStateHandlesProvider));
        }
    }

    public static final SavedStateHandlesProvider getSavedStateHandlesProvider(SavedStateRegistryOwner savedStateRegistryOwner) {
        SavedStateRegistry.SavedStateProvider savedStateProvider = savedStateRegistryOwner.getSavedStateRegistry().getSavedStateProvider(SAVED_STATE_KEY);
        SavedStateHandlesProvider savedStateHandlesProvider = savedStateProvider instanceof SavedStateHandlesProvider ? (SavedStateHandlesProvider) savedStateProvider : null;
        if (savedStateHandlesProvider != null) {
            return savedStateHandlesProvider;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        return null;
    }

    public static final SavedStateHandlesVM getSavedStateHandlesVM(ViewModelStoreOwner viewModelStoreOwner) {
        return (SavedStateHandlesVM) ViewModelProvider.Companion.create(viewModelStoreOwner, new SavedStateHandleSupport$savedStateHandlesVM$1(), ViewModelStoreOwnerDefaults.getViewModelCreationExtras(viewModelStoreOwner)).get(VIEWMODEL_KEY, Reflection.getOrCreateKotlinClass(SavedStateHandlesVM.class));
    }
}
