package com.android.systemui.statusbar.quickactions.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.quickactions.av.ui.compose.AvControlsPopupKt;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPopupViewModel;
import com.android.systemui.statusbar.quickactions.media.ui.compose.MediaControlPopupKt;
import com.android.systemui.statusbar.quickactions.media.ui.viewmodel.MediaControlPopupViewModel;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel;
import com.android.systemui.statusbar.quickactions.screenrecord.ui.compose.LargeScreenStopRecordingPopupKt;
import com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel.LargeScreenStopRecordingPopupViewModel2;
import com.android.systemui.statusbar.quickactions.sharescreen.ui.compose.ShareScreenPrivacyIndicatorPopupKt;
import com.android.systemui.statusbar.quickactions.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorPopupViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class QuickActionsOverlayKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ StatusBarPopupViewModel f$0;
    public /* synthetic */ Modifier f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StatusBarPopupViewModel statusBarPopupViewModel = this.f$0;
        Modifier modifier = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1730140218, iIntValue, -1, "com.android.systemui.statusbar.quickactions.ui.compose.QuickActionsPanel.<anonymous> (QuickActionsOverlay.kt:164)");
            }
            if (statusBarPopupViewModel instanceof MediaControlPopupViewModel) {
                composer.startReplaceGroup(1295361306);
                MediaControlPopupKt.MediaControlPopup((MediaControlPopupViewModel) statusBarPopupViewModel, modifier, composer, 0, 0);
                composer.endReplaceGroup();
            } else if (statusBarPopupViewModel instanceof AvControlsPopupViewModel) {
                composer.startReplaceGroup(1295502232);
                AvControlsPopupKt.AvControlsChipPopup((AvControlsPopupViewModel) statusBarPopupViewModel, modifier, composer, 0, 0);
                composer.endReplaceGroup();
            } else if (statusBarPopupViewModel instanceof ShareScreenPrivacyIndicatorPopupViewModel) {
                composer.startReplaceGroup(1295662347);
                ShareScreenPrivacyIndicatorPopupKt.ShareScreenPrivacyIndicatorPopup((ShareScreenPrivacyIndicatorPopupViewModel) statusBarPopupViewModel, modifier, composer, 0, 0);
                composer.endReplaceGroup();
            } else {
                if (!(statusBarPopupViewModel instanceof LargeScreenStopRecordingPopupViewModel2)) {
                    composer.startReplaceGroup(-512383551);
                    composer.endReplaceGroup();
                    throw new IllegalStateException("Unsupported QuickActions ViewModel type: ".concat(statusBarPopupViewModel.getClass().getSimpleName()).toString());
                }
                composer.startReplaceGroup(1295832878);
                LargeScreenStopRecordingPopupKt.LargeScreenStopRecordingPopup((LargeScreenStopRecordingPopupViewModel2) statusBarPopupViewModel, modifier, composer, 0, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
