package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.SaveableStateHolder;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LazyLayoutItemContentFactoryKt {
    /* renamed from: SkippableItem-JVlU9Rs, reason: not valid java name */
    public static final void m589SkippableItemJVlU9Rs(LazyLayoutItemProvider lazyLayoutItemProvider, Object obj, int i, Object obj2, Composer composer, int i2) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1439843069);
        int i3 = i2 | (composerStartRestartGroup.changed(lazyLayoutItemProvider) ? 4 : 2) | (composerStartRestartGroup.changed(obj) ? 32 : 16) | (composerStartRestartGroup.changed(i) ? 256 : 128) | (composerStartRestartGroup.changed(obj2) ? 2048 : 1024);
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1439843069, i3, -1, "androidx.compose.foundation.lazy.layout.SkippableItem (LazyLayoutItemContentFactory.kt:124)");
            }
            LazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0 lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0 = new LazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0();
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0.f$0 = lazyLayoutItemProvider;
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0.f$1 = i;
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0.f$2 = obj2;
            VarHandle.storeStoreFence();
            ((SaveableStateHolder) obj).SaveableStateProvider(obj2, ComposableLambdaKt.rememberComposableLambda(980966366, true, lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            LazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda1 lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda1 = new LazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda1();
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda1.f$0 = lazyLayoutItemProvider;
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda1.f$1 = obj;
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda1.f$2 = i;
            lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda1.f$3 = obj2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lazyLayoutItemContentFactoryKt$$ExternalSyntheticLambda1);
        }
    }
}
