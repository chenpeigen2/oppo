package com.android.app.displaylib;

import android.content.ContentResolver;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import android.view.Display;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.TraceUtilsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DisplayRepositoryImpl implements DisplayRepository {
    private static final Companion Companion = new Companion();
    public static final boolean DEBUG = Log.isLoggable("DisplayRepository", 3);

    @Deprecated
    public static final String TAG = "DisplayRepository";
    private final MutableStateFlow _ignoredDisplayIds;
    private final Flow allDisplayEvents;
    private final Handler backgroundHandler;
    private final StateFlow connectedDisplayIds;
    private final Flow connectedExternalDisplayIds;
    private final ContentResolver contentResolver;
    private final Lazy defaultDisplay$delegate;
    private final StateFlow defaultDisplayOff;
    private final StateFlow defaultDisplayType;
    private final Flow displayAdditionEvent;
    private final Flow displayChangeEvent;
    private final StateFlow displayIds;
    private final DisplayManager displayManager;
    private final Flow displayRemovalEvent;
    private final StateFlow displays;
    private final StateFlow enabledDisplayIds;
    private final StateFlow enabledDisplays;
    private final Flow ignoredDisplayIds;
    private final Set<Integer> initialDisplayIds;
    private final Set<Display> initialDisplays;
    private final StateFlow isMirroringEnabled;
    private final Flow pendingDisplay;
    private final Flow pendingDisplayId;
    private final Flow pendingDisplayIds;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public final boolean getDEBUG() {
            return DisplayRepositoryImpl.DEBUG;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DisplayRepositoryImpl(DisplayManager displayManager, ContentResolver contentResolver, Handler handler, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.displayManager = displayManager;
        this.contentResolver = contentResolver;
        this.backgroundHandler = handler;
        int i = 2;
        Flow flowFlowOn = FlowKt.flowOn(debugLog(FlowKt.onStart(FlowKt.conflate(FlowKt.callbackFlow(new DisplayRepositoryImpl$allDisplayEvents$1(this, null))), new DisplayRepositoryImpl$allDisplayEvents$2(2, null)), "allDisplayEvents"), coroutineDispatcher);
        this.allDisplayEvents = flowFlowOn;
        Flow flowCallbackFlow = FlowKt.callbackFlow(new DisplayRepositoryImpl$mirroringSettingFlow$1(this, null));
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        DisplayRepositoryImpl$special$$inlined$map$5 displayRepositoryImpl$special$$inlined$map$5 = new DisplayRepositoryImpl$special$$inlined$map$5(1 == true ? 1 : 0);
        displayRepositoryImpl$special$$inlined$map$5.$this_unsafeTransform$inlined = flowCallbackFlow;
        displayRepositoryImpl$special$$inlined$map$5.this$0 = this;
        VarHandle.storeStoreFence();
        this.isMirroringEnabled = FlowKt.stateIn(displayRepositoryImpl$special$$inlined$map$5, coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        int i2 = 3;
        DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$4 = new DisplayRepositoryImpl$special$$inlined$map$4(i2);
        displayRepositoryImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        DisplayRepositoryImpl$special$$inlined$map$1 displayRepositoryImpl$special$$inlined$map$1 = new DisplayRepositoryImpl$special$$inlined$map$1(0);
        displayRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = displayRepositoryImpl$special$$inlined$map$4;
        VarHandle.storeStoreFence();
        this.displayChangeEvent = displayRepositoryImpl$special$$inlined$map$1;
        DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$42 = new DisplayRepositoryImpl$special$$inlined$map$4(4);
        displayRepositoryImpl$special$$inlined$map$42.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        DisplayRepositoryImpl$special$$inlined$map$1 displayRepositoryImpl$special$$inlined$map$12 = new DisplayRepositoryImpl$special$$inlined$map$1(i);
        displayRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = displayRepositoryImpl$special$$inlined$map$42;
        VarHandle.storeStoreFence();
        this.displayRemovalEvent = displayRepositoryImpl$special$$inlined$map$12;
        String str = Trace.isTagEnabled(4096L) ? "DisplayRepository#initialDisplays" : null;
        Object[] objArr = str != null;
        if (objArr != false) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Display[] displays = displayManager.getDisplays();
            Set<Display> setEmptySet = (displays == null || (setEmptySet = ArraysKt___ArraysKt.toSet(displays)) == null) ? SetsKt__SetsKt.emptySet() : setEmptySet;
            if (objArr != false) {
                Trace.traceEnd(4096L);
            }
            this.initialDisplays = setEmptySet;
            Set<Display> set = setEmptySet;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((Display) it.next()).getDisplayId()));
            }
            Set<Integer> set2 = CollectionsKt___CollectionsKt.toSet(arrayList);
            this.initialDisplayIds = set2;
            Flow flowDebugLog = debugLog(FlowKt.distinctUntilChanged(FlowKt.scan(this.allDisplayEvents, set2, new DisplayRepositoryImpl$enabledDisplayIds$1(3, null))), "enabledDisplayIds");
            SharingStarted.Companion companion = SharingStarted.Companion;
            StateFlow stateFlowStateIn = FlowKt.stateIn(flowDebugLog, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), set2);
            this.enabledDisplayIds = stateFlowStateIn;
            DisplayRepositoryImpl$$ExternalSyntheticLambda0 displayRepositoryImpl$$ExternalSyntheticLambda0 = new DisplayRepositoryImpl$$ExternalSyntheticLambda0();
            displayRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.defaultDisplay$delegate = LazyKt__LazyJVMKt.lazy(displayRepositoryImpl$$ExternalSyntheticLambda0);
            DisplayRepositoryImpl$$ExternalSyntheticLambda1 displayRepositoryImpl$$ExternalSyntheticLambda1 = new DisplayRepositoryImpl$$ExternalSyntheticLambda1();
            displayRepositoryImpl$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            DisplayRepositoryImpl$mapElementsLazily$State displayRepositoryImpl$mapElementsLazily$State = new DisplayRepositoryImpl$mapElementsLazily$State(SetsKt__SetsKt.emptySet(), MapsKt__MapsKt.emptyMap(), SetsKt__SetsKt.emptySet());
            Flow flowScan = FlowKt.scan(stateFlowStateIn, displayRepositoryImpl$mapElementsLazily$State, new DisplayRepositoryImpl$mapElementsLazily$1(displayRepositoryImpl$$ExternalSyntheticLambda1, null));
            DisplayRepositoryImpl$special$$inlined$map$3 displayRepositoryImpl$special$$inlined$map$3 = new DisplayRepositoryImpl$special$$inlined$map$3(c3 == true ? 1 : 0);
            displayRepositoryImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = flowScan;
            displayRepositoryImpl$special$$inlined$map$3.this$0 = displayRepositoryImpl$mapElementsLazily$State;
            VarHandle.storeStoreFence();
            DisplayRepositoryImpl$special$$inlined$map$1 displayRepositoryImpl$special$$inlined$map$13 = new DisplayRepositoryImpl$special$$inlined$map$1(c2 == true ? 1 : 0);
            displayRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = displayRepositoryImpl$special$$inlined$map$3;
            VarHandle.storeStoreFence();
            StateFlow stateFlowStateIn2 = FlowKt.stateIn(debugLog(FlowKt.flowOn(FlowKt.onEach(displayRepositoryImpl$special$$inlined$map$13, new DisplayRepositoryImpl$enabledDisplays$2(2, null)), coroutineDispatcher), "enabledDisplays"), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), this.initialDisplays);
            this.enabledDisplays = stateFlowStateIn2;
            this.displays = stateFlowStateIn2;
            this.displayIds = stateFlowStateIn;
            this.displayAdditionEvent = FlowKt.transformLatest(DisplayRepositoryKt.pairwiseBy(getDisplays(), new DisplayRepositoryImpl$displayAdditionEvent$1(3, null)), new DisplayRepositoryImpl$special$$inlined$flatMapLatest$1(3, null));
            MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(SetsKt__SetsKt.emptySet());
            this._ignoredDisplayIds = MutableStateFlow;
            Flow flowDebugLog2 = debugLog(MutableStateFlow, "ignoredDisplayIds");
            this.ignoredDisplayIds = flowDebugLog2;
            StateFlow stateFlowStateIn3 = FlowKt.stateIn(debugLog(FlowKt.distinctUntilChanged(FlowKt.conflate(FlowKt.callbackFlow(new DisplayRepositoryImpl$connectedDisplayIds$1(this, null)))), "connectedDisplayIds"), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), SetsKt__SetsKt.emptySet());
            this.connectedDisplayIds = stateFlowStateIn3;
            DisplayRepositoryImpl$special$$inlined$map$3 displayRepositoryImpl$special$$inlined$map$32 = new DisplayRepositoryImpl$special$$inlined$map$3(0);
            displayRepositoryImpl$special$$inlined$map$32.$this_unsafeTransform$inlined = stateFlowStateIn3;
            displayRepositoryImpl$special$$inlined$map$32.this$0 = this;
            VarHandle.storeStoreFence();
            Flow flowDebugLog3 = debugLog(FlowKt.flowOn(displayRepositoryImpl$special$$inlined$map$32, coroutineDispatcher), "connectedExternalDisplayIds");
            this.connectedExternalDisplayIds = flowDebugLog3;
            Flow flowDebugLog4 = debugLog(FlowKt.combine(stateFlowStateIn, flowDebugLog3, flowDebugLog2, new DisplayRepositoryImpl$pendingDisplayIds$1(4, null)), "allPendingDisplayIds");
            this.pendingDisplayIds = flowDebugLog4;
            int i3 = 0;
            DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$43 = new DisplayRepositoryImpl$special$$inlined$map$4(i3);
            displayRepositoryImpl$special$$inlined$map$43.$this_unsafeTransform$inlined = flowDebugLog4;
            VarHandle.storeStoreFence();
            Flow flowDebugLog5 = debugLog(FlowKt.distinctUntilChanged(displayRepositoryImpl$special$$inlined$map$43), "pendingDisplayId");
            this.pendingDisplayId = flowDebugLog5;
            DisplayRepositoryImpl$special$$inlined$map$5 displayRepositoryImpl$special$$inlined$map$52 = new DisplayRepositoryImpl$special$$inlined$map$5(i3);
            displayRepositoryImpl$special$$inlined$map$52.$this_unsafeTransform$inlined = flowDebugLog5;
            displayRepositoryImpl$special$$inlined$map$52.this$0 = this;
            VarHandle.storeStoreFence();
            this.pendingDisplay = debugLog(displayRepositoryImpl$special$$inlined$map$52, "pendingDisplay");
            Flow displayChangeEvent = getDisplayChangeEvent();
            DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$44 = new DisplayRepositoryImpl$special$$inlined$map$4(c == true ? 1 : 0);
            displayRepositoryImpl$special$$inlined$map$44.$this_unsafeTransform$inlined = displayChangeEvent;
            VarHandle.storeStoreFence();
            DisplayRepositoryImpl$special$$inlined$map$3 displayRepositoryImpl$special$$inlined$map$33 = new DisplayRepositoryImpl$special$$inlined$map$3(i);
            displayRepositoryImpl$special$$inlined$map$33.$this_unsafeTransform$inlined = displayRepositoryImpl$special$$inlined$map$44;
            displayRepositoryImpl$special$$inlined$map$33.this$0 = this;
            VarHandle.storeStoreFence();
            this.defaultDisplayOff = FlowKt.stateIn(displayRepositoryImpl$special$$inlined$map$33, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(getDefaultDisplay().getState() == 1));
            Flow displayChangeEvent2 = getDisplayChangeEvent();
            DisplayRepositoryImpl$special$$inlined$map$4 displayRepositoryImpl$special$$inlined$map$45 = new DisplayRepositoryImpl$special$$inlined$map$4(i);
            displayRepositoryImpl$special$$inlined$map$45.$this_unsafeTransform$inlined = displayChangeEvent2;
            VarHandle.storeStoreFence();
            DisplayRepositoryImpl$special$$inlined$map$3 displayRepositoryImpl$special$$inlined$map$34 = new DisplayRepositoryImpl$special$$inlined$map$3(i2);
            displayRepositoryImpl$special$$inlined$map$34.$this_unsafeTransform$inlined = displayRepositoryImpl$special$$inlined$map$45;
            displayRepositoryImpl$special$$inlined$map$34.this$0 = this;
            VarHandle.storeStoreFence();
            this.defaultDisplayType = FlowKt.stateIn(displayRepositoryImpl$special$$inlined$map$34, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Integer.valueOf(getDefaultDisplay().getType()));
        } catch (Throwable th) {
            if (objArr != false) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public static final Integer access$getDisplayType(DisplayRepositoryImpl displayRepositoryImpl, int i) {
        String str = Trace.isTagEnabled(4096L) ? "DisplayRepository#getDisplayType" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Display display = displayRepositoryImpl.displayManager.getDisplay(i);
            return display != null ? Integer.valueOf(display.getType()) : null;
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public static Flow debugLog(Flow flow, String str) {
        if (!DEBUG) {
            return flow;
        }
        return FlowKt.onEach(FlowTracing.INSTANCE.traceEmissionCount(flow, str, false), new DisplayRepositoryImpl$debugLog$$inlined$traceEach$default$1(new TraceStateLogger(str, false, false, true, 6), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Display getDefaultDisplay() {
        return (Display) this.defaultDisplay$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<Integer> getInitialConnectedDisplays() {
        String str = Trace.isTagEnabled(4096L) ? "DisplayRepository#getInitialConnectedDisplays" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Display[] displays = this.displayManager.getDisplays("android.hardware.display.category.ALL_INCLUDING_DISABLED");
            ArrayList arrayList = new ArrayList(displays.length);
            for (Display display : displays) {
                arrayList.add(Integer.valueOf(display.getDisplayId()));
            }
            Set<Integer> set = CollectionsKt___CollectionsKt.toSet(arrayList);
            if (DEBUG) {
                Log.d("DisplayRepository", "getInitialConnectedDisplays: " + set);
            }
            if (z) {
                Trace.traceEnd(4096L);
            }
            return set;
        } catch (Throwable th) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public final boolean containsDisplay(int i) {
        return ((Set) getDisplayIds().getValue()).contains(Integer.valueOf(i));
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Display getCachedDisplay(int i) {
        return super.getCachedDisplay(i);
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public StateFlow getDefaultDisplayOff() {
        return this.defaultDisplayOff;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public StateFlow getDefaultDisplayType() {
        return this.defaultDisplayType;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Display getDisplay(int i) {
        Display cachedDisplay = getCachedDisplay(i);
        if (cachedDisplay != null) {
            return cachedDisplay;
        }
        if (!((Set) getDisplayIds().getValue()).contains(Integer.valueOf(i))) {
            return null;
        }
        String str = Trace.isTagEnabled(4096L) ? "DisplayRepository#getDisplayFallbackToDisplayManager" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            return getDisplayFromDisplayManager(i);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Flow getDisplayAdditionEvent() {
        return this.displayAdditionEvent;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Flow getDisplayChangeEvent() {
        return this.displayChangeEvent;
    }

    public final Display getDisplayFromDisplayManager(int i) {
        String str = Trace.isTagEnabled(4096L) ? "DisplayRepository#getDisplay" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            return this.displayManager.getDisplay(i);
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public StateFlow getDisplayIds() {
        return this.displayIds;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Flow getDisplayRemovalEvent() {
        return this.displayRemovalEvent;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public StateFlow getDisplays() {
        return this.displays;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public Flow getPendingDisplay() {
        return this.pendingDisplay;
    }

    public final MutableStateFlow get_ignoredDisplayIds() {
        return this._ignoredDisplayIds;
    }

    @Override // com.android.app.displaylib.DisplayRepository
    public StateFlow isMirroringEnabled() {
        return this.isMirroringEnabled;
    }
}
