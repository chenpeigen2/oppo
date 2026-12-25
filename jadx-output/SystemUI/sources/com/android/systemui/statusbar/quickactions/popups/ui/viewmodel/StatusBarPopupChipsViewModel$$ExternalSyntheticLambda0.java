package com.android.systemui.statusbar.quickactions.popups.ui.viewmodel;

import com.android.systemui.statusbar.quickactions.assistant.ui.viewmodel.AssistantIconViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsChipViewModel;
import com.android.systemui.statusbar.quickactions.media.ui.viewmodel.MediaControlChipViewModel;
import com.android.systemui.statusbar.quickactions.screenrecord.ui.viewmodel.LargeScreenRecordingChipViewModel;
import com.android.systemui.statusbar.quickactions.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((MediaControlChipViewModel.Factory) obj).create();
            case 1:
                return ((AvControlsChipViewModel.Factory) obj).create();
            case 2:
                return ((ShareScreenPrivacyIndicatorViewModel.Factory) obj).create();
            case 3:
                return ((AssistantIconViewModel.Factory) obj).create();
            default:
                return ((LargeScreenRecordingChipViewModel.Factory) obj).create();
        }
    }
}
