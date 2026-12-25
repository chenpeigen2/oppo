package androidx.media3.session.legacy;

import android.app.PendingIntent;
import android.content.Context;
import android.media.MediaMetadata;
import android.media.Rating;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.ArrayMap;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.LegacyConversions;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplLegacy;
import androidx.media3.session.SessionCommand;
import androidx.media3.session.legacy.IMediaControllerCallback;
import androidx.media3.session.legacy.IMediaSession;
import androidx.media3.session.legacy.MediaSessionCompat;
import androidx.versionedparcelable.ParcelUtils;
import com.google.common.base.Preconditions;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MediaControllerCompat {
    public final MediaControllerImplApi29 impl;
    public final Set registeredCallbacks = Collections.synchronizedSet(new HashSet());
    public final MediaSessionCompat.Token token;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Callback implements IBinder.DeathRecipient {
        public MediaControllerCallback callbackFwk;
        public MessageHandler handler;
        public IMediaControllerCallback iControllerCallback;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        class CallbackStub extends IMediaControllerCallback.Stub {
            private final WeakReference<Callback> callback;

            public CallbackStub(Callback callback) {
                this.callback = new WeakReference<>(callback);
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void onCaptioningEnabledChanged(boolean z) {
                Callback callback = this.callback.get();
                if (callback != null) {
                    callback.postToHandler(11, Boolean.valueOf(z));
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
                Callback callback = this.callback.get();
                if (callback != null) {
                    callback.postToHandler(2, playbackStateCompat);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void onRepeatModeChanged(int i) {
                Callback callback = this.callback.get();
                if (callback != null) {
                    callback.postToHandler(9, Integer.valueOf(i));
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void onSessionReady() {
                Callback callback = this.callback.get();
                if (callback != null) {
                    callback.postToHandler(13, null);
                }
            }

            @Override // androidx.media3.session.legacy.IMediaControllerCallback
            public void onShuffleModeChanged(int i) {
                Callback callback = this.callback.get();
                if (callback != null) {
                    callback.postToHandler(12, Integer.valueOf(i));
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class MediaControllerCallback extends MediaController.Callback {
            public WeakReference callback;

            @Override // android.media.session.MediaController.Callback
            public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
                Callback callback = (Callback) this.callback.get();
                if (callback == null || playbackInfo == null) {
                    return;
                }
                int playbackType = playbackInfo.getPlaybackType();
                String volumeControlId = playbackInfo.getVolumeControlId();
                boolean z = true;
                if (playbackType == 1 && volumeControlId != null) {
                    z = false;
                }
                Preconditions.checkArgument(z);
                PlaybackInfo playbackInfo2 = new PlaybackInfo(playbackType, AudioAttributes.fromPlatformAudioAttributes(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume(), volumeControlId);
                MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) callback;
                MediaControllerImplLegacy mediaControllerImplLegacy = controllerCompatCallback.this$0;
                MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(playbackInfo2, legacyPlayerInfo.playbackStateCompat, legacyPlayerInfo.mediaMetadataCompat, legacyPlayerInfo.queue, legacyPlayerInfo.queueTitle, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
                controllerCompatCallback.startWaitingForPendingChanges();
            }

            @Override // android.media.session.MediaController.Callback
            public final void onExtrasChanged(Bundle bundle) {
                Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle);
                Callback callback = (Callback) this.callback.get();
                if (callback != null) {
                    MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) callback;
                    if (bundleConvertToNullIfInvalid == null) {
                        bundleConvertToNullIfInvalid = new Bundle();
                    }
                    Bundle bundle2 = bundleConvertToNullIfInvalid;
                    MediaControllerImplLegacy mediaControllerImplLegacy = controllerCompatCallback.this$0;
                    MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                    mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, legacyPlayerInfo.playbackStateCompat, legacyPlayerInfo.mediaMetadataCompat, legacyPlayerInfo.queue, legacyPlayerInfo.queueTitle, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, bundle2);
                    controllerCompatCallback.this$0.hasPendingExtrasChange = true;
                    controllerCompatCallback.startWaitingForPendingChanges();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(MediaMetadata mediaMetadata) {
                MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
                Callback callback = (Callback) this.callback.get();
                if (callback != null) {
                    ArrayMap arrayMap = MediaMetadataCompat.METADATA_KEYS_TYPE;
                    if (mediaMetadata != null) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaMetadata.writeToParcel(parcelObtain, 0);
                        parcelObtain.setDataPosition(0);
                        mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
                        parcelObtain.recycle();
                        mediaMetadataCompatCreateFromParcel.metadataFwk = mediaMetadata;
                    } else {
                        mediaMetadataCompatCreateFromParcel = null;
                    }
                    MediaMetadataCompat mediaMetadataCompat = mediaMetadataCompatCreateFromParcel;
                    MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) callback;
                    MediaControllerImplLegacy mediaControllerImplLegacy = controllerCompatCallback.this$0;
                    MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                    mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, legacyPlayerInfo.playbackStateCompat, mediaMetadataCompat, legacyPlayerInfo.queue, legacyPlayerInfo.queueTitle, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
                    controllerCompatCallback.startWaitingForPendingChanges();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(PlaybackState playbackState) {
                Callback callback = (Callback) this.callback.get();
                if (callback == null || callback.iControllerCallback != null) {
                    return;
                }
                callback.onPlaybackStateChanged(PlaybackStateCompat.fromPlaybackState(playbackState));
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r14v3, types: [java.util.List] */
            @Override // android.media.session.MediaController.Callback
            public final void onQueueChanged(List list) {
                ArrayList arrayList;
                Callback callback = (Callback) this.callback.get();
                if (callback != null) {
                    List listFromQueueItemList = MediaSessionCompat.QueueItem.fromQueueItemList(list);
                    MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) callback;
                    MediaControllerImplLegacy mediaControllerImplLegacy = controllerCompatCallback.this$0;
                    MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                    if (listFromQueueItemList == null) {
                        arrayList = Collections.EMPTY_LIST;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : listFromQueueItemList) {
                            if (obj != null) {
                                arrayList2.add(obj);
                            }
                        }
                        arrayList = arrayList2;
                    }
                    mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, legacyPlayerInfo.playbackStateCompat, legacyPlayerInfo.mediaMetadataCompat, arrayList, legacyPlayerInfo.queueTitle, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
                    controllerCompatCallback.startWaitingForPendingChanges();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueTitleChanged(CharSequence charSequence) {
                Callback callback = (Callback) this.callback.get();
                if (callback != null) {
                    MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) callback;
                    MediaControllerImplLegacy mediaControllerImplLegacy = controllerCompatCallback.this$0;
                    MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                    mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, legacyPlayerInfo.playbackStateCompat, legacyPlayerInfo.mediaMetadataCompat, legacyPlayerInfo.queue, charSequence, legacyPlayerInfo.repeatMode, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
                    controllerCompatCallback.startWaitingForPendingChanges();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                Callback callback = (Callback) this.callback.get();
                if (callback != null) {
                    ((MediaControllerImplLegacy.ControllerCompatCallback) callback).this$0.getInstance().release();
                }
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionEvent(String str, Bundle bundle) {
                Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle);
                Callback callback = (Callback) this.callback.get();
                if (callback != null) {
                    MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) callback;
                    if (str == null) {
                        return;
                    }
                    if (bundleConvertToNullIfInvalid == null) {
                        bundleConvertToNullIfInvalid = Bundle.EMPTY;
                    }
                    androidx.media3.session.MediaController mediaControllerImplLegacy = controllerCompatCallback.this$0.getInstance();
                    mediaControllerImplLegacy.getClass();
                    Preconditions.checkState(Looper.myLooper() == mediaControllerImplLegacy.getApplicationLooper());
                    MediaController.Listener listener = mediaControllerImplLegacy.listener;
                    controllerCompatCallback.this$0.getInstance();
                    new SessionCommand(str, bundleConvertToNullIfInvalid);
                    listener.getClass();
                    MediaController.Listener.onCustomCommand();
                }
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class MessageHandler extends Handler {
            public boolean registered;

            public MessageHandler(Looper looper) {
                super(looper);
                this.registered = false;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) throws LegacyConversions.ConversionException {
                boolean zIsCaptioningEnabled;
                if (this.registered) {
                    int i = message.what;
                    Callback callback = Callback.this;
                    if (i == 2) {
                        callback.onPlaybackStateChanged((PlaybackStateCompat) message.obj);
                        return;
                    }
                    if (i == 8) {
                        ((MediaControllerImplLegacy.ControllerCompatCallback) callback).this$0.getInstance().release();
                        return;
                    }
                    if (i == 9) {
                        int iIntValue = ((Integer) message.obj).intValue();
                        MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback = (MediaControllerImplLegacy.ControllerCompatCallback) callback;
                        MediaControllerImplLegacy mediaControllerImplLegacy = controllerCompatCallback.this$0;
                        MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo = mediaControllerImplLegacy.pendingLegacyPlayerInfo;
                        mediaControllerImplLegacy.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo.playbackInfoCompat, legacyPlayerInfo.playbackStateCompat, legacyPlayerInfo.mediaMetadataCompat, legacyPlayerInfo.queue, legacyPlayerInfo.queueTitle, iIntValue, legacyPlayerInfo.shuffleMode, legacyPlayerInfo.sessionExtras);
                        controllerCompatCallback.startWaitingForPendingChanges();
                        return;
                    }
                    switch (i) {
                        case 11:
                            callback.onCaptioningEnabledChanged(((Boolean) message.obj).booleanValue());
                            break;
                        case 12:
                            int iIntValue2 = ((Integer) message.obj).intValue();
                            MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback2 = (MediaControllerImplLegacy.ControllerCompatCallback) callback;
                            MediaControllerImplLegacy mediaControllerImplLegacy2 = controllerCompatCallback2.this$0;
                            MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo2 = mediaControllerImplLegacy2.pendingLegacyPlayerInfo;
                            mediaControllerImplLegacy2.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo2.playbackInfoCompat, legacyPlayerInfo2.playbackStateCompat, legacyPlayerInfo2.mediaMetadataCompat, legacyPlayerInfo2.queue, legacyPlayerInfo2.queueTitle, legacyPlayerInfo2.repeatMode, iIntValue2, legacyPlayerInfo2.sessionExtras);
                            controllerCompatCallback2.startWaitingForPendingChanges();
                            break;
                        case 13:
                            MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback3 = (MediaControllerImplLegacy.ControllerCompatCallback) callback;
                            MediaControllerImplLegacy mediaControllerImplLegacy3 = controllerCompatCallback3.this$0;
                            if (!mediaControllerImplLegacy3.connected) {
                                mediaControllerImplLegacy3.onConnected$1();
                                break;
                            } else {
                                MediaControllerImplLegacy.LegacyPlayerInfo legacyPlayerInfo3 = mediaControllerImplLegacy3.pendingLegacyPlayerInfo;
                                mediaControllerImplLegacy3.pendingLegacyPlayerInfo = new MediaControllerImplLegacy.LegacyPlayerInfo(legacyPlayerInfo3.playbackInfoCompat, MediaControllerImplLegacy.convertToSafePlaybackStateCompat(mediaControllerImplLegacy3.controllerCompat.getPlaybackState()), legacyPlayerInfo3.mediaMetadataCompat, legacyPlayerInfo3.queue, legacyPlayerInfo3.queueTitle, controllerCompatCallback3.this$0.controllerCompat.getRepeatMode(), controllerCompatCallback3.this$0.controllerCompat.getShuffleMode(), legacyPlayerInfo3.sessionExtras);
                                IMediaSession extraBinder = controllerCompatCallback3.this$0.controllerCompat.impl.sessionToken.getExtraBinder();
                                if (extraBinder != null) {
                                    try {
                                        zIsCaptioningEnabled = extraBinder.isCaptioningEnabled();
                                    } catch (RemoteException | SecurityException e) {
                                        Log.e("MediaControllerCompat", "Dead object in isCaptioningEnabled.", e);
                                    }
                                } else {
                                    zIsCaptioningEnabled = false;
                                }
                                controllerCompatCallback3.onCaptioningEnabledChanged(zIsCaptioningEnabled);
                                controllerCompatCallback3.pendingChangesHandler.removeMessages(1);
                                MediaControllerImplLegacy mediaControllerImplLegacy4 = controllerCompatCallback3.this$0;
                                mediaControllerImplLegacy4.handleNewLegacyParameters(false, mediaControllerImplLegacy4.pendingLegacyPlayerInfo);
                                break;
                            }
                    }
                }
            }
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            postToHandler(8, null);
        }

        public abstract void onCaptioningEnabledChanged(boolean z);

        public abstract void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat);

        public final void postToHandler(int i, Object obj) {
            MessageHandler messageHandler = this.handler;
            if (messageHandler != null) {
                messageHandler.obtainMessage(i, obj).sendToTarget();
            }
        }

        public void setHandler(Handler handler) {
            if (handler != null) {
                MessageHandler messageHandler = new MessageHandler(handler.getLooper());
                this.handler = messageHandler;
                messageHandler.registered = true;
            } else {
                MessageHandler messageHandler2 = this.handler;
                if (messageHandler2 != null) {
                    messageHandler2.registered = false;
                    messageHandler2.removeCallbacksAndMessages(null);
                    this.handler = null;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MediaControllerImpl {
        Bundle getExtras();

        long getFlags();

        Object getMediaController();

        MediaMetadataCompat getMetadata();

        String getPackageName();

        PlaybackInfo getPlaybackInfo();

        PlaybackStateCompat getPlaybackState();

        List<MediaSessionCompat.QueueItem> getQueue();

        CharSequence getQueueTitle();

        int getRatingType();

        int getRepeatMode();

        PendingIntent getSessionActivity();

        Bundle getSessionInfo();

        int getShuffleMode();

        TransportControls getTransportControls();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class MediaControllerImplApi23 implements MediaControllerImpl {
        public HashMap callbackMap;
        public android.media.session.MediaController controllerFwk;
        public Object lock;
        public List pendingCallbacks;
        public Bundle sessionInfo;
        public MediaSessionCompat.Token sessionToken;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ExtraBinderRequestResultReceiver extends ResultReceiver {
            public WeakReference mediaControllerImpl;

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle) {
                MediaControllerImplApi23 mediaControllerImplApi23 = (MediaControllerImplApi23) this.mediaControllerImpl.get();
                if (mediaControllerImplApi23 == null || bundle == null) {
                    return;
                }
                synchronized (mediaControllerImplApi23.lock) {
                    mediaControllerImplApi23.sessionToken.setExtraBinder(IMediaSession.Stub.asInterface(bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER")));
                    mediaControllerImplApi23.sessionToken.setSession2Token(ParcelUtils.getVersionedParcelable(bundle));
                    mediaControllerImplApi23.processPendingCallbacksLocked();
                }
            }
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public Bundle getExtras() {
            return Util.convertToNullIfInvalid(this.controllerFwk.getExtras());
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public long getFlags() {
            return this.controllerFwk.getFlags();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public Object getMediaController() {
            return this.controllerFwk;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public MediaMetadataCompat getMetadata() {
            MediaMetadata metadata = this.controllerFwk.getMetadata();
            if (metadata == null) {
                return null;
            }
            ArrayMap arrayMap = MediaMetadataCompat.METADATA_KEYS_TYPE;
            Parcel parcelObtain = Parcel.obtain();
            metadata.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            MediaMetadataCompat mediaMetadataCompatCreateFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            mediaMetadataCompatCreateFromParcel.metadataFwk = metadata;
            return mediaMetadataCompatCreateFromParcel;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public String getPackageName() {
            return this.controllerFwk.getPackageName();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public PlaybackInfo getPlaybackInfo() {
            MediaController.PlaybackInfo playbackInfo = this.controllerFwk.getPlaybackInfo();
            if (playbackInfo != null) {
                return new PlaybackInfo(playbackInfo.getPlaybackType(), AudioAttributes.fromPlatformAudioAttributes(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume(), playbackInfo.getVolumeControlId());
            }
            return null;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public PlaybackStateCompat getPlaybackState() {
            IMediaSession extraBinder = this.sessionToken.getExtraBinder();
            if (extraBinder != null) {
                try {
                    return extraBinder.getPlaybackState();
                } catch (RemoteException | SecurityException e) {
                    Log.e("MediaControllerCompat", "Dead object in getPlaybackState.", e);
                }
            }
            PlaybackState playbackState = this.controllerFwk.getPlaybackState();
            if (playbackState != null) {
                return PlaybackStateCompat.fromPlaybackState(playbackState);
            }
            return null;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public List<MediaSessionCompat.QueueItem> getQueue() {
            List<MediaSession.QueueItem> queue = this.controllerFwk.getQueue();
            if (queue != null) {
                return MediaSessionCompat.QueueItem.fromQueueItemList(queue);
            }
            return null;
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public CharSequence getQueueTitle() {
            return this.controllerFwk.getQueueTitle();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public int getRatingType() {
            return this.controllerFwk.getRatingType();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public int getRepeatMode() {
            IMediaSession extraBinder = this.sessionToken.getExtraBinder();
            if (extraBinder == null) {
                return -1;
            }
            try {
                return extraBinder.getRepeatMode();
            } catch (RemoteException | SecurityException e) {
                Log.e("MediaControllerCompat", "Dead object in getRepeatMode.", e);
                return -1;
            }
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public PendingIntent getSessionActivity() {
            return this.controllerFwk.getSessionActivity();
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public Bundle getSessionInfo() {
            if (this.sessionInfo != null) {
                return new Bundle(this.sessionInfo);
            }
            IMediaSession extraBinder = this.sessionToken.getExtraBinder();
            if (extraBinder != null) {
                try {
                    this.sessionInfo = extraBinder.getSessionInfo();
                } catch (RemoteException | SecurityException e) {
                    Log.e("MediaControllerCompat", "Dead object in getSessionInfo.", e);
                    this.sessionInfo = Bundle.EMPTY;
                }
            }
            Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(this.sessionInfo);
            this.sessionInfo = bundleConvertToNullIfInvalid;
            return bundleConvertToNullIfInvalid == null ? Bundle.EMPTY : new Bundle(this.sessionInfo);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public int getShuffleMode() {
            IMediaSession extraBinder = this.sessionToken.getExtraBinder();
            if (extraBinder == null) {
                return -1;
            }
            try {
                return extraBinder.getShuffleMode();
            } catch (RemoteException | SecurityException e) {
                Log.e("MediaControllerCompat", "Dead object in getShuffleMode.", e);
                return -1;
            }
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public TransportControls getTransportControls() {
            MediaController.TransportControls transportControls = this.controllerFwk.getTransportControls();
            TransportControlsApi29 transportControlsApi29 = new TransportControlsApi29();
            transportControlsApi29.controlsFwk = transportControls;
            return transportControlsApi29;
        }

        public final void processPendingCallbacksLocked() {
            IMediaSession extraBinder = this.sessionToken.getExtraBinder();
            if (extraBinder == null) {
                return;
            }
            for (Callback callback : this.pendingCallbacks) {
                Callback.CallbackStub callbackStub = new Callback.CallbackStub(callback);
                this.callbackMap.put(callback, callbackStub);
                callback.iControllerCallback = callbackStub;
                try {
                    extraBinder.registerCallbackListener(callbackStub);
                    callback.postToHandler(13, null);
                } catch (RemoteException | SecurityException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            }
            this.pendingCallbacks.clear();
        }

        public final void unregisterCallback(Callback callback) {
            android.media.session.MediaController mediaController = this.controllerFwk;
            Callback.MediaControllerCallback mediaControllerCallback = callback.callbackFwk;
            mediaControllerCallback.getClass();
            mediaController.unregisterCallback(mediaControllerCallback);
            synchronized (this.lock) {
                IMediaSession extraBinder = this.sessionToken.getExtraBinder();
                if (extraBinder != null) {
                    try {
                        Callback.CallbackStub callbackStub = (Callback.CallbackStub) this.callbackMap.remove(callback);
                        if (callbackStub != null) {
                            callback.iControllerCallback = null;
                            extraBinder.unregisterCallbackListener(callbackStub);
                        }
                    } catch (RemoteException | SecurityException e) {
                        Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", e);
                    }
                }
                this.pendingCallbacks.remove(callback);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaControllerImplApi29 extends MediaControllerImplApi23 {
        @Override // androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImplApi23, androidx.media3.session.legacy.MediaControllerCompat.MediaControllerImpl
        public Bundle getSessionInfo() {
            if (this.sessionInfo != null) {
                return new Bundle(this.sessionInfo);
            }
            Bundle sessionInfo = this.controllerFwk.getSessionInfo();
            this.sessionInfo = sessionInfo;
            Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(sessionInfo);
            this.sessionInfo = bundleConvertToNullIfInvalid;
            return bundleConvertToNullIfInvalid == null ? Bundle.EMPTY : new Bundle(this.sessionInfo);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PlaybackInfo {
        public final AudioAttributes audioAttributes;
        public final int currentVolume;
        public final int maxVolume;
        public final int playbackType;
        public final int volumeControl;
        public final String volumeControlId;

        public PlaybackInfo(int i, AudioAttributes audioAttributes, int i2, int i3, int i4, String str) {
            this.playbackType = i;
            this.audioAttributes = audioAttributes;
            this.volumeControl = i2;
            this.maxVolume = i3;
            this.currentVolume = i4;
            this.volumeControlId = str;
        }

        public AudioAttributes getAudioAttributes() {
            return this.audioAttributes;
        }

        public int getCurrentVolume() {
            return this.currentVolume;
        }

        public int getMaxVolume() {
            return this.maxVolume;
        }

        public int getPlaybackType() {
            return this.playbackType;
        }

        public int getVolumeControl() {
            return this.volumeControl;
        }

        public String getVolumeControlId() {
            return this.volumeControlId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class TransportControls {
        public abstract void sendCustomAction(String str, Bundle bundle);

        public void setPlaybackSpeed(float f) {
        }

        public abstract void setRating(RatingCompat ratingCompat);

        public abstract void setRepeatMode(int i);

        public abstract void setShuffleMode(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class TransportControlsApi23 extends TransportControls {
        public MediaController.TransportControls controlsFwk;

        @Override // androidx.media3.session.legacy.MediaControllerCompat.TransportControls
        public final void sendCustomAction(String str, Bundle bundle) {
            if (str != null && ((str.equals("android.support.v4.media.session.action.FOLLOW") || str.equals("android.support.v4.media.session.action.UNFOLLOW")) && (bundle == null || !bundle.containsKey("android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE")))) {
                Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action ", str, "."));
            } else {
                this.controlsFwk.sendCustomAction(str, bundle);
            }
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.TransportControls
        public void setPlaybackSpeed(float f) {
            if (f == 0.0f) {
                Path$$ExternalSyntheticBUOutline0.m("speed must not be zero");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", f);
            sendCustomAction("android.support.v4.media.session.action.SET_PLAYBACK_SPEED", bundle);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.TransportControls
        public void setRating(RatingCompat ratingCompat) {
            this.controlsFwk.setRating((Rating) ratingCompat.getRating());
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.TransportControls
        public void setRepeatMode(int i) {
            Bundle bundle = new Bundle();
            bundle.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", i);
            sendCustomAction("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle);
        }

        @Override // androidx.media3.session.legacy.MediaControllerCompat.TransportControls
        public void setShuffleMode(int i) {
            Bundle bundle = new Bundle();
            bundle.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", i);
            sendCustomAction("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TransportControlsApi29 extends TransportControlsApi23 {
        @Override // androidx.media3.session.legacy.MediaControllerCompat.TransportControlsApi23, androidx.media3.session.legacy.MediaControllerCompat.TransportControls
        public void setPlaybackSpeed(float f) {
            if (f != 0.0f) {
                this.controlsFwk.setPlaybackSpeed(f);
            } else {
                Path$$ExternalSyntheticBUOutline0.m("speed must not be zero");
            }
        }
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.Token token) {
        this.token = token;
        MediaControllerImplApi29 mediaControllerImplApi29 = new MediaControllerImplApi29();
        mediaControllerImplApi29.lock = new Object();
        mediaControllerImplApi29.pendingCallbacks = new ArrayList();
        mediaControllerImplApi29.callbackMap = new HashMap();
        mediaControllerImplApi29.sessionToken = token;
        android.media.session.MediaController mediaController = new android.media.session.MediaController(context, token.getToken());
        mediaControllerImplApi29.controllerFwk = mediaController;
        if (token.getExtraBinder() == null) {
            MediaControllerImplApi23.ExtraBinderRequestResultReceiver extraBinderRequestResultReceiver = new MediaControllerImplApi23.ExtraBinderRequestResultReceiver(null);
            extraBinderRequestResultReceiver.mediaControllerImpl = new WeakReference(mediaControllerImplApi29);
            VarHandle.storeStoreFence();
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, extraBinderRequestResultReceiver);
        }
        this.impl = mediaControllerImplApi29;
    }

    public Bundle getExtras() {
        return this.impl.getExtras();
    }

    public long getFlags() {
        return this.impl.getFlags();
    }

    public Object getMediaController() {
        return this.impl.getMediaController();
    }

    public MediaMetadataCompat getMetadata() {
        return this.impl.getMetadata();
    }

    public String getPackageName() {
        return this.impl.getPackageName();
    }

    public PlaybackInfo getPlaybackInfo() {
        return this.impl.getPlaybackInfo();
    }

    public PlaybackStateCompat getPlaybackState() {
        return this.impl.getPlaybackState();
    }

    public List<MediaSessionCompat.QueueItem> getQueue() {
        return this.impl.getQueue();
    }

    public CharSequence getQueueTitle() {
        return this.impl.getQueueTitle();
    }

    public int getRatingType() {
        return this.impl.getRatingType();
    }

    public int getRepeatMode() {
        return this.impl.getRepeatMode();
    }

    public PendingIntent getSessionActivity() {
        return this.impl.getSessionActivity();
    }

    public Bundle getSessionInfo() {
        return this.impl.getSessionInfo();
    }

    public MediaSessionCompat.Token getSessionToken() {
        return this.token;
    }

    public int getShuffleMode() {
        return this.impl.getShuffleMode();
    }

    public TransportControls getTransportControls() {
        return this.impl.getTransportControls();
    }

    public final void registerCallback(Callback callback, Handler handler) {
        if (!this.registeredCallbacks.add(callback)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        if (handler == null) {
            handler = new Handler();
        }
        callback.setHandler(handler);
        MediaControllerImplApi29 mediaControllerImplApi29 = this.impl;
        android.media.session.MediaController mediaController = mediaControllerImplApi29.controllerFwk;
        Callback.MediaControllerCallback mediaControllerCallback = callback.callbackFwk;
        mediaControllerCallback.getClass();
        mediaController.registerCallback(mediaControllerCallback, handler);
        synchronized (mediaControllerImplApi29.lock) {
            IMediaSession extraBinder = mediaControllerImplApi29.sessionToken.getExtraBinder();
            if (extraBinder != null) {
                Callback.CallbackStub callbackStub = new Callback.CallbackStub(callback);
                mediaControllerImplApi29.callbackMap.put(callback, callbackStub);
                callback.iControllerCallback = callbackStub;
                try {
                    extraBinder.registerCallbackListener(callbackStub);
                    callback.postToHandler(13, null);
                } catch (RemoteException | SecurityException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                callback.iControllerCallback = null;
                mediaControllerImplApi29.pendingCallbacks.add(callback);
            }
        }
    }
}
