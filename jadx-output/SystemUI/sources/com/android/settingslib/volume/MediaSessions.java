package com.android.settingslib.volume;

import android.annotation.RequiresPermission;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AppId;
import android.media.MediaMetadata;
import android.media.MediaRouter2;
import android.media.RoutingSessionInfo;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.volume.VolumeDialogControllerImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaSessions {
    public static final Companion Companion = new Companion();
    private static final String TAG;
    private final Callbacks mCallbacks;
    private final Context mContext;
    private final H mHandler;
    private final HandlerExecutor mHandlerExecutor;
    public boolean mInit;
    private final MediaSessionManager mMgr;
    private final Map<MediaSession.Token, MediaControllerRecord> mRecords;
    private final MediaSessionManager.RemoteSessionCallback mRemoteSessionCallback;

    @RequiresPermission("android.permission.MEDIA_CONTENT_CONTROL")
    private final MediaSessionManager.OnActiveSessionsChangedListener mSessionsListener;

    @RequiresPermission("android.permission.MEDIA_CONTENT_CONTROL")
    private final MediaRouter2 mediaRouter2;
    private final Map<AppId, ProxyMediaRouter2Record> proxyRouters;
    private final KFunction systemSessionOverridesListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callbacks {
        void onRemoteRemoved(SessionId sessionId);

        void onRemoteUpdate(SessionId sessionId, String str, VolumeInfo volumeInfo);

        void onRemoteVolumeChanged(SessionId sessionId, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class H extends Handler {
        public H(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            MediaSessions mediaSessions = MediaSessions.this;
            if (i == 1) {
                mediaSessions.onActiveSessionsUpdatedH(mediaSessions.mMgr.getActiveSessions(null));
            } else if (i == 2) {
                MediaSessions.access$onRemoteVolumeChangedH(mediaSessions, (MediaSession.Token) message.obj, message.arg1);
            } else {
                if (i != 3) {
                    return;
                }
                MediaSessions.access$onUpdateRemoteSessionListH(mediaSessions, (MediaSession.Token) message.obj);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaControllerRecord extends MediaController.Callback {
        private final MediaController controller;
        private String name;
        public boolean sentRemote;

        public MediaControllerRecord(MediaController mediaController) {
            this.controller = mediaController;
        }

        public final String cb(String str) {
            return CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(str, " ", this.controller.getPackageName(), " ");
        }

        public final MediaController getController() {
            return this.controller;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getSentRemote() {
            return this.sentRemote;
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onAudioInfoChanged") + Util.playbackInfoToString(playbackInfo) + " sentRemote=" + this.sentRemote);
            }
            boolean z = playbackInfo != null && playbackInfo.getPlaybackType() == 2;
            if (!z && this.sentRemote) {
                ((VolumeDialogControllerImpl.MediaSessionsCallbacks) MediaSessions.this.mCallbacks).onRemoteRemoved(SessionId.Companion.from(this.controller.getSessionToken()));
                this.sentRemote = false;
            } else if (z) {
                MediaSessions mediaSessions = MediaSessions.this;
                MediaSession.Token sessionToken = this.controller.getSessionToken();
                String str = this.name;
                Companion companion = MediaSessions.Companion;
                mediaSessions.updateRemoteH(sessionToken, str, playbackInfo);
                this.sentRemote = true;
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onExtrasChanged") + bundle);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            if (D.BUG) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(cb("onMetadataChanged"), mediaMetadata == null ? null : mediaMetadata.getDescription().toString(), MediaSessions.TAG);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            if (D.BUG) {
                MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(cb("onPlaybackStateChanged"), Util.playbackStateToString(playbackState), MediaSessions.TAG);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onQueueChanged") + list);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onQueueTitleChanged") + ((Object) charSequence));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public final void onSessionDestroyed() {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onSessionDestroyed"));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onSessionEvent") + "event=" + str + " extras=" + bundle);
            }
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final void setSentRemote(boolean z) {
            this.sentRemote = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class ProxyMediaRouter2Record extends MediaRouter2.ControllerCallback {
        private final AppId mAppWithSystemSessionOverride;
        private final MediaRouter2 mProxyMr2;

        public ProxyMediaRouter2Record(MediaRouter2 mediaRouter2, AppId appId) {
            this.mProxyMr2 = mediaRouter2;
            this.mAppWithSystemSessionOverride = appId;
        }

        public final AppId getMAppWithSystemSessionOverride() {
            return this.mAppWithSystemSessionOverride;
        }

        public final MediaRouter2 getMProxyMr2() {
            return this.mProxyMr2;
        }

        public void onControllerUpdated(MediaRouter2.RoutingController routingController, boolean z) {
            MediaSessions mediaSessions = MediaSessions.this;
            AppId appId = this.mAppWithSystemSessionOverride;
            RoutingSessionInfo routingSessionInfo = this.mProxyMr2.getSystemController().getRoutingSessionInfo();
            Companion companion = MediaSessions.Companion;
            mediaSessions.updateRemoteH(appId, routingSessionInfo);
            ((VolumeDialogControllerImpl.MediaSessionsCallbacks) MediaSessions.this.mCallbacks).onRemoteVolumeChanged(SessionId.Companion.from(this.mAppWithSystemSessionOverride), z ? 1 : 0);
        }

        public final void register() {
            this.mProxyMr2.registerControllerCallback(MediaSessions.this.mHandlerExecutor, this);
        }

        public final void release() {
            this.mProxyMr2.unregisterControllerCallback(this);
        }
    }

    static {
        String strConcat = "vol.".concat("MediaSessions");
        if (strConcat.length() >= 23) {
            strConcat = strConcat.substring(0, 23);
        }
        TAG = strConcat;
    }

    public MediaSessions(Context context, Looper looper, Callbacks callbacks) {
        this.mContext = context;
        H h = new H(looper);
        this.mHandler = h;
        this.mHandlerExecutor = new HandlerExecutor(h);
        this.mMgr = (MediaSessionManager) context.getSystemService("media_session");
        this.mRecords = new HashMap();
        this.mCallbacks = callbacks;
        MediaSessions$$ExternalSyntheticLambda0 mediaSessions$$ExternalSyntheticLambda0 = new MediaSessions$$ExternalSyntheticLambda0();
        mediaSessions$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSessionsListener = mediaSessions$$ExternalSyntheticLambda0;
        this.mediaRouter2 = null;
        this.proxyRouters = new LinkedHashMap();
        this.systemSessionOverridesListener = new MediaSessions$systemSessionOverridesListener$1(1, this, MediaSessions.class, "onSystemSessionOverridesChanged", "onSystemSessionOverridesChanged(Ljava/util/Set;)V", 0);
        MediaSessions$mRemoteSessionCallback$1 mediaSessions$mRemoteSessionCallback$1 = new MediaSessions$mRemoteSessionCallback$1();
        mediaSessions$mRemoteSessionCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRemoteSessionCallback = mediaSessions$mRemoteSessionCallback$1;
    }

    public static final void access$onRemoteVolumeChangedH(MediaSessions mediaSessions, MediaSession.Token token, int i) {
        mediaSessions.getClass();
        MediaController mediaController = new MediaController(mediaSessions.mContext, token);
        if (D.BUG) {
            Log.d(TAG, "remoteVolumeChangedH " + mediaController.getPackageName() + " " + Util.audioManagerFlagsToString(i));
        }
        ((VolumeDialogControllerImpl.MediaSessionsCallbacks) mediaSessions.mCallbacks).onRemoteVolumeChanged(SessionId.Companion.from(mediaController.getSessionToken()), i);
    }

    public static final void access$onUpdateRemoteSessionListH(MediaSessions mediaSessions, MediaSession.Token token) {
        mediaSessions.getClass();
        if (D.BUG) {
            Fragment$5$$ExternalSyntheticOutline0.m("onUpdateRemoteSessionListH ", token != null ? new MediaController(mediaSessions.mContext, token).getPackageName() : null, TAG);
        }
        if (mediaSessions.mInit) {
            mediaSessions.mHandler.sendEmptyMessage(1);
        }
    }

    public final void dump(PrintWriter printWriter) {
        printWriter.println("MediaSessions state:");
        printWriter.print("  mInit: ");
        printWriter.println(this.mInit);
        printWriter.print("  mRecords.size: ");
        printWriter.println(this.mRecords.size());
        Iterator<T> it = this.mRecords.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            MediaController controller = ((MediaControllerRecord) it.next()).getController();
            printWriter.println("  Controller " + i + IssueRecordingState.TAG_TITLE_DELIMITER + controller.getPackageName());
            String strPlaybackStateToString = Util.playbackStateToString(controller.getPlaybackState());
            StringBuilder sb = new StringBuilder("    PlaybackState: ");
            sb.append(strPlaybackStateToString);
            printWriter.println(sb.toString());
            printWriter.println("    PlaybackInfo: " + Util.playbackInfoToString(controller.getPlaybackInfo()));
            MediaMetadata metadata = controller.getMetadata();
            if (metadata != null) {
                printWriter.println("  MediaMetadata.desc=" + metadata.getDescription());
            }
            printWriter.println("    RatingType: " + controller.getRatingType());
            printWriter.println("    Flags: " + controller.getFlags());
            printWriter.println("    Extras:");
            Bundle extras = controller.getExtras();
            if (extras == null) {
                printWriter.println("      <null>");
            } else {
                for (String str : extras.keySet()) {
                    printWriter.println("      " + str + "=" + extras.get(str));
                }
            }
            printWriter.println("    QueueTitle: " + ((Object) controller.getQueueTitle()));
            List<MediaSession.QueueItem> queue = controller.getQueue();
            List<MediaSession.QueueItem> list = queue;
            if (list != null && !list.isEmpty()) {
                printWriter.println("    Queue:");
                Iterator<MediaSession.QueueItem> it2 = queue.iterator();
                while (it2.hasNext()) {
                    printWriter.println("      " + it2.next());
                }
            }
            printWriter.println("    sessionActivity: " + controller.getSessionActivity());
        }
    }

    public final void init() {
        if (D.BUG) {
            Log.d(TAG, "init");
        }
        this.mMgr.addOnActiveSessionsChangedListener(this.mSessionsListener, null, this.mHandler);
        this.mInit = true;
        this.mHandler.sendEmptyMessage(1);
        this.mMgr.registerRemoteSessionCallback(this.mHandlerExecutor, this.mRemoteSessionCallback);
        MediaRouter2 mediaRouter2 = this.mediaRouter2;
        if (mediaRouter2 != null) {
            H h = this.mHandler;
            MediaSessions$$ExternalSyntheticLambda1 mediaSessions$$ExternalSyntheticLambda1 = new MediaSessions$$ExternalSyntheticLambda1();
            mediaSessions$$ExternalSyntheticLambda1.f$0 = this;
            mediaSessions$$ExternalSyntheticLambda1.f$1 = mediaRouter2;
            VarHandle.storeStoreFence();
            h.post(mediaSessions$$ExternalSyntheticLambda1);
            Executor executor = this.mHandlerExecutor;
            KFunction kFunction = this.systemSessionOverridesListener;
            MediaSessions$$ExternalSyntheticLambda2 mediaSessions$$ExternalSyntheticLambda2 = new MediaSessions$$ExternalSyntheticLambda2();
            mediaSessions$$ExternalSyntheticLambda2.f$0 = kFunction;
            VarHandle.storeStoreFence();
            mediaRouter2.registerSystemSessionOverridesListener(executor, mediaSessions$$ExternalSyntheticLambda2);
        }
    }

    public final void onActiveSessionsUpdatedH(List list) {
        String string;
        if (D.BUG) {
            ExifInterface$$ExternalSyntheticOutline1.m(list.size(), "onActiveSessionsUpdatedH n=", TAG);
        }
        HashSet hashSet = new HashSet(this.mRecords.keySet());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaController mediaController = (MediaController) it.next();
            MediaSession.Token sessionToken = mediaController.getSessionToken();
            MediaController.PlaybackInfo playbackInfo = mediaController.getPlaybackInfo();
            hashSet.remove(sessionToken);
            if (!this.mRecords.containsKey(sessionToken)) {
                MediaControllerRecord mediaControllerRecord = new MediaControllerRecord(mediaController);
                PackageManager packageManager = this.mContext.getPackageManager();
                String packageName = mediaController.getPackageName();
                try {
                    String string2 = Objects.toString(packageManager.getApplicationInfo(packageName, 0).loadLabel(packageManager), "");
                    int length = string2.length() - 1;
                    int i = 0;
                    boolean z = false;
                    while (i <= length) {
                        boolean z2 = Intrinsics.compare((int) string2.charAt(!z ? i : length), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z2) {
                            i++;
                        } else {
                            z = true;
                        }
                    }
                    string = string2.subSequence(i, length + 1).toString();
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (string.length() > 0) {
                    packageName = string;
                } else {
                    packageName.getClass();
                }
                mediaControllerRecord.setName(packageName);
                this.mRecords.put(sessionToken, mediaControllerRecord);
                mediaController.registerCallback(mediaControllerRecord, this.mHandler);
            }
            MediaControllerRecord mediaControllerRecord2 = this.mRecords.get(sessionToken);
            if (playbackInfo != null && playbackInfo.getPlaybackType() == 2) {
                mediaControllerRecord2.getClass();
                updateRemoteH(sessionToken, mediaControllerRecord2.getName(), playbackInfo);
                mediaControllerRecord2.setSentRemote(true);
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            MediaSession.Token token = (MediaSession.Token) it2.next();
            MediaControllerRecord mediaControllerRecord3 = this.mRecords.get(token);
            mediaControllerRecord3.getClass();
            MediaControllerRecord mediaControllerRecord4 = mediaControllerRecord3;
            mediaControllerRecord4.getController().unregisterCallback(mediaControllerRecord4);
            this.mRecords.remove(token);
            if (D.BUG) {
                Log.d(TAG, "Removing " + mediaControllerRecord4.getName() + " sentRemote=" + mediaControllerRecord4.getSentRemote());
            }
            if (mediaControllerRecord4.getSentRemote()) {
                ((VolumeDialogControllerImpl.MediaSessionsCallbacks) this.mCallbacks).onRemoteRemoved(SessionId.Companion.from(token));
                mediaControllerRecord4.setSentRemote(false);
            }
        }
    }

    public final void onSystemSessionOverridesChanged(Set set) {
        int i;
        Set setMinus;
        ArrayList arrayList = new ArrayList();
        synchronized (this.proxyRouters) {
            try {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : set) {
                    if (!this.proxyRouters.containsKey((AppId) obj)) {
                        arrayList2.add(obj);
                    }
                }
                int size = arrayList2.size();
                i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    AppId appId = (AppId) obj2;
                    ProxyMediaRouter2Record proxyMediaRouter2Record = new ProxyMediaRouter2Record(MediaRouter2.getInstance(this.mContext, appId.mPackageName, appId.mUserHandle), appId);
                    this.proxyRouters.put(appId, proxyMediaRouter2Record);
                    proxyMediaRouter2Record.register();
                    arrayList.add(proxyMediaRouter2Record);
                }
                setMinus = SetsKt___SetsKt.minus((Set) this.proxyRouters.keySet(), (Iterable) set);
                Iterator it = setMinus.iterator();
                while (it.hasNext()) {
                    ProxyMediaRouter2Record proxyMediaRouter2RecordRemove = this.proxyRouters.remove((AppId) it.next());
                    if (proxyMediaRouter2RecordRemove != null) {
                        proxyMediaRouter2RecordRemove.release();
                        if (D.BUG) {
                            Log.d(TAG, "Removing proxy record for " + proxyMediaRouter2RecordRemove.getMAppWithSystemSessionOverride());
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj3 = arrayList.get(i);
            i++;
            ProxyMediaRouter2Record proxyMediaRouter2Record2 = (ProxyMediaRouter2Record) obj3;
            updateRemoteH(proxyMediaRouter2Record2.getMAppWithSystemSessionOverride(), proxyMediaRouter2Record2.getMProxyMr2().getSystemController().getRoutingSessionInfo());
        }
        Iterator it2 = setMinus.iterator();
        while (it2.hasNext()) {
            ((VolumeDialogControllerImpl.MediaSessionsCallbacks) this.mCallbacks).onRemoteRemoved(SessionId.Companion.from((AppId) it2.next()));
        }
    }

    public final void setVolume(SessionId sessionId, int i) {
        ProxyMediaRouter2Record proxyMediaRouter2Record;
        if (sessionId instanceof SessionId.Media) {
            MediaSession.Token token = ((SessionId.Media) sessionId).getToken();
            MediaControllerRecord mediaControllerRecord = this.mRecords.get(token);
            if (mediaControllerRecord != null) {
                if (D.BUG) {
                    ExifInterface$$ExternalSyntheticOutline1.m(i, "Setting level to ", TAG);
                }
                mediaControllerRecord.getController().setVolumeTo(i, 0);
                return;
            } else {
                Log.w(TAG, "setVolume: No record found for token " + token);
                return;
            }
        }
        if (!(sessionId instanceof SessionId.Routing)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        AppId appWithSystemSessionOverride = ((SessionId.Routing) sessionId).getAppWithSystemSessionOverride();
        synchronized (this.proxyRouters) {
            proxyMediaRouter2Record = this.proxyRouters.get(appWithSystemSessionOverride);
        }
        if (proxyMediaRouter2Record != null) {
            if (D.BUG) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "Setting level to ", TAG);
            }
            proxyMediaRouter2Record.getMProxyMr2().getSystemController().setVolume(i);
        } else {
            Log.w(TAG, "setVolume: No routing session record found for " + appWithSystemSessionOverride);
        }
    }

    public final void updateRemoteH(AppId appId, RoutingSessionInfo routingSessionInfo) {
        ((VolumeDialogControllerImpl.MediaSessionsCallbacks) this.mCallbacks).onRemoteUpdate(SessionId.Companion.from(appId), String.valueOf(routingSessionInfo.getName()), VolumeInfo.Companion.from(routingSessionInfo));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public interface SessionId {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Media implements SessionId {
            private final MediaSession.Token token;

            public Media(MediaSession.Token token) {
                this.token = token;
            }

            public final MediaSession.Token component1() {
                return this.token;
            }

            public final Media copy(MediaSession.Token token) {
                return new Media(token);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Media) && Intrinsics.areEqual(this.token, ((Media) obj).token);
            }

            public final MediaSession.Token getToken() {
                return this.token;
            }

            public final int hashCode() {
                return this.token.hashCode();
            }

            public String toString() {
                return "Media(token=" + this.token + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Routing implements SessionId {
            private final AppId appWithSystemSessionOverride;

            public Routing(AppId appId) {
                this.appWithSystemSessionOverride = appId;
            }

            public final AppId component1() {
                return this.appWithSystemSessionOverride;
            }

            public final Routing copy(AppId appId) {
                return new Routing(appId);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Routing) && Intrinsics.areEqual(this.appWithSystemSessionOverride, ((Routing) obj).appWithSystemSessionOverride);
            }

            public final AppId getAppWithSystemSessionOverride() {
                return this.appWithSystemSessionOverride;
            }

            public final int hashCode() {
                return this.appWithSystemSessionOverride.hashCode();
            }

            public String toString() {
                return "Routing(appWithSystemSessionOverride=" + this.appWithSystemSessionOverride + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();

            public final Media from(MediaSession.Token token) {
                return new Media(token);
            }

            public final Routing from(AppId appId) {
                return new Routing(appId);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class VolumeInfo {
        public static final Companion Companion = new Companion();
        public final int currentVolume;
        public final int maxVolume;

        public VolumeInfo(int i, int i2) {
            this.currentVolume = i;
            this.maxVolume = i2;
        }

        public final VolumeInfo copy(int i, int i2) {
            return new VolumeInfo(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VolumeInfo)) {
                return false;
            }
            VolumeInfo volumeInfo = (VolumeInfo) obj;
            return this.currentVolume == volumeInfo.currentVolume && this.maxVolume == volumeInfo.maxVolume;
        }

        public final int getCurrentVolume() {
            return this.currentVolume;
        }

        public final int getMaxVolume() {
            return this.maxVolume;
        }

        public final int hashCode() {
            return Integer.hashCode(this.maxVolume) + (Integer.hashCode(this.currentVolume) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("VolumeInfo(currentVolume=", this.currentVolume, this.maxVolume, ", maxVolume=", ")");
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final VolumeInfo from(MediaController.PlaybackInfo playbackInfo) {
                return new VolumeInfo(playbackInfo.getCurrentVolume(), playbackInfo.getMaxVolume());
            }

            public final VolumeInfo from(RoutingSessionInfo routingSessionInfo) {
                return new VolumeInfo(routingSessionInfo.getVolume(), routingSessionInfo.getVolumeMax());
            }
        }
    }

    public final void updateRemoteH(MediaSession.Token token, String str, MediaController.PlaybackInfo playbackInfo) {
        ((VolumeDialogControllerImpl.MediaSessionsCallbacks) this.mCallbacks).onRemoteUpdate(SessionId.Companion.from(token), str, VolumeInfo.Companion.from(playbackInfo));
    }
}
