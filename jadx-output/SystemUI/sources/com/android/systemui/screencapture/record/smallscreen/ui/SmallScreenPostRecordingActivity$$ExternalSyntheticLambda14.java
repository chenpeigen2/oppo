package com.android.systemui.screencapture.record.smallscreen.ui;

import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.record.smallscreen.player.ui.compose.DefaultVideoPlayerControlsKt;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda14 implements Function3 {
    public /* synthetic */ VideoPlayerControlsViewModel f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        VideoPlayerControlsViewModel videoPlayerControlsViewModel = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        SmallScreenPostRecordingActivity.Companion companion = SmallScreenPostRecordingActivity.Companion;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1527988196, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.VideoPlayerControls.<anonymous> (SmallScreenPostRecordingActivity.kt:271)");
        }
        DefaultVideoPlayerControlsKt.m6605DefaultVideoPlayerControlseaDK9VM(videoPlayerControlsViewModel, Modifier.Companion, 0L, 0L, composer, 48, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
