package androidx.compose.runtime;

import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.tooling.ComposeStackTrace;
import androidx.compose.runtime.tooling.ComposeStackTraceFrame;
import androidx.compose.runtime.tooling.CompositionData;
import androidx.compose.runtime.tooling.CompositionErrorContextImpl;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class InternalComposer implements Composer {
    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void apply(Object obj, Function2 function2);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ CompositionContext buildContext();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ boolean changed(Object obj);

    @Override // androidx.compose.runtime.Composer
    public /* bridge */ /* synthetic */ boolean changedInstance(Object obj) {
        return super.changedInstance(obj);
    }

    public abstract void changesApplied$runtime();

    /* renamed from: composeContent--ZbOJvo$runtime */
    public abstract void mo2585composeContentZbOJvo$runtime(MutableScatterMap mutableScatterMap, Function2 function2, ShouldPauseCallback shouldPauseCallback);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void createNode(Function0 function0);

    public abstract void deactivate$runtime();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void disableSourceInformation();

    public abstract void dispose$runtime();

    public abstract void endReuseFromRoot$runtime();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ CoroutineContext getApplyCoroutineContext();

    public abstract boolean getAreChildrenComposing$runtime();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ long getCompositeKeyHashCode();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ ControlledComposition getComposition();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ CompositionData getCompositionData();

    @Override // androidx.compose.runtime.Composer
    public /* bridge */ /* synthetic */ int getCompoundKeyHash() {
        return super.getCompoundKeyHash();
    }

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ int getCurrentMarker();

    public abstract RecomposeScopeImpl getCurrentRecomposeScope$runtime();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ boolean getDefaultsInvalid();

    public abstract Changes getDeferredChanges$runtime();

    public abstract CompositionErrorContextImpl getErrorContext$runtime();

    public abstract boolean getHasPendingChanges$runtime();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ boolean getInserting();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ RecomposeScope getRecomposeScope();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ Object getRecomposeScopeIdentity();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ boolean getSkipping();

    public abstract boolean getSourceMarkersEnabled$runtime();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void insertMovableContent(MovableContent movableContent, Object obj);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void insertMovableContentReferences(List list);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ Object joinKey(Object obj, Object obj2);

    public abstract int parentKey$runtime();

    public abstract List<ComposeStackTraceFrame> parentStackTrace$runtime();

    public abstract void prepareCompose$runtime(Function0 function0);

    /* renamed from: recompose-aFTiNEg$runtime */
    public abstract boolean mo2587recomposeaFTiNEg$runtime(MutableScatterMap mutableScatterMap, ShouldPauseCallback shouldPauseCallback);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void recordSideEffect(Function0 function0);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void recordUsed(RecomposeScope recomposeScope);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ Object rememberedValue();

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ CancellationHandle scheduleFrameEndCallback(Function0 function0);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void sourceInformation(String str);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void sourceInformationMarkerStart(int i, String str);

    public abstract ComposeStackTrace stackTraceForValue$runtime(Object obj);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void startMovableGroup(int i, Object obj);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void startProvider(ProvidedValue providedValue);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void startProviders(ProvidedValue[] providedValueArr);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void startReusableGroup(int i, Object obj);

    public abstract boolean tryImminentInvalidation$runtime(RecomposeScopeImpl recomposeScopeImpl, Object obj);

    /* renamed from: updateComposerInvalidations-RY85e9Y$runtime */
    public abstract void mo2589updateComposerInvalidationsRY85e9Y$runtime(MutableScatterMap mutableScatterMap);

    @Override // androidx.compose.runtime.Composer
    public abstract /* synthetic */ void updateRememberedValue(Object obj);
}
