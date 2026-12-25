package com.android.systemui.media.controls.domain.pipeline;

import android.app.AlarmManager;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.Dependency;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.pipeline.OplusMediaDataManagerEx;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.util.MediaControllerFactory;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.util.AlarmTimeout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.oplus.systemui.media.controls.pipeline.OplusMediaDataManagerExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaTimeoutListener implements MediaDataManager.Listener {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MediaTimeoutListener";
    private final AlarmManager alarmManager;
    private final Executor bgExecutor;
    public boolean isScreenOn;
    private final MediaTimeoutLogger logger;
    private final DelayableExecutor mainExecutor;
    private final Handler mainHandler;
    private final MediaControllerFactory mediaControllerFactory;
    private final OplusMediaDataManagerEx mediaManagerEx;
    public Function1 sessionCallback;
    public Function2 stateCallback;
    private final SystemClock systemClock;
    public Function2 timeoutCallback;
    private final Executor uiExecutor;
    private final WakefulnessLifecycle.Observer wakefulnessObserver;
    private final Map<String, PlaybackStateListener> mediaListeners = new LinkedHashMap();
    public final boolean mediaTimeoutNeedAlarm = true;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PlaybackStateListener extends MediaController.Callback {
        private Runnable cancellation;
        public boolean destroyed;
        public long expiration = Long.MAX_VALUE;
        private String key;
        private PlaybackState lastState;
        private MediaController mediaController;
        private Boolean resumption;
        private MediaSession.Token sessionToken;
        private AlarmTimeout timeTicker;
        public boolean timedOut;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$2, reason: invalid class name */
        public final class AnonymousClass2 implements Runnable {
            public /* synthetic */ Object $data;
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ PlaybackStateListener this$0;

            public /* synthetic */ AnonymousClass2(int i) {
                this.$r8$classId = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0.setMediaData((MediaData) this.$data);
                        break;
                    default:
                        PlaybackStateListener playbackStateListener = this.this$0;
                        playbackStateListener.processState((PlaybackState) this.$data, true, playbackStateListener.getResumption());
                        break;
                }
            }
        }

        public PlaybackStateListener(String str, MediaData mediaData) {
            this.key = str;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "MediaTimeoutListener-->".concat("init for " + this.key + " this=" + this));
            }
            Executor executor = MediaTimeoutListener.this.bgExecutor;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
            anonymousClass2.this$0 = this;
            anonymousClass2.$data = mediaData;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass2);
        }

        public final void destroy(String str) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                String str2 = this.key;
                StringBuilder sb = new StringBuilder("destroy for ");
                sb.append(str2);
                sb.append(" this=");
                sb.append(this);
                sb.append(" reason=");
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "MediaTimeoutListener-->", "SystemUi--Notification", sb);
            }
            Executor executor = MediaTimeoutListener.this.bgExecutor;
            MediaTimeoutListener$PlaybackStateListener$destroy$2 mediaTimeoutListener$PlaybackStateListener$destroy$2 = new MediaTimeoutListener$PlaybackStateListener$destroy$2(0);
            mediaTimeoutListener$PlaybackStateListener$destroy$2.this$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(mediaTimeoutListener$PlaybackStateListener$destroy$2);
            Runnable runnable = this.cancellation;
            if (runnable != null) {
                runnable.run();
            }
            AlarmTimeout alarmTimeout = this.timeTicker;
            if (alarmTimeout != null) {
                alarmTimeout.cancel();
            }
            this.timeTicker = null;
            this.destroyed = true;
        }

        public final void doTimeout() {
            if (isPlaying$1()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "MediaTimeoutListener-->".concat("doTimeout ignored: media is playing, key=" + this.key + ", this=" + this));
                }
                String str = this.key;
                expireMediaTimeout(str, "doTimeout ignored: media is playing, key=" + str + ", this=" + this);
                return;
            }
            this.timeTicker = null;
            this.cancellation = null;
            MediaTimeoutListener.this.logger.logTimeout(this.key);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "MediaTimeoutListener-->".concat("execute timeout for " + this.key + " lastState=" + this.lastState + ", this=" + this));
            }
            this.timedOut = true;
            this.expiration = Long.MAX_VALUE;
            MediaTimeoutListener.this.getTimeoutCallback().invoke(this.key, Boolean.valueOf(this.timedOut));
        }

        public final void expireMediaTimeout(String str, String str2) {
            Runnable runnable = this.cancellation;
            if (runnable != null) {
                MediaTimeoutListener.this.logger.logTimeoutCancelled(str, str2);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("timeout cancelled for ", str, ", reason: ", str2, "MediaTimeoutListener-->"));
                }
                runnable.run();
            }
            AlarmTimeout alarmTimeout = this.timeTicker;
            if (alarmTimeout != null) {
                alarmTimeout.cancel();
            }
            this.timeTicker = null;
            this.expiration = Long.MAX_VALUE;
            this.cancellation = null;
        }

        public final Runnable getCancellation() {
            return this.cancellation;
        }

        public final boolean getDestroyed() {
            return this.destroyed;
        }

        public final long getExpiration() {
            return this.expiration;
        }

        public final String getKey() {
            return this.key;
        }

        public final PlaybackState getLastState() {
            return this.lastState;
        }

        public final Boolean getResumption() {
            return this.resumption;
        }

        public final MediaSession.Token getSessionToken() {
            return this.sessionToken;
        }

        public final AlarmTimeout getTimeTicker() {
            return this.timeTicker;
        }

        public final boolean getTimedOut() {
            return this.timedOut;
        }

        public final boolean isPlaying$1() {
            PlaybackState playbackState = this.lastState;
            if (playbackState != null) {
                return NotificationMediaManager.isPlayingState(playbackState.getState());
            }
            return false;
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            Executor executor = MediaTimeoutListener.this.bgExecutor;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
            anonymousClass2.this$0 = this;
            anonymousClass2.$data = playbackState;
            VarHandle.storeStoreFence();
            executor.execute(anonymousClass2);
        }

        @Override // android.media.session.MediaController.Callback
        public final void onSessionDestroyed() {
            MediaTimeoutListener.this.logger.logSessionDestroyed(this.key);
            boolean zAreEqual = Intrinsics.areEqual(this.resumption, Boolean.TRUE);
            MediaTimeoutListener mediaTimeoutListener = MediaTimeoutListener.this;
            int i = 1;
            if (zAreEqual) {
                Executor executor = mediaTimeoutListener.bgExecutor;
                MediaTimeoutListener$PlaybackStateListener$destroy$2 mediaTimeoutListener$PlaybackStateListener$destroy$2 = new MediaTimeoutListener$PlaybackStateListener$destroy$2(i);
                mediaTimeoutListener$PlaybackStateListener$destroy$2.this$0 = this;
                VarHandle.storeStoreFence();
                executor.execute(mediaTimeoutListener$PlaybackStateListener$destroy$2);
                return;
            }
            DelayableExecutor delayableExecutor = mediaTimeoutListener.mainExecutor;
            MediaTimeoutListener mediaTimeoutListener2 = MediaTimeoutListener.this;
            MediaTimeoutListener$PlaybackStateListener$processState$6 mediaTimeoutListener$PlaybackStateListener$processState$6 = new MediaTimeoutListener$PlaybackStateListener$processState$6(i);
            mediaTimeoutListener$PlaybackStateListener$processState$6.this$1 = mediaTimeoutListener2;
            mediaTimeoutListener$PlaybackStateListener$processState$6.this$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(mediaTimeoutListener$PlaybackStateListener$processState$6);
            destroy("onSessionDestroyed");
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void processState(android.media.session.PlaybackState r13, boolean r14, java.lang.Boolean r15) {
            /*
                Method dump skipped, instructions count: 593
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener.PlaybackStateListener.processState(android.media.session.PlaybackState, boolean, java.lang.Boolean):void");
        }

        public final void setDestroyed(boolean z) {
            this.destroyed = z;
        }

        public final void setExpiration(long j) {
            this.expiration = j;
        }

        public final void setKey(String str) {
            this.key = str;
        }

        public final void setLastState(PlaybackState playbackState) {
            this.lastState = playbackState;
        }

        public final void setMediaData(MediaData mediaData) {
            this.sessionToken = mediaData.getToken();
            this.destroyed = false;
            MediaController mediaController = this.mediaController;
            if (mediaController != null) {
                mediaController.unregisterCallback(this);
            }
            MediaController mediaControllerCreate = mediaData.getToken() != null ? MediaTimeoutListener.this.mediaControllerFactory.create(mediaData.getToken()) : null;
            this.mediaController = mediaControllerCreate;
            if (mediaControllerCreate != null) {
                mediaControllerCreate.registerCallback(this);
            }
            MediaController mediaController2 = this.mediaController;
            processState(mediaController2 != null ? mediaController2.getPlaybackState() : null, false, Boolean.valueOf(mediaData.getResumption()));
        }

        public final void setResumption(Boolean bool) {
            this.resumption = bool;
        }

        public final void setSessionToken(MediaSession.Token token) {
            this.sessionToken = token;
        }

        public final void setTimedOut(boolean z) {
            this.timedOut = z;
        }
    }

    public MediaTimeoutListener(MediaControllerFactory mediaControllerFactory, Executor executor, Executor executor2, DelayableExecutor delayableExecutor, MediaTimeoutLogger mediaTimeoutLogger, SysuiStatusBarStateController sysuiStatusBarStateController, SystemClock systemClock, Handler handler, AlarmManager alarmManager, OplusMediaDataManagerEx oplusMediaDataManagerEx) {
        this.mediaControllerFactory = mediaControllerFactory;
        this.bgExecutor = executor;
        this.uiExecutor = executor2;
        this.mainExecutor = delayableExecutor;
        this.logger = mediaTimeoutLogger;
        this.systemClock = systemClock;
        this.mainHandler = handler;
        this.alarmManager = alarmManager;
        this.mediaManagerEx = oplusMediaDataManagerEx;
        MediaTimeoutListener$wakefulnessObserver$1 mediaTimeoutListener$wakefulnessObserver$1 = new MediaTimeoutListener$wakefulnessObserver$1();
        mediaTimeoutListener$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = mediaTimeoutListener$wakefulnessObserver$1;
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).addObserver(mediaTimeoutListener$wakefulnessObserver$1);
    }

    public final Function1 getSessionCallback() {
        Function1 function1 = this.sessionCallback;
        if (function1 != null) {
            return function1;
        }
        return null;
    }

    public final Function2 getStateCallback() {
        Function2 function2 = this.stateCallback;
        if (function2 != null) {
            return function2;
        }
        return null;
    }

    public final Function2 getTimeoutCallback() {
        Function2 function2 = this.timeoutCallback;
        if (function2 != null) {
            return function2;
        }
        return null;
    }

    public final boolean isTimedOut(String str) {
        PlaybackStateListener playbackStateListener = this.mediaListeners.get(str);
        if (playbackStateListener != null) {
            return playbackStateListener.getTimedOut();
        }
        return false;
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public /* bridge */ /* synthetic */ void onCurrentActiveMediaChanged(String str, MediaData mediaData) {
        super.onCurrentActiveMediaChanged(str, mediaData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataLoaded(String str, String str2, MediaData mediaData, boolean z) {
        PlaybackStateListener playbackStateListener;
        OplusMediaDataManagerEx oplusMediaDataManagerEx = this.mediaManagerEx;
        oplusMediaDataManagerEx.getClass();
        PlaybackStateListener playbackStateListenerRemove = null;
        char c = 1;
        Object[] objArr = 0;
        if (!(oplusMediaDataManagerEx instanceof OplusMediaDataManagerExImpl)) {
            PlaybackStateListener playbackStateListener2 = this.mediaListeners.get(str);
            if (playbackStateListener2 != null) {
                if (!playbackStateListener2.getDestroyed()) {
                    return;
                }
                this.logger.logReuseListener(str);
                playbackStateListenerRemove = playbackStateListener2;
            }
            if (str2 != null && !Intrinsics.areEqual(str, str2)) {
                playbackStateListenerRemove = this.mediaListeners.remove(str2);
                this.logger.logMigrateListener(str2, str, playbackStateListenerRemove != null);
            }
            PlaybackStateListener playbackStateListener3 = playbackStateListenerRemove;
            if (playbackStateListener3 == null) {
                this.mediaListeners.put(str, new PlaybackStateListener(str, mediaData));
                return;
            }
            Executor executor = this.bgExecutor;
            MediaTimeoutListener$onMediaDataLoaded$2$1 mediaTimeoutListener$onMediaDataLoaded$2$1 = new MediaTimeoutListener$onMediaDataLoaded$2$1(objArr == true ? 1 : 0);
            mediaTimeoutListener$onMediaDataLoaded$2$1.$it = playbackStateListener3;
            mediaTimeoutListener$onMediaDataLoaded$2$1.this$0 = this;
            mediaTimeoutListener$onMediaDataLoaded$2$1.$key = str;
            mediaTimeoutListener$onMediaDataLoaded$2$1.$data = mediaData;
            VarHandle.storeStoreFence();
            executor.execute(mediaTimeoutListener$onMediaDataLoaded$2$1);
            return;
        }
        if (str2 != null && !Intrinsics.areEqual(str, str2)) {
            playbackStateListenerRemove = this.mediaListeners.remove(str2);
            this.logger.logMigrateListener(str2, str, playbackStateListenerRemove != null);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("MediaTimeoutListener-->", "SystemUi--Notification", ExifInterface$$ExternalSyntheticOutline1.m("migrate from ", str2, " to ", str, ", had listener? "), playbackStateListenerRemove != null);
            }
        }
        if (playbackStateListenerRemove == null && (playbackStateListener = this.mediaListeners.get(str)) != null) {
            if (!playbackStateListener.getDestroyed() && playbackStateListener.getSessionToken() != null) {
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("reuse listener: ", str, "MediaTimeoutListener-->", "SystemUi--Notification");
            }
            this.logger.logReuseListener(str);
            playbackStateListenerRemove = playbackStateListener;
        }
        PlaybackStateListener playbackStateListener4 = playbackStateListenerRemove;
        if (playbackStateListener4 == null) {
            this.mediaListeners.put(str, new PlaybackStateListener(str, mediaData));
            return;
        }
        playbackStateListener4.setKey(str);
        this.mediaListeners.put(str, playbackStateListener4);
        Executor executor2 = this.bgExecutor;
        MediaTimeoutListener$onMediaDataLoaded$2$1 mediaTimeoutListener$onMediaDataLoaded$2$12 = new MediaTimeoutListener$onMediaDataLoaded$2$1(c == true ? 1 : 0);
        mediaTimeoutListener$onMediaDataLoaded$2$12.$it = playbackStateListener4;
        mediaTimeoutListener$onMediaDataLoaded$2$12.this$0 = this;
        mediaTimeoutListener$onMediaDataLoaded$2$12.$key = str;
        mediaTimeoutListener$onMediaDataLoaded$2$12.$data = mediaData;
        VarHandle.storeStoreFence();
        executor2.execute(mediaTimeoutListener$onMediaDataLoaded$2$12);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener, com.android.systemui.media.controls.domain.pipeline.MediaDataProcessor.Listener
    public void onMediaDataRemoved(String str, boolean z) {
        PlaybackStateListener playbackStateListenerRemove = this.mediaListeners.remove(str);
        if (playbackStateListenerRemove != null) {
            playbackStateListenerRemove.destroy("onMediaDataRemoved");
        }
    }

    public final void setSessionCallback(Function1 function1) {
        this.sessionCallback = function1;
    }

    public final void setStateCallback(Function2 function2) {
        this.stateCallback = function2;
    }

    public final void setTimeoutCallback(Function2 function2) {
        this.timeoutCallback = function2;
    }
}
