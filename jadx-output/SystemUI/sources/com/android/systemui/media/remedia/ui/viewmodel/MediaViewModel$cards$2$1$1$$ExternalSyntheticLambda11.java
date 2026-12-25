package com.android.systemui.media.remedia.ui.viewmodel;

import androidx.compose.ui.geometry.Offset;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$toMediaSessionModel$1;
import com.android.systemui.media.remedia.domain.model.MediaSessionModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda11 implements Function2 {
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ MediaSessionModel f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MediaViewModel mediaViewModel = this.f$0;
        MediaSessionModel mediaSessionModel = this.f$1;
        Offset offset = (Offset) obj;
        if (((Boolean) obj2).booleanValue()) {
            long j = offset.packedValue;
            MediaViewModel.Companion companion = MediaViewModel.Companion;
            if (Math.abs(Float.intBitsToFloat((int) (j >> 32))) >= Math.abs(Float.intBitsToFloat((int) (j & 4294967295L))) && !((MediaFalsingSystemImpl) mediaViewModel.falsingSystem).isFalseTouch(18)) {
                MediaInteractorImpl$toMediaSessionModel$1 mediaInteractorImpl$toMediaSessionModel$1 = (MediaInteractorImpl$toMediaSessionModel$1) mediaSessionModel;
                mediaViewModel.getMediaUiEventLogger().logSeek(mediaInteractorImpl$toMediaSessionModel$1.getUid(), mediaInteractorImpl$toMediaSessionModel$1.getPackageName(), mediaInteractorImpl$toMediaSessionModel$1.getKey());
                mediaViewModel.interactor.seek(mediaInteractorImpl$toMediaSessionModel$1.getKey(), MathKt.roundToLong(mediaViewModel.getSeekProgress() * mediaInteractorImpl$toMediaSessionModel$1.getDurationMs()));
            }
        }
        mediaViewModel.setScrubbing(false);
        return Unit.INSTANCE;
    }
}
