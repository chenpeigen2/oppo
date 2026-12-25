package com.android.systemui.log.table;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.util.NameTag;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DiffableExtensionsKairosKt {
    public static final void logBooleanDiffsForTable(BuildScope buildScope, NameTag nameTag, State state, TableLogBuffer tableLogBuffer, String str, String str2) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda0 diffableExtensionsKairosKt$$ExternalSyntheticLambda0 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda0(3);
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$1 = str;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$2 = str2;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$3 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        buildScope.observe(state, EmptyCoroutineContext.INSTANCE, nameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda0);
    }

    public static final <T extends Diffable> void logDiffsForTable(BuildScope buildScope, NameTag nameTag, State state, TableLogBuffer tableLogBuffer, String str) {
        DeferredValue deferredValueSampleDeferred = buildScope.sampleDeferred(state);
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda2 diffableExtensionsKairosKt$$ExternalSyntheticLambda2 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda2();
        diffableExtensionsKairosKt$$ExternalSyntheticLambda2.f$0 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda2.f$1 = str;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda2.f$2 = deferredValueSampleDeferred;
        VarHandle.storeStoreFence();
        BuildScopeKt.effectSync(buildScope, nameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda2);
        Events changes = StateKt.getChanges(state);
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda3 diffableExtensionsKairosKt$$ExternalSyntheticLambda3 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda3();
        diffableExtensionsKairosKt$$ExternalSyntheticLambda3.f$0 = state;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda3.f$1 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda3.f$2 = str;
        VarHandle.storeStoreFence();
        buildScope.observeSync(changes, nameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda3);
    }

    public static final void logIntDiffsForTable(BuildScope buildScope, NameTag nameTag, State state, TableLogBuffer tableLogBuffer, String str, String str2) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda0 diffableExtensionsKairosKt$$ExternalSyntheticLambda0 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda0(2);
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$1 = str;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$2 = str2;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$3 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        buildScope.observe(state, EmptyCoroutineContext.INSTANCE, nameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda0);
    }

    public static final <T> void logListDiffsForTable(BuildScope buildScope, NameTag nameTag, State state, TableLogBuffer tableLogBuffer, String str, String str2) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda0 diffableExtensionsKairosKt$$ExternalSyntheticLambda0 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda0(1);
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$1 = str;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$2 = str2;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$3 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        buildScope.observe(state, EmptyCoroutineContext.INSTANCE, nameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda0);
    }

    public static final void logStringDiffsForTable(BuildScope buildScope, NameTag nameTag, State state, TableLogBuffer tableLogBuffer, String str, String str2) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        DiffableExtensionsKairosKt$$ExternalSyntheticLambda0 diffableExtensionsKairosKt$$ExternalSyntheticLambda0 = new DiffableExtensionsKairosKt$$ExternalSyntheticLambda0(0);
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$0 = tableLogBuffer;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$1 = str;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$2 = str2;
        diffableExtensionsKairosKt$$ExternalSyntheticLambda0.f$3 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        buildScope.observe(state, EmptyCoroutineContext.INSTANCE, nameTag, diffableExtensionsKairosKt$$ExternalSyntheticLambda0);
    }
}
