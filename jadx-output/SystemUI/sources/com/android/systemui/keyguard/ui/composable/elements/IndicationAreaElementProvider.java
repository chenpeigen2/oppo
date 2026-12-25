package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.keyguard.ui.binder.KeyguardIndicationAreaBinder;
import com.android.systemui.keyguard.ui.view.KeyguardIndicationArea;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardIndicationAreaViewModel;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.statusbar.KeyguardIndicationController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IndicationAreaElementProvider implements LockscreenElementProvider {
    private final Context context;
    private final Lazy elements$delegate;
    private final KeyguardIndicationAreaViewModel indicationAreaViewModel;
    private final KeyguardIndicationController indicationController;

    public static KeyguardIndicationArea $r8$lambda$IofYDp1w297keK7b0ZaRtQnaZ64(Function1 function1, IndicationAreaElementProvider indicationAreaElementProvider, Context context) {
        KeyguardIndicationArea keyguardIndicationArea = new KeyguardIndicationArea(context, null);
        keyguardIndicationArea.setFocusable(true);
        keyguardIndicationArea.setImportantForAccessibility(1);
        function1.invoke(KeyguardIndicationAreaBinder.bind(keyguardIndicationArea, indicationAreaElementProvider.indicationAreaViewModel, indicationAreaElementProvider.indicationController));
        return keyguardIndicationArea;
    }

    public IndicationAreaElementProvider(Context context, KeyguardIndicationAreaViewModel keyguardIndicationAreaViewModel, KeyguardIndicationController keyguardIndicationController) {
        this.context = context;
        this.indicationAreaViewModel = keyguardIndicationAreaViewModel;
        this.indicationController = keyguardIndicationController;
        IndicationAreaElementProvider$$ExternalSyntheticLambda0 indicationAreaElementProvider$$ExternalSyntheticLambda0 = new IndicationAreaElementProvider$$ExternalSyntheticLambda0();
        indicationAreaElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(indicationAreaElementProvider$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IndicationArea(androidx.compose.ui.Modifier r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.IndicationAreaElementProvider.IndicationArea(androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class IndicationAreaElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.INSTANCE.getIndicationArea();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public IndicationAreaElement() {
            this.context = IndicationAreaElementProvider.this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i) {
            Composer composerStartRestartGroup = composer.startRestartGroup(1886866770);
            int i2 = i & 1;
            if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1886866770, i, -1, "com.android.systemui.keyguard.ui.composable.elements.IndicationAreaElementProvider.IndicationAreaElement.LockscreenElement (IndicationAreaElementProvider.kt:57)");
                }
                IndicationAreaElementProvider.this.IndicationArea(null, composerStartRestartGroup, 0, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                IndicationAreaElementProvider$IndicationAreaElement$$ExternalSyntheticLambda0 indicationAreaElementProvider$IndicationAreaElement$$ExternalSyntheticLambda0 = new IndicationAreaElementProvider$IndicationAreaElement$$ExternalSyntheticLambda0();
                indicationAreaElementProvider$IndicationAreaElement$$ExternalSyntheticLambda0.f$0 = this;
                indicationAreaElementProvider$IndicationAreaElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                indicationAreaElementProvider$IndicationAreaElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(indicationAreaElementProvider$IndicationAreaElement$$ExternalSyntheticLambda0);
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
