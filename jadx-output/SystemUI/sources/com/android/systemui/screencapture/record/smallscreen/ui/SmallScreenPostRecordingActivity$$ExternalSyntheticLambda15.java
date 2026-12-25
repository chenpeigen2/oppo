package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda15 implements Function2 {
    public /* synthetic */ SmallScreenPostRecordingActivity f$0;
    public /* synthetic */ VideoPlayerControlsViewModel f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = this.f$0;
        VideoPlayerControlsViewModel videoPlayerControlsViewModel = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        int i = this.f$4;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        SmallScreenPostRecordingActivity.Companion companion = SmallScreenPostRecordingActivity.Companion;
        smallScreenPostRecordingActivity.VideoPlayerControls(videoPlayerControlsViewModel, modifier, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
