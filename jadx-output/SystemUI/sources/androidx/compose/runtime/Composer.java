package androidx.compose.runtime;

import androidx.compose.runtime.tooling.ComposeStackTraceMode;
import androidx.compose.runtime.tooling.CompositionData;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface Composer {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Object Empty = new Composer$Companion$Empty$1();

        public final Object getEmpty() {
            return Empty;
        }

        @Deprecated
        public final void setDiagnosticStackTraceEnabled(boolean z) {
            ComposeStackTraceMode.Companion companion = ComposeStackTraceMode.Companion;
            ComposerKt.m2584setComposeStackTraceMode76WK1J0(z ? companion.m2713getSourceInformationMD5MrJc() : companion.m2712getNoneMD5MrJc());
        }

        /* renamed from: setDiagnosticStackTraceMode-76WK1J0, reason: not valid java name */
        public final void m2583setDiagnosticStackTraceMode76WK1J0(int i) {
            ComposerKt.m2584setComposeStackTraceMode76WK1J0(i);
        }

        public final void setTracer(CompositionTracer compositionTracer) {
            ComposerKt.compositionTracer = compositionTracer;
        }
    }

    static /* synthetic */ void getApplier$annotations() {
    }

    static /* synthetic */ void getApplyCoroutineContext$annotations() {
    }

    static /* synthetic */ void getCompositeKeyHashCode$annotations() {
    }

    @Deprecated
    static /* synthetic */ void getCompoundKeyHash$annotations() {
    }

    static /* synthetic */ void getCurrentMarker$annotations() {
    }

    static /* synthetic */ void getDefaultsInvalid$annotations() {
    }

    static /* synthetic */ void getInserting$annotations() {
    }

    static /* synthetic */ void getRecomposeScope$annotations() {
    }

    static /* synthetic */ void getRecomposeScopeIdentity$annotations() {
    }

    static /* synthetic */ void getSkipping$annotations() {
    }

    <V, T> void apply(V v, Function2 function2);

    CompositionContext buildContext();

    boolean changed(Object obj);

    default boolean changed(boolean z) {
        return changed(z);
    }

    default boolean changedInstance(Object obj) {
        return changed(obj);
    }

    void collectParameterInformation();

    <T> T consume(CompositionLocal compositionLocal);

    <T> void createNode(Function0 function0);

    void deactivateToEndGroup(boolean z);

    void disableSourceInformation();

    void endDefaults();

    void endMovableGroup();

    void endNode();

    void endProvider();

    void endProviders();

    void endReplaceGroup();

    void endReplaceableGroup();

    ScopeUpdateScope endRestartGroup();

    void endReusableGroup();

    Applier getApplier();

    CoroutineContext getApplyCoroutineContext();

    long getCompositeKeyHashCode();

    ControlledComposition getComposition();

    CompositionData getCompositionData();

    default int getCompoundKeyHash() {
        return Long.hashCode(getCompositeKeyHashCode());
    }

    CompositionLocalMap getCurrentCompositionLocalMap();

    int getCurrentMarker();

    boolean getDefaultsInvalid();

    boolean getInserting();

    RecomposeScope getRecomposeScope();

    Object getRecomposeScopeIdentity();

    boolean getSkipping();

    void insertMovableContent(MovableContent movableContent, Object obj);

    void insertMovableContentReferences(List<Pair<MovableContentStateReference, MovableContentStateReference>> list);

    Object joinKey(Object obj, Object obj2);

    void recordSideEffect(Function0 function0);

    void recordUsed(RecomposeScope recomposeScope);

    Object rememberedValue();

    CancellationHandle scheduleFrameEndCallback(Function0 function0);

    boolean shouldExecute(boolean z, int i);

    void skipToGroupEnd();

    void sourceInformation(String str);

    void sourceInformationMarkerEnd();

    void sourceInformationMarkerStart(int i, String str);

    void startDefaults();

    void startMovableGroup(int i, Object obj);

    void startNode();

    void startProvider(ProvidedValue providedValue);

    void startProviders(ProvidedValue[] providedValueArr);

    void startReplaceGroup(int i);

    void startReplaceableGroup(int i);

    Composer startRestartGroup(int i);

    void startReusableGroup(int i, Object obj);

    void startReusableNode();

    void updateRememberedValue(Object obj);

    void useNode();

    default boolean changed(char c) {
        return changed(c);
    }

    default boolean changed(int i) {
        return changed(i);
    }

    default boolean changed(float f) {
        return changed(f);
    }

    default boolean changed(long j) {
        return changed(j);
    }
}
