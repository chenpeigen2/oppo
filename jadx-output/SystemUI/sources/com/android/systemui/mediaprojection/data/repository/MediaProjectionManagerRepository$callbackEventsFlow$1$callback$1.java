package com.android.systemui.mediaprojection.data.repository;

import android.media.projection.MediaProjectionEvent;
import android.media.projection.MediaProjectionInfo;
import android.media.projection.MediaProjectionManager;
import android.view.ContentRecordingSession;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.mediaprojection.data.repository.MediaProjectionManagerRepository;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaProjectionManagerRepository$callbackEventsFlow$1$callback$1 extends MediaProjectionManager.Callback {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public final /* synthetic */ MediaProjectionManagerRepository this$0;

    public MediaProjectionManagerRepository$callbackEventsFlow$1$callback$1(MediaProjectionManagerRepository mediaProjectionManagerRepository, ProducerScope producerScope) {
        this.this$0 = mediaProjectionManagerRepository;
        this.$$this$conflatedCallbackFlow = producerScope;
    }

    public final void onMediaProjectionEvent(MediaProjectionEvent mediaProjectionEvent, MediaProjectionInfo mediaProjectionInfo, ContentRecordingSession contentRecordingSession) {
        LogBuffer logBuffer = this.this$0.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 = new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("MediaProjectionMngrRepo", logLevel, mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(mediaProjectionEvent.toString());
            logBuffer.commit(logMessageObtain);
        }
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, new MediaProjectionManagerRepository.CallbackEvent.OnMediaProjectionEvent(mediaProjectionEvent), "MediaProjectionMngrRepo", "updated state");
    }

    public final void onRecordingSessionSet(MediaProjectionInfo mediaProjectionInfo, ContentRecordingSession contentRecordingSession) {
        LogBuffer logBuffer = this.this$0.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 = new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("MediaProjectionMngrRepo", logLevel, mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(String.valueOf(contentRecordingSession));
            logBuffer.commit(logMessageObtain);
        }
        if (MediaProjectionManagerRepository.access$notFlowOplusSharingAndRecorder(this.this$0, mediaProjectionInfo)) {
            return;
        }
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, new MediaProjectionManagerRepository.CallbackEvent.OnRecordingSessionSet(mediaProjectionInfo, contentRecordingSession), "MediaProjectionMngrRepo", "updated state");
    }

    public final void onStart(MediaProjectionInfo mediaProjectionInfo) {
        LogBuffer logBuffer = this.this$0.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 = new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain("MediaProjectionMngrRepo", logLevel, mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0, null));
        }
        if (MediaProjectionManagerRepository.access$notFlowOplusSharingAndRecorder(this.this$0, mediaProjectionInfo)) {
            return;
        }
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, new MediaProjectionManagerRepository.CallbackEvent.OnStart(mediaProjectionInfo), "MediaProjectionMngrRepo", "updated state");
    }

    public final void onStop(MediaProjectionInfo mediaProjectionInfo) {
        LogBuffer logBuffer = this.this$0.logger;
        LogLevel logLevel = LogLevel.DEBUG;
        MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0 = new MediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            logBuffer.commit(logBuffer.obtain("MediaProjectionMngrRepo", logLevel, mediaProjectionManagerRepository$stopProjecting$2$$ExternalSyntheticLambda0, null));
        }
        if (MediaProjectionManagerRepository.access$notFlowOplusSharingAndRecorder(this.this$0, mediaProjectionInfo)) {
            return;
        }
        ChannelExt.INSTANCE.trySendWithFailureLogging(this.$$this$conflatedCallbackFlow, MediaProjectionManagerRepository.CallbackEvent.OnStop.INSTANCE, "MediaProjectionMngrRepo", "updated state");
    }
}
