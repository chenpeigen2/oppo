package com.android.systemui.media.remedia.data.repository;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaRepositoryImpl$setupControllerLocked$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MediaController f$0;
    public /* synthetic */ MediaRepositoryImpl f$1;
    public /* synthetic */ MediaMetadata f$2;
    public /* synthetic */ long f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaController mediaController = this.f$0;
        MediaRepositoryImpl mediaRepositoryImpl = this.f$1;
        MediaMetadata mediaMetadata = this.f$2;
        long j = this.f$3;
        PlaybackState playbackState = mediaController.getPlaybackState();
        return MediaDataModel.copy$default((MediaDataModel) obj, j, 0L, MediaRepositoryImpl.access$canShowSeekbar(mediaRepositoryImpl, playbackState, mediaMetadata), MediaRepositoryImpl.access$isSeekAvailable(mediaRepositoryImpl, playbackState), 133791743);
    }
}
