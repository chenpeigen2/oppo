package com.android.systemui.keyguard.ui.composable.elements;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ElementContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.keyguard.dagger.KeyguardStatusBarViewComponent;
import com.android.systemui.R;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewController;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import com.android.systemui.statusbar.systemstatusicons.ui.viewmodel.SystemStatusIconsViewModel;
import com.android.systemui.statusbar.ui.binder.KeyguardStatusBarViewBinder;
import com.android.systemui.statusbar.ui.viewmodel.KeyguardStatusBarViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBarElementProvider implements LockscreenElementProvider {
    private final BatteryViewModel.ShowPercentWhenChargingOrSetting.Factory batteryViewModelFactory;
    private final KeyguardStatusBarViewComponent.Factory componentFactory;
    private final Context context;
    private final Lazy elements$delegate;
    private final dagger.Lazy notificationPanelView;
    private final SystemStatusIconsViewModel.Factory systemStatusIconsViewModelFactory;
    private final KeyguardStatusBarViewModel.Factory viewModelFactory;

    public static void $r8$lambda$qb0fU_14jT9csqT_dNPopwpfmJU(StatusBarElementProvider statusBarElementProvider, KeyguardStatusBarView keyguardStatusBarView, KeyguardStatusBarViewModel keyguardStatusBarViewModel, KeyguardStatusBarViewController keyguardStatusBarViewController) throws Resources.NotFoundException {
        View viewFindViewById = ((NotificationPanelView) statusBarElementProvider.notificationPanelView.get()).findViewById(R.id.keyguard_header);
        if (viewFindViewById != null) {
            ((ViewGroup) viewFindViewById.getParent()).removeView(viewFindViewById);
        }
        KeyguardStatusBarViewBinder.bind(keyguardStatusBarView, keyguardStatusBarViewModel);
        keyguardStatusBarViewController.init();
    }

    public StatusBarElementProvider(Context context, KeyguardStatusBarViewComponent.Factory factory, dagger.Lazy lazy, KeyguardStatusBarViewModel.Factory factory2, BatteryViewModel.ShowPercentWhenChargingOrSetting.Factory factory3, SystemStatusIconsViewModel.Factory factory4) {
        this.context = context;
        this.componentFactory = factory;
        this.notificationPanelView = lazy;
        this.viewModelFactory = factory2;
        this.batteryViewModelFactory = factory3;
        this.systemStatusIconsViewModelFactory = factory4;
        StatusBarElementProvider$$ExternalSyntheticLambda0 statusBarElementProvider$$ExternalSyntheticLambda0 = new StatusBarElementProvider$$ExternalSyntheticLambda0(0);
        statusBarElementProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.elements$delegate = LazyKt__LazyJVMKt.lazy(statusBarElementProvider$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void StatusBar(com.android.systemui.statusbar.ui.viewmodel.KeyguardStatusBarViewModel.Factory r18, androidx.compose.ui.Modifier r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.elements.StatusBarElementProvider.StatusBar(com.android.systemui.statusbar.ui.viewmodel.KeyguardStatusBarViewModel$Factory, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementProvider
    public List<LockscreenElement> getElements() {
        return (List) this.elements$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class StatusBarElement implements LockscreenElement {
        private final Context context;
        private final ElementKey key = LockscreenElementKeys.INSTANCE.getStatusBar();
        private final BaseLockscreenElement.ElementSource source = BaseLockscreenElement.ElementSource.STANDARD;

        public StatusBarElement() {
            this.context = StatusBarElementProvider.this.context;
        }

        @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElement
        public void LockscreenElement(LockscreenScope<? extends ElementContentScope> lockscreenScope, Composer composer, int i) {
            Composer composerStartRestartGroup = composer.startRestartGroup(260860334);
            int i2 = i & 1;
            if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(260860334, i, -1, "com.android.systemui.keyguard.ui.composable.elements.StatusBarElementProvider.StatusBarElement.LockscreenElement (StatusBarElementProvider.kt:93)");
                }
                StatusBarElementProvider statusBarElementProvider = StatusBarElementProvider.this;
                statusBarElementProvider.StatusBar(statusBarElementProvider.viewModelFactory, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), composerStartRestartGroup, 48, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                StatusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0 statusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0 = new StatusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0();
                statusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0.f$0 = this;
                statusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0.f$1 = lockscreenScope;
                statusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0.f$2 = i;
                VarHandle.storeStoreFence();
                scopeUpdateScopeEndRestartGroup.updateScope(statusBarElementProvider$StatusBarElement$$ExternalSyntheticLambda0);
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
