package androidx.savedstate.internal;

import android.os.Bundle;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$Event$$ExternalSyntheticBUOutline0;
import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.SavedStateWriter;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SavedStateRegistryImpl {
    private static final Companion Companion = new Companion();
    private static final String SAVED_COMPONENTS_KEY = "androidx.lifecycle.BundlableSavedStateRegistry.key";
    public boolean attached;
    public boolean isRestored;
    private final Function0 onAttach;
    private final SavedStateRegistryOwner owner;
    private Bundle restoredState;
    private final SynchronizedObject lock = new SynchronizedObject();
    private final MutableScatterMap keyToProviders = ScatterMapKt.mutableScatterMapOf();
    public boolean isAllowingSavingState = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public SavedStateRegistryImpl(SavedStateRegistryOwner savedStateRegistryOwner, Function0 function0) {
        this.owner = savedStateRegistryOwner;
        this.onAttach = function0;
    }

    public final Bundle consumeRestoredStateForKey(String str) {
        if (!this.isRestored) {
            Path$$ExternalSyntheticBUOutline0.m$1("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle = this.restoredState;
        if (bundle == null) {
            return null;
        }
        Bundle bundleM4700constructorimpl = SavedStateReader.m4700constructorimpl(bundle);
        Bundle bundleM4746getSavedStateimpl = SavedStateReader.m4701containsimpl(bundleM4700constructorimpl, str) ? SavedStateReader.m4746getSavedStateimpl(bundleM4700constructorimpl, str) : null;
        SavedStateWriter.m4799removeimpl(SavedStateWriter.m4766constructorimpl(bundle), str);
        if (SavedStateReader.m4700constructorimpl(bundle).isEmpty()) {
            this.restoredState = null;
        }
        return bundleM4746getSavedStateimpl;
    }

    public final Function0 getOnAttach$savedstate() {
        return this.onAttach;
    }

    public final SavedStateRegistry.SavedStateProvider getSavedStateProvider(String str) {
        SavedStateRegistry.SavedStateProvider savedStateProvider;
        synchronized (this.lock) {
            savedStateProvider = (SavedStateRegistry.SavedStateProvider) this.keyToProviders.get(str);
        }
        return savedStateProvider;
    }

    public final void performAttach() {
        if (this.owner.getLifecycle().getCurrentState() != Lifecycle.State.INITIALIZED) {
            Path$$ExternalSyntheticBUOutline0.m$1("Restarter must be created only during owner's initialization stage");
            return;
        }
        if (this.attached) {
            Path$$ExternalSyntheticBUOutline0.m$1("SavedStateRegistry was already attached.");
            return;
        }
        this.onAttach.invoke();
        Lifecycle lifecycle = this.owner.getLifecycle();
        SavedStateRegistryImpl$$ExternalSyntheticLambda0 savedStateRegistryImpl$$ExternalSyntheticLambda0 = new SavedStateRegistryImpl$$ExternalSyntheticLambda0();
        savedStateRegistryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(savedStateRegistryImpl$$ExternalSyntheticLambda0);
        this.attached = true;
    }

    public final void performRestore$savedstate(Bundle bundle) {
        if (!this.attached) {
            performAttach();
        }
        if (this.owner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m((Object) this.owner.getLifecycle().getCurrentState(), "performRestore cannot be called when owner is ");
            return;
        }
        if (this.isRestored) {
            Path$$ExternalSyntheticBUOutline0.m$1("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundleM4746getSavedStateimpl = null;
        if (bundle != null) {
            Bundle bundleM4700constructorimpl = SavedStateReader.m4700constructorimpl(bundle);
            if (SavedStateReader.m4701containsimpl(bundleM4700constructorimpl, SAVED_COMPONENTS_KEY)) {
                bundleM4746getSavedStateimpl = SavedStateReader.m4746getSavedStateimpl(bundleM4700constructorimpl, SAVED_COMPONENTS_KEY);
            }
        }
        this.restoredState = bundleM4746getSavedStateimpl;
        this.isRestored = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performSave$savedstate(android.os.Bundle r19) {
        /*
            r18 = this;
            r0 = r18
            java.util.Map r1 = kotlin.collections.MapsKt__MapsKt.emptyMap()
            boolean r2 = r1.isEmpty()
            r3 = 0
            if (r2 == 0) goto L10
            kotlin.Pair[] r1 = new kotlin.Pair[r3]
            goto L47
        L10:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r4 = r1.size()
            r2.<init>(r4)
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L21:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L3f
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r5 = r4.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r4 = r4.getValue()
            kotlin.Pair r4 = kotlin.TuplesKt.to(r5, r4)
            r2.add(r4)
            goto L21
        L3f:
            kotlin.Pair[] r1 = new kotlin.Pair[r3]
            java.lang.Object[] r1 = r2.toArray(r1)
            kotlin.Pair[] r1 = (kotlin.Pair[]) r1
        L47:
            int r2 = r1.length
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            kotlin.Pair[] r1 = (kotlin.Pair[]) r1
            android.os.Bundle r1 = androidx.core.os.BundleKt.bundleOf(r1)
            android.os.Bundle r2 = androidx.savedstate.SavedStateWriter.m4766constructorimpl(r1)
            android.os.Bundle r4 = r0.restoredState
            if (r4 == 0) goto L5d
            androidx.savedstate.SavedStateWriter.m4767putAllimpl(r2, r4)
        L5d:
            androidx.savedstate.internal.SynchronizedObject r4 = r0.lock
            monitor-enter(r4)
            androidx.collection.MutableScatterMap r0 = r0.keyToProviders     // Catch: java.lang.Throwable -> La6
            java.lang.Object[] r5 = r0.keys     // Catch: java.lang.Throwable -> La6
            java.lang.Object[] r6 = r0.values     // Catch: java.lang.Throwable -> La6
            long[] r0 = r0.metadata     // Catch: java.lang.Throwable -> La6
            int r7 = r0.length     // Catch: java.lang.Throwable -> La6
            int r7 = r7 + (-2)
            if (r7 < 0) goto Lb3
            r8 = r3
        L6e:
            r9 = r0[r8]     // Catch: java.lang.Throwable -> La6
            long r11 = ~r9     // Catch: java.lang.Throwable -> La6
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto Lae
            int r11 = r8 - r7
            int r11 = ~r11     // Catch: java.lang.Throwable -> La6
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r3
        L88:
            if (r13 >= r11) goto Lac
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto La8
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r5[r14]     // Catch: java.lang.Throwable -> La6
            r14 = r6[r14]     // Catch: java.lang.Throwable -> La6
            androidx.savedstate.SavedStateRegistry$SavedStateProvider r14 = (androidx.savedstate.SavedStateRegistry.SavedStateProvider) r14     // Catch: java.lang.Throwable -> La6
            java.lang.String r15 = (java.lang.String) r15     // Catch: java.lang.Throwable -> La6
            android.os.Bundle r14 = r14.saveState()     // Catch: java.lang.Throwable -> La6
            androidx.savedstate.SavedStateWriter.m4790putSavedStateimpl(r2, r15, r14)     // Catch: java.lang.Throwable -> La6
            goto La8
        La6:
            r0 = move-exception
            goto Lc8
        La8:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L88
        Lac:
            if (r11 != r12) goto Lb3
        Lae:
            if (r8 == r7) goto Lb3
            int r8 = r8 + 1
            goto L6e
        Lb3:
            monitor-exit(r4)
            android.os.Bundle r0 = androidx.savedstate.SavedStateReader.m4700constructorimpl(r1)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc7
            android.os.Bundle r0 = androidx.savedstate.SavedStateWriter.m4766constructorimpl(r19)
            java.lang.String r2 = "androidx.lifecycle.BundlableSavedStateRegistry.key"
            androidx.savedstate.SavedStateWriter.m4790putSavedStateimpl(r0, r2, r1)
        Lc7:
            return
        Lc8:
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.savedstate.internal.SavedStateRegistryImpl.performSave$savedstate(android.os.Bundle):void");
    }

    public final void registerSavedStateProvider(String str, SavedStateRegistry.SavedStateProvider savedStateProvider) {
        synchronized (this.lock) {
            if (this.keyToProviders.contains(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            this.keyToProviders.set(str, savedStateProvider);
        }
    }

    public final void setAllowingSavingState$savedstate(boolean z) {
        this.isAllowingSavingState = z;
    }

    public final void unregisterSavedStateProvider(String str) {
        synchronized (this.lock) {
        }
    }
}
