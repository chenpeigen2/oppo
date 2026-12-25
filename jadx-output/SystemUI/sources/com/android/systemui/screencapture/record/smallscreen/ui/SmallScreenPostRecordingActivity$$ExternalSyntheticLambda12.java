package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda12 implements Function4 {
    public /* synthetic */ SmallScreenPostRecordingActivity f$0;
    public /* synthetic */ MutableState f$1;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = this.f$0;
        MutableState mutableState = this.f$1;
        BoxScope boxScope = (BoxScope) obj;
        VideoPlayerControlsViewModel videoPlayerControlsViewModel = (VideoPlayerControlsViewModel) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        SmallScreenPostRecordingActivity.Companion companion = SmallScreenPostRecordingActivity.Companion;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1591015185, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SmallScreenPostRecordingActivity.kt:185)");
        }
        smallScreenPostRecordingActivity.VideoPlayerControls(videoPlayerControlsViewModel, boxScope.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), ((Boolean) mutableState.getValue()).booleanValue(), composer, (iIntValue >> 3) & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
