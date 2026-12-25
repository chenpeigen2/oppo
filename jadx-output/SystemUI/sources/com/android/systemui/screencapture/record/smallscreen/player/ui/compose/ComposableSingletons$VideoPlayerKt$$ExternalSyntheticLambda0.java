package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$VideoPlayerKt$$ExternalSyntheticLambda0 implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws Resources.NotFoundException {
        BoxScope boxScope = (BoxScope) obj;
        VideoPlayerControlsViewModel videoPlayerControlsViewModel = (VideoPlayerControlsViewModel) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1337071111, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.player.ui.compose.ComposableSingletons$VideoPlayerKt.lambda$1337071111.<anonymous> (VideoPlayer.kt:44)");
        }
        DefaultVideoPlayerControlsKt.m6605DefaultVideoPlayerControlseaDK9VM(videoPlayerControlsViewModel, boxScope.align(Modifier.Companion, Alignment.Companion.getBottomCenter()), 0L, 0L, composer, (iIntValue >> 3) & 14, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
