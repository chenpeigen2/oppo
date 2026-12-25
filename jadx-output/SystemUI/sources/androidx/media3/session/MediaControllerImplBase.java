package androidx.media3.session;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.collection.ArraySet;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Rating;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda1;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.session.IMediaSession;
import androidx.media3.session.IMediaSessionService;
import androidx.media3.session.MediaController;
import androidx.media3.session.PlayerInfo;
import androidx.media3.session.SequencedFutureManager;
import androidx.media3.session.legacy.MediaBrowserCompat;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.ImmutableIntArray;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.lang.invoke.VarHandle;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class MediaControllerImplBase implements MediaController.MediaControllerImpl {
    public SessionToken connectedToken;
    public Bundle connectionHints;
    public Context context;
    public MediaControllerStub controllerStub;
    public long currentPositionMs;
    public ImmutableList customLayoutOriginal;
    public MediaControllerImplBase$$ExternalSyntheticLambda19 deathRecipient;
    public Handler fallbackPlaybackInfoUpdateHandler;
    public FlushCommandQueueHandler flushCommandQueueHandler;
    public IMediaSession iSession;
    public MediaController instance;
    public Player.Commands intersectedPlayerCommands;
    public long lastSetPlayWhenReadyCalledTimeMs;
    public ListenerSet listeners;
    public ImmutableList mediaButtonPreferencesOriginal;
    public SparseArray pendingCustomActionProgressListeners;
    public ArraySet pendingMaskingSequencedFutureNumbers;
    public PlayerInfo pendingPlayerInfo;
    public android.media.session.MediaController platformController;
    public Player.Commands playerCommandsFromPlayer;
    public Player.Commands playerCommandsFromSession;
    public PlayerInfo playerInfo;
    public boolean released;
    public ImmutableList resolvedCustomLayout;
    public ImmutableList resolvedMediaButtonPreferences;
    public SequencedFutureManager sequencedFutureManager;
    public SessionServiceConnection serviceConnection;
    public PendingIntent sessionActivity;
    public SessionCommands sessionCommands;
    public Bundle sessionExtras;
    public SurfaceCallback surfaceCallback;
    public Size surfaceSize;
    public SessionToken token;
    public Surface videoSurface;
    public SurfaceHolder videoSurfaceHolder;
    public TextureView videoTextureView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FlushCommandQueueHandler {
        public Handler handler;
        public /* synthetic */ MediaControllerImplBase this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PeriodInfo {
        public int index;
        public long periodPositionUs;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RemoteSessionTask {
        void run(IMediaSession iMediaSession, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SessionServiceConnection implements ServiceConnection {
        public final Bundle connectionHints;
        public final /* synthetic */ MediaControllerImplBase this$0;

        public SessionServiceConnection(Bundle bundle, MediaControllerImplBase mediaControllerImplBase) {
            this.this$0 = mediaControllerImplBase;
            this.connectionHints = bundle;
        }

        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            MediaController mediaControllerImplBase = this.this$0.getInstance();
            MediaController mediaControllerImplBase2 = this.this$0.getInstance();
            Objects.requireNonNull(mediaControllerImplBase2);
            MediaControllerImplBase$$ExternalSyntheticLambda4 mediaControllerImplBase$$ExternalSyntheticLambda4 = new MediaControllerImplBase$$ExternalSyntheticLambda4(0);
            mediaControllerImplBase$$ExternalSyntheticLambda4.f$0 = mediaControllerImplBase2;
            VarHandle.storeStoreFence();
            mediaControllerImplBase.runOnApplicationLooper(mediaControllerImplBase$$ExternalSyntheticLambda4);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            MediaController mediaControllerImplBase;
            MediaController mediaControllerImplBase2;
            MediaControllerImplBase$$ExternalSyntheticLambda4 mediaControllerImplBase$$ExternalSyntheticLambda4;
            int i = 0;
            try {
                try {
                    if (this.this$0.token.getPackageName().equals(componentName.getPackageName())) {
                        IMediaSessionService iMediaSessionServiceAsInterface = IMediaSessionService.Stub.asInterface(iBinder);
                        if (iMediaSessionServiceAsInterface != null) {
                            iMediaSessionServiceAsInterface.connect(this.this$0.controllerStub, new ConnectionRequest(Process.myPid(), this.this$0.instance.getMaxCommandsForMediaItems(), this.connectionHints, this.this$0.getContext().getPackageName()).toBundle());
                            return;
                        }
                        Log.e("MCImplBase", "Service interface is missing.");
                        mediaControllerImplBase = this.this$0.getInstance();
                        mediaControllerImplBase2 = this.this$0.getInstance();
                        Objects.requireNonNull(mediaControllerImplBase2);
                        mediaControllerImplBase$$ExternalSyntheticLambda4 = new MediaControllerImplBase$$ExternalSyntheticLambda4(i);
                    } else {
                        Log.e("MCImplBase", "Expected connection to " + this.this$0.token.getPackageName() + " but is connected to " + componentName);
                        mediaControllerImplBase = this.this$0.getInstance();
                        mediaControllerImplBase2 = this.this$0.getInstance();
                        Objects.requireNonNull(mediaControllerImplBase2);
                        mediaControllerImplBase$$ExternalSyntheticLambda4 = new MediaControllerImplBase$$ExternalSyntheticLambda4(i);
                    }
                } catch (RemoteException unused) {
                    Log.w("MCImplBase", "Service " + componentName + " has died prematurely");
                    mediaControllerImplBase = this.this$0.getInstance();
                    mediaControllerImplBase2 = this.this$0.getInstance();
                    Objects.requireNonNull(mediaControllerImplBase2);
                    mediaControllerImplBase$$ExternalSyntheticLambda4 = new MediaControllerImplBase$$ExternalSyntheticLambda4(i);
                }
                mediaControllerImplBase$$ExternalSyntheticLambda4.f$0 = mediaControllerImplBase2;
                VarHandle.storeStoreFence();
                mediaControllerImplBase.runOnApplicationLooper(mediaControllerImplBase$$ExternalSyntheticLambda4);
            } catch (Throwable th) {
                MediaController mediaControllerImplBase3 = this.this$0.getInstance();
                MediaController mediaControllerImplBase4 = this.this$0.getInstance();
                Objects.requireNonNull(mediaControllerImplBase4);
                MediaControllerImplBase$$ExternalSyntheticLambda4 mediaControllerImplBase$$ExternalSyntheticLambda42 = new MediaControllerImplBase$$ExternalSyntheticLambda4(i);
                mediaControllerImplBase$$ExternalSyntheticLambda42.f$0 = mediaControllerImplBase4;
                VarHandle.storeStoreFence();
                mediaControllerImplBase3.runOnApplicationLooper(mediaControllerImplBase$$ExternalSyntheticLambda42);
                throw th;
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            MediaController mediaControllerImplBase = this.this$0.getInstance();
            MediaController mediaControllerImplBase2 = this.this$0.getInstance();
            Objects.requireNonNull(mediaControllerImplBase2);
            MediaControllerImplBase$$ExternalSyntheticLambda4 mediaControllerImplBase$$ExternalSyntheticLambda4 = new MediaControllerImplBase$$ExternalSyntheticLambda4(0);
            mediaControllerImplBase$$ExternalSyntheticLambda4.f$0 = mediaControllerImplBase2;
            VarHandle.storeStoreFence();
            mediaControllerImplBase.runOnApplicationLooper(mediaControllerImplBase$$ExternalSyntheticLambda4);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SurfaceCallback implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
        public /* synthetic */ MediaControllerImplBase this$0;

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            TextureView textureView = this.this$0.videoTextureView;
            if (textureView == null || textureView.getSurfaceTexture() != surfaceTexture) {
                return;
            }
            this.this$0.videoSurface = new Surface(surfaceTexture);
            MediaControllerImplBase mediaControllerImplBase = this.this$0;
            mediaControllerImplBase.setVideoSurfaceWithSize(mediaControllerImplBase.videoSurface, i, i2);
            this.this$0.onSurfaceSizeChanged(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            TextureView textureView = this.this$0.videoTextureView;
            if (textureView != null && textureView.getSurfaceTexture() == surfaceTexture) {
                MediaControllerImplBase mediaControllerImplBase = this.this$0;
                mediaControllerImplBase.videoSurface = null;
                mediaControllerImplBase.setVideoSurfaceWithSize(null, 0, 0);
                this.this$0.onSurfaceSizeChanged(0, 0);
            }
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            TextureView textureView = this.this$0.videoTextureView;
            if (textureView != null && textureView.getSurfaceTexture() == surfaceTexture && this.this$0.isConnected()) {
                SessionToken sessionToken = this.this$0.connectedToken;
                sessionToken.getClass();
                if (sessionToken.getInterfaceVersion() >= 8) {
                    MediaControllerImplBase mediaControllerImplBase = this.this$0;
                    MediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0 mediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0 = new MediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0(1);
                    mediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0.f$0 = this;
                    mediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0.f$1 = i;
                    mediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0.f$2 = i2;
                    VarHandle.storeStoreFence();
                    mediaControllerImplBase.dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(mediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0);
                }
                this.this$0.onSurfaceSizeChanged(i, i2);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            MediaControllerImplBase mediaControllerImplBase = this.this$0;
            if (mediaControllerImplBase.videoSurfaceHolder == surfaceHolder && mediaControllerImplBase.isConnected()) {
                SessionToken sessionToken = this.this$0.connectedToken;
                sessionToken.getClass();
                if (sessionToken.getInterfaceVersion() >= 8) {
                    MediaControllerImplBase mediaControllerImplBase2 = this.this$0;
                    MediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0 mediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0 = new MediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0(0);
                    mediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0.f$0 = this;
                    mediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0.f$1 = i2;
                    mediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0.f$2 = i3;
                    VarHandle.storeStoreFence();
                    mediaControllerImplBase2.dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(mediaControllerImplBase$SurfaceCallback$$ExternalSyntheticLambda0);
                }
                this.this$0.onSurfaceSizeChanged(i2, i3);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            MediaControllerImplBase mediaControllerImplBase = this.this$0;
            if (mediaControllerImplBase.videoSurfaceHolder != surfaceHolder) {
                return;
            }
            mediaControllerImplBase.videoSurface = surfaceHolder.getSurface();
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            MediaControllerImplBase mediaControllerImplBase2 = this.this$0;
            mediaControllerImplBase2.setVideoSurfaceWithSize(mediaControllerImplBase2.videoSurface, surfaceFrame.width(), surfaceFrame.height());
            this.this$0.onSurfaceSizeChanged(surfaceFrame.width(), surfaceFrame.height());
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            MediaControllerImplBase mediaControllerImplBase = this.this$0;
            if (mediaControllerImplBase.videoSurfaceHolder != surfaceHolder) {
                return;
            }
            mediaControllerImplBase.videoSurface = null;
            mediaControllerImplBase.setVideoSurfaceWithSize(null, 0, 0);
            this.this$0.onSurfaceSizeChanged(0, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.media3.common.Player.Commands createIntersectedCommandsEnsuringCommandReleaseAvailable(androidx.media3.common.Player.Commands r6, androidx.media3.common.Player.Commands r7) {
        /*
            r0 = 0
            r1 = 1
            if (r6 == 0) goto L40
            androidx.media3.common.FlagSet r6 = r6.flags
            if (r7 != 0) goto L9
            goto L40
        L9:
            android.util.SparseBooleanArray r2 = new android.util.SparseBooleanArray
            r2.<init>()
            r3 = r0
        Lf:
            android.util.SparseBooleanArray r4 = r6.flags
            int r4 = r4.size()
            if (r3 >= r4) goto L2b
            int r4 = r6.get(r3)
            boolean r4 = r7.contains(r4)
            if (r4 == 0) goto L28
            int r4 = r6.get(r3)
            r2.append(r4, r1)
        L28:
            int r3 = r3 + 1
            goto Lf
        L2b:
            androidx.media3.common.Player$Commands r6 = new androidx.media3.common.Player$Commands
            androidx.media3.common.FlagSet r7 = new androidx.media3.common.FlagSet
            r7.<init>()
            r7.flags = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.<init>()
            r6.flags = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            goto L42
        L40:
            androidx.media3.common.Player$Commands r6 = androidx.media3.common.Player.Commands.EMPTY
        L42:
            r7 = 32
            boolean r2 = r6.contains(r7)
            if (r2 == 0) goto L4b
            return r6
        L4b:
            android.util.SparseBooleanArray r2 = new android.util.SparseBooleanArray
            r2.<init>()
            androidx.media3.common.FlagSet r6 = r6.flags
            r3 = r0
        L53:
            android.util.SparseBooleanArray r4 = r6.flags
            int r4 = r4.size()
            if (r3 >= r4) goto L6a
            int r4 = r6.get(r3)
            r5 = 0
            r5 = r5 ^ r1
            com.google.common.base.Preconditions.checkState(r5)
            r2.append(r4, r1)
            int r3 = r3 + 1
            goto L53
        L6a:
            r6 = 0
            r6 = r6 ^ r1
            com.google.common.base.Preconditions.checkState(r6)
            r2.append(r7, r1)
            androidx.media3.common.Player$Commands r6 = new androidx.media3.common.Player$Commands
            r7 = r0 ^ 1
            com.google.common.base.Preconditions.checkState(r7)
            androidx.media3.common.FlagSet r7 = new androidx.media3.common.FlagSet
            r7.<init>()
            r7.flags = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.<init>()
            r6.flags = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.MediaControllerImplBase.createIntersectedCommandsEnsuringCommandReleaseAvailable(androidx.media3.common.Player$Commands, androidx.media3.common.Player$Commands):androidx.media3.common.Player$Commands");
    }

    public static PlayerInfo maskTimelineAndPositionInfo(PlayerInfo playerInfo, Timeline timeline, Player.PositionInfo positionInfo, SessionPositionInfo sessionPositionInfo, int i) {
        return new PlayerInfo.Builder(playerInfo).setTimeline(timeline).setOldPositionInfo(playerInfo.sessionPositionInfo.positionInfo).setNewPositionInfo(positionInfo).setSessionPositionInfo(sessionPositionInfo).setDiscontinuityReason(i).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableList resolveCustomLayout(Bundle bundle, Player.Commands commands, SessionCommands sessionCommands, List list, List list2) {
        int i;
        if (!list2.isEmpty()) {
            return CommandButton.copyWithUnavailableButtonsDisabled(list2, sessionCommands, commands);
        }
        boolean z = (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || commands.containsAny(6, 7)) ? false : true;
        boolean z2 = (bundle.getBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT") || commands.containsAny(8, 9)) ? false : true;
        String str = CommandButton.FIELD_SESSION_COMMAND;
        if (((AbstractCollection) list).isEmpty()) {
            return ImmutableList.of();
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            CommandButton commandButton = (CommandButton) list.get(i4);
            boolean z3 = commandButton.isEnabled;
            ImmutableIntArray immutableIntArray = commandButton.slots;
            if (z3 && commandButton.canExecuteAction()) {
                int i5 = 0;
                while (true) {
                    if (i5 >= immutableIntArray.length() || (i = immutableIntArray.get(i5)) == 6) {
                        break;
                    }
                    if (z && i2 == -1 && i == 2) {
                        i2 = i4;
                        break;
                    }
                    if (z2 && i3 == -1 && i == 3) {
                        i3 = i4;
                        break;
                    }
                    i5++;
                }
            }
        }
        ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        if (i2 != -1) {
            builder.add$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(((CommandButton) list.get(i2)).convertToPredefinedCustomCommandButton(2));
        }
        if (i3 != -1) {
            builder.add$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(((CommandButton) list.get(i3)).convertToPredefinedCustomCommandButton(3));
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            CommandButton commandButton2 = (CommandButton) list.get(i6);
            if (commandButton2.isEnabled && commandButton2.canExecuteAction() && i6 != i2 && i6 != i3 && commandButton2.slots.contains()) {
                builder.add$com$google$common$collect$ImmutableCollection$ArrayBasedBuilder(commandButton2.convertToPredefinedCustomCommandButton(6));
            }
        }
        return builder.build();
    }

    public static ImmutableList resolveMediaButtonPreferences(Bundle bundle, Player.Commands commands, SessionCommands sessionCommands, List list, List list2) {
        if (list.isEmpty()) {
            list = CommandButton.getMediaButtonPreferencesFromCustomLayout(list2, commands, bundle);
        }
        return CommandButton.copyWithUnavailableButtonsDisabled(list, sessionCommands, commands);
    }

    public final void clearSurfacesAndCallbacks() {
        TextureView textureView = this.videoTextureView;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
            this.videoTextureView = null;
        }
        SurfaceHolder surfaceHolder = this.videoSurfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.surfaceCallback);
            this.videoSurfaceHolder = null;
        }
        if (this.videoSurface != null) {
            this.videoSurface = null;
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void connect() {
        SessionToken sessionToken = this.token;
        if (sessionToken.getType() == 0) {
            this.serviceConnection = null;
            Bundle bundle = this.connectionHints;
            Object binder = sessionToken.getBinder();
            binder.getClass();
            try {
                IMediaSession.Stub.asInterface((IBinder) binder).connect(this.controllerStub, this.sequencedFutureManager.obtainNextSequenceNumber(), new ConnectionRequest(Process.myPid(), this.instance.getMaxCommandsForMediaItems(), bundle, this.context.getPackageName()).toBundle());
                return;
            } catch (RemoteException e) {
                Log.w("MCImplBase", "Failed to call connection request.", e);
            }
        } else {
            this.serviceConnection = new SessionServiceConnection(this.connectionHints, this);
            Intent intent = new Intent("androidx.media3.session.MediaSessionService");
            intent.setClassName(sessionToken.getPackageName(), sessionToken.getServiceName());
            try {
                if (this.context.bindService(intent, this.serviceConnection, 4097)) {
                    return;
                }
                Log.w("MCImplBase", "bind to " + sessionToken + " failed");
            } catch (SecurityException e2) {
                Log.w("MCImplBase", "bind to " + sessionToken + " not allowed", e2);
            }
        }
        MediaController mediaControllerImplBase = getInstance();
        MediaController mediaControllerImplBase2 = getInstance();
        Objects.requireNonNull(mediaControllerImplBase2);
        MediaControllerImplBase$$ExternalSyntheticLambda4 mediaControllerImplBase$$ExternalSyntheticLambda4 = new MediaControllerImplBase$$ExternalSyntheticLambda4(0);
        mediaControllerImplBase$$ExternalSyntheticLambda4.f$0 = mediaControllerImplBase2;
        VarHandle.storeStoreFence();
        mediaControllerImplBase.runOnApplicationLooper(mediaControllerImplBase$$ExternalSyntheticLambda4);
    }

    public final ListenableFuture dispatchRemoteSessionTask(IMediaSession iMediaSession, RemoteSessionTask remoteSessionTask, boolean z) {
        SequencedFutureManager.SequencedFuture sequencedFuture;
        if (iMediaSession == null) {
            return Futures.immediateFuture(new SessionResult(-4));
        }
        android.media.session.MediaController mediaController = this.platformController;
        if (mediaController != null) {
            mediaController.getTransportControls().sendCustomAction("androidx.media3.session.SESSION_COMMAND_MEDIA3_PLAY_REQUEST", (Bundle) null);
        }
        SequencedFutureManager sequencedFutureManager = this.sequencedFutureManager;
        SessionResult sessionResult = new SessionResult(1);
        synchronized (sequencedFutureManager.lock) {
            try {
                int iObtainNextSequenceNumber = sequencedFutureManager.obtainNextSequenceNumber();
                sequencedFuture = new SequencedFutureManager.SequencedFuture();
                sequencedFuture.sequenceNumber = iObtainNextSequenceNumber;
                sequencedFuture.resultWhenClosed = sessionResult;
                VarHandle.storeStoreFence();
                if (sequencedFutureManager.isReleased) {
                    sequencedFuture.set(sessionResult);
                } else {
                    sequencedFutureManager.seqToFutureMap.put(Integer.valueOf(iObtainNextSequenceNumber), sequencedFuture);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int sequenceNumber = sequencedFuture.getSequenceNumber();
        if (z) {
            if (this.pendingMaskingSequencedFutureNumbers.isEmpty()) {
                this.pendingPlayerInfo = this.playerInfo;
            }
            this.pendingMaskingSequencedFutureNumbers.add(Integer.valueOf(sequenceNumber));
        }
        try {
            remoteSessionTask.run(iMediaSession, sequenceNumber);
            return sequencedFuture;
        } catch (RemoteException e) {
            Log.w("MCImplBase", "Cannot connect to the service or the session is gone", e);
            this.pendingMaskingSequencedFutureNumbers.remove(Integer.valueOf(sequenceNumber));
            this.sequencedFutureManager.setFutureResult(sequenceNumber, new SessionResult(-100));
            return sequencedFuture;
        }
    }

    public final void dispatchRemoteSessionTaskWithPlayerCommand(RemoteSessionTask remoteSessionTask) {
        FlushCommandQueueHandler flushCommandQueueHandler = this.flushCommandQueueHandler;
        Handler handler = flushCommandQueueHandler.handler;
        if (flushCommandQueueHandler.this$0.iSession != null && !handler.hasMessages(1)) {
            handler.sendEmptyMessage(1);
        }
        dispatchRemoteSessionTask(this.iSession, remoteSessionTask, true);
    }

    public final void dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(RemoteSessionTask remoteSessionTask) {
        FlushCommandQueueHandler flushCommandQueueHandler = this.flushCommandQueueHandler;
        Handler handler = flushCommandQueueHandler.handler;
        if (flushCommandQueueHandler.this$0.iSession != null && !handler.hasMessages(1)) {
            handler.sendEmptyMessage(1);
        }
        ListenableFuture listenableFutureDispatchRemoteSessionTask = dispatchRemoteSessionTask(this.iSession, remoteSessionTask, true);
        try {
            LegacyConversions.getFutureResult(listenableFutureDispatchRemoteSessionTask);
        } catch (ExecutionException e) {
            throw new IllegalStateException(e);
        } catch (TimeoutException e2) {
            if (listenableFutureDispatchRemoteSessionTask instanceof SequencedFutureManager.SequencedFuture) {
                int sequenceNumber = ((SequencedFutureManager.SequencedFuture) listenableFutureDispatchRemoteSessionTask).getSequenceNumber();
                this.pendingMaskingSequencedFutureNumbers.remove(Integer.valueOf(sequenceNumber));
                this.sequencedFutureManager.setFutureResult(sequenceNumber, new SessionResult(-1));
            }
            Log.w("MCImplBase", "Synchronous command takes too long on the session side.", e2);
        }
    }

    public final ListenableFuture dispatchRemoteSessionTaskWithSessionCommandInternal(int i, SessionCommand sessionCommand, RemoteSessionTask remoteSessionTask) {
        IMediaSession iMediaSession = null;
        if (sessionCommand != null) {
            int i2 = sessionCommand.commandCode;
            String str = sessionCommand.customAction;
            Preconditions.checkArgument(i2 == 0);
            if (this.sessionCommands.commands.contains(sessionCommand) || CommandButton.isPredefinedCustomCommandButtonCode(str)) {
                iMediaSession = this.iSession;
            } else {
                Log.w("MCImplBase", "Controller isn't allowed to call custom session command:".concat(str));
            }
        } else {
            Preconditions.checkArgument(i != 0);
            SessionCommands sessionCommands = this.sessionCommands;
            sessionCommands.getClass();
            Preconditions.checkArgument(i != 0, "Use contains(Command) for custom command");
            Iterator<E> it = sessionCommands.commands.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((SessionCommand) it.next()).commandCode == i) {
                    break;
                }
            }
            if (z) {
                iMediaSession = this.iSession;
            } else {
                Log.w("MCImplBase", "Controller isn't allowed to call command, commandCode=" + i);
            }
        }
        return dispatchRemoteSessionTask(iMediaSession, remoteSessionTask, false);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public AudioAttributes getAudioAttributes() {
        return this.playerInfo.audioAttributes;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getAudioSessionId() {
        return this.playerInfo.audioSessionId;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Player.Commands getAvailableCommands() {
        return this.intersectedPlayerCommands;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public SessionCommands getAvailableSessionCommands() {
        return this.sessionCommands;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public IMediaController getBinder() {
        return this.controllerStub;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaBrowserCompat getBrowserCompat() {
        return null;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getBufferedPercentage() {
        return this.playerInfo.sessionPositionInfo.bufferedPercentage;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getBufferedPosition() {
        return this.playerInfo.sessionPositionInfo.bufferedPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public SessionToken getConnectedToken() {
        return this.connectedToken;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Bundle getConnectionHints() {
        return this.connectionHints;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentBufferedPosition() {
        return this.playerInfo.sessionPositionInfo.contentBufferedPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentDuration() {
        return this.playerInfo.sessionPositionInfo.contentDurationMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getContentPosition() {
        SessionPositionInfo sessionPositionInfo = this.playerInfo.sessionPositionInfo;
        return !sessionPositionInfo.isPlayingAd ? getCurrentPosition() : sessionPositionInfo.positionInfo.contentPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Context getContext() {
        return this.context;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentAdGroupIndex() {
        return this.playerInfo.sessionPositionInfo.positionInfo.adGroupIndex;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentAdIndexInAdGroup() {
        return this.playerInfo.sessionPositionInfo.positionInfo.adIndexInAdGroup;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public CueGroup getCurrentCues() {
        return this.playerInfo.cueGroup;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getCurrentLiveOffset() {
        return this.playerInfo.sessionPositionInfo.currentLiveOffsetMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentMediaItemIndex() {
        return this.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getCurrentPeriodIndex() {
        return this.playerInfo.sessionPositionInfo.positionInfo.periodIndex;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getCurrentPosition() {
        long updatedCurrentPositionMs = MediaUtils.getUpdatedCurrentPositionMs(this.playerInfo, this.currentPositionMs, this.lastSetPlayWhenReadyCalledTimeMs, getInstance().getTimeDiffMs());
        this.currentPositionMs = updatedCurrentPositionMs;
        return updatedCurrentPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Timeline getCurrentTimeline() {
        return this.playerInfo.timeline;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Tracks getCurrentTracks() {
        return this.playerInfo.currentTracks;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public ImmutableList<CommandButton> getCustomLayout() {
        return this.resolvedCustomLayout;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public DeviceInfo getDeviceInfo() {
        return this.playerInfo.deviceInfo;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getDeviceVolume() {
        return this.playerInfo.deviceVolume;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getDuration() {
        return this.playerInfo.sessionPositionInfo.durationMs;
    }

    public MediaController getInstance() {
        return this.instance;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getMaxSeekToPreviousPosition() {
        return this.playerInfo.maxSeekToPreviousPositionMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public ImmutableList<CommandButton> getMediaButtonPreferences() {
        return this.resolvedMediaButtonPreferences;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaMetadata getMediaMetadata() {
        return this.playerInfo.mediaMetadata;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getNextMediaItemIndex() {
        if (this.playerInfo.timeline.isEmpty()) {
            return -1;
        }
        Timeline timeline = this.playerInfo.timeline;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        PlayerInfo playerInfo = this.playerInfo;
        int i = playerInfo.repeatMode;
        if (i == 1) {
            i = 0;
        }
        return timeline.getNextWindowIndex(currentMediaItemIndex, i, playerInfo.shuffleModeEnabled);
    }

    public final PeriodInfo getPeriodInfo(Timeline timeline, int i, long j) {
        if (timeline.isEmpty()) {
            return null;
        }
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        if (i == -1 || i >= timeline.getWindowCount()) {
            i = timeline.getFirstWindowIndex(getShuffleModeEnabled());
            j = timeline.getWindow(i, window).getDefaultPositionMs();
        }
        long jMsToUs = Util.msToUs(j);
        Preconditions.checkElementIndex(i, timeline.getWindowCount());
        timeline.getWindow(i, window);
        if (jMsToUs == -9223372036854775807L) {
            jMsToUs = window.getDefaultPositionUs();
            if (jMsToUs == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = window.firstPeriodIndex;
        timeline.getPeriod(i2, period);
        while (i2 < window.lastPeriodIndex && period.positionInWindowUs != jMsToUs) {
            int i3 = i2 + 1;
            if (timeline.getPeriod(i3, period).positionInWindowUs > jMsToUs) {
                break;
            }
            i2 = i3;
        }
        timeline.getPeriod(i2, period);
        long j2 = jMsToUs - period.positionInWindowUs;
        PeriodInfo periodInfo = new PeriodInfo();
        periodInfo.index = i2;
        periodInfo.periodPositionUs = j2;
        VarHandle.storeStoreFence();
        return periodInfo;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean getPlayWhenReady() {
        return this.playerInfo.playWhenReady;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PlaybackParameters getPlaybackParameters() {
        return this.playerInfo.playbackParameters;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPlaybackState() {
        return this.playerInfo.playbackState;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPlaybackSuppressionReason() {
        return this.playerInfo.playbackSuppressionReason;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PlaybackException getPlayerError() {
        return this.playerInfo.playerError;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public MediaMetadata getPlaylistMetadata() {
        return this.playerInfo.playlistMetadata;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getPreviousMediaItemIndex() {
        if (this.playerInfo.timeline.isEmpty()) {
            return -1;
        }
        Timeline timeline = this.playerInfo.timeline;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        PlayerInfo playerInfo = this.playerInfo;
        int i = playerInfo.repeatMode;
        if (i == 1) {
            i = 0;
        }
        return timeline.getPreviousWindowIndex(currentMediaItemIndex, i, playerInfo.shuffleModeEnabled);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public int getRepeatMode() {
        return this.playerInfo.repeatMode;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getSeekBackIncrement() {
        return this.playerInfo.seekBackIncrementMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getSeekForwardIncrement() {
        return this.playerInfo.seekForwardIncrementMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public PendingIntent getSessionActivity() {
        return this.sessionActivity;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Bundle getSessionExtras() {
        return this.sessionExtras;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public boolean getShuffleModeEnabled() {
        return this.playerInfo.shuffleModeEnabled;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public Size getSurfaceSize() {
        return this.surfaceSize;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public long getTotalBufferedDuration() {
        return this.playerInfo.sessionPositionInfo.totalBufferedDurationMs;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public TrackSelectionParameters getTrackSelectionParameters() {
        return this.playerInfo.trackSelectionParameters;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public VideoSize getVideoSize() {
        return this.playerInfo.videoSize;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public float getVolume() {
        return this.playerInfo.volume;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean isConnected() {
        return this.iSession != null;
    }

    public final boolean isPlayerCommandAvailable(int i) {
        if (this.intersectedPlayerCommands.contains(i)) {
            return true;
        }
        Log.w("MCImplBase", "Controller isn't allowed to call command= " + i);
        return false;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final boolean isPlaying() {
        return this.playerInfo.isPlaying;
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void mute() {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(24)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(8);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.volume != 0.0f) {
                this.playerInfo = new PlayerInfo.Builder(playerInfo).setVolume(0.0f).build();
                listenerSet.verifyCurrentThread();
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
                ArrayDeque arrayDeque = listenerSet.queuedEvents;
                ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
                listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
                VarHandle.storeStoreFence();
                arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
                listenerSet.flushEvents();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyPlayerInfoListenersWithReasons(androidx.media3.session.PlayerInfo r5, androidx.media3.session.PlayerInfo r6, java.lang.Integer r7, java.lang.Integer r8, java.lang.Integer r9, java.lang.Integer r10) {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.MediaControllerImplBase.notifyPlayerInfoListenersWithReasons(androidx.media3.session.PlayerInfo, androidx.media3.session.PlayerInfo, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer):void");
    }

    public final void onPlayerInfoChanged(PlayerInfo playerInfo, PlayerInfo.BundlingExclusions bundlingExclusions) {
        if (isConnected()) {
            SessionToken sessionToken = this.connectedToken;
            sessionToken.getClass();
            boolean z = sessionToken.getInterfaceVersion() < 6;
            PlayerInfo playerInfo2 = this.pendingPlayerInfo;
            if (playerInfo2 != null) {
                Player.Commands commands = this.intersectedPlayerCommands;
                SessionToken sessionToken2 = this.connectedToken;
                sessionToken2.getClass();
                this.pendingPlayerInfo = MediaUtils.mergePlayerInfo(playerInfo2, playerInfo, bundlingExclusions, commands, z, sessionToken2);
                if (!this.pendingMaskingSequencedFutureNumbers.isEmpty()) {
                    return;
                }
                playerInfo = this.pendingPlayerInfo;
                bundlingExclusions = PlayerInfo.BundlingExclusions.NONE;
                this.pendingPlayerInfo = null;
            }
            PlayerInfo playerInfo3 = playerInfo;
            PlayerInfo.BundlingExclusions bundlingExclusions2 = bundlingExclusions;
            PlayerInfo playerInfo4 = this.playerInfo;
            Player.Commands commands2 = this.intersectedPlayerCommands;
            SessionToken sessionToken3 = this.connectedToken;
            sessionToken3.getClass();
            PlayerInfo playerInfoMergePlayerInfo = MediaUtils.mergePlayerInfo(playerInfo4, playerInfo3, bundlingExclusions2, commands2, z, sessionToken3);
            this.playerInfo = playerInfoMergePlayerInfo;
            Integer numValueOf = (playerInfo4.oldPositionInfo.equals(playerInfo3.oldPositionInfo) && playerInfo4.newPositionInfo.equals(playerInfo3.newPositionInfo)) ? null : Integer.valueOf(playerInfoMergePlayerInfo.discontinuityReason);
            Integer numValueOf2 = !Objects.equals(playerInfo4.getCurrentMediaItem(), playerInfoMergePlayerInfo.getCurrentMediaItem()) ? Integer.valueOf(playerInfoMergePlayerInfo.mediaItemTransitionReason) : null;
            Integer numValueOf3 = !playerInfo4.timeline.equals(playerInfoMergePlayerInfo.timeline) ? Integer.valueOf(playerInfoMergePlayerInfo.timelineChangeReason) : null;
            int i = playerInfo4.playWhenReadyChangeReason;
            int i2 = playerInfoMergePlayerInfo.playWhenReadyChangeReason;
            notifyPlayerInfoListenersWithReasons(playerInfo4, playerInfoMergePlayerInfo, numValueOf3, (i == i2 && playerInfo4.playWhenReady == playerInfoMergePlayerInfo.playWhenReady) ? null : Integer.valueOf(i2), numValueOf, numValueOf2);
        }
    }

    public final void onSurfaceSizeChanged(int i, int i2) {
        if (this.surfaceSize.getWidth() == i && this.surfaceSize.getHeight() == i2) {
            return;
        }
        this.surfaceSize = new Size(i, i2);
        ListenerSet listenerSet = this.listeners;
        listenerSet.verifyCurrentThread();
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
        ArrayDeque arrayDeque = listenerSet.queuedEvents;
        ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
        listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
        VarHandle.storeStoreFence();
        arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
        listenerSet.flushEvents();
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void pause() {
        if (isPlayerCommandAvailable(1)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(4);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            setPlayWhenReady$1(false);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void play() {
        if (!isPlayerCommandAvailable(1)) {
            Log.w("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
            return;
        }
        MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(5);
        mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
        setPlayWhenReady$1(true);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void prepare() {
        if (isPlayerCommandAvailable(2)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(7);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.playbackState == 1) {
                PlayerInfo playerInfoCopyWithPlaybackState = playerInfo.copyWithPlaybackState(playerInfo.timeline.isEmpty() ? 4 : 2, null);
                PlayerInfo playerInfo2 = this.playerInfo;
                this.playerInfo = playerInfoCopyWithPlaybackState;
                notifyPlayerInfoListenersWithReasons(playerInfo2, playerInfoCopyWithPlaybackState, null, null, null, null);
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void release() {
        IMediaSession iMediaSession = this.iSession;
        if (this.released) {
            return;
        }
        int i = 1;
        this.released = true;
        this.connectedToken = null;
        this.fallbackPlaybackInfoUpdateHandler.removeCallbacksAndMessages(null);
        clearSurfacesAndCallbacks();
        FlushCommandQueueHandler flushCommandQueueHandler = this.flushCommandQueueHandler;
        Handler handler = flushCommandQueueHandler.handler;
        if (handler.hasMessages(1)) {
            try {
                MediaControllerImplBase mediaControllerImplBase = flushCommandQueueHandler.this$0;
                mediaControllerImplBase.iSession.flushCommandQueue(mediaControllerImplBase.controllerStub);
            } catch (RemoteException unused) {
                Log.w("MCImplBase", "Error in sending flushCommandQueue");
            }
        }
        handler.removeCallbacksAndMessages(null);
        this.iSession = null;
        if (iMediaSession != null) {
            int iObtainNextSequenceNumber = this.sequencedFutureManager.obtainNextSequenceNumber();
            try {
                iMediaSession.asBinder().unlinkToDeath(this.deathRecipient, 0);
                iMediaSession.release(this.controllerStub, iObtainNextSequenceNumber);
            } catch (RemoteException unused2) {
            }
        }
        this.listeners.release();
        SequencedFutureManager sequencedFutureManager = this.sequencedFutureManager;
        MediaControllerImplBase$$ExternalSyntheticLambda4 mediaControllerImplBase$$ExternalSyntheticLambda4 = new MediaControllerImplBase$$ExternalSyntheticLambda4(i);
        mediaControllerImplBase$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        synchronized (sequencedFutureManager.lock) {
            try {
                String str = Util.DEVICE_DEBUG_INFO;
                Looper looperMyLooper = Looper.myLooper();
                looperMyLooper.getClass();
                Handler handler2 = new Handler(looperMyLooper, null);
                sequencedFutureManager.releaseCallbackHandler = handler2;
                sequencedFutureManager.pendingLazyReleaseCallback = mediaControllerImplBase$$ExternalSyntheticLambda4;
                if (sequencedFutureManager.seqToFutureMap.isEmpty()) {
                    sequencedFutureManager.release();
                } else {
                    SequencedFutureManager$$ExternalSyntheticLambda0 sequencedFutureManager$$ExternalSyntheticLambda0 = new SequencedFutureManager$$ExternalSyntheticLambda0();
                    sequencedFutureManager$$ExternalSyntheticLambda0.f$0 = sequencedFutureManager;
                    VarHandle.storeStoreFence();
                    handler2.postDelayed(sequencedFutureManager$$ExternalSyntheticLambda0, 30000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekBack() {
        if (isPlayerCommandAvailable(11)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(3);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            seekToInternalByOffset(-getSeekBackIncrement());
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekForward() {
        if (isPlayerCommandAvailable(12)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(11);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            seekToInternalByOffset(getSeekForwardIncrement());
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekTo(long j) {
        if (isPlayerCommandAvailable(5)) {
            MediaControllerImplBase$$ExternalSyntheticLambda6 mediaControllerImplBase$$ExternalSyntheticLambda6 = new MediaControllerImplBase$$ExternalSyntheticLambda6();
            mediaControllerImplBase$$ExternalSyntheticLambda6.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda6.f$1 = j;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda6);
            seekToInternal(getCurrentMediaItemIndex(), j);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToDefaultPosition(int i) {
        if (isPlayerCommandAvailable(10)) {
            int i2 = 0;
            Preconditions.checkArgument(i >= 0);
            MediaControllerImplBase$$ExternalSyntheticLambda0 mediaControllerImplBase$$ExternalSyntheticLambda0 = new MediaControllerImplBase$$ExternalSyntheticLambda0(i2);
            mediaControllerImplBase$$ExternalSyntheticLambda0.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda0);
            seekToInternal(i, -9223372036854775807L);
        }
    }

    public final void seekToInternal(int i, long j) {
        int i2;
        PlayerInfo playerInfoMaskTimelineAndPositionInfo;
        Timeline timeline = this.playerInfo.timeline;
        if ((timeline.isEmpty() || i < timeline.getWindowCount()) && !this.playerInfo.sessionPositionInfo.isPlayingAd) {
            int i3 = getPlaybackState() == 1 ? 1 : 2;
            PlayerInfo playerInfo = this.playerInfo;
            PlayerInfo playerInfoCopyWithPlaybackState = playerInfo.copyWithPlaybackState(i3, playerInfo.playerError);
            PeriodInfo periodInfo = getPeriodInfo(timeline, i, j);
            boolean z = false;
            if (periodInfo == null) {
                Player.PositionInfo positionInfo = new Player.PositionInfo(i, null, i, j != -9223372036854775807L ? j : 0L, j == -9223372036854775807L ? 0L : j, -1, -1);
                PlayerInfo playerInfo2 = this.playerInfo;
                Timeline timeline2 = playerInfo2.timeline;
                boolean z2 = this.playerInfo.sessionPositionInfo.isPlayingAd;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                SessionPositionInfo sessionPositionInfo = this.playerInfo.sessionPositionInfo;
                i2 = 2;
                playerInfoMaskTimelineAndPositionInfo = maskTimelineAndPositionInfo(playerInfo2, timeline2, positionInfo, new SessionPositionInfo(positionInfo, z2, jElapsedRealtime, sessionPositionInfo.durationMs, j == -9223372036854775807L ? 0L : j, 0, 0L, sessionPositionInfo.currentLiveOffsetMs, sessionPositionInfo.contentDurationMs, j == -9223372036854775807L ? 0L : j), 1);
            } else {
                i2 = 2;
                SessionPositionInfo sessionPositionInfo2 = playerInfoCopyWithPlaybackState.sessionPositionInfo;
                Player.PositionInfo positionInfo2 = sessionPositionInfo2.positionInfo;
                Player.PositionInfo positionInfo3 = sessionPositionInfo2.positionInfo;
                int i4 = positionInfo2.periodIndex;
                int i5 = periodInfo.index;
                Timeline.Period period = new Timeline.Period();
                timeline.getPeriod(i4, period);
                Timeline.Period period2 = new Timeline.Period();
                timeline.getPeriod(i5, period2);
                boolean z3 = i4 != i5;
                long j2 = periodInfo.periodPositionUs;
                long jMsToUs = Util.msToUs(getCurrentPosition()) - period.getPositionInWindowUs();
                if (z3 || j2 != jMsToUs) {
                    Preconditions.checkState(positionInfo3.adGroupIndex == -1);
                    Player.PositionInfo positionInfo4 = new Player.PositionInfo(period.windowIndex, positionInfo3.mediaItem, i4, Util.usToMs(period.positionInWindowUs + jMsToUs), Util.usToMs(period.positionInWindowUs + jMsToUs), -1, -1);
                    timeline.getPeriod(i5, period2);
                    Timeline.Window window = new Timeline.Window();
                    timeline.getWindow(period2.windowIndex, window);
                    long jUsToMs = Util.usToMs(period2.positionInWindowUs + j2);
                    Player.PositionInfo positionInfo5 = new Player.PositionInfo(period2.windowIndex, window.mediaItem, i5, jUsToMs, jUsToMs, -1, -1);
                    PlayerInfo playerInfoBuild = new PlayerInfo.Builder(playerInfoCopyWithPlaybackState).setOldPositionInfo(positionInfo4).setNewPositionInfo(positionInfo5).setDiscontinuityReason(1).build();
                    if (z3 || j2 < jMsToUs) {
                        playerInfoCopyWithPlaybackState = playerInfoBuild.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo5, false, SystemClock.elapsedRealtime(), window.getDurationMs(), jUsToMs, MediaUtils.calculateBufferedPercentage(jUsToMs, window.getDurationMs()), 0L, -9223372036854775807L, -9223372036854775807L, jUsToMs));
                    } else {
                        long jMax = Math.max(0L, Util.msToUs(playerInfoBuild.sessionPositionInfo.totalBufferedDurationMs) - (j2 - jMsToUs));
                        long jUsToMs2 = Util.usToMs(period2.positionInWindowUs + j2 + jMax);
                        playerInfoCopyWithPlaybackState = playerInfoBuild.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo5, false, SystemClock.elapsedRealtime(), window.getDurationMs(), jUsToMs2, MediaUtils.calculateBufferedPercentage(jUsToMs2, window.getDurationMs()), Util.usToMs(jMax), -9223372036854775807L, -9223372036854775807L, jUsToMs2));
                    }
                }
                playerInfoMaskTimelineAndPositionInfo = playerInfoCopyWithPlaybackState;
            }
            SessionPositionInfo sessionPositionInfo3 = playerInfoMaskTimelineAndPositionInfo.sessionPositionInfo;
            if (!this.playerInfo.timeline.isEmpty() && sessionPositionInfo3.positionInfo.mediaItemIndex != this.playerInfo.sessionPositionInfo.positionInfo.mediaItemIndex) {
                z = true;
            }
            if (z || sessionPositionInfo3.positionInfo.positionMs != this.playerInfo.sessionPositionInfo.positionInfo.positionMs) {
                Integer numValueOf = z ? Integer.valueOf(i2) : null;
                PlayerInfo playerInfo3 = this.playerInfo;
                this.playerInfo = playerInfoMaskTimelineAndPositionInfo;
                notifyPlayerInfoListenersWithReasons(playerInfo3, playerInfoMaskTimelineAndPositionInfo, null, null, 1, numValueOf);
            }
        }
    }

    public final void seekToInternalByOffset(long j) {
        long currentPosition = getCurrentPosition() + j;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        seekToInternal(getCurrentMediaItemIndex(), Math.max(currentPosition, 0L));
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToNext() {
        if (isPlayerCommandAvailable(9)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(10);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            Timeline currentTimeline = getCurrentTimeline();
            if (currentTimeline.isEmpty() || this.playerInfo.sessionPositionInfo.isPlayingAd) {
                return;
            }
            if (getNextMediaItemIndex() != -1) {
                seekToInternal(getNextMediaItemIndex(), -9223372036854775807L);
                return;
            }
            Timeline.Window window = currentTimeline.getWindow(getCurrentMediaItemIndex(), new Timeline.Window());
            if (!window.isDynamic || window.liveConfiguration == null) {
                return;
            }
            seekToInternal(getCurrentMediaItemIndex(), -9223372036854775807L);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToNextMediaItem() {
        if (isPlayerCommandAvailable(8)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(9);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            if (getNextMediaItemIndex() != -1) {
                seekToInternal(getNextMediaItemIndex(), -9223372036854775807L);
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToPrevious() {
        if (isPlayerCommandAvailable(7)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(2);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            Timeline currentTimeline = getCurrentTimeline();
            if (currentTimeline.isEmpty() || this.playerInfo.sessionPositionInfo.isPlayingAd) {
                return;
            }
            boolean z = getPreviousMediaItemIndex() != -1;
            Timeline.Window window = currentTimeline.getWindow(getCurrentMediaItemIndex(), new Timeline.Window());
            if (window.isDynamic && window.liveConfiguration != null) {
                if (z) {
                    seekToInternal(getPreviousMediaItemIndex(), -9223372036854775807L);
                }
            } else if (!z || getCurrentPosition() > getMaxSeekToPreviousPosition()) {
                seekToInternal(getCurrentMediaItemIndex(), 0L);
            } else {
                seekToInternal(getPreviousMediaItemIndex(), -9223372036854775807L);
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToPreviousMediaItem() {
        if (isPlayerCommandAvailable(6)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(0);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            if (getPreviousMediaItemIndex() != -1) {
                seekToInternal(getPreviousMediaItemIndex(), -9223372036854775807L);
            }
        }
    }

    public final void sendControllerResultWhenReady(int i, ImmediateFuture immediateFuture) {
        MediaControllerImplBase$$ExternalSyntheticLambda38 mediaControllerImplBase$$ExternalSyntheticLambda38 = new MediaControllerImplBase$$ExternalSyntheticLambda38();
        mediaControllerImplBase$$ExternalSyntheticLambda38.f$0 = this;
        mediaControllerImplBase$$ExternalSyntheticLambda38.f$1 = immediateFuture;
        mediaControllerImplBase$$ExternalSyntheticLambda38.f$2 = i;
        VarHandle.storeStoreFence();
        immediateFuture.addListener(MoreExecutors.directExecutor(), mediaControllerImplBase$$ExternalSyntheticLambda38);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final ListenableFuture sendCustomCommand(SessionCommand sessionCommand, Bundle bundle) {
        SessionToken sessionToken = this.connectedToken;
        sessionToken.getClass();
        int i = 0;
        if (sessionToken.getInterfaceVersion() < 7) {
            MediaControllerImplBase$$ExternalSyntheticLambda13 mediaControllerImplBase$$ExternalSyntheticLambda13 = new MediaControllerImplBase$$ExternalSyntheticLambda13(i);
            mediaControllerImplBase$$ExternalSyntheticLambda13.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda13.f$1 = sessionCommand;
            mediaControllerImplBase$$ExternalSyntheticLambda13.f$2 = bundle;
            VarHandle.storeStoreFence();
            return dispatchRemoteSessionTaskWithSessionCommandInternal(0, sessionCommand, mediaControllerImplBase$$ExternalSyntheticLambda13);
        }
        SessionToken sessionToken2 = this.connectedToken;
        sessionToken2.getClass();
        if (sessionToken2.getInterfaceVersion() < 7) {
            return sendCustomCommand(sessionCommand, bundle);
        }
        MediaControllerImplBase$$ExternalSyntheticLambda13 mediaControllerImplBase$$ExternalSyntheticLambda132 = new MediaControllerImplBase$$ExternalSyntheticLambda13(1);
        mediaControllerImplBase$$ExternalSyntheticLambda132.f$0 = this;
        mediaControllerImplBase$$ExternalSyntheticLambda132.f$1 = sessionCommand;
        mediaControllerImplBase$$ExternalSyntheticLambda132.f$2 = bundle;
        VarHandle.storeStoreFence();
        return dispatchRemoteSessionTaskWithSessionCommandInternal(0, sessionCommand, mediaControllerImplBase$$ExternalSyntheticLambda132);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Deprecated
    public void setDeviceMuted(boolean z) {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(26)) {
            MediaControllerImplBase$$ExternalSyntheticLambda16 mediaControllerImplBase$$ExternalSyntheticLambda16 = new MediaControllerImplBase$$ExternalSyntheticLambda16(1);
            mediaControllerImplBase$$ExternalSyntheticLambda16.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda16.f$1 = z;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda16);
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.deviceMuted != z) {
                this.playerInfo = playerInfo.copyWithDeviceVolume(playerInfo.deviceVolume, z);
                listenerSet.queueEvent(30, new MediaControllerImplBase$$ExternalSyntheticLambda11());
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    @Deprecated
    public void setDeviceVolume(int i) {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(25)) {
            MediaControllerImplBase$$ExternalSyntheticLambda0 mediaControllerImplBase$$ExternalSyntheticLambda0 = new MediaControllerImplBase$$ExternalSyntheticLambda0(2);
            mediaControllerImplBase$$ExternalSyntheticLambda0.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda0);
            DeviceInfo deviceInfo = getDeviceInfo();
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.deviceVolume == i || deviceInfo.minVolume > i) {
                return;
            }
            int i2 = deviceInfo.maxVolume;
            if (i2 == 0 || i <= i2) {
                this.playerInfo = playerInfo.copyWithDeviceVolume(i, playerInfo.deviceMuted);
                listenerSet.queueEvent(30, new MediaControllerImplBase$$ExternalSyntheticLambda11());
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItem(MediaItem mediaItem) {
        if (isPlayerCommandAvailable(31)) {
            MediaControllerImplBase$$ExternalSyntheticLambda1 mediaControllerImplBase$$ExternalSyntheticLambda1 = new MediaControllerImplBase$$ExternalSyntheticLambda1(2);
            mediaControllerImplBase$$ExternalSyntheticLambda1.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda1.f$1 = mediaItem;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda1);
            setMediaItemsInternal(Collections.singletonList(mediaItem), true);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setMediaItems(List<MediaItem> list) {
        if (isPlayerCommandAvailable(20)) {
            MediaControllerImplBase$$ExternalSyntheticLambda1 mediaControllerImplBase$$ExternalSyntheticLambda1 = new MediaControllerImplBase$$ExternalSyntheticLambda1(0);
            mediaControllerImplBase$$ExternalSyntheticLambda1.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda1.f$1 = list;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda1);
            setMediaItemsInternal(list, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setMediaItemsInternal(java.util.List r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.session.MediaControllerImplBase.setMediaItemsInternal(java.util.List, boolean):void");
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlayWhenReady(boolean z) {
        if (!isPlayerCommandAvailable(1)) {
            if (z) {
                Log.w("MCImplBase", "Calling play() omitted due to COMMAND_PLAY_PAUSE not being available. If this play command has started the service for instance for playback resumption, this may prevent the service from being started into the foreground.");
            }
        } else {
            MediaControllerImplBase$$ExternalSyntheticLambda16 mediaControllerImplBase$$ExternalSyntheticLambda16 = new MediaControllerImplBase$$ExternalSyntheticLambda16(2);
            mediaControllerImplBase$$ExternalSyntheticLambda16.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda16.f$1 = z;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda16);
            setPlayWhenReady$1(z);
        }
    }

    public final void setPlayWhenReady$1(boolean z) {
        int playbackSuppressionReason = getPlaybackSuppressionReason();
        boolean z2 = false;
        if (playbackSuppressionReason == 1) {
            playbackSuppressionReason = 0;
        }
        PlayerInfo playerInfo = this.playerInfo;
        if (playerInfo.playWhenReady == z && playerInfo.playbackSuppressionReason == playbackSuppressionReason) {
            return;
        }
        this.currentPositionMs = MediaUtils.getUpdatedCurrentPositionMs(playerInfo, this.currentPositionMs, this.lastSetPlayWhenReadyCalledTimeMs, getInstance().getTimeDiffMs());
        this.lastSetPlayWhenReadyCalledTimeMs = SystemClock.elapsedRealtime();
        PlayerInfo playerInfo2 = this.playerInfo;
        playerInfo2.getClass();
        PlayerInfo.Builder playbackSuppressionReason2 = new PlayerInfo.Builder(playerInfo2).setPlayWhenReady(z).setPlayWhenReadyChangeReason(1).setPlaybackSuppressionReason(playbackSuppressionReason);
        if (playerInfo2.playbackState == 3 && z && playbackSuppressionReason == 0) {
            z2 = true;
        }
        PlayerInfo playerInfoBuild = playbackSuppressionReason2.setIsPlaying(z2).build();
        PlayerInfo playerInfo3 = this.playerInfo;
        this.playerInfo = playerInfoBuild;
        notifyPlayerInfoListenersWithReasons(playerInfo3, playerInfoBuild, null, 1, null, null);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(13)) {
            MediaControllerImplBase$$ExternalSyntheticLambda1 mediaControllerImplBase$$ExternalSyntheticLambda1 = new MediaControllerImplBase$$ExternalSyntheticLambda1(5);
            mediaControllerImplBase$$ExternalSyntheticLambda1.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda1.f$1 = playbackParameters;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda1);
            if (this.playerInfo.playbackParameters.equals(playbackParameters)) {
                return;
            }
            PlayerInfo playerInfo = this.playerInfo;
            playerInfo.getClass();
            this.playerInfo = new PlayerInfo.Builder(playerInfo).setPlaybackParameters(playbackParameters).build();
            listenerSet.verifyCurrentThread();
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
            ArrayDeque arrayDeque = listenerSet.queuedEvents;
            ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
            listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
            VarHandle.storeStoreFence();
            arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
            listenerSet.flushEvents();
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaybackSpeed(float f) {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(13)) {
            MediaControllerImplBase$$ExternalSyntheticLambda15 mediaControllerImplBase$$ExternalSyntheticLambda15 = new MediaControllerImplBase$$ExternalSyntheticLambda15(0);
            mediaControllerImplBase$$ExternalSyntheticLambda15.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda15.f$1 = f;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda15);
            PlaybackParameters playbackParameters = this.playerInfo.playbackParameters;
            if (playbackParameters.speed != f) {
                PlaybackParameters playbackParameters2 = new PlaybackParameters(f, playbackParameters.pitch);
                PlayerInfo playerInfo = this.playerInfo;
                playerInfo.getClass();
                this.playerInfo = new PlayerInfo.Builder(playerInfo).setPlaybackParameters(playbackParameters2).build();
                listenerSet.verifyCurrentThread();
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
                ArrayDeque arrayDeque = listenerSet.queuedEvents;
                ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
                listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
                VarHandle.storeStoreFence();
                arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(19)) {
            MediaControllerImplBase$$ExternalSyntheticLambda1 mediaControllerImplBase$$ExternalSyntheticLambda1 = new MediaControllerImplBase$$ExternalSyntheticLambda1(1);
            mediaControllerImplBase$$ExternalSyntheticLambda1.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda1.f$1 = mediaMetadata;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda1);
            if (this.playerInfo.playlistMetadata.equals(mediaMetadata)) {
                return;
            }
            PlayerInfo playerInfo = this.playerInfo;
            playerInfo.getClass();
            this.playerInfo = new PlayerInfo.Builder(playerInfo).setPlaylistMetadata(mediaMetadata).build();
            listenerSet.queueEvent(15, new MediaControllerImplBase$$ExternalSyntheticLambda11());
            listenerSet.flushEvents();
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public ListenableFuture setRating(Rating rating) {
        MediaControllerImplBase$$ExternalSyntheticLambda1 mediaControllerImplBase$$ExternalSyntheticLambda1 = new MediaControllerImplBase$$ExternalSyntheticLambda1(4);
        mediaControllerImplBase$$ExternalSyntheticLambda1.f$0 = this;
        mediaControllerImplBase$$ExternalSyntheticLambda1.f$1 = rating;
        VarHandle.storeStoreFence();
        return dispatchRemoteSessionTaskWithSessionCommandInternal(40010, null, mediaControllerImplBase$$ExternalSyntheticLambda1);
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setRepeatMode(int i) {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(15)) {
            MediaControllerImplBase$$ExternalSyntheticLambda0 mediaControllerImplBase$$ExternalSyntheticLambda0 = new MediaControllerImplBase$$ExternalSyntheticLambda0(1);
            mediaControllerImplBase$$ExternalSyntheticLambda0.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda0);
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.repeatMode != i) {
                this.playerInfo = new PlayerInfo.Builder(playerInfo).setRepeatMode(i).build();
                listenerSet.verifyCurrentThread();
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
                ArrayDeque arrayDeque = listenerSet.queuedEvents;
                ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
                listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
                VarHandle.storeStoreFence();
                arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setShuffleModeEnabled(boolean z) {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(14)) {
            MediaControllerImplBase$$ExternalSyntheticLambda16 mediaControllerImplBase$$ExternalSyntheticLambda16 = new MediaControllerImplBase$$ExternalSyntheticLambda16(0);
            mediaControllerImplBase$$ExternalSyntheticLambda16.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda16.f$1 = z;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda16);
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.shuffleModeEnabled != z) {
                this.playerInfo = new PlayerInfo.Builder(playerInfo).setShuffleModeEnabled(z).build();
                listenerSet.verifyCurrentThread();
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
                ArrayDeque arrayDeque = listenerSet.queuedEvents;
                ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
                listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
                VarHandle.storeStoreFence();
                arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(29)) {
            MediaControllerImplBase$$ExternalSyntheticLambda1 mediaControllerImplBase$$ExternalSyntheticLambda1 = new MediaControllerImplBase$$ExternalSyntheticLambda1(3);
            mediaControllerImplBase$$ExternalSyntheticLambda1.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda1.f$1 = trackSelectionParameters;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda1);
            PlayerInfo playerInfo = this.playerInfo;
            if (trackSelectionParameters != playerInfo.trackSelectionParameters) {
                this.playerInfo = new PlayerInfo.Builder(playerInfo).setTrackSelectionParameters(trackSelectionParameters).build();
                listenerSet.verifyCurrentThread();
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
                ArrayDeque arrayDeque = listenerSet.queuedEvents;
                ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
                listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
                VarHandle.storeStoreFence();
                arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurface(Surface surface) {
        if (isPlayerCommandAvailable(27)) {
            clearSurfacesAndCallbacks();
            this.videoSurface = surface;
            int i = surface == null ? 0 : -1;
            setVideoSurfaceWithSize(surface, i, i);
            onSurfaceSizeChanged(i, i);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        if (isPlayerCommandAvailable(27)) {
            if (surfaceHolder == null) {
                if (isPlayerCommandAvailable(27)) {
                    clearSurfacesAndCallbacks();
                    setVideoSurfaceWithSize(null, 0, 0);
                    onSurfaceSizeChanged(0, 0);
                    return;
                }
                return;
            }
            if (this.videoSurfaceHolder == surfaceHolder) {
                return;
            }
            clearSurfacesAndCallbacks();
            this.videoSurfaceHolder = surfaceHolder;
            surfaceHolder.addCallback(this.surfaceCallback);
            Surface surface = surfaceHolder.getSurface();
            if (surface == null || !surface.isValid()) {
                this.videoSurface = null;
                setVideoSurfaceWithSize(null, 0, 0);
                onSurfaceSizeChanged(0, 0);
            } else {
                this.videoSurface = surface;
                Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
                setVideoSurfaceWithSize(surface, surfaceFrame.width(), surfaceFrame.height());
                onSurfaceSizeChanged(surfaceFrame.width(), surfaceFrame.height());
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        if (isPlayerCommandAvailable(27)) {
            setVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
        }
    }

    public final void setVideoSurfaceWithSize(Surface surface, int i, int i2) {
        if (isConnected()) {
            SessionToken sessionToken = this.connectedToken;
            sessionToken.getClass();
            if (sessionToken.getInterfaceVersion() < 8) {
                MediaControllerImplBase$$ExternalSyntheticLambda1 mediaControllerImplBase$$ExternalSyntheticLambda1 = new MediaControllerImplBase$$ExternalSyntheticLambda1(6);
                mediaControllerImplBase$$ExternalSyntheticLambda1.f$0 = this;
                mediaControllerImplBase$$ExternalSyntheticLambda1.f$1 = surface;
                VarHandle.storeStoreFence();
                dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(mediaControllerImplBase$$ExternalSyntheticLambda1);
                return;
            }
            MediaControllerImplBase$$ExternalSyntheticLambda7 mediaControllerImplBase$$ExternalSyntheticLambda7 = new MediaControllerImplBase$$ExternalSyntheticLambda7();
            mediaControllerImplBase$$ExternalSyntheticLambda7.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda7.f$1 = surface;
            mediaControllerImplBase$$ExternalSyntheticLambda7.f$2 = i;
            mediaControllerImplBase$$ExternalSyntheticLambda7.f$3 = i2;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommandAndWaitForFuture(mediaControllerImplBase$$ExternalSyntheticLambda7);
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVideoTextureView(TextureView textureView) {
        if (isPlayerCommandAvailable(27)) {
            if (textureView == null) {
                if (isPlayerCommandAvailable(27)) {
                    clearSurfacesAndCallbacks();
                    setVideoSurfaceWithSize(null, 0, 0);
                    onSurfaceSizeChanged(0, 0);
                    return;
                }
                return;
            }
            if (this.videoTextureView == textureView) {
                return;
            }
            clearSurfacesAndCallbacks();
            this.videoTextureView = textureView;
            textureView.setSurfaceTextureListener(this.surfaceCallback);
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            if (surfaceTexture == null) {
                setVideoSurfaceWithSize(null, 0, 0);
                onSurfaceSizeChanged(0, 0);
            } else {
                Surface surface = new Surface(surfaceTexture);
                this.videoSurface = surface;
                setVideoSurfaceWithSize(surface, textureView.getWidth(), textureView.getHeight());
                onSurfaceSizeChanged(textureView.getWidth(), textureView.getHeight());
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public void setVolume(float f) {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(24)) {
            MediaControllerImplBase$$ExternalSyntheticLambda15 mediaControllerImplBase$$ExternalSyntheticLambda15 = new MediaControllerImplBase$$ExternalSyntheticLambda15(1);
            mediaControllerImplBase$$ExternalSyntheticLambda15.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda15.f$1 = f;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda15);
            PlayerInfo playerInfo = this.playerInfo;
            if (playerInfo.volume != f) {
                this.playerInfo = new PlayerInfo.Builder(playerInfo).setVolume(f).build();
                listenerSet.verifyCurrentThread();
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
                ArrayDeque arrayDeque = listenerSet.queuedEvents;
                ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
                listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
                VarHandle.storeStoreFence();
                arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void stop() {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(3)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(6);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            PlayerInfo playerInfo = this.playerInfo;
            SessionPositionInfo sessionPositionInfo = this.playerInfo.sessionPositionInfo;
            Player.PositionInfo positionInfo = sessionPositionInfo.positionInfo;
            boolean z = sessionPositionInfo.isPlayingAd;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            SessionPositionInfo sessionPositionInfo2 = this.playerInfo.sessionPositionInfo;
            long j = sessionPositionInfo2.durationMs;
            long j2 = sessionPositionInfo2.positionInfo.positionMs;
            int iCalculateBufferedPercentage = MediaUtils.calculateBufferedPercentage(j2, j);
            SessionPositionInfo sessionPositionInfo3 = this.playerInfo.sessionPositionInfo;
            PlayerInfo playerInfoCopyWithSessionPositionInfo = playerInfo.copyWithSessionPositionInfo(new SessionPositionInfo(positionInfo, z, jElapsedRealtime, j, j2, iCalculateBufferedPercentage, 0L, sessionPositionInfo3.currentLiveOffsetMs, sessionPositionInfo3.contentDurationMs, sessionPositionInfo3.positionInfo.positionMs));
            this.playerInfo = playerInfoCopyWithSessionPositionInfo;
            if (playerInfoCopyWithSessionPositionInfo.playbackState != 1) {
                this.playerInfo = playerInfoCopyWithSessionPositionInfo.copyWithPlaybackState(1, playerInfoCopyWithSessionPositionInfo.playerError);
                listenerSet.queueEvent(4, new MediaControllerImplBase$$ExternalSyntheticLambda11());
                listenerSet.flushEvents();
            }
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void unmute() {
        ListenerSet listenerSet = this.listeners;
        if (isPlayerCommandAvailable(24)) {
            float f = this.playerInfo.unmuteVolume;
            MediaControllerImplBase$$ExternalSyntheticLambda15 mediaControllerImplBase$$ExternalSyntheticLambda15 = new MediaControllerImplBase$$ExternalSyntheticLambda15(2);
            mediaControllerImplBase$$ExternalSyntheticLambda15.f$0 = this;
            mediaControllerImplBase$$ExternalSyntheticLambda15.f$1 = f;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda15);
            PlayerInfo playerInfo = this.playerInfo;
            float f2 = playerInfo.volume;
            if (f2 == playerInfo.unmuteVolume || f2 != 0.0f) {
                return;
            }
            this.playerInfo = new PlayerInfo.Builder(playerInfo).setVolume(f).build();
            listenerSet.verifyCurrentThread();
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
            ArrayDeque arrayDeque = listenerSet.queuedEvents;
            ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
            listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
            VarHandle.storeStoreFence();
            arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
            listenerSet.flushEvents();
        }
    }

    @Override // androidx.media3.session.MediaController.MediaControllerImpl
    public final void seekToDefaultPosition() {
        if (isPlayerCommandAvailable(4)) {
            MediaControllerImplBase$$ExternalSyntheticLambda2 mediaControllerImplBase$$ExternalSyntheticLambda2 = new MediaControllerImplBase$$ExternalSyntheticLambda2(1);
            mediaControllerImplBase$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            dispatchRemoteSessionTaskWithPlayerCommand(mediaControllerImplBase$$ExternalSyntheticLambda2);
            seekToInternal(getCurrentMediaItemIndex(), -9223372036854775807L);
        }
    }
}
