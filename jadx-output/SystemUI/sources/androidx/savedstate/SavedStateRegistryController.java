package androidx.savedstate;

import android.os.Bundle;
import androidx.savedstate.internal.SavedStateRegistryImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SavedStateRegistryController {
    public static final Companion Companion = new Companion();
    private final SavedStateRegistryImpl impl;
    private final SavedStateRegistry savedStateRegistry;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SavedStateRegistryController create(SavedStateRegistryOwner savedStateRegistryOwner) {
            SavedStateRegistryController$Companion$$ExternalSyntheticLambda0 savedStateRegistryController$Companion$$ExternalSyntheticLambda0 = new SavedStateRegistryController$Companion$$ExternalSyntheticLambda0();
            savedStateRegistryController$Companion$$ExternalSyntheticLambda0.f$0 = savedStateRegistryOwner;
            VarHandle.storeStoreFence();
            return new SavedStateRegistryController(new SavedStateRegistryImpl(savedStateRegistryOwner, savedStateRegistryController$Companion$$ExternalSyntheticLambda0));
        }
    }

    public SavedStateRegistryController(SavedStateRegistryImpl savedStateRegistryImpl) {
        this.impl = savedStateRegistryImpl;
        this.savedStateRegistry = new SavedStateRegistry(savedStateRegistryImpl);
    }

    public static final SavedStateRegistryController create(SavedStateRegistryOwner savedStateRegistryOwner) {
        return Companion.create(savedStateRegistryOwner);
    }

    public final SavedStateRegistry getSavedStateRegistry() {
        return this.savedStateRegistry;
    }

    public final void performAttach() {
        this.impl.performAttach();
    }

    public final void performRestore(Bundle bundle) {
        this.impl.performRestore$savedstate(bundle);
    }

    public final void performSave(Bundle bundle) {
        this.impl.performSave$savedstate(bundle);
    }
}
