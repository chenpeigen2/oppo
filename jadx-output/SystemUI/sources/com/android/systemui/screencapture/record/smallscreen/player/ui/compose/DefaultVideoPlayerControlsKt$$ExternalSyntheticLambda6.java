package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ VideoPlayerControlsViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        VideoPlayerControlsViewModel videoPlayerControlsViewModel = this.f$0;
        Modifier modifier = this.f$1;
        long j = this.f$2;
        long j2 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        DefaultVideoPlayerControlsKt.m6605DefaultVideoPlayerControlseaDK9VM(videoPlayerControlsViewModel, modifier, j, j2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
