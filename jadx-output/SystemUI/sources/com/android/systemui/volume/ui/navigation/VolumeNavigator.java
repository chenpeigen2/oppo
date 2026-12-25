package com.android.systemui.volume.ui.navigation;

import android.content.Intent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.systemui.volume.VolumePanelDialogManager;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.domain.model.VolumePanelRoute;
import com.android.systemui.volume.panel.domain.interactor.VolumePanelGlobalStateInteractor;
import com.android.systemui.volume.panel.ui.composable.VolumePanelRootKt;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VolumeNavigator {
    private final ActivityStarter activityStarter;
    private final CoroutineScope applicationScope;
    private final SystemUIDialogFactory dialogFactory;
    private final ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor;
    private final CoroutineContext mainContext;
    private final UiEventLogger uiEventLogger;
    private final VolumePanelViewModel.Factory viewModelFactory;
    private final VolumePanelDialogManager volumePanelDialogManager;
    private final VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor;

    public static Unit $r8$lambda$m8axR85ofpryufu82y3BMHmsCuU(VolumeNavigator volumeNavigator, SystemUIDialog systemUIDialog, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(746853774, i, -1, "com.android.systemui.volume.ui.navigation.VolumeNavigator.createNewVolumePanelDialog.<anonymous> (VolumeNavigator.kt:109)");
        }
        boolean zChangedInstance = composer.changedInstance(systemUIDialog) | composer.changedInstance(volumeNavigator);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new VolumeNavigator$createNewVolumePanelDialog$1$1$1(systemUIDialog, volumeNavigator, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        EffectsKt.LaunchedEffect(systemUIDialog, (Function2) objRememberedValue, composer, i & 14);
        Object objRememberedValue2 = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue2);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
        boolean zChanged = composer.changed(coroutineScope);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged || objRememberedValue3 == companion.getEmpty()) {
            objRememberedValue3 = volumeNavigator.viewModelFactory.create(coroutineScope);
            composer.updateRememberedValue(objRememberedValue3);
        }
        volumeNavigator.expandedAudioTileDetailsFeatureInteractor.getClass();
        VolumePanelRootKt.VolumePanelRoot((VolumePanelViewModel) objRememberedValue3, false, SysuiTestTagKt.sysUiResTagContainer(Modifier.Companion), composer, 384, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public VolumeNavigator(CoroutineScope coroutineScope, CoroutineContext coroutineContext, VolumePanelDialogManager volumePanelDialogManager, ActivityStarter activityStarter, VolumePanelViewModel.Factory factory, SystemUIDialogFactory systemUIDialogFactory, UiEventLogger uiEventLogger, VolumePanelGlobalStateInteractor volumePanelGlobalStateInteractor, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.applicationScope = coroutineScope;
        this.mainContext = coroutineContext;
        this.volumePanelDialogManager = volumePanelDialogManager;
        this.activityStarter = activityStarter;
        this.viewModelFactory = factory;
        this.dialogFactory = systemUIDialogFactory;
        this.uiEventLogger = uiEventLogger;
        this.volumePanelGlobalStateInteractor = volumePanelGlobalStateInteractor;
        this.expandedAudioTileDetailsFeatureInteractor = expandedAudioTileDetailsFeatureInteractor;
    }

    public static final ComponentSystemUIDialog access$createNewVolumePanelDialog(VolumeNavigator volumeNavigator) {
        SystemUIDialogFactory systemUIDialogFactory = volumeNavigator.dialogFactory;
        VolumeNavigator$$ExternalSyntheticLambda0 volumeNavigator$$ExternalSyntheticLambda0 = new VolumeNavigator$$ExternalSyntheticLambda0();
        volumeNavigator$$ExternalSyntheticLambda0.f$0 = volumeNavigator;
        VarHandle.storeStoreFence();
        return SystemUIDialogFactoryExtKt.m6781createBottomSheetHpu9SfQ$default(systemUIDialogFactory, null, ComposableLambdaKt.composableLambdaInstance(746853774, true, volumeNavigator$$ExternalSyntheticLambda0), false, Dp.m4514constructorimpl(800.0f), 7);
    }

    public final void openVolumePanel(VolumePanelRoute volumePanelRoute) {
        int iOrdinal = volumePanelRoute.ordinal();
        if (iOrdinal == 0) {
            this.volumePanelGlobalStateInteractor.setVisible(true);
            return;
        }
        if (iOrdinal == 1) {
            this.activityStarter.startActivity(new Intent("android.settings.panel.action.VOLUME"), true);
        } else if (iOrdinal == 2) {
            this.volumePanelDialogManager.create(true, null);
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    public final void start() {
        StateFlow globalState = this.volumePanelGlobalStateInteractor.getGlobalState();
        VolumeNavigator$start$$inlined$map$1 volumeNavigator$start$$inlined$map$1 = new VolumeNavigator$start$$inlined$map$1();
        volumeNavigator$start$$inlined$map$1.$this_unsafeTransform$inlined = globalState;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.transformLatest(FlowKt.distinctUntilChanged(volumeNavigator$start$$inlined$map$1), new VolumeNavigator$start$$inlined$flatMapLatest$1(this, null)), this.applicationScope);
    }
}
