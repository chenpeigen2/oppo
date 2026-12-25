package androidx.lifecycle.internal;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SavedStateHandleImpl {
    private final Map<String, Object> regular;
    private final SavedStateRegistry.SavedStateProvider savedStateProvider;
    private final Map<String, SavedStateRegistry.SavedStateProvider> providers = new LinkedHashMap();
    private final Map<String, MutableStateFlow> flows = new LinkedHashMap();
    private final Map<String, MutableStateFlow> mutableFlows = new LinkedHashMap();

    /* renamed from: $r8$lambda$-OwJNegmCu5Gt1ZLmTJOtaJJkzo, reason: not valid java name */
    public static Bundle m4667$r8$lambda$OwJNegmCu5Gt1ZLmTJOtaJJkzo(SavedStateHandleImpl savedStateHandleImpl) {
        Pair[] pairArr;
        for (Map.Entry entry : MapsKt__MapsKt.toMap(savedStateHandleImpl.mutableFlows).entrySet()) {
            savedStateHandleImpl.set((String) entry.getKey(), ((MutableStateFlow) entry.getValue()).getValue());
        }
        for (Map.Entry entry2 : MapsKt__MapsKt.toMap(savedStateHandleImpl.providers).entrySet()) {
            savedStateHandleImpl.set((String) entry2.getKey(), ((SavedStateRegistry.SavedStateProvider) entry2.getValue()).saveState());
        }
        Map<String, Object> map = savedStateHandleImpl.regular;
        if (map.isEmpty()) {
            pairArr = new Pair[0];
        } else {
            ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<String, Object> entry3 : map.entrySet()) {
                arrayList.add(TuplesKt.to(entry3.getKey(), entry3.getValue()));
            }
            pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        }
        Bundle bundleBundleOf = BundleKt.bundleOf((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        SavedStateWriter.m4766constructorimpl(bundleBundleOf);
        return bundleBundleOf;
    }

    public SavedStateHandleImpl(Map<String, ? extends Object> map) {
        this.regular = MapsKt__MapsKt.toMutableMap(map);
        SavedStateHandleImpl$$ExternalSyntheticLambda0 savedStateHandleImpl$$ExternalSyntheticLambda0 = new SavedStateHandleImpl$$ExternalSyntheticLambda0();
        savedStateHandleImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.savedStateProvider = savedStateHandleImpl$$ExternalSyntheticLambda0;
    }

    public final void clearSavedStateProvider(String str) {
        this.providers.remove(str);
    }

    public final boolean contains(String str) {
        return this.regular.containsKey(str);
    }

    public final <T> T get(String str) {
        T t;
        try {
            MutableStateFlow mutableStateFlow = this.mutableFlows.get(str);
            if (mutableStateFlow != null && (t = (T) mutableStateFlow.getValue()) != null) {
                return t;
            }
            return (T) this.regular.get(str);
        } catch (ClassCastException unused) {
            this.remove(str);
            return null;
        }
    }

    public final Map<String, MutableStateFlow> getMutableFlows() {
        return this.mutableFlows;
    }

    public final <T> MutableStateFlow getMutableStateFlow(String str, T t) {
        Map<String, MutableStateFlow> map = this.mutableFlows;
        MutableStateFlow MutableStateFlow = map.get(str);
        if (MutableStateFlow == null) {
            if (!this.regular.containsKey(str)) {
                this.regular.put(str, t);
            }
            MutableStateFlow = StateFlowKt.MutableStateFlow(this.regular.get(str));
            map.put(str, MutableStateFlow);
        }
        return MutableStateFlow;
    }

    public final Map<String, Object> getRegular() {
        return this.regular;
    }

    public final SavedStateRegistry.SavedStateProvider getSavedStateProvider() {
        return this.savedStateProvider;
    }

    public final <T> StateFlow getStateFlow(String str, T t) {
        Map<String, MutableStateFlow> map = this.flows;
        MutableStateFlow MutableStateFlow = map.get(str);
        if (MutableStateFlow == null) {
            if (!this.regular.containsKey(str)) {
                this.regular.put(str, t);
            }
            MutableStateFlow = StateFlowKt.MutableStateFlow(this.regular.get(str));
            map.put(str, MutableStateFlow);
        }
        return FlowKt.asStateFlow(MutableStateFlow);
    }

    public final Set<String> keys() {
        return SetsKt___SetsKt.plus((Set) this.regular.keySet(), (Iterable) this.providers.keySet());
    }

    public final <T> T remove(String str) {
        T t = (T) this.regular.remove(str);
        this.flows.remove(str);
        this.mutableFlows.remove(str);
        return t;
    }

    public final SavedStateRegistry.SavedStateProvider savedStateProvider() {
        return this.savedStateProvider;
    }

    public final <T> void set(String str, T t) {
        this.regular.put(str, t);
        MutableStateFlow mutableStateFlow = this.flows.get(str);
        if (mutableStateFlow != null) {
            mutableStateFlow.setValue(t);
        }
        MutableStateFlow mutableStateFlow2 = this.mutableFlows.get(str);
        if (mutableStateFlow2 != null) {
            mutableStateFlow2.setValue(t);
        }
    }

    public final void setSavedStateProvider(String str, SavedStateRegistry.SavedStateProvider savedStateProvider) {
        this.providers.put(str, savedStateProvider);
    }
}
