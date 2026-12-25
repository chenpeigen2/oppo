package com.android.systemui.screencapture.common.data.repository;

import android.media.projection.IAppContentProjectionCallback;
import android.media.projection.MediaProjectionAppContent;
import android.os.Bundle;
import android.os.RemoteCallback;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Result;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1$onServiceConnected$listener$1 implements RemoteCallback.OnResultListener {
    public /* synthetic */ ProducerScope $producerScope;
    public /* synthetic */ IAppContentProjectionCallback $projectionCallback;

    public final void onResult(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        MediaProjectionAppContent[] mediaProjectionAppContentArr = (MediaProjectionAppContent[]) bundle.getParcelableArray("extra_app_content", MediaProjectionAppContent.class);
        List list = mediaProjectionAppContentArr != null ? ArraysKt___ArraysKt.toList(mediaProjectionAppContentArr) : null;
        if (list == null) {
            return;
        }
        this.$producerScope.mo11133trySendJP2dKIU(new Result(Result.m10817constructorimpl(new RawAppContent(list, new WeakReference(this.$projectionCallback)))));
    }
}
