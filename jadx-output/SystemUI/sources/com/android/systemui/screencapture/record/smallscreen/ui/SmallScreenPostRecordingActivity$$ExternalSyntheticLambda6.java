package com.android.systemui.screencapture.record.smallscreen.ui;

import com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda6 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PostRecordingActionsViewModel f$0;

    public /* synthetic */ SmallScreenPostRecordingActivity$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        PostRecordingActionsViewModel postRecordingActionsViewModel = this.f$0;
        switch (i) {
            case 0:
                SmallScreenPostRecordingActivity.Companion companion = SmallScreenPostRecordingActivity.Companion;
                postRecordingActionsViewModel.edit();
                break;
            case 1:
                SmallScreenPostRecordingActivity.Companion companion2 = SmallScreenPostRecordingActivity.Companion;
                postRecordingActionsViewModel.share();
                break;
            default:
                SmallScreenPostRecordingActivity.Companion companion3 = SmallScreenPostRecordingActivity.Companion;
                postRecordingActionsViewModel.share();
                break;
        }
        return Unit.INSTANCE;
    }
}
