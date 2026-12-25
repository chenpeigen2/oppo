package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.smartspace.SmartspaceInteractionHandler;
import com.android.systemui.communal.ui.compose.section.CommunalPopupSection;
import com.android.systemui.communal.ui.compose.section.HubOnboardingSection;
import com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.keyguard.ui.composable.elements.IndicationAreaElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.LockIconElementProvider;
import com.android.systemui.keyguard.ui.composable.elements.LockscreenElements;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalContent {
    private final CommunalPopupSection communalPopupSection;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final SystemUIDialogFactory dialogFactory;
    private final HubOnboardingSection hubOnboardingSection;
    private final IndicationAreaElementProvider indicationAreaElement;
    private final SmartspaceInteractionHandler interactionHandler;
    private final LockIconElementProvider lockElement;
    private final LockscreenElements lockscreenElements;
    private final CommunalViewModel viewModel;
    private final CommunalAppWidgetSection widgetSection;

    /* JADX WARN: Removed duplicated region for block: B:23:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$bduH7yhy3pR7VgybyHAth16b1l8(com.android.systemui.communal.ui.compose.CommunalContent r21, boolean r22, com.android.compose.animation.scene.ContentScope r23, androidx.compose.runtime.Composer r24, int r25) {
        /*
            Method dump skipped, instructions count: 599
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalContent.$r8$lambda$bduH7yhy3pR7VgybyHAth16b1l8(com.android.systemui.communal.ui.compose.CommunalContent, boolean, com.android.compose.animation.scene.ContentScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public CommunalContent(CommunalViewModel communalViewModel, SmartspaceInteractionHandler smartspaceInteractionHandler, CommunalSettingsInteractor communalSettingsInteractor, SystemUIDialogFactory systemUIDialogFactory, LockIconElementProvider lockIconElementProvider, IndicationAreaElementProvider indicationAreaElementProvider, CommunalPopupSection communalPopupSection, CommunalAppWidgetSection communalAppWidgetSection, HubOnboardingSection hubOnboardingSection, LockscreenElements lockscreenElements) {
        this.viewModel = communalViewModel;
        this.interactionHandler = smartspaceInteractionHandler;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.dialogFactory = systemUIDialogFactory;
        this.lockElement = lockIconElementProvider;
        this.indicationAreaElement = indicationAreaElementProvider;
        this.communalPopupSection = communalPopupSection;
        this.widgetSection = communalAppWidgetSection;
        this.hubOnboardingSection = hubOnboardingSection;
        this.lockscreenElements = lockscreenElements;
    }

    public final void Content(ContentScope contentScope, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1994133520);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1994133520, i3, -1, "com.android.systemui.communal.ui.compose.CommunalContent.Content (CommunalContent.kt:78)");
            }
            boolean z = !this.communalSettingsInteractor.isV2FlagEnabled();
            CommunalViewModel communalViewModel = this.viewModel;
            CommunalContent$$ExternalSyntheticLambda0 communalContent$$ExternalSyntheticLambda0 = new CommunalContent$$ExternalSyntheticLambda0();
            communalContent$$ExternalSyntheticLambda0.f$0 = this;
            communalContent$$ExternalSyntheticLambda0.f$1 = z;
            communalContent$$ExternalSyntheticLambda0.f$2 = contentScope;
            VarHandle.storeStoreFence();
            CommunalTouchableSurfaceKt.CommunalTouchableSurface(communalViewModel, modifier2, ComposableLambdaKt.rememberComposableLambda(781207450, true, communalContent$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalContent$$ExternalSyntheticLambda1 communalContent$$ExternalSyntheticLambda1 = new CommunalContent$$ExternalSyntheticLambda1();
            communalContent$$ExternalSyntheticLambda1.f$0 = this;
            communalContent$$ExternalSyntheticLambda1.f$1 = contentScope;
            communalContent$$ExternalSyntheticLambda1.f$2 = modifier;
            communalContent$$ExternalSyntheticLambda1.f$3 = i;
            communalContent$$ExternalSyntheticLambda1.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalContent$$ExternalSyntheticLambda1);
        }
    }
}
