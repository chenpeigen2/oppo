package androidx.media3.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.collection.ArrayMap;
import androidx.datastore.preferences.protobuf.ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BundleListRetriever;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Rating;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.IMediaSession;
import androidx.media3.session.MediaController;
import androidx.media3.session.PlayerInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.CollectPreconditions;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class MediaSessionStub extends IMediaSession.Stub {
    private static final String TAG = "MediaSessionStub";
    public static final int UNKNOWN_SEQUENCE_NUMBER = Integer.MIN_VALUE;
    public static final int VERSION_INT = 8;
    private final ConnectedControllersManager connectedControllersManager;
    private int nextUniqueTrackGroupIdPrefix;
    private final Set<MediaSession$ControllerInfo> pendingControllers;
    private final WeakReference<MediaSessionImpl> sessionImpl;
    private SurfaceHolderWithSize surfaceHolderWithSize;
    private ImmutableBiMap<TrackGroup, String> trackGroupIdMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Controller2Cb {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ControllerPlayerTask {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MediaItemPlayerTask {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MediaItemsWithStartPositionPlayerTask {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SessionTask {
        ListenableFuture run(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class SurfaceHolderWithSize implements SurfaceHolder {
    }

    public MediaSessionStub(MediaSessionImpl mediaSessionImpl) {
        this.sessionImpl = new WeakReference<>(mediaSessionImpl);
        ConnectedControllersManager connectedControllersManager = new ConnectedControllersManager();
        connectedControllersManager.controllerInfoMap = new ArrayMap(0);
        connectedControllersManager.controllerRecords = new ArrayMap(0);
        connectedControllersManager.lock = new Object();
        connectedControllersManager.sessionImpl = new WeakReference(mediaSessionImpl);
        VarHandle.storeStoreFence();
        this.connectedControllersManager = connectedControllersManager;
        this.pendingControllers = Collections.synchronizedSet(new HashSet());
        this.trackGroupIdMap = ImmutableBiMap.of();
    }

    private void dispatchCustomCommandAsPredefinedCommand(IMediaController iMediaController, int i, SessionCommand sessionCommand) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (this.sessionImpl.get() == null) {
            } else {
                throw new ClassCastException();
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private <K extends MediaSessionImpl> void dispatchSessionTaskWithSessionCommand(IMediaController iMediaController, int i, SessionCommand sessionCommand, int i2, SessionTask sessionTask) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (this.sessionImpl.get() == null) {
            } else {
                throw new ClassCastException();
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private String generateUniqueTrackGroupId(TrackGroup trackGroup) {
        StringBuilder sb = new StringBuilder();
        int i = this.nextUniqueTrackGroupIdPrefix;
        this.nextUniqueTrackGroupIdPrefix = i + 1;
        String str = Util.DEVICE_DEBUG_INFO;
        sb.append(Integer.toString(i, 36));
        sb.append("-");
        sb.append(trackGroup.id);
        return sb.toString();
    }

    private static <K extends MediaSessionImpl> SessionTask handleMediaItemsWhenReady(SessionTask sessionTask, MediaItemPlayerTask mediaItemPlayerTask) {
        MediaSessionStub$$ExternalSyntheticLambda2 mediaSessionStub$$ExternalSyntheticLambda2 = new MediaSessionStub$$ExternalSyntheticLambda2(5);
        mediaSessionStub$$ExternalSyntheticLambda2.f$0 = sessionTask;
        mediaSessionStub$$ExternalSyntheticLambda2.f$1 = mediaItemPlayerTask;
        VarHandle.storeStoreFence();
        return mediaSessionStub$$ExternalSyntheticLambda2;
    }

    private static <K extends MediaSessionImpl> SessionTask handleMediaItemsWithStartPositionWhenReady(SessionTask sessionTask, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask) {
        MediaSessionStub$$ExternalSyntheticLambda2 mediaSessionStub$$ExternalSyntheticLambda2 = new MediaSessionStub$$ExternalSyntheticLambda2(3);
        mediaSessionStub$$ExternalSyntheticLambda2.f$0 = sessionTask;
        mediaSessionStub$$ExternalSyntheticLambda2.f$1 = mediaItemsWithStartPositionPlayerTask;
        VarHandle.storeStoreFence();
        return mediaSessionStub$$ExternalSyntheticLambda2;
    }

    private static <T, K extends MediaSessionImpl> ListenableFuture handleSessionTaskWhenReady(K k, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, SessionTask sessionTask, Consumer consumer) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$addMediaItem$37(MediaItem mediaItem, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        ImmutableList.of((Object) mediaItem);
        throw null;
    }

    private static /* synthetic */ void lambda$addMediaItem$38(PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo, List list) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$addMediaItemWithIndex$39(MediaItem mediaItem, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        ImmutableList.of((Object) mediaItem);
        throw null;
    }

    private /* synthetic */ void lambda$addMediaItemWithIndex$40(int i, PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo, List list) {
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$addMediaItems$41(List list, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    private static /* synthetic */ void lambda$addMediaItems$42(PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo, List list) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$addMediaItemsWithIndex$43(List list, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    private /* synthetic */ void lambda$addMediaItemsWithIndex$44(int i, PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo, List list) {
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i);
        throw null;
    }

    private void lambda$connect$17(MediaSession$ControllerInfo mediaSession$ControllerInfo, MediaSessionImpl mediaSessionImpl, IMediaController iMediaController) {
        try {
            this.pendingControllers.remove(mediaSession$ControllerInfo);
            throw null;
        } catch (Throwable th) {
            SessionUtil.disconnectIMediaController(iMediaController);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$decreaseDeviceVolume$63(PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$decreaseDeviceVolumeWithFlags$64(int i, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$dispatchCustomCommandAsPredefinedCommand$25(CommandButton commandButton, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        Object obj = commandButton.parameter;
        obj.getClass();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void lambda$dispatchCustomCommandAsPredefinedCommand$26(CommandButton commandButton, PlayerWrapper playerWrapper) {
        Object obj = commandButton.parameter;
        if (commandButton.isEnabled) {
            int i = commandButton.playerCommand;
            if (i == 19) {
                if (obj != null) {
                    ((MediaController) playerWrapper).setPlaylistMetadata((MediaMetadata) obj);
                    return;
                }
                return;
            }
            if (i == 24) {
                if (obj != null) {
                    ((MediaController) playerWrapper).setVolume(((Float) obj).floatValue());
                    return;
                }
                MediaController mediaController = (MediaController) playerWrapper;
                float volume = mediaController.getVolume();
                MediaController.MediaControllerImpl mediaControllerImpl = mediaController.impl;
                if (volume == 0.0f) {
                    mediaController.verifyApplicationThread();
                    if (mediaControllerImpl.isConnected()) {
                        mediaControllerImpl.unmute();
                        return;
                    } else {
                        Log.w("MediaController", "The controller is not connected. Ignoring unmute().");
                        return;
                    }
                }
                mediaController.verifyApplicationThread();
                if (mediaControllerImpl.isConnected()) {
                    mediaControllerImpl.mute();
                    return;
                } else {
                    Log.w("MediaController", "The controller is not connected. Ignoring mute().");
                    return;
                }
            }
            if (i == 29) {
                if (obj != null) {
                    ((MediaController) playerWrapper).setTrackSelectionParameters((TrackSelectionParameters) obj);
                    return;
                }
                return;
            }
            if (i == 31) {
                if (obj != null) {
                    ((MediaController) playerWrapper).setMediaItem((MediaItem) obj);
                    return;
                }
                return;
            }
            switch (i) {
                case 1:
                    if (obj == null) {
                        ((MediaController) playerWrapper).setPlayWhenReady(!r6.getPlayWhenReady());
                        break;
                    } else {
                        ((MediaController) playerWrapper).setPlayWhenReady(((Boolean) obj).booleanValue());
                        break;
                    }
                case 2:
                    MediaController mediaController2 = (MediaController) playerWrapper;
                    mediaController2.verifyApplicationThread();
                    MediaController.MediaControllerImpl mediaControllerImpl2 = mediaController2.impl;
                    if (!mediaControllerImpl2.isConnected()) {
                        Log.w("MediaController", "The controller is not connected. Ignoring prepare().");
                        break;
                    } else {
                        mediaControllerImpl2.prepare();
                        break;
                    }
                case 3:
                    MediaController mediaController3 = (MediaController) playerWrapper;
                    mediaController3.verifyApplicationThread();
                    MediaController.MediaControllerImpl mediaControllerImpl3 = mediaController3.impl;
                    if (!mediaControllerImpl3.isConnected()) {
                        Log.w("MediaController", "The controller is not connected. Ignoring stop().");
                        break;
                    } else {
                        mediaControllerImpl3.stop();
                        break;
                    }
                case 4:
                    MediaController mediaController4 = (MediaController) playerWrapper;
                    mediaController4.verifyApplicationThread();
                    MediaController.MediaControllerImpl mediaControllerImpl4 = mediaController4.impl;
                    if (!mediaControllerImpl4.isConnected()) {
                        Log.w("MediaController", "The controller is not connected. Ignoring seekTo().");
                        break;
                    } else {
                        mediaControllerImpl4.seekToDefaultPosition();
                        break;
                    }
                case 5:
                    if (obj != null) {
                        long jLongValue = ((Long) obj).longValue();
                        MediaController mediaController5 = (MediaController) playerWrapper;
                        mediaController5.verifyApplicationThread();
                        MediaController.MediaControllerImpl mediaControllerImpl5 = mediaController5.impl;
                        if (!mediaControllerImpl5.isConnected()) {
                            Log.w("MediaController", "The controller is not connected. Ignoring seekTo().");
                            break;
                        } else {
                            mediaControllerImpl5.seekTo(jLongValue);
                            break;
                        }
                    }
                    break;
                case 6:
                    MediaController mediaController6 = (MediaController) playerWrapper;
                    mediaController6.verifyApplicationThread();
                    MediaController.MediaControllerImpl mediaControllerImpl6 = mediaController6.impl;
                    if (!mediaControllerImpl6.isConnected()) {
                        Log.w("MediaController", "The controller is not connected. Ignoring seekToPreviousMediaItem().");
                        break;
                    } else {
                        mediaControllerImpl6.seekToPreviousMediaItem();
                        break;
                    }
                case 7:
                    MediaController mediaController7 = (MediaController) playerWrapper;
                    mediaController7.verifyApplicationThread();
                    MediaController.MediaControllerImpl mediaControllerImpl7 = mediaController7.impl;
                    if (!mediaControllerImpl7.isConnected()) {
                        Log.w("MediaController", "The controller is not connected. Ignoring seekToPrevious().");
                        break;
                    } else {
                        mediaControllerImpl7.seekToPrevious();
                        break;
                    }
                case 8:
                    MediaController mediaController8 = (MediaController) playerWrapper;
                    mediaController8.verifyApplicationThread();
                    MediaController.MediaControllerImpl mediaControllerImpl8 = mediaController8.impl;
                    if (!mediaControllerImpl8.isConnected()) {
                        Log.w("MediaController", "The controller is not connected. Ignoring seekToNextMediaItem().");
                        break;
                    } else {
                        mediaControllerImpl8.seekToNextMediaItem();
                        break;
                    }
                case 9:
                    MediaController mediaController9 = (MediaController) playerWrapper;
                    mediaController9.verifyApplicationThread();
                    MediaController.MediaControllerImpl mediaControllerImpl9 = mediaController9.impl;
                    if (!mediaControllerImpl9.isConnected()) {
                        Log.w("MediaController", "The controller is not connected. Ignoring seekToNext().");
                        break;
                    } else {
                        mediaControllerImpl9.seekToNext();
                        break;
                    }
                case 10:
                    if (obj != null) {
                        int iIntValue = ((Integer) obj).intValue();
                        MediaController mediaController10 = (MediaController) playerWrapper;
                        mediaController10.verifyApplicationThread();
                        MediaController.MediaControllerImpl mediaControllerImpl10 = mediaController10.impl;
                        if (!mediaControllerImpl10.isConnected()) {
                            Log.w("MediaController", "The controller is not connected. Ignoring seekTo().");
                            break;
                        } else {
                            mediaControllerImpl10.seekToDefaultPosition(iIntValue);
                            break;
                        }
                    }
                    break;
                case 11:
                    MediaController mediaController11 = (MediaController) playerWrapper;
                    mediaController11.verifyApplicationThread();
                    MediaController.MediaControllerImpl mediaControllerImpl11 = mediaController11.impl;
                    if (!mediaControllerImpl11.isConnected()) {
                        Log.w("MediaController", "The controller is not connected. Ignoring seekBack().");
                        break;
                    } else {
                        mediaControllerImpl11.seekBack();
                        break;
                    }
                case 12:
                    MediaController mediaController12 = (MediaController) playerWrapper;
                    mediaController12.verifyApplicationThread();
                    MediaController.MediaControllerImpl mediaControllerImpl12 = mediaController12.impl;
                    if (!mediaControllerImpl12.isConnected()) {
                        Log.w("MediaController", "The controller is not connected. Ignoring seekForward().");
                        break;
                    } else {
                        mediaControllerImpl12.seekForward();
                        break;
                    }
                case 13:
                    if (obj != null) {
                        ((MediaController) playerWrapper).setPlaybackSpeed(((Float) obj).floatValue());
                        break;
                    }
                    break;
                case 14:
                    if (obj == null) {
                        ((MediaController) playerWrapper).setShuffleModeEnabled(!r6.getShuffleModeEnabled());
                        break;
                    } else {
                        ((MediaController) playerWrapper).setShuffleModeEnabled(((Boolean) obj).booleanValue());
                        break;
                    }
                case 15:
                    if (obj != null) {
                        ((MediaController) playerWrapper).setRepeatMode(((Integer) obj).intValue());
                        break;
                    }
                    break;
            }
        }
    }

    private void lambda$dispatchCustomCommandAsPredefinedCommand$27(MediaSession$ControllerInfo mediaSession$ControllerInfo, SessionCommand sessionCommand, MediaSessionImpl mediaSessionImpl, int i, IMediaController iMediaController) {
        boolean z;
        ConnectedControllersManager connectedControllersManager = this.connectedControllersManager;
        synchronized (connectedControllersManager.lock) {
            z = connectedControllersManager.controllerRecords.get(null) != null;
        }
        if (z) {
            try {
                CommandButton commandButtonConvertFromPredefinedCustomCommand = CommandButton.convertFromPredefinedCustomCommand(sessionCommand);
                SessionCommand sessionCommand2 = commandButtonConvertFromPredefinedCustomCommand.sessionCommand;
                if (!commandButtonConvertFromPredefinedCustomCommand.canExecuteAction()) {
                    Log.w(TAG, "Can't execute predefined custom command: " + sessionCommand.customAction);
                    sendSessionResult(mediaSessionImpl, mediaSession$ControllerInfo, i, new SessionResult(-6));
                    return;
                }
                sessionCommand2.getClass();
                Preconditions.checkState(sessionCommand2.commandCode == 40010);
                MediaSessionStub$$ExternalSyntheticLambda6 mediaSessionStub$$ExternalSyntheticLambda6 = new MediaSessionStub$$ExternalSyntheticLambda6(4);
                mediaSessionStub$$ExternalSyntheticLambda6.f$0 = commandButtonConvertFromPredefinedCustomCommand;
                VarHandle.storeStoreFence();
                dispatchSessionTaskWithSessionCommand(iMediaController, i, 40010, sendSessionResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda6));
            } catch (RuntimeException e) {
                Log.w(TAG, "Failed to convert predefined custom command: " + sessionCommand.customAction, e);
                sendSessionResult(mediaSessionImpl, mediaSession$ControllerInfo, i, new SessionResult(-3));
            }
        }
    }

    private void lambda$dispatchSessionTaskWithSessionCommand$15(MediaSession$ControllerInfo mediaSession$ControllerInfo, SessionCommand sessionCommand, MediaSessionImpl mediaSessionImpl, int i, int i2, SessionTask sessionTask) {
        boolean z;
        ConnectedControllersManager connectedControllersManager = this.connectedControllersManager;
        synchronized (connectedControllersManager.lock) {
            z = connectedControllersManager.controllerRecords.get(null) != null;
        }
        if (z) {
            ConnectedControllersManager connectedControllersManager2 = this.connectedControllersManager;
            if (sessionCommand != null) {
                synchronized (connectedControllersManager2.lock) {
                }
                sendSessionResult(mediaSessionImpl, mediaSession$ControllerInfo, i, new SessionResult(-4));
            } else {
                synchronized (connectedControllersManager2.lock) {
                }
                sendSessionResult(mediaSessionImpl, mediaSession$ControllerInfo, i, new SessionResult(-4));
            }
        }
    }

    private void lambda$flushCommandQueue$69(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        ConnectedControllersManager connectedControllersManager = this.connectedControllersManager;
        synchronized (connectedControllersManager.lock) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$getChildren$73(String str, int i, int i2, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i3) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$getItem$72(String str, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$getLibraryRoot$71(MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$getSearchResult$75(String str, int i, int i2, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i3) {
        throw null;
    }

    private static /* synthetic */ void lambda$handleMediaItemsWhenReady$4(MediaSessionImpl mediaSessionImpl, MediaItemPlayerTask mediaItemPlayerTask, MediaSession$ControllerInfo mediaSession$ControllerInfo, List list) {
        throw null;
    }

    private static /* synthetic */ ListenableFuture lambda$handleMediaItemsWhenReady$5(MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, MediaItemPlayerTask mediaItemPlayerTask, List list) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$handleMediaItemsWhenReady$6(SessionTask sessionTask, MediaItemPlayerTask mediaItemPlayerTask, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    private static /* synthetic */ void lambda$handleMediaItemsWithStartPositionWhenReady$7(MediaSessionImpl mediaSessionImpl, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask, MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition) {
        throw null;
    }

    private static /* synthetic */ ListenableFuture lambda$handleMediaItemsWithStartPositionWhenReady$8(MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask, MediaSession$MediaItemsWithStartPosition mediaSession$MediaItemsWithStartPosition) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$handleMediaItemsWithStartPositionWhenReady$9(SessionTask sessionTask, MediaItemsWithStartPositionPlayerTask mediaItemsWithStartPositionPlayerTask, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    private static /* synthetic */ void lambda$handleSessionTaskWhenReady$16(MediaSessionImpl mediaSessionImpl, SettableFuture settableFuture, Consumer consumer, ListenableFuture listenableFuture) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$increaseDeviceVolume$61(PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$increaseDeviceVolumeWithFlags$62(int i, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$moveMediaItem$47(int i, int i2, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$moveMediaItems$48(int i, int i2, int i3, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ListenableFuture lambda$onCustomCommandWithProgressUpdate$24(boolean z, SessionCommand sessionCommand, Bundle bundle, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSurfaceSizeChanged$57(int i, int i2, PlayerWrapper playerWrapper) {
        this.sessionImpl.get().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playForControllerInfo$19(MediaSession$ControllerInfo mediaSession$ControllerInfo, PlayerWrapper playerWrapper) {
        if (this.sessionImpl.get() == null) {
            return;
        }
        Status$$ExternalSyntheticBUOutline0.m();
    }

    private void lambda$queueSessionTaskWithPlayerCommandForControllerInfo$14(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, MediaSessionImpl mediaSessionImpl, int i2, SessionTask sessionTask) {
        ConnectedControllersManager connectedControllersManager = this.connectedControllersManager;
        synchronized (connectedControllersManager.lock) {
        }
        if (connectedControllersManager.sessionImpl.get() == null) {
            sendSessionResult(mediaSessionImpl, mediaSession$ControllerInfo, i2, new SessionResult(-4));
        } else {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }

    private void lambda$release$18(IMediaController iMediaController) {
        this.connectedControllersManager.getController(iMediaController.asBinder());
    }

    private /* synthetic */ void lambda$removeMediaItem$45(int i, PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i);
        throw null;
    }

    private /* synthetic */ void lambda$removeMediaItems$46(int i, int i2, PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i);
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i2);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$replaceMediaItem$49(MediaItem mediaItem, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        ImmutableList.of((Object) mediaItem);
        throw null;
    }

    private /* synthetic */ void lambda$replaceMediaItem$50(int i, PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo, List list) {
        if (list.size() == 1) {
            maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i);
            throw null;
        }
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i);
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i + 1);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$replaceMediaItems$51(ImmutableList immutableList, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    private /* synthetic */ void lambda$replaceMediaItems$52(int i, int i2, PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo, List list) {
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i);
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i2);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$search$74(String str, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$seekTo$22(long j, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$seekToDefaultPosition$20(PlayerWrapper playerWrapper) {
        throw null;
    }

    private /* synthetic */ void lambda$seekToDefaultPositionWithMediaItemIndex$21(int i, PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i);
        throw null;
    }

    private /* synthetic */ void lambda$seekToWithMediaItemIndex$23(int i, long j, PlayerWrapper playerWrapper, MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        maybeCorrectMediaItemIndex(mediaSession$ControllerInfo, playerWrapper, i);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$sendLibraryResultWhenReady$10(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, ListenableFuture listenableFuture) {
        LibraryResult libraryResult;
        LibraryResult libraryResult2;
        try {
            libraryResult2 = (LibraryResult) listenableFuture.get();
            libraryResult2.getClass();
        } catch (InterruptedException | ExecutionException e) {
            Log.w(TAG, "Library operation failed", e);
            String str = LibraryResult.FIELD_RESULT_CODE;
            SessionError sessionError = new SessionError(Bundle.EMPTY, "no error message provided", -1);
            libraryResult = new LibraryResult(sessionError.code, SystemClock.elapsedRealtime(), null, sessionError, null, 4);
            libraryResult2 = libraryResult;
            sendLibraryResult(mediaSession$ControllerInfo, i, libraryResult2);
        } catch (CancellationException e2) {
            Log.w(TAG, "Library operation cancelled", e2);
            String str2 = LibraryResult.FIELD_RESULT_CODE;
            SessionError sessionError2 = new SessionError(Bundle.EMPTY, "no error message provided", 1);
            libraryResult = new LibraryResult(sessionError2.code, SystemClock.elapsedRealtime(), null, sessionError2, null, 4);
            libraryResult2 = libraryResult;
            sendLibraryResult(mediaSession$ControllerInfo, i, libraryResult2);
        }
        sendLibraryResult(mediaSession$ControllerInfo, i, libraryResult2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$sendLibraryResultWhenReady$11(SessionTask sessionTask, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        MediaSessionStub$$ExternalSyntheticLambda1 mediaSessionStub$$ExternalSyntheticLambda1 = new MediaSessionStub$$ExternalSyntheticLambda1(0);
        mediaSessionStub$$ExternalSyntheticLambda1.f$0 = mediaSession$ControllerInfo;
        mediaSessionStub$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        return handleSessionTaskWhenReady(mediaLibrarySessionImpl, mediaSession$ControllerInfo, i, sessionTask, mediaSessionStub$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ListenableFuture lambda$sendSessionResultSuccess$1(ControllerPlayerTask controllerPlayerTask, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendSessionResultWhenReady$2(MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, ListenableFuture listenableFuture) {
        SessionResult sessionResult;
        try {
            sessionResult = (SessionResult) listenableFuture.get();
            sessionResult.getClass();
        } catch (InterruptedException | ExecutionException e) {
            Log.w(TAG, "Session operation failed", e);
            sessionResult = new SessionResult(e.getCause() instanceof UnsupportedOperationException ? -6 : -1);
        } catch (CancellationException e2) {
            Log.w(TAG, "Session operation cancelled", e2);
            sessionResult = new SessionResult(1);
        }
        sendSessionResult(mediaSessionImpl, mediaSession$ControllerInfo, i, sessionResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$sendSessionResultWhenReady$3(SessionTask sessionTask, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        MediaSessionStub$$ExternalSyntheticLambda1 mediaSessionStub$$ExternalSyntheticLambda1 = new MediaSessionStub$$ExternalSyntheticLambda1(1);
        mediaSessionStub$$ExternalSyntheticLambda1.f$0 = mediaSession$ControllerInfo;
        mediaSessionStub$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        return handleSessionTaskWhenReady(mediaSessionImpl, mediaSession$ControllerInfo, i, sessionTask, mediaSessionStub$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setAudioAttributes$67(AudioAttributes audioAttributes, boolean z, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDeviceMuted$65(boolean z, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDeviceMutedWithFlags$66(boolean z, int i, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDeviceVolume$59(int i, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDeviceVolumeWithFlags$60(int i, int i2, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$setMediaItemItemWithResetPositionForControllerInfo$33(MediaItem mediaItem, boolean z, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        ImmutableList.of((Object) mediaItem);
        if (!z || z) {
            throw null;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$setMediaItemWithStartPosition$32(MediaItem mediaItem, long j, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        ImmutableList.of((Object) mediaItem);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$setMediaItemsWithResetPosition$34(List list, boolean z, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        if (!z || z) {
            throw null;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$setMediaItemsWithStartIndex$35(List list, int i, long j, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i2) {
        if (i == -1 || i == -1) {
            throw null;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setPlayWhenReady$68(boolean z, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setPlaybackParameters$31(PlaybackParameters playbackParameters, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setPlaybackSpeed$30(float f, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setPlaylistMetadata$36(MediaMetadata mediaMetadata, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$setRating$29(Rating rating, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$setRatingWithMediaId$28(String str, Rating rating, MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setRepeatMode$53(int i, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setShuffleModeEnabled$54(boolean z, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTrackSelectionParameters$70(TrackSelectionParameters trackSelectionParameters, PlayerWrapper playerWrapper) {
        updateOverridesUsingUniqueTrackGroupIds(trackSelectionParameters);
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setVideoSurface$55(Surface surface, PlayerWrapper playerWrapper) {
        this.sessionImpl.get().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setVideoSurfaceWithSize$56(Surface surface, int i, int i2, PlayerWrapper playerWrapper) {
        this.sessionImpl.get().getClass();
        throw new ClassCastException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setVolume$58(float f, PlayerWrapper playerWrapper) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$subscribe$76(String str, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ListenableFuture lambda$unsubscribe$77(String str, MediaLibrarySessionImpl mediaLibrarySessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        throw null;
    }

    private int maybeCorrectMediaItemIndex(MediaSession$ControllerInfo mediaSession$ControllerInfo, PlayerWrapper playerWrapper, int i) {
        throw null;
    }

    private <K extends MediaSessionImpl> void queueSessionTaskWithPlayerCommand(IMediaController iMediaController, int i, int i2, SessionTask sessionTask) {
        this.connectedControllersManager.getController(iMediaController.asBinder());
    }

    private <K extends MediaSessionImpl> void queueSessionTaskWithPlayerCommandForControllerInfo(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, int i2, SessionTask sessionTask) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (this.sessionImpl.get() == null) {
            } else {
                throw new ClassCastException();
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private static void sendLibraryResult(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, LibraryResult libraryResult) {
        throw null;
    }

    private static <V, K extends MediaLibrarySessionImpl> SessionTask sendLibraryResultWhenReady(SessionTask sessionTask) {
        MediaSessionStub$$ExternalSyntheticLambda46 mediaSessionStub$$ExternalSyntheticLambda46 = new MediaSessionStub$$ExternalSyntheticLambda46(0);
        mediaSessionStub$$ExternalSyntheticLambda46.f$0 = sessionTask;
        VarHandle.storeStoreFence();
        return mediaSessionStub$$ExternalSyntheticLambda46;
    }

    private static void sendSessionResult(MediaSessionImpl mediaSessionImpl, MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, SessionResult sessionResult) {
        try {
            mediaSession$ControllerInfo.getControllerCb().getClass();
            throw null;
        } catch (RemoteException e) {
            Log.w(TAG, "Failed to send result to controller " + mediaSession$ControllerInfo, e);
        }
    }

    private static <K extends MediaSessionImpl> SessionTask sendSessionResultSuccess(Consumer consumer) {
        MediaSessionStub$$ExternalSyntheticLambda4 mediaSessionStub$$ExternalSyntheticLambda4 = new MediaSessionStub$$ExternalSyntheticLambda4(3);
        VarHandle.storeStoreFence();
        return sendSessionResultSuccess((ControllerPlayerTask) mediaSessionStub$$ExternalSyntheticLambda4);
    }

    private static <K extends MediaSessionImpl> SessionTask sendSessionResultWhenReady(SessionTask sessionTask) {
        MediaSessionStub$$ExternalSyntheticLambda46 mediaSessionStub$$ExternalSyntheticLambda46 = new MediaSessionStub$$ExternalSyntheticLambda46(1);
        mediaSessionStub$$ExternalSyntheticLambda46.f$0 = sessionTask;
        VarHandle.storeStoreFence();
        return mediaSessionStub$$ExternalSyntheticLambda46;
    }

    private void setMediaItemItemWithResetPositionForControllerInfo(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, MediaItem mediaItem, boolean z) {
        MediaSessionStub$$ExternalSyntheticLambda8 mediaSessionStub$$ExternalSyntheticLambda8 = new MediaSessionStub$$ExternalSyntheticLambda8(1);
        mediaSessionStub$$ExternalSyntheticLambda8.f$0 = mediaItem;
        mediaSessionStub$$ExternalSyntheticLambda8.f$1 = z;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommandForControllerInfo(mediaSession$ControllerInfo, i, 31, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(mediaSessionStub$$ExternalSyntheticLambda8, new MediaSessionStub$$ExternalSyntheticLambda4(6))));
    }

    private TrackSelectionParameters updateOverridesUsingUniqueTrackGroupIds(TrackSelectionParameters trackSelectionParameters) {
        if (trackSelectionParameters.overrides.isEmpty()) {
            return trackSelectionParameters;
        }
        TrackSelectionParameters.Builder builder = new TrackSelectionParameters.Builder();
        builder.init(trackSelectionParameters);
        builder.overrides.clear();
        UnmodifiableIterator it = trackSelectionParameters.overrides.values().iterator();
        while (it.hasNext()) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) it.next();
            TrackGroup trackGroup = trackSelectionOverride.mediaTrackGroup;
            TrackGroup trackGroup2 = (TrackGroup) this.trackGroupIdMap.inverse().get(trackGroup.id);
            if (trackGroup2 == null || trackGroup.length != trackGroup2.length) {
                builder.overrides.put(trackGroup, trackSelectionOverride);
            } else {
                TrackSelectionOverride trackSelectionOverride2 = new TrackSelectionOverride(trackGroup2, trackSelectionOverride.trackIndices);
                builder.overrides.put(trackSelectionOverride2.mediaTrackGroup, trackSelectionOverride2);
            }
        }
        return builder.build();
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItem(IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            MediaItem mediaItemFromBundle = MediaItem.fromBundle(bundle);
            MediaSessionStub$$ExternalSyntheticLambda20 mediaSessionStub$$ExternalSyntheticLambda20 = new MediaSessionStub$$ExternalSyntheticLambda20(2);
            mediaSessionStub$$ExternalSyntheticLambda20.f$0 = mediaItemFromBundle;
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(mediaSessionStub$$ExternalSyntheticLambda20, new MediaSessionStub$$ExternalSyntheticLambda4(5))));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItemWithIndex(IMediaController iMediaController, int i, int i2, Bundle bundle) {
        if (iMediaController == null || bundle == null || i2 < 0) {
            return;
        }
        try {
            MediaItem mediaItemFromBundle = MediaItem.fromBundle(bundle);
            MediaSessionStub$$ExternalSyntheticLambda20 mediaSessionStub$$ExternalSyntheticLambda20 = new MediaSessionStub$$ExternalSyntheticLambda20(0);
            mediaSessionStub$$ExternalSyntheticLambda20.f$0 = mediaItemFromBundle;
            VarHandle.storeStoreFence();
            MediaSessionStub$$ExternalSyntheticLambda4 mediaSessionStub$$ExternalSyntheticLambda4 = new MediaSessionStub$$ExternalSyntheticLambda4(5);
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(mediaSessionStub$$ExternalSyntheticLambda20, mediaSessionStub$$ExternalSyntheticLambda4)));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItems(IMediaController iMediaController, int i, IBinder iBinder) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        try {
            ImmutableList immutableListFromBundleList = BundleCollectionUtil.fromBundleList(new MediaSessionStub$$ExternalSyntheticLambda7(), BundleListRetriever.getList(iBinder));
            MediaSessionStub$$ExternalSyntheticLambda27 mediaSessionStub$$ExternalSyntheticLambda27 = new MediaSessionStub$$ExternalSyntheticLambda27(1);
            mediaSessionStub$$ExternalSyntheticLambda27.f$0 = immutableListFromBundleList;
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(mediaSessionStub$$ExternalSyntheticLambda27, new MediaSessionStub$$ExternalSyntheticLambda4(5))));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void addMediaItemsWithIndex(IMediaController iMediaController, int i, int i2, IBinder iBinder) {
        if (iMediaController == null || iBinder == null || i2 < 0) {
            return;
        }
        try {
            ImmutableList<Bundle> list = BundleListRetriever.getList(iBinder);
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            CollectPreconditions.checkNonnegative(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i4 < list.size()) {
                Bundle bundle = list.get(i4);
                bundle.getClass();
                MediaItem mediaItemFromBundle = MediaItem.fromBundle(bundle);
                int i6 = i5 + 1;
                int iExpandedCapacity = ImmutableList.Builder.expandedCapacity(objArrCopyOf.length, i6);
                if (iExpandedCapacity > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iExpandedCapacity);
                }
                objArrCopyOf[i5] = mediaItemFromBundle;
                i4++;
                i5 = i6;
            }
            ImmutableList immutableListAsImmutableList = ImmutableList.asImmutableList(i5, objArrCopyOf);
            MediaSessionStub$$ExternalSyntheticLambda27 mediaSessionStub$$ExternalSyntheticLambda27 = new MediaSessionStub$$ExternalSyntheticLambda27(i3);
            mediaSessionStub$$ExternalSyntheticLambda27.f$0 = immutableListAsImmutableList;
            VarHandle.storeStoreFence();
            MediaSessionStub$$ExternalSyntheticLambda4 mediaSessionStub$$ExternalSyntheticLambda4 = new MediaSessionStub$$ExternalSyntheticLambda4(5);
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(mediaSessionStub$$ExternalSyntheticLambda27, mediaSessionStub$$ExternalSyntheticLambda4)));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void clearMediaItems(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void connect(IMediaController iMediaController, int i, Bundle bundle) {
        if (this.sessionImpl.get() == null) {
            SessionUtil.disconnectIMediaController(iMediaController);
        } else {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void decreaseDeviceVolume(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 26, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(0)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void decreaseDeviceVolumeWithFlags(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda3 mediaSessionStub$$ExternalSyntheticLambda3 = new MediaSessionStub$$ExternalSyntheticLambda3(0);
        mediaSessionStub$$ExternalSyntheticLambda3.f$0 = i2;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 34, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda3));
    }

    @Override // androidx.media3.session.IMediaSession
    public void flushCommandQueue(IMediaController iMediaController) {
        if (iMediaController == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (this.sessionImpl.get() == null) {
            } else {
                throw new ClassCastException();
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public PlayerInfo generateAndCacheUniqueTrackGroupIds(PlayerInfo playerInfo) {
        ImmutableList<Tracks.Group> groups = playerInfo.currentTracks.getGroups();
        CollectPreconditions.checkNonnegative(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i = ImmutableBiMap.$r8$clinit;
        ImmutableBiMap.Builder builder = new ImmutableBiMap.Builder(4);
        int i2 = 0;
        int i3 = 0;
        while (i2 < groups.size()) {
            Tracks.Group group = groups.get(i2);
            TrackGroup mediaTrackGroup = group.getMediaTrackGroup();
            String strGenerateUniqueTrackGroupId = (String) this.trackGroupIdMap.get(mediaTrackGroup);
            if (strGenerateUniqueTrackGroupId == null) {
                strGenerateUniqueTrackGroupId = generateUniqueTrackGroupId(mediaTrackGroup);
            }
            builder.put(mediaTrackGroup, (Object) strGenerateUniqueTrackGroupId);
            Tracks.Group group2 = new Tracks.Group(new TrackGroup(strGenerateUniqueTrackGroupId, group.mediaTrackGroup.formats), group.adaptiveSupported, group.trackSupport, group.trackSelected);
            int i4 = i3 + 1;
            int iExpandedCapacity = ImmutableList.Builder.expandedCapacity(objArrCopyOf.length, i4);
            if (iExpandedCapacity > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iExpandedCapacity);
            }
            objArrCopyOf[i3] = group2;
            i2++;
            i3 = i4;
        }
        this.trackGroupIdMap = builder.buildOrThrow();
        PlayerInfo playerInfoBuild = new PlayerInfo.Builder(playerInfo).setCurrentTracks(new Tracks(ImmutableList.asImmutableList(i3, objArrCopyOf))).build();
        TrackSelectionParameters trackSelectionParameters = playerInfoBuild.trackSelectionParameters;
        if (trackSelectionParameters.overrides.isEmpty()) {
            return playerInfoBuild;
        }
        TrackSelectionParameters.Builder builder2 = new TrackSelectionParameters.Builder();
        builder2.init(trackSelectionParameters);
        builder2.overrides.clear();
        UnmodifiableIterator it = trackSelectionParameters.overrides.values().iterator();
        while (it.hasNext()) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) it.next();
            TrackGroup trackGroup = trackSelectionOverride.mediaTrackGroup;
            String str = (String) this.trackGroupIdMap.get(trackGroup);
            if (str != null) {
                TrackSelectionOverride trackSelectionOverride2 = new TrackSelectionOverride(new TrackGroup(str, trackGroup.formats), trackSelectionOverride.trackIndices);
                builder2.overrides.put(trackSelectionOverride2.mediaTrackGroup, trackSelectionOverride2);
            } else {
                builder2.overrides.put(trackSelectionOverride.mediaTrackGroup, trackSelectionOverride);
            }
        }
        return new PlayerInfo.Builder(playerInfoBuild).setTrackSelectionParameters(builder2.build()).build();
    }

    @Override // androidx.media3.session.IMediaSession
    public void getChildren(IMediaController iMediaController, int i, String str, int i2, int i3, Bundle bundle) {
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParamsFromBundle;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "getChildren(): Ignoring empty parentId");
            return;
        }
        if (i2 < 0) {
            Log.w(TAG, "getChildren(): Ignoring negative page");
            return;
        }
        if (i3 < 1) {
            Log.w(TAG, "getChildren(): Ignoring pageSize less than 1");
            return;
        }
        if (bundle == null) {
            mediaLibraryService$LibraryParamsFromBundle = null;
        } else {
            try {
                mediaLibraryService$LibraryParamsFromBundle = MediaLibraryService$LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for LibraryParams", e);
                return;
            }
        }
        MediaSessionStub$$ExternalSyntheticLambda12 mediaSessionStub$$ExternalSyntheticLambda12 = new MediaSessionStub$$ExternalSyntheticLambda12(0);
        mediaSessionStub$$ExternalSyntheticLambda12.f$0 = str;
        mediaSessionStub$$ExternalSyntheticLambda12.f$1 = i2;
        mediaSessionStub$$ExternalSyntheticLambda12.f$2 = i3;
        mediaSessionStub$$ExternalSyntheticLambda12.f$3 = mediaLibraryService$LibraryParamsFromBundle;
        VarHandle.storeStoreFence();
        dispatchSessionTaskWithSessionCommand(iMediaController, i, 50003, sendLibraryResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda12));
    }

    public ConnectedControllersManager getConnectedControllersManager() {
        return this.connectedControllersManager;
    }

    @Override // androidx.media3.session.IMediaSession
    public void getItem(IMediaController iMediaController, int i, String str) {
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "getItem(): Ignoring empty mediaId");
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda11 mediaSessionStub$$ExternalSyntheticLambda11 = new MediaSessionStub$$ExternalSyntheticLambda11(1);
        mediaSessionStub$$ExternalSyntheticLambda11.f$0 = str;
        VarHandle.storeStoreFence();
        dispatchSessionTaskWithSessionCommand(iMediaController, i, 50004, sendLibraryResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda11));
    }

    @Override // androidx.media3.session.IMediaSession
    public void getLibraryRoot(IMediaController iMediaController, int i, Bundle bundle) {
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParamsFromBundle;
        if (iMediaController == null) {
            return;
        }
        if (bundle == null) {
            mediaLibraryService$LibraryParamsFromBundle = null;
        } else {
            try {
                mediaLibraryService$LibraryParamsFromBundle = MediaLibraryService$LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for LibraryParams", e);
                return;
            }
        }
        MediaSessionStub$$ExternalSyntheticLambda6 mediaSessionStub$$ExternalSyntheticLambda6 = new MediaSessionStub$$ExternalSyntheticLambda6(5);
        mediaSessionStub$$ExternalSyntheticLambda6.f$0 = mediaLibraryService$LibraryParamsFromBundle;
        VarHandle.storeStoreFence();
        dispatchSessionTaskWithSessionCommand(iMediaController, i, 50000, sendLibraryResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda6));
    }

    @Override // androidx.media3.session.IMediaSession
    public void getSearchResult(IMediaController iMediaController, int i, String str, int i2, int i3, Bundle bundle) {
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParamsFromBundle;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "getSearchResult(): Ignoring empty query");
            return;
        }
        if (i2 < 0) {
            Log.w(TAG, "getSearchResult(): Ignoring negative page");
            return;
        }
        int i4 = 1;
        if (i3 < 1) {
            Log.w(TAG, "getSearchResult(): Ignoring pageSize less than 1");
            return;
        }
        if (bundle == null) {
            mediaLibraryService$LibraryParamsFromBundle = null;
        } else {
            try {
                mediaLibraryService$LibraryParamsFromBundle = MediaLibraryService$LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for LibraryParams", e);
                return;
            }
        }
        MediaSessionStub$$ExternalSyntheticLambda12 mediaSessionStub$$ExternalSyntheticLambda12 = new MediaSessionStub$$ExternalSyntheticLambda12(i4);
        mediaSessionStub$$ExternalSyntheticLambda12.f$0 = str;
        mediaSessionStub$$ExternalSyntheticLambda12.f$1 = i2;
        mediaSessionStub$$ExternalSyntheticLambda12.f$2 = i3;
        mediaSessionStub$$ExternalSyntheticLambda12.f$3 = mediaLibraryService$LibraryParamsFromBundle;
        VarHandle.storeStoreFence();
        dispatchSessionTaskWithSessionCommand(iMediaController, i, 50006, sendLibraryResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda12));
    }

    @Override // androidx.media3.session.IMediaSession
    public void increaseDeviceVolume(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 26, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(1)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void increaseDeviceVolumeWithFlags(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda3 mediaSessionStub$$ExternalSyntheticLambda3 = new MediaSessionStub$$ExternalSyntheticLambda3(1);
        mediaSessionStub$$ExternalSyntheticLambda3.f$0 = i2;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 34, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda3));
    }

    @Override // androidx.media3.session.IMediaSession
    public void moveMediaItem(IMediaController iMediaController, int i, int i2, int i3) {
        if (iMediaController == null || i2 < 0 || i3 < 0) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda35 mediaSessionStub$$ExternalSyntheticLambda35 = new MediaSessionStub$$ExternalSyntheticLambda35(1);
        mediaSessionStub$$ExternalSyntheticLambda35.f$0 = i2;
        mediaSessionStub$$ExternalSyntheticLambda35.f$1 = i3;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda35));
    }

    @Override // androidx.media3.session.IMediaSession
    public void moveMediaItems(IMediaController iMediaController, int i, int i2, int i3, int i4) {
        if (iMediaController == null || i2 < 0 || i3 < i2 || i4 < 0) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda30 mediaSessionStub$$ExternalSyntheticLambda30 = new MediaSessionStub$$ExternalSyntheticLambda30();
        mediaSessionStub$$ExternalSyntheticLambda30.f$0 = i2;
        mediaSessionStub$$ExternalSyntheticLambda30.f$1 = i3;
        mediaSessionStub$$ExternalSyntheticLambda30.f$2 = i4;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda30));
    }

    @Override // androidx.media3.session.IMediaSession
    public void mute(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 24, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void onControllerResult(IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            SessionResult.fromBundle(bundle);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                ConnectedControllersManager connectedControllersManager = this.connectedControllersManager;
                IBinder iBinderAsBinder = iMediaController.asBinder();
                synchronized (connectedControllersManager.lock) {
                    connectedControllersManager.getController(iBinderAsBinder);
                }
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void onCustomCommand(IMediaController iMediaController, int i, Bundle bundle, Bundle bundle2) {
        onCustomCommandWithProgressUpdate(iMediaController, i, bundle, bundle2, false);
    }

    @Override // androidx.media3.session.IMediaSession
    public void onCustomCommandWithProgressUpdate(IMediaController iMediaController, int i, Bundle bundle, Bundle bundle2, boolean z) {
        Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle2);
        if (iMediaController == null || bundle == null || bundleConvertToNullIfInvalid == null) {
            return;
        }
        try {
            SessionCommand sessionCommandFromBundle = SessionCommand.fromBundle(bundle);
            if (CommandButton.isPredefinedCustomCommandButtonCode(sessionCommandFromBundle.customAction)) {
                dispatchCustomCommandAsPredefinedCommand(iMediaController, i, sessionCommandFromBundle);
                return;
            }
            MediaSessionStub$$ExternalSyntheticLambda22 mediaSessionStub$$ExternalSyntheticLambda22 = new MediaSessionStub$$ExternalSyntheticLambda22();
            mediaSessionStub$$ExternalSyntheticLambda22.f$0 = z;
            mediaSessionStub$$ExternalSyntheticLambda22.f$1 = sessionCommandFromBundle;
            mediaSessionStub$$ExternalSyntheticLambda22.f$2 = bundleConvertToNullIfInvalid;
            VarHandle.storeStoreFence();
            dispatchSessionTaskWithSessionCommand(iMediaController, i, sessionCommandFromBundle, sendSessionResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda22));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void onSurfaceSizeChanged(IMediaController iMediaController, int i, int i2, int i3) {
        if (iMediaController == null) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda21 mediaSessionStub$$ExternalSyntheticLambda21 = new MediaSessionStub$$ExternalSyntheticLambda21();
        mediaSessionStub$$ExternalSyntheticLambda21.f$0 = this;
        mediaSessionStub$$ExternalSyntheticLambda21.f$1 = i2;
        mediaSessionStub$$ExternalSyntheticLambda21.f$2 = i3;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 27, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda21));
    }

    @Override // androidx.media3.session.IMediaSession
    public void pause(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        this.connectedControllersManager.getController(iMediaController.asBinder());
    }

    public void pauseForControllerInfo(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        queueSessionTaskWithPlayerCommandForControllerInfo(mediaSession$ControllerInfo, i, 1, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void play(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        this.connectedControllersManager.getController(iMediaController.asBinder());
    }

    public void playForControllerInfo(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        MediaSessionStub$$ExternalSyntheticLambda2 mediaSessionStub$$ExternalSyntheticLambda2 = new MediaSessionStub$$ExternalSyntheticLambda2(1);
        mediaSessionStub$$ExternalSyntheticLambda2.f$0 = this;
        mediaSessionStub$$ExternalSyntheticLambda2.f$1 = mediaSession$ControllerInfo;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommandForControllerInfo(mediaSession$ControllerInfo, i, 1, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda2));
    }

    @Override // androidx.media3.session.IMediaSession
    public void prepare(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 2, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    public void release() {
        ImmutableList<MediaSession$ControllerInfo> connectedControllers = this.connectedControllersManager.getConnectedControllers();
        if (connectedControllers.size() > 0) {
            ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0.m(connectedControllers.get(0));
            ConnectedControllersManager connectedControllersManager = this.connectedControllersManager;
            synchronized (connectedControllersManager.lock) {
            }
            throw null;
        }
        Iterator<MediaSession$ControllerInfo> it = this.pendingControllers.iterator();
        if (it.hasNext()) {
            ExtensionSchemaLite$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
        this.pendingControllers.clear();
        this.sessionImpl.clear();
    }

    @Override // androidx.media3.session.IMediaSession
    public void removeMediaItem(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null || i2 < 0) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda4 mediaSessionStub$$ExternalSyntheticLambda4 = new MediaSessionStub$$ExternalSyntheticLambda4(3);
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess((ControllerPlayerTask) mediaSessionStub$$ExternalSyntheticLambda4));
    }

    @Override // androidx.media3.session.IMediaSession
    public void removeMediaItems(IMediaController iMediaController, int i, int i2, int i3) {
        if (iMediaController == null || i2 < 0 || i3 < i2) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda4 mediaSessionStub$$ExternalSyntheticLambda4 = new MediaSessionStub$$ExternalSyntheticLambda4(3);
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultSuccess((ControllerPlayerTask) mediaSessionStub$$ExternalSyntheticLambda4));
    }

    @Override // androidx.media3.session.IMediaSession
    public void replaceMediaItem(IMediaController iMediaController, int i, int i2, Bundle bundle) {
        if (iMediaController == null || bundle == null || i2 < 0) {
            return;
        }
        try {
            MediaItem mediaItemFromBundle = MediaItem.fromBundle(bundle);
            MediaSessionStub$$ExternalSyntheticLambda20 mediaSessionStub$$ExternalSyntheticLambda20 = new MediaSessionStub$$ExternalSyntheticLambda20(1);
            mediaSessionStub$$ExternalSyntheticLambda20.f$0 = mediaItemFromBundle;
            VarHandle.storeStoreFence();
            MediaSessionStub$$ExternalSyntheticLambda4 mediaSessionStub$$ExternalSyntheticLambda4 = new MediaSessionStub$$ExternalSyntheticLambda4(5);
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(mediaSessionStub$$ExternalSyntheticLambda20, mediaSessionStub$$ExternalSyntheticLambda4)));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void replaceMediaItems(IMediaController iMediaController, int i, int i2, int i3, IBinder iBinder) {
        if (iMediaController == null || iBinder == null || i2 < 0 || i3 < i2) {
            return;
        }
        try {
            ImmutableList<Bundle> list = BundleListRetriever.getList(iBinder);
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            CollectPreconditions.checkNonnegative(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i4 = 0;
            int i5 = 0;
            while (i4 < list.size()) {
                Bundle bundle = list.get(i4);
                bundle.getClass();
                MediaItem mediaItemFromBundle = MediaItem.fromBundle(bundle);
                int i6 = i5 + 1;
                int iExpandedCapacity = ImmutableList.Builder.expandedCapacity(objArrCopyOf.length, i6);
                if (iExpandedCapacity > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iExpandedCapacity);
                }
                objArrCopyOf[i5] = mediaItemFromBundle;
                i4++;
                i5 = i6;
            }
            ImmutableList immutableListAsImmutableList = ImmutableList.asImmutableList(i5, objArrCopyOf);
            MediaSessionStub$$ExternalSyntheticLambda6 mediaSessionStub$$ExternalSyntheticLambda6 = new MediaSessionStub$$ExternalSyntheticLambda6(2);
            mediaSessionStub$$ExternalSyntheticLambda6.f$0 = immutableListAsImmutableList;
            VarHandle.storeStoreFence();
            MediaSessionStub$$ExternalSyntheticLambda4 mediaSessionStub$$ExternalSyntheticLambda4 = new MediaSessionStub$$ExternalSyntheticLambda4(5);
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWhenReady(mediaSessionStub$$ExternalSyntheticLambda6, mediaSessionStub$$ExternalSyntheticLambda4)));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void search(IMediaController iMediaController, int i, String str, Bundle bundle) {
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParamsFromBundle;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "search(): Ignoring empty query");
            return;
        }
        if (bundle == null) {
            mediaLibraryService$LibraryParamsFromBundle = null;
        } else {
            try {
                mediaLibraryService$LibraryParamsFromBundle = MediaLibraryService$LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for LibraryParams", e);
                return;
            }
        }
        MediaSessionStub$$ExternalSyntheticLambda51 mediaSessionStub$$ExternalSyntheticLambda51 = new MediaSessionStub$$ExternalSyntheticLambda51(1);
        mediaSessionStub$$ExternalSyntheticLambda51.f$0 = str;
        mediaSessionStub$$ExternalSyntheticLambda51.f$1 = mediaLibraryService$LibraryParamsFromBundle;
        VarHandle.storeStoreFence();
        dispatchSessionTaskWithSessionCommand(iMediaController, i, 50005, sendLibraryResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda51));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekBack(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        this.connectedControllersManager.getController(iMediaController.asBinder());
    }

    public void seekBackForControllerInfo(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        queueSessionTaskWithPlayerCommandForControllerInfo(mediaSession$ControllerInfo, i, 11, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekForward(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        this.connectedControllersManager.getController(iMediaController.asBinder());
    }

    public void seekForwardForControllerInfo(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        queueSessionTaskWithPlayerCommandForControllerInfo(mediaSession$ControllerInfo, i, 12, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekTo(IMediaController iMediaController, int i, long j) {
        if (iMediaController == null) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda56 mediaSessionStub$$ExternalSyntheticLambda56 = new MediaSessionStub$$ExternalSyntheticLambda56();
        mediaSessionStub$$ExternalSyntheticLambda56.f$0 = j;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 5, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda56));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToDefaultPosition(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 4, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(2)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToDefaultPositionWithMediaItemIndex(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null || i2 < 0) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda4 mediaSessionStub$$ExternalSyntheticLambda4 = new MediaSessionStub$$ExternalSyntheticLambda4(3);
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 10, sendSessionResultSuccess((ControllerPlayerTask) mediaSessionStub$$ExternalSyntheticLambda4));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToNext(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        this.connectedControllersManager.getController(iMediaController.asBinder());
    }

    public void seekToNextForControllerInfo(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        queueSessionTaskWithPlayerCommandForControllerInfo(mediaSession$ControllerInfo, i, 9, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToNextMediaItem(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 8, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToPrevious(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        this.connectedControllersManager.getController(iMediaController.asBinder());
    }

    public void seekToPreviousForControllerInfo(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        queueSessionTaskWithPlayerCommandForControllerInfo(mediaSession$ControllerInfo, i, 7, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToPreviousMediaItem(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 6, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void seekToWithMediaItemIndex(IMediaController iMediaController, int i, int i2, long j) {
        if (iMediaController == null || i2 < 0) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda4 mediaSessionStub$$ExternalSyntheticLambda4 = new MediaSessionStub$$ExternalSyntheticLambda4(3);
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 10, sendSessionResultSuccess((ControllerPlayerTask) mediaSessionStub$$ExternalSyntheticLambda4));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setAudioAttributes(IMediaController iMediaController, int i, Bundle bundle, boolean z) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            AudioAttributes audioAttributesFromBundle = AudioAttributes.fromBundle(bundle);
            MediaSessionStub$$ExternalSyntheticLambda8 mediaSessionStub$$ExternalSyntheticLambda8 = new MediaSessionStub$$ExternalSyntheticLambda8(2);
            mediaSessionStub$$ExternalSyntheticLambda8.f$0 = audioAttributesFromBundle;
            mediaSessionStub$$ExternalSyntheticLambda8.f$1 = z;
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 35, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda8));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for AudioAttributes", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setDeviceMuted(IMediaController iMediaController, int i, boolean z) {
        if (iMediaController == null) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda17 mediaSessionStub$$ExternalSyntheticLambda17 = new MediaSessionStub$$ExternalSyntheticLambda17(1);
        mediaSessionStub$$ExternalSyntheticLambda17.f$0 = z;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 26, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda17));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setDeviceMutedWithFlags(IMediaController iMediaController, int i, boolean z, int i2) {
        if (iMediaController == null) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda48 mediaSessionStub$$ExternalSyntheticLambda48 = new MediaSessionStub$$ExternalSyntheticLambda48();
        mediaSessionStub$$ExternalSyntheticLambda48.f$0 = z;
        mediaSessionStub$$ExternalSyntheticLambda48.f$1 = i2;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 34, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda48));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setDeviceVolume(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null || i2 < 0) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda3 mediaSessionStub$$ExternalSyntheticLambda3 = new MediaSessionStub$$ExternalSyntheticLambda3(3);
        mediaSessionStub$$ExternalSyntheticLambda3.f$0 = i2;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 25, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda3));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setDeviceVolumeWithFlags(IMediaController iMediaController, int i, int i2, int i3) {
        if (iMediaController == null || i2 < 0) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda35 mediaSessionStub$$ExternalSyntheticLambda35 = new MediaSessionStub$$ExternalSyntheticLambda35(0);
        mediaSessionStub$$ExternalSyntheticLambda35.f$0 = i2;
        mediaSessionStub$$ExternalSyntheticLambda35.f$1 = i3;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 33, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda35));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItem(IMediaController iMediaController, int i, Bundle bundle) {
        setMediaItemWithResetPosition(iMediaController, i, bundle, true);
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemWithResetPosition(IMediaController iMediaController, int i, Bundle bundle, boolean z) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            MediaItem.fromBundle(bundle);
            this.connectedControllersManager.getController(iMediaController.asBinder());
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemWithStartPosition(IMediaController iMediaController, int i, Bundle bundle, long j) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            MediaItem mediaItemFromBundle = MediaItem.fromBundle(bundle);
            MediaSessionStub$$ExternalSyntheticLambda50 mediaSessionStub$$ExternalSyntheticLambda50 = new MediaSessionStub$$ExternalSyntheticLambda50();
            mediaSessionStub$$ExternalSyntheticLambda50.f$0 = mediaItemFromBundle;
            mediaSessionStub$$ExternalSyntheticLambda50.f$1 = j;
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 31, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(mediaSessionStub$$ExternalSyntheticLambda50, new MediaSessionStub$$ExternalSyntheticLambda4(6))));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItems(IMediaController iMediaController, int i, IBinder iBinder) {
        setMediaItemsWithResetPosition(iMediaController, i, iBinder, true);
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemsWithResetPosition(IMediaController iMediaController, int i, IBinder iBinder, boolean z) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        try {
            ImmutableList immutableListFromBundleList = BundleCollectionUtil.fromBundleList(new MediaSessionStub$$ExternalSyntheticLambda7(), BundleListRetriever.getList(iBinder));
            MediaSessionStub$$ExternalSyntheticLambda8 mediaSessionStub$$ExternalSyntheticLambda8 = new MediaSessionStub$$ExternalSyntheticLambda8(0);
            mediaSessionStub$$ExternalSyntheticLambda8.f$0 = immutableListFromBundleList;
            mediaSessionStub$$ExternalSyntheticLambda8.f$1 = z;
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(mediaSessionStub$$ExternalSyntheticLambda8, new MediaSessionStub$$ExternalSyntheticLambda4(6))));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setMediaItemsWithStartIndex(IMediaController iMediaController, int i, IBinder iBinder, int i2, long j) {
        if (iMediaController == null || iBinder == null) {
            return;
        }
        if (i2 == -1 || i2 >= 0) {
            try {
                ImmutableList immutableListFromBundleList = BundleCollectionUtil.fromBundleList(new MediaSessionStub$$ExternalSyntheticLambda7(), BundleListRetriever.getList(iBinder));
                MediaSessionStub$$ExternalSyntheticLambda31 mediaSessionStub$$ExternalSyntheticLambda31 = new MediaSessionStub$$ExternalSyntheticLambda31();
                mediaSessionStub$$ExternalSyntheticLambda31.f$0 = immutableListFromBundleList;
                mediaSessionStub$$ExternalSyntheticLambda31.f$1 = i2;
                mediaSessionStub$$ExternalSyntheticLambda31.f$2 = j;
                VarHandle.storeStoreFence();
                queueSessionTaskWithPlayerCommand(iMediaController, i, 20, sendSessionResultWhenReady(handleMediaItemsWithStartPositionWhenReady(mediaSessionStub$$ExternalSyntheticLambda31, new MediaSessionStub$$ExternalSyntheticLambda4(6))));
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for MediaItem", e);
            }
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlayWhenReady(IMediaController iMediaController, int i, boolean z) {
        if (iMediaController == null) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda17 mediaSessionStub$$ExternalSyntheticLambda17 = new MediaSessionStub$$ExternalSyntheticLambda17(0);
        mediaSessionStub$$ExternalSyntheticLambda17.f$0 = z;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 1, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda17));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlaybackParameters(IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            PlaybackParameters playbackParameters = new PlaybackParameters(bundle.getFloat(PlaybackParameters.FIELD_SPEED, 1.0f), bundle.getFloat(PlaybackParameters.FIELD_PITCH, 1.0f));
            MediaSessionStub$$ExternalSyntheticLambda6 mediaSessionStub$$ExternalSyntheticLambda6 = new MediaSessionStub$$ExternalSyntheticLambda6(3);
            mediaSessionStub$$ExternalSyntheticLambda6.f$0 = playbackParameters;
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 13, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda6));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for PlaybackParameters", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlaybackSpeed(IMediaController iMediaController, int i, float f) {
        if (iMediaController == null || f <= 0.0f) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda18 mediaSessionStub$$ExternalSyntheticLambda18 = new MediaSessionStub$$ExternalSyntheticLambda18(0);
        mediaSessionStub$$ExternalSyntheticLambda18.f$0 = f;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 13, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda18));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setPlaylistMetadata(IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            MediaMetadata mediaMetadataFromBundle = MediaMetadata.fromBundle(bundle);
            MediaSessionStub$$ExternalSyntheticLambda6 mediaSessionStub$$ExternalSyntheticLambda6 = new MediaSessionStub$$ExternalSyntheticLambda6(6);
            mediaSessionStub$$ExternalSyntheticLambda6.f$0 = mediaMetadataFromBundle;
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 19, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda6));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for MediaMetadata", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setRating(IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            Rating ratingFromBundle = Rating.fromBundle(bundle);
            MediaSessionStub$$ExternalSyntheticLambda6 mediaSessionStub$$ExternalSyntheticLambda6 = new MediaSessionStub$$ExternalSyntheticLambda6(1);
            mediaSessionStub$$ExternalSyntheticLambda6.f$0 = ratingFromBundle;
            VarHandle.storeStoreFence();
            dispatchSessionTaskWithSessionCommand(iMediaController, i, 40010, sendSessionResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda6));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for Rating", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setRatingWithMediaId(IMediaController iMediaController, int i, String str, Bundle bundle) {
        if (iMediaController == null || str == null || bundle == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "setRatingWithMediaId(): Ignoring empty mediaId");
            return;
        }
        try {
            Rating ratingFromBundle = Rating.fromBundle(bundle);
            MediaSessionStub$$ExternalSyntheticLambda2 mediaSessionStub$$ExternalSyntheticLambda2 = new MediaSessionStub$$ExternalSyntheticLambda2(2);
            mediaSessionStub$$ExternalSyntheticLambda2.f$0 = str;
            mediaSessionStub$$ExternalSyntheticLambda2.f$1 = ratingFromBundle;
            VarHandle.storeStoreFence();
            dispatchSessionTaskWithSessionCommand(iMediaController, i, 40010, sendSessionResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda2));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for Rating", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setRepeatMode(IMediaController iMediaController, int i, int i2) {
        if (iMediaController == null) {
            return;
        }
        int i3 = 2;
        if (i2 == 2 || i2 == 0 || i2 == 1) {
            MediaSessionStub$$ExternalSyntheticLambda3 mediaSessionStub$$ExternalSyntheticLambda3 = new MediaSessionStub$$ExternalSyntheticLambda3(i3);
            mediaSessionStub$$ExternalSyntheticLambda3.f$0 = i2;
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 15, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda3));
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setShuffleModeEnabled(IMediaController iMediaController, int i, boolean z) {
        if (iMediaController == null) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda17 mediaSessionStub$$ExternalSyntheticLambda17 = new MediaSessionStub$$ExternalSyntheticLambda17(2);
        mediaSessionStub$$ExternalSyntheticLambda17.f$0 = z;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 14, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda17));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setTrackSelectionParameters(IMediaController iMediaController, int i, Bundle bundle) {
        if (iMediaController == null || bundle == null) {
            return;
        }
        try {
            TrackSelectionParameters trackSelectionParametersFromBundle = TrackSelectionParameters.fromBundle(bundle);
            MediaSessionStub$$ExternalSyntheticLambda2 mediaSessionStub$$ExternalSyntheticLambda2 = new MediaSessionStub$$ExternalSyntheticLambda2(0);
            mediaSessionStub$$ExternalSyntheticLambda2.f$0 = this;
            mediaSessionStub$$ExternalSyntheticLambda2.f$1 = trackSelectionParametersFromBundle;
            VarHandle.storeStoreFence();
            queueSessionTaskWithPlayerCommand(iMediaController, i, 29, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda2));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for TrackSelectionParameters", e);
        }
    }

    @Override // androidx.media3.session.IMediaSession
    public void setVideoSurface(IMediaController iMediaController, int i, Surface surface) {
        if (iMediaController == null) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda2 mediaSessionStub$$ExternalSyntheticLambda2 = new MediaSessionStub$$ExternalSyntheticLambda2(4);
        mediaSessionStub$$ExternalSyntheticLambda2.f$0 = this;
        mediaSessionStub$$ExternalSyntheticLambda2.f$1 = surface;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 27, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda2));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setVideoSurfaceWithSize(IMediaController iMediaController, int i, Surface surface, int i2, int i3) {
        if (iMediaController == null) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda12 mediaSessionStub$$ExternalSyntheticLambda12 = new MediaSessionStub$$ExternalSyntheticLambda12(2);
        mediaSessionStub$$ExternalSyntheticLambda12.f$0 = this;
        mediaSessionStub$$ExternalSyntheticLambda12.f$3 = surface;
        mediaSessionStub$$ExternalSyntheticLambda12.f$1 = i2;
        mediaSessionStub$$ExternalSyntheticLambda12.f$2 = i3;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 27, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda12));
    }

    @Override // androidx.media3.session.IMediaSession
    public void setVolume(IMediaController iMediaController, int i, float f) {
        if (iMediaController == null || f < 0.0f || f > 1.0f) {
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda18 mediaSessionStub$$ExternalSyntheticLambda18 = new MediaSessionStub$$ExternalSyntheticLambda18(1);
        mediaSessionStub$$ExternalSyntheticLambda18.f$0 = f;
        VarHandle.storeStoreFence();
        queueSessionTaskWithPlayerCommand(iMediaController, i, 24, sendSessionResultSuccess(mediaSessionStub$$ExternalSyntheticLambda18));
    }

    @Override // androidx.media3.session.IMediaSession
    public void stop(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        this.connectedControllersManager.getController(iMediaController.asBinder());
    }

    public void stopForControllerInfo(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        queueSessionTaskWithPlayerCommandForControllerInfo(mediaSession$ControllerInfo, i, 3, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void subscribe(IMediaController iMediaController, int i, String str, Bundle bundle) {
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParamsFromBundle;
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "subscribe(): Ignoring empty parentId");
            return;
        }
        if (bundle == null) {
            mediaLibraryService$LibraryParamsFromBundle = null;
        } else {
            try {
                mediaLibraryService$LibraryParamsFromBundle = MediaLibraryService$LibraryParams.fromBundle(bundle);
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for LibraryParams", e);
                return;
            }
        }
        MediaSessionStub$$ExternalSyntheticLambda51 mediaSessionStub$$ExternalSyntheticLambda51 = new MediaSessionStub$$ExternalSyntheticLambda51(0);
        mediaSessionStub$$ExternalSyntheticLambda51.f$0 = str;
        mediaSessionStub$$ExternalSyntheticLambda51.f$1 = mediaLibraryService$LibraryParamsFromBundle;
        VarHandle.storeStoreFence();
        dispatchSessionTaskWithSessionCommand(iMediaController, i, 50001, sendLibraryResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda51));
    }

    @Override // androidx.media3.session.IMediaSession
    public void unmute(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        queueSessionTaskWithPlayerCommand(iMediaController, i, 24, sendSessionResultSuccess((Consumer) new MediaSessionStub$$ExternalSyntheticLambda4(4)));
    }

    @Override // androidx.media3.session.IMediaSession
    public void unsubscribe(IMediaController iMediaController, int i, String str) {
        if (iMediaController == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "unsubscribe(): Ignoring empty parentId");
            return;
        }
        MediaSessionStub$$ExternalSyntheticLambda11 mediaSessionStub$$ExternalSyntheticLambda11 = new MediaSessionStub$$ExternalSyntheticLambda11(0);
        mediaSessionStub$$ExternalSyntheticLambda11.f$0 = str;
        VarHandle.storeStoreFence();
        dispatchSessionTaskWithSessionCommand(iMediaController, i, 50002, sendLibraryResultWhenReady(mediaSessionStub$$ExternalSyntheticLambda11));
    }

    private static <K extends MediaSessionImpl> SessionTask sendSessionResultSuccess(ControllerPlayerTask controllerPlayerTask) {
        MediaSessionStub$$ExternalSyntheticLambda6 mediaSessionStub$$ExternalSyntheticLambda6 = new MediaSessionStub$$ExternalSyntheticLambda6(0);
        mediaSessionStub$$ExternalSyntheticLambda6.f$0 = controllerPlayerTask;
        VarHandle.storeStoreFence();
        return mediaSessionStub$$ExternalSyntheticLambda6;
    }

    public void connect(IMediaController iMediaController, MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        SessionUtil.disconnectIMediaController(iMediaController);
    }

    private <K extends MediaSessionImpl> void dispatchSessionTaskWithSessionCommand(IMediaController iMediaController, int i, SessionCommand sessionCommand, SessionTask sessionTask) {
        dispatchSessionTaskWithSessionCommand(iMediaController, i, sessionCommand, 0, sessionTask);
    }

    private <K extends MediaSessionImpl> void dispatchSessionTaskWithSessionCommand(IMediaController iMediaController, int i, int i2, SessionTask sessionTask) {
        dispatchSessionTaskWithSessionCommand(iMediaController, i, null, i2, sessionTask);
    }

    @Override // androidx.media3.session.IMediaSession
    public void release(IMediaController iMediaController, int i) {
        if (iMediaController == null) {
            return;
        }
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (this.sessionImpl.get() == null) {
            } else {
                throw new ClassCastException();
            }
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }
}
