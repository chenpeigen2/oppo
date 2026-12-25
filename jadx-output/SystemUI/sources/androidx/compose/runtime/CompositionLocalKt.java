package androidx.compose.runtime;

import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class CompositionLocalKt {
    public static final void CompositionLocalProvider(CompositionLocalContext compositionLocalContext, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1162003659);
        int i2 = 2;
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changed(compositionLocalContext) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1162003659, i3, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:446)");
            }
            PersistentCompositionLocalMap compositionLocals$runtime = compositionLocalContext.getCompositionLocals$runtime();
            ArrayList arrayList = new ArrayList(compositionLocals$runtime.size());
            for (Map.Entry entry : compositionLocals$runtime.entrySet()) {
                arrayList.add(((ValueHolder) entry.getValue()).toProvided((CompositionLocal) entry.getKey()));
            }
            ProvidedValue[] providedValueArr = (ProvidedValue[]) arrayList.toArray(new ProvidedValue[0]);
            CompositionLocalProvider((ProvidedValue[]) Arrays.copyOf(providedValueArr, providedValueArr.length), function2, composerStartRestartGroup, i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CompositionLocalKt$$ExternalSyntheticLambda0 compositionLocalKt$$ExternalSyntheticLambda0 = new CompositionLocalKt$$ExternalSyntheticLambda0(i2);
            compositionLocalKt$$ExternalSyntheticLambda0.f$0 = compositionLocalContext;
            compositionLocalKt$$ExternalSyntheticLambda0.f$1 = function2;
            compositionLocalKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(compositionLocalKt$$ExternalSyntheticLambda0);
        }
    }

    public static final <T> ProvidableCompositionLocal<T> compositionLocalOf(SnapshotMutationPolicy snapshotMutationPolicy, Function0 function0) {
        return new DynamicProvidableCompositionLocal(snapshotMutationPolicy, function0);
    }

    public static final <T> ProvidableCompositionLocal<T> compositionLocalWithComputedDefaultOf(Function1 function1) {
        return new ComputedProvidableCompositionLocal(function1);
    }

    public static final <T> ProvidableCompositionLocal<T> compositionLocalWithHostDefaultOf(HostDefaultKey hostDefaultKey) {
        CompositionLocalKt$$ExternalSyntheticLambda3 compositionLocalKt$$ExternalSyntheticLambda3 = new CompositionLocalKt$$ExternalSyntheticLambda3();
        compositionLocalKt$$ExternalSyntheticLambda3.f$0 = hostDefaultKey;
        VarHandle.storeStoreFence();
        return compositionLocalWithComputedDefaultOf(compositionLocalKt$$ExternalSyntheticLambda3);
    }

    public static final <T> ProvidableCompositionLocal<T> staticCompositionLocalOf(Function0 function0) {
        return new StaticProvidableCompositionLocal(function0);
    }

    public static final <T> T withCompositionLocal(ProvidedValue providedValue, Function2 function2, Composer composer, int i) {
        composer.startProvider(providedValue);
        T t = (T) function2.invoke(composer, Integer.valueOf((i >> 3) & 14));
        composer.endProvider();
        return t;
    }

    public static final <T> T withCompositionLocals(ProvidedValue[] providedValueArr, Function2 function2, Composer composer, int i) {
        composer.startProviders(providedValueArr);
        T t = (T) function2.invoke(composer, Integer.valueOf((i >> 3) & 14));
        composer.endProvider();
        return t;
    }

    public static final void CompositionLocalProvider(ProvidedValue providedValue, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-149765515);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-149765515, i, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:425)");
        }
        composerStartRestartGroup.startProvider(providedValue);
        function2.invoke(composerStartRestartGroup, Integer.valueOf((i >> 3) & 14));
        composerStartRestartGroup.endProvider();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CompositionLocalKt$$ExternalSyntheticLambda0 compositionLocalKt$$ExternalSyntheticLambda0 = new CompositionLocalKt$$ExternalSyntheticLambda0(0);
            compositionLocalKt$$ExternalSyntheticLambda0.f$0 = providedValue;
            compositionLocalKt$$ExternalSyntheticLambda0.f$1 = function2;
            compositionLocalKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(compositionLocalKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void CompositionLocalProvider(ProvidedValue[] providedValueArr, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(415205898);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(415205898, i, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:405)");
        }
        composerStartRestartGroup.startProviders(providedValueArr);
        function2.invoke(composerStartRestartGroup, Integer.valueOf((i >> 3) & 14));
        composerStartRestartGroup.endProviders();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CompositionLocalKt$$ExternalSyntheticLambda0 compositionLocalKt$$ExternalSyntheticLambda0 = new CompositionLocalKt$$ExternalSyntheticLambda0(1);
            compositionLocalKt$$ExternalSyntheticLambda0.f$0 = providedValueArr;
            compositionLocalKt$$ExternalSyntheticLambda0.f$1 = function2;
            compositionLocalKt$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(compositionLocalKt$$ExternalSyntheticLambda0);
        }
    }
}
