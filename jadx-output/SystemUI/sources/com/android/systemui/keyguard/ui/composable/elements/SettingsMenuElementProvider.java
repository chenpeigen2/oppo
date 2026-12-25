package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.R;
import com.android.systemui.keyguard.ui.binder.KeyguardSettingsViewBinder;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSettingsMenuViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.statusbar.VibratorHelper;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SettingsMenuElementProvider implements LockscreenElementProvider {
    private final ActivityStarter activityStarter;
    private final Context context;
    private final Lazy elements$delegate;
    private final KeyguardTouchHandlingViewModel.Factory touchHandlingViewModelFactory;
    private final VibratorHelper vibratorHelper;
    private final KeyguardSettingsMenuViewModel viewModel;

    public static View $r8$lambda$QOgNPu6QqKOHdW2Hjs_MyhhpWD0(Function1 function1, SettingsMenuElementProvider settingsMenuElementProvider, Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.keyguard_settings_popup_menu, (ViewGroup) null);
        viewInflate.getClass();
        viewInflate.setVisibility(8);
        viewInflate.setAlpha(0.0f);
        function1.invoke(KeyguardSettingsViewBinder.INSTANCE.bind(viewInflate, settingsMenuElementProvider.viewModel, settingsMenuElementProvider.touchHandlingViewModelFactory, null, settingsMenuElementProvider.vibratorHelper, settingsMenuElementProvider.activityStarter));
        return viewInflate;
    }

    public SettingsMenuElementProvider(Context context, KeyguardSettingsMenuViewModel keyguardSettingsMenuViewModel, KeyguardTouchHandlingViewModel.Factory factory, VibratorHelper vibratorHelper, ActivityStarter activityStarter) {
        this.context = context;
        this.viewModel = keyguardSettingsMenuViewModel;
        this.touchHandlingViewModelFactory = factory;
        this.vibratorHelper = vibratorHelper;
        this.activityStarter = activityStarter;
        SettingsMenuElementProvider$$ExternalSyntheticLambda0 settingsMenuElementProvider$$ExternalSyntheticLambda0 = new SettingsMenuElementProvider$$ExternalSyntheticLambda0();
        settingsMenuElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(settingsMenuElementProvider$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void SettingsMenu(androidx.compose.ui.Modifier r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.SettingsMenuElementProvider.SettingsMenu(androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingsMenuElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.INSTANCE.getSettingsMenu();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public SettingsMenuElement() {
            this.context = SettingsMenuElementProvider.this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i) {
            Composer composerStartRestartGroup = composer.startRestartGroup(-675733091);
            int i2 = i & 1;
            if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-675733091, i, -1, "com.android.systemui.keyguard.ui.composable.elements.SettingsMenuElementProvider.SettingsMenuElement.LockscreenElement (SettingsMenuElementProvider.kt:64)");
                }
                SettingsMenuElementProvider.this.SettingsMenu(null, composerStartRestartGroup, 0, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                SettingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0 settingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0 = new SettingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0();
                settingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0.f$0 = this;
                settingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                settingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(settingsMenuElementProvider$SettingsMenuElement$$ExternalSyntheticLambda0);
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
