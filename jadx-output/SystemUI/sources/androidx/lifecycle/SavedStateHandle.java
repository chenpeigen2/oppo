package androidx.lifecycle;

import android.os.Bundle;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.lifecycle.internal.SavedStateHandleImpl;
import androidx.lifecycle.internal.SavedStateHandleImpl_androidKt;
import androidx.savedstate.SavedStateReader;
import androidx.savedstate.SavedStateRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SavedStateHandle {
    public static final Companion Companion = new Companion();
    private SavedStateHandleImpl impl;
    private final Map<String, SavingStateLiveData> liveDatas;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SavedStateHandle createHandle(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new SavedStateHandle();
            }
            ClassLoader classLoader = SavedStateHandle.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
            return new SavedStateHandle(SavedStateReader.m4765toMapimpl(SavedStateReader.m4700constructorimpl(bundle)));
        }

        public final boolean validateValue(Object obj) {
            return SavedStateHandleImpl_androidKt.isAcceptableType(obj);
        }
    }

    public SavedStateHandle() {
        this.liveDatas = new LinkedHashMap();
        this.impl = new SavedStateHandleImpl(MapsKt__MapsKt.emptyMap());
    }

    public static final SavedStateHandle createHandle(Bundle bundle, Bundle bundle2) {
        return Companion.createHandle(bundle, bundle2);
    }

    public final void clearSavedStateProvider(String str) {
        this.impl.clearSavedStateProvider(str);
    }

    public final boolean contains(String str) {
        return this.impl.contains(str);
    }

    public final <T> T get(String str) {
        return (T) this.impl.get(str);
    }

    public final <T> MutableLiveData getLiveData(String str) {
        return getLiveDataInternal(null, false, str);
    }

    public final SavingStateLiveData getLiveDataInternal(Object obj, boolean z, String str) {
        SavingStateLiveData savingStateLiveData;
        if (this.impl.getMutableFlows().containsKey(str)) {
            Path$$ExternalSyntheticBUOutline0.m$1((Object) Bundler$$ExternalSyntheticOutline0.m("StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key '", str, "', but not both."));
            return null;
        }
        Map<String, SavingStateLiveData> map = this.liveDatas;
        SavingStateLiveData savingStateLiveData2 = map.get(str);
        if (savingStateLiveData2 == null) {
            if (this.impl.getRegular().containsKey(str)) {
                savingStateLiveData = new SavingStateLiveData(this, str, this.impl.getRegular().get(str));
            } else if (z) {
                this.impl.getRegular().put(str, obj);
                savingStateLiveData2 = new SavingStateLiveData(this, str, obj);
                map.put(str, savingStateLiveData2);
            } else {
                savingStateLiveData = new SavingStateLiveData(this, str);
            }
            savingStateLiveData2 = savingStateLiveData;
            map.put(str, savingStateLiveData2);
        }
        return savingStateLiveData2;
    }

    public final <T> MutableStateFlow getMutableStateFlow(String str, T t) {
        if (!this.liveDatas.containsKey(str)) {
            return this.impl.getMutableStateFlow(str, t);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) Bundler$$ExternalSyntheticOutline0.m("StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key '", str, "', but not both."));
        return null;
    }

    public final <T> StateFlow getStateFlow(String str, T t) {
        boolean zContainsKey = this.impl.getMutableFlows().containsKey(str);
        SavedStateHandleImpl savedStateHandleImpl = this.impl;
        return zContainsKey ? FlowKt.asStateFlow(savedStateHandleImpl.getMutableStateFlow(str, t)) : savedStateHandleImpl.getStateFlow(str, t);
    }

    public final Set<String> keys() {
        return SetsKt___SetsKt.plus((Set) this.impl.keys(), (Iterable) this.liveDatas.keySet());
    }

    public final <T> T remove(String str) {
        T t = (T) this.impl.remove(str);
        SavingStateLiveData savingStateLiveDataRemove = this.liveDatas.remove(str);
        if (savingStateLiveDataRemove != null) {
            savingStateLiveDataRemove.detach();
        }
        return t;
    }

    public final SavedStateRegistry.SavedStateProvider savedStateProvider() {
        return this.impl.getSavedStateProvider();
    }

    public final <T> void set(String str, T t) {
        if (!Companion.validateValue(t)) {
            t.getClass();
            Lifecycle$Event$$ExternalSyntheticBUOutline0.m("Can't put value with type ", t.getClass(), " into saved state");
            return;
        }
        SavingStateLiveData savingStateLiveData = this.liveDatas.get(str);
        SavingStateLiveData savingStateLiveData2 = savingStateLiveData instanceof MutableLiveData ? savingStateLiveData : null;
        if (savingStateLiveData2 != null) {
            savingStateLiveData2.setValue(t);
        }
        this.impl.set(str, t);
    }

    public final void setSavedStateProvider(String str, SavedStateRegistry.SavedStateProvider savedStateProvider) {
        this.impl.setSavedStateProvider(str, savedStateProvider);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SavingStateLiveData extends MutableLiveData {
        private SavedStateHandle handle;
        private String key;

        public SavingStateLiveData(SavedStateHandle savedStateHandle, String str) {
            this.key = str;
            this.handle = savedStateHandle;
        }

        public final void detach() {
            this.handle = null;
        }

        @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
        public void setValue(Object obj) {
            SavedStateHandleImpl savedStateHandleImpl;
            SavedStateHandle savedStateHandle = this.handle;
            if (savedStateHandle != null && (savedStateHandleImpl = savedStateHandle.impl) != null) {
                savedStateHandleImpl.set(this.key, obj);
            }
            super.setValue(obj);
        }

        public SavingStateLiveData(SavedStateHandle savedStateHandle, String str, Object obj) {
            super(obj);
            this.key = str;
            this.handle = savedStateHandle;
        }
    }

    public final <T> MutableLiveData getLiveData(String str, T t) {
        return getLiveDataInternal(t, true, str);
    }

    public SavedStateHandle(Map<String, ? extends Object> map) {
        this.liveDatas = new LinkedHashMap();
        this.impl = new SavedStateHandleImpl(map);
    }
}
