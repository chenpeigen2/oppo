package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.runtime.MutableState;
import com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel;
import com.android.systemui.screenrecord.shared.model.ScreenRecording;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SmallScreenPostRecordingActivity$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                PostRecordingActionsViewModel postRecordingActionsViewModel = (PostRecordingActionsViewModel) this.f$0;
                SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = (SmallScreenPostRecordingActivity) this.f$1;
                SmallScreenPostRecordingActivity.Companion companion = SmallScreenPostRecordingActivity.Companion;
                postRecordingActionsViewModel.m6615new();
                smallScreenPostRecordingActivity.finish();
                break;
            default:
                ScreenRecording screenRecording = (ScreenRecording) this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                if (!(screenRecording instanceof ScreenRecording.Saved)) {
                    SmallScreenPostRecordingActivity.Companion companion2 = SmallScreenPostRecordingActivity.Companion;
                    break;
                } else {
                    SmallScreenPostRecordingActivity.Companion companion3 = SmallScreenPostRecordingActivity.Companion;
                    mutableState.setValue(Boolean.TRUE);
                    break;
                }
        }
        return Unit.INSTANCE;
    }
}
