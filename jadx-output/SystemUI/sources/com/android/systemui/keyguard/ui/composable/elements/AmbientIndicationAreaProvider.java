package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AmbientIndicationAreaProvider implements LockscreenElementProvider {
    private final Context context;
    private final Lazy elements$delegate;

    public AmbientIndicationAreaProvider(Context context) {
        this.context = context;
        AmbientIndicationAreaProvider$$ExternalSyntheticLambda0 ambientIndicationAreaProvider$$ExternalSyntheticLambda0 = new AmbientIndicationAreaProvider$$ExternalSyntheticLambda0();
        ambientIndicationAreaProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(ambientIndicationAreaProvider$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AmbientIndicationAreaElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.INSTANCE.getAmbientIndicationArea();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public AmbientIndicationAreaElement(AmbientIndicationAreaProvider ambientIndicationAreaProvider) {
            this.context = ambientIndicationAreaProvider.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i) {
            Composer composerStartRestartGroup = composer.startRestartGroup(-1913660900);
            int i2 = i & 1;
            if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1913660900, i, -1, "com.android.systemui.keyguard.ui.composable.elements.AmbientIndicationAreaProvider.AmbientIndicationAreaElement.LockscreenElement (AmbientIndicationAreaProvider.kt:43)");
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                AmbientIndicationAreaProvider$AmbientIndicationAreaElement$$ExternalSyntheticLambda0 ambientIndicationAreaProvider$AmbientIndicationAreaElement$$ExternalSyntheticLambda0 = new AmbientIndicationAreaProvider$AmbientIndicationAreaElement$$ExternalSyntheticLambda0();
                ambientIndicationAreaProvider$AmbientIndicationAreaElement$$ExternalSyntheticLambda0.f$0 = this;
                ambientIndicationAreaProvider$AmbientIndicationAreaElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                ambientIndicationAreaProvider$AmbientIndicationAreaElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(ambientIndicationAreaProvider$AmbientIndicationAreaElement$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public Context getContext() {
            return this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public BaseLockscreenElement.ElementSource getSource() {
            return this.source;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement
        public ElementKey getKey() {
            return this.key;
        }
    }
}
