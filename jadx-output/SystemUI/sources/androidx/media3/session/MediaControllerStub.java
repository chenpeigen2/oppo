package androidx.media3.session;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.media3.common.Player;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda1;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.IMediaController;
import androidx.media3.session.MediaController;
import androidx.media3.session.PlayerInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ImmediateFuture;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
class MediaControllerStub extends IMediaController.Stub {
    private static final String TAG = "MediaControllerStub";
    public static final int VERSION_INT = 8;
    private final WeakReference<MediaControllerImplBase> controller;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ControllerTask {
        void run(MediaControllerImplBase mediaControllerImplBase);
    }

    public MediaControllerStub(MediaControllerImplBase mediaControllerImplBase) {
        this.controller = new WeakReference<>(mediaControllerImplBase);
    }

    private <T extends MediaControllerImplBase> void dispatchControllerTaskOnHandler(ControllerTask controllerTask) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaControllerImplBase mediaControllerImplBase = this.controller.get();
            if (mediaControllerImplBase == null) {
                return;
            }
            Handler handler = mediaControllerImplBase.getInstance().applicationHandler;
            MediaControllerStub$$ExternalSyntheticLambda18 mediaControllerStub$$ExternalSyntheticLambda18 = new MediaControllerStub$$ExternalSyntheticLambda18();
            mediaControllerStub$$ExternalSyntheticLambda18.f$0 = mediaControllerImplBase;
            mediaControllerStub$$ExternalSyntheticLambda18.f$1 = controllerTask;
            VarHandle.storeStoreFence();
            Util.postOrRun(handler, mediaControllerStub$$ExternalSyntheticLambda18);
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    private int getSessionInterfaceVersion() {
        SessionToken connectedToken;
        MediaControllerImplBase mediaControllerImplBase = this.controller.get();
        if (mediaControllerImplBase == null || (connectedToken = mediaControllerImplBase.getConnectedToken()) == null) {
            return -1;
        }
        return connectedToken.getInterfaceVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$dispatchControllerTaskOnHandler$18(MediaControllerImplBase mediaControllerImplBase, ControllerTask controllerTask) {
        if (mediaControllerImplBase.released) {
            return;
        }
        controllerTask.run(mediaControllerImplBase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onAvailableCommandsChangedFromPlayer$7(Player.Commands commands, MediaControllerImplBase mediaControllerImplBase) {
        boolean z;
        boolean z2;
        if (mediaControllerImplBase.isConnected() && !Objects.equals(mediaControllerImplBase.playerCommandsFromPlayer, commands)) {
            mediaControllerImplBase.playerCommandsFromPlayer = commands;
            Player.Commands commands2 = mediaControllerImplBase.intersectedPlayerCommands;
            Player.Commands commandsCreateIntersectedCommandsEnsuringCommandReleaseAvailable = MediaControllerImplBase.createIntersectedCommandsEnsuringCommandReleaseAvailable(mediaControllerImplBase.playerCommandsFromSession, commands);
            mediaControllerImplBase.intersectedPlayerCommands = commandsCreateIntersectedCommandsEnsuringCommandReleaseAvailable;
            if (commandsCreateIntersectedCommandsEnsuringCommandReleaseAvailable.equals(commands2)) {
                z = false;
                z2 = false;
            } else {
                ImmutableList immutableList = mediaControllerImplBase.resolvedMediaButtonPreferences;
                ImmutableList immutableList2 = mediaControllerImplBase.resolvedCustomLayout;
                ImmutableList immutableListResolveMediaButtonPreferences = MediaControllerImplBase.resolveMediaButtonPreferences(mediaControllerImplBase.sessionExtras, mediaControllerImplBase.intersectedPlayerCommands, mediaControllerImplBase.sessionCommands, mediaControllerImplBase.mediaButtonPreferencesOriginal, mediaControllerImplBase.customLayoutOriginal);
                mediaControllerImplBase.resolvedMediaButtonPreferences = immutableListResolveMediaButtonPreferences;
                mediaControllerImplBase.resolvedCustomLayout = MediaControllerImplBase.resolveCustomLayout(mediaControllerImplBase.sessionExtras, mediaControllerImplBase.intersectedPlayerCommands, mediaControllerImplBase.sessionCommands, immutableListResolveMediaButtonPreferences, mediaControllerImplBase.customLayoutOriginal);
                z = !mediaControllerImplBase.resolvedMediaButtonPreferences.equals(immutableList);
                z2 = !mediaControllerImplBase.resolvedCustomLayout.equals(immutableList2);
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.verifyCurrentThread();
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
                ArrayDeque arrayDeque = listenerSet.queuedEvents;
                ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
                listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
                VarHandle.storeStoreFence();
                arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
                listenerSet.flushEvents();
            }
            if (z2) {
                MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
                mediaControllerImplBase2.getClass();
                Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase2.getApplicationLooper());
                MediaController.Listener listener = mediaControllerImplBase2.listener;
                mediaControllerImplBase.getInstance();
                listener.getClass();
            }
            if (z) {
                MediaController mediaControllerImplBase3 = mediaControllerImplBase.getInstance();
                mediaControllerImplBase3.getClass();
                Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase3.getApplicationLooper());
                MediaController.Listener listener2 = mediaControllerImplBase3.listener;
                mediaControllerImplBase.getInstance();
                listener2.getClass();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onAvailableCommandsChangedFromSession$6(SessionCommands sessionCommands, Player.Commands commands, MediaControllerImplBase mediaControllerImplBase) {
        boolean z;
        boolean z2;
        boolean z3;
        if (mediaControllerImplBase.isConnected()) {
            boolean zEquals = Objects.equals(mediaControllerImplBase.playerCommandsFromSession, commands);
            boolean zEquals2 = Objects.equals(mediaControllerImplBase.sessionCommands, sessionCommands);
            if (zEquals && zEquals2) {
                return;
            }
            mediaControllerImplBase.sessionCommands = sessionCommands;
            if (zEquals) {
                z = false;
            } else {
                mediaControllerImplBase.playerCommandsFromSession = commands;
                Player.Commands commands2 = mediaControllerImplBase.intersectedPlayerCommands;
                Player.Commands commandsCreateIntersectedCommandsEnsuringCommandReleaseAvailable = MediaControllerImplBase.createIntersectedCommandsEnsuringCommandReleaseAvailable(commands, mediaControllerImplBase.playerCommandsFromPlayer);
                mediaControllerImplBase.intersectedPlayerCommands = commandsCreateIntersectedCommandsEnsuringCommandReleaseAvailable;
                z = !commandsCreateIntersectedCommandsEnsuringCommandReleaseAvailable.equals(commands2);
            }
            if (!zEquals2 || z) {
                ImmutableList immutableList = mediaControllerImplBase.resolvedMediaButtonPreferences;
                ImmutableList immutableList2 = mediaControllerImplBase.resolvedCustomLayout;
                ImmutableList immutableListResolveMediaButtonPreferences = MediaControllerImplBase.resolveMediaButtonPreferences(mediaControllerImplBase.sessionExtras, mediaControllerImplBase.intersectedPlayerCommands, sessionCommands, mediaControllerImplBase.mediaButtonPreferencesOriginal, mediaControllerImplBase.customLayoutOriginal);
                mediaControllerImplBase.resolvedMediaButtonPreferences = immutableListResolveMediaButtonPreferences;
                mediaControllerImplBase.resolvedCustomLayout = MediaControllerImplBase.resolveCustomLayout(mediaControllerImplBase.sessionExtras, mediaControllerImplBase.intersectedPlayerCommands, sessionCommands, immutableListResolveMediaButtonPreferences, mediaControllerImplBase.customLayoutOriginal);
                z2 = !mediaControllerImplBase.resolvedMediaButtonPreferences.equals(immutableList);
                z3 = !mediaControllerImplBase.resolvedCustomLayout.equals(immutableList2);
            } else {
                z2 = false;
                z3 = false;
            }
            if (z) {
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.verifyCurrentThread();
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
                ArrayDeque arrayDeque = listenerSet.queuedEvents;
                ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
                listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
                VarHandle.storeStoreFence();
                arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
                listenerSet.flushEvents();
            }
            if (!zEquals2) {
                MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
                mediaControllerImplBase2.getClass();
                Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase2.getApplicationLooper());
                MediaController.Listener listener = mediaControllerImplBase2.listener;
                mediaControllerImplBase.getInstance();
                listener.getClass();
            }
            if (z3) {
                MediaController mediaControllerImplBase3 = mediaControllerImplBase.getInstance();
                mediaControllerImplBase3.getClass();
                Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase3.getApplicationLooper());
                MediaController.Listener listener2 = mediaControllerImplBase3.listener;
                mediaControllerImplBase.getInstance();
                listener2.getClass();
            }
            if (z2) {
                MediaController mediaControllerImplBase4 = mediaControllerImplBase.getInstance();
                mediaControllerImplBase4.getClass();
                Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase4.getApplicationLooper());
                MediaController.Listener listener3 = mediaControllerImplBase4.listener;
                mediaControllerImplBase.getInstance();
                listener3.getClass();
            }
        }
    }

    private static /* synthetic */ void lambda$onChildrenChanged$17(String str, int i, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, MediaBrowserImplBase mediaBrowserImplBase) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static void lambda$onConnected$0(ConnectionState connectionState, MediaControllerImplBase mediaControllerImplBase) throws RemoteException {
        SessionToken sessionToken = mediaControllerImplBase.token;
        if (mediaControllerImplBase.iSession != null) {
            Log.e("MCImplBase", "Cannot be notified about the connection result many times. Probably a bug or malicious app.");
            mediaControllerImplBase.getInstance().release();
            return;
        }
        IMediaSession iMediaSession = connectionState.sessionBinder;
        ImmutableList immutableList = connectionState.commandButtonsForMediaItems;
        mediaControllerImplBase.iSession = iMediaSession;
        mediaControllerImplBase.sessionActivity = connectionState.sessionActivity;
        mediaControllerImplBase.sessionCommands = connectionState.sessionCommands;
        Player.Commands commands = connectionState.playerCommandsFromSession;
        mediaControllerImplBase.playerCommandsFromSession = commands;
        Player.Commands commands2 = connectionState.playerCommandsFromPlayer;
        mediaControllerImplBase.playerCommandsFromPlayer = commands2;
        Player.Commands commandsCreateIntersectedCommandsEnsuringCommandReleaseAvailable = MediaControllerImplBase.createIntersectedCommandsEnsuringCommandReleaseAvailable(commands, commands2);
        mediaControllerImplBase.intersectedPlayerCommands = commandsCreateIntersectedCommandsEnsuringCommandReleaseAvailable;
        ImmutableList immutableList2 = connectionState.customLayout;
        mediaControllerImplBase.customLayoutOriginal = immutableList2;
        ImmutableList immutableList3 = connectionState.mediaButtonPreferences;
        mediaControllerImplBase.mediaButtonPreferencesOriginal = immutableList3;
        ImmutableList immutableListResolveMediaButtonPreferences = MediaControllerImplBase.resolveMediaButtonPreferences(connectionState.sessionExtras, commandsCreateIntersectedCommandsEnsuringCommandReleaseAvailable, mediaControllerImplBase.sessionCommands, immutableList3, immutableList2);
        mediaControllerImplBase.resolvedMediaButtonPreferences = immutableListResolveMediaButtonPreferences;
        mediaControllerImplBase.resolvedCustomLayout = MediaControllerImplBase.resolveCustomLayout(connectionState.sessionExtras, mediaControllerImplBase.intersectedPlayerCommands, mediaControllerImplBase.sessionCommands, immutableListResolveMediaButtonPreferences, mediaControllerImplBase.customLayoutOriginal);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        for (int i = 0; i < immutableList.size(); i++) {
            CommandButton commandButton = (CommandButton) immutableList.get(i);
            SessionCommand sessionCommand = commandButton.sessionCommand;
            if (sessionCommand != null && sessionCommand.commandCode == 0) {
                builder.put(sessionCommand.customAction, commandButton);
            }
        }
        builder.buildOrThrow();
        mediaControllerImplBase.playerInfo = connectionState.playerInfo;
        MediaSession.Token platformToken = connectionState.platformToken;
        if (platformToken == null) {
            platformToken = sessionToken.getPlatformToken();
        }
        if (platformToken != null) {
            mediaControllerImplBase.platformController = new android.media.session.MediaController(mediaControllerImplBase.context, platformToken);
        }
        try {
            iMediaSession.asBinder().linkToDeath(mediaControllerImplBase.deathRecipient, 0);
            int uid = sessionToken.getUid();
            int i2 = connectionState.libraryVersion;
            int i3 = connectionState.sessionInterfaceVersion;
            String packageName = sessionToken.getPackageName();
            Bundle bundle = connectionState.tokenExtras;
            SessionToken sessionToken2 = new SessionToken();
            packageName.getClass();
            IBinder iBinderAsBinder = iMediaSession.asBinder();
            bundle.getClass();
            sessionToken2.impl = new SessionTokenImplBase(uid, 0, i2, i3, packageName, "", null, iBinderAsBinder, bundle, platformToken);
            mediaControllerImplBase.connectedToken = sessionToken2;
            mediaControllerImplBase.sessionExtras = connectionState.sessionExtras;
            mediaControllerImplBase.getInstance().notifyAccepted();
        } catch (RemoteException unused) {
            mediaControllerImplBase.getInstance().release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onCustomCommand$8(int i, SessionCommand sessionCommand, Bundle bundle, MediaControllerImplBase mediaControllerImplBase) {
        if (mediaControllerImplBase.isConnected()) {
            MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
            mediaControllerImplBase2.getClass();
            Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase2.getApplicationLooper());
            MediaController.Listener listener = mediaControllerImplBase2.listener;
            mediaControllerImplBase.getInstance();
            listener.getClass();
            mediaControllerImplBase.sendControllerResultWhenReady(i, MediaController.Listener.onCustomCommand());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onCustomCommandProgressUpdate$9(int i, SessionCommand sessionCommand, Bundle bundle, Bundle bundle2, MediaControllerImplBase mediaControllerImplBase) {
        if (mediaControllerImplBase.isConnected() && mediaControllerImplBase.pendingCustomActionProgressListeners.get(i) != null) {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDisconnected$1(MediaControllerImplBase mediaControllerImplBase) {
        MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
        MediaController mediaControllerImplBase3 = mediaControllerImplBase.getInstance();
        Objects.requireNonNull(mediaControllerImplBase3);
        MediaControllerImplBase$$ExternalSyntheticLambda4 mediaControllerImplBase$$ExternalSyntheticLambda4 = new MediaControllerImplBase$$ExternalSyntheticLambda4(0);
        mediaControllerImplBase$$ExternalSyntheticLambda4.f$0 = mediaControllerImplBase3;
        VarHandle.storeStoreFence();
        mediaControllerImplBase2.runOnApplicationLooper(mediaControllerImplBase$$ExternalSyntheticLambda4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onError$14(int i, SessionError sessionError, MediaControllerImplBase mediaControllerImplBase) {
        if (mediaControllerImplBase.isConnected()) {
            MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
            mediaControllerImplBase2.getClass();
            Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase2.getApplicationLooper());
            MediaController.Listener listener = mediaControllerImplBase2.listener;
            mediaControllerImplBase.getInstance();
            listener.getClass();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onExtrasChanged$13(Bundle bundle, MediaControllerImplBase mediaControllerImplBase) {
        if (mediaControllerImplBase.isConnected()) {
            ImmutableList immutableList = mediaControllerImplBase.resolvedMediaButtonPreferences;
            ImmutableList immutableList2 = mediaControllerImplBase.resolvedCustomLayout;
            mediaControllerImplBase.sessionExtras = bundle;
            ImmutableList immutableListResolveMediaButtonPreferences = MediaControllerImplBase.resolveMediaButtonPreferences(bundle, mediaControllerImplBase.intersectedPlayerCommands, mediaControllerImplBase.sessionCommands, mediaControllerImplBase.mediaButtonPreferencesOriginal, mediaControllerImplBase.customLayoutOriginal);
            mediaControllerImplBase.resolvedMediaButtonPreferences = immutableListResolveMediaButtonPreferences;
            mediaControllerImplBase.resolvedCustomLayout = MediaControllerImplBase.resolveCustomLayout(mediaControllerImplBase.sessionExtras, mediaControllerImplBase.intersectedPlayerCommands, mediaControllerImplBase.sessionCommands, immutableListResolveMediaButtonPreferences, mediaControllerImplBase.customLayoutOriginal);
            boolean zEquals = mediaControllerImplBase.resolvedMediaButtonPreferences.equals(immutableList);
            boolean zEquals2 = mediaControllerImplBase.resolvedCustomLayout.equals(immutableList2);
            MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
            mediaControllerImplBase2.getClass();
            Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase2.getApplicationLooper());
            MediaController.Listener listener = mediaControllerImplBase2.listener;
            mediaControllerImplBase.getInstance();
            listener.getClass();
            if (!zEquals2) {
                mediaControllerImplBase.getInstance();
            }
            if (zEquals) {
                return;
            }
            mediaControllerImplBase.getInstance();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onPeriodicSessionPositionInfoChanged$11(SessionPositionInfo sessionPositionInfo, MediaControllerImplBase mediaControllerImplBase) {
        if (mediaControllerImplBase.isConnected() && mediaControllerImplBase.pendingMaskingSequencedFutureNumbers.isEmpty()) {
            PlayerInfo playerInfo = mediaControllerImplBase.playerInfo;
            SessionPositionInfo sessionPositionInfo2 = playerInfo.sessionPositionInfo;
            if (sessionPositionInfo2.eventTimeMs < sessionPositionInfo.eventTimeMs) {
                Player.PositionInfo positionInfo = sessionPositionInfo.positionInfo;
                int i = positionInfo.mediaItemIndex;
                Player.PositionInfo positionInfo2 = sessionPositionInfo2.positionInfo;
                if (i == positionInfo2.mediaItemIndex && positionInfo.periodIndex == positionInfo2.periodIndex && positionInfo.adGroupIndex == positionInfo2.adGroupIndex && positionInfo.adIndexInAdGroup == positionInfo2.adIndexInAdGroup) {
                    mediaControllerImplBase.playerInfo = playerInfo.copyWithSessionPositionInfo(sessionPositionInfo);
                }
            }
        }
    }

    private static /* synthetic */ void lambda$onSearchResultChanged$16(String str, int i, MediaLibraryService$LibraryParams mediaLibraryService$LibraryParams, MediaBrowserImplBase mediaBrowserImplBase) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onSessionActivityChanged$10(int i, PendingIntent pendingIntent, MediaControllerImplBase mediaControllerImplBase) {
        if (!mediaControllerImplBase.isConnected() || Objects.equals(mediaControllerImplBase.sessionActivity, pendingIntent)) {
            return;
        }
        mediaControllerImplBase.sessionActivity = pendingIntent;
        MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
        mediaControllerImplBase2.getClass();
        Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase2.getApplicationLooper());
        MediaController.Listener listener = mediaControllerImplBase2.listener;
        mediaControllerImplBase.getInstance();
        listener.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onSetCustomLayout$3(int i, List list, MediaControllerImplBase mediaControllerImplBase) {
        if (mediaControllerImplBase.isConnected()) {
            ImmutableList immutableList = mediaControllerImplBase.resolvedMediaButtonPreferences;
            ImmutableList immutableList2 = mediaControllerImplBase.resolvedCustomLayout;
            mediaControllerImplBase.customLayoutOriginal = ImmutableList.copyOf((Collection) list);
            ImmutableList immutableList3 = mediaControllerImplBase.mediaButtonPreferencesOriginal;
            ImmutableList immutableListResolveMediaButtonPreferences = MediaControllerImplBase.resolveMediaButtonPreferences(mediaControllerImplBase.sessionExtras, mediaControllerImplBase.intersectedPlayerCommands, mediaControllerImplBase.sessionCommands, immutableList3, list);
            mediaControllerImplBase.resolvedMediaButtonPreferences = immutableListResolveMediaButtonPreferences;
            mediaControllerImplBase.resolvedCustomLayout = MediaControllerImplBase.resolveCustomLayout(mediaControllerImplBase.sessionExtras, mediaControllerImplBase.intersectedPlayerCommands, mediaControllerImplBase.sessionCommands, immutableListResolveMediaButtonPreferences, list);
            boolean zEquals = mediaControllerImplBase.resolvedMediaButtonPreferences.equals(immutableList);
            boolean zEquals2 = mediaControllerImplBase.resolvedCustomLayout.equals(immutableList2);
            MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
            mediaControllerImplBase2.getClass();
            Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase2.getApplicationLooper());
            MediaController.Listener listener = mediaControllerImplBase2.listener;
            mediaControllerImplBase.getInstance();
            listener.getClass();
            ImmediateFuture immediateFutureOnSetCustomLayout = MediaController.Listener.onSetCustomLayout();
            if (!zEquals2) {
                mediaControllerImplBase.getInstance();
            }
            if (!zEquals) {
                mediaControllerImplBase.getInstance();
            }
            mediaControllerImplBase.sendControllerResultWhenReady(i, immediateFutureOnSetCustomLayout);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$onSetMediaButtonPreferences$5(int i, ImmutableList immutableList, MediaControllerImplBase mediaControllerImplBase) {
        if (mediaControllerImplBase.isConnected()) {
            ImmutableList immutableList2 = mediaControllerImplBase.resolvedMediaButtonPreferences;
            ImmutableList immutableList3 = mediaControllerImplBase.resolvedCustomLayout;
            mediaControllerImplBase.mediaButtonPreferencesOriginal = ImmutableList.copyOf((Collection) immutableList);
            ImmutableList immutableList4 = mediaControllerImplBase.customLayoutOriginal;
            ImmutableList immutableListResolveMediaButtonPreferences = MediaControllerImplBase.resolveMediaButtonPreferences(mediaControllerImplBase.sessionExtras, mediaControllerImplBase.intersectedPlayerCommands, mediaControllerImplBase.sessionCommands, immutableList, immutableList4);
            mediaControllerImplBase.resolvedMediaButtonPreferences = immutableListResolveMediaButtonPreferences;
            mediaControllerImplBase.resolvedCustomLayout = MediaControllerImplBase.resolveCustomLayout(mediaControllerImplBase.sessionExtras, mediaControllerImplBase.intersectedPlayerCommands, mediaControllerImplBase.sessionCommands, immutableListResolveMediaButtonPreferences, mediaControllerImplBase.customLayoutOriginal);
            boolean zEquals = mediaControllerImplBase.resolvedMediaButtonPreferences.equals(immutableList2);
            boolean zEquals2 = mediaControllerImplBase.resolvedCustomLayout.equals(immutableList3);
            MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
            mediaControllerImplBase2.getClass();
            Preconditions.checkState(Looper.myLooper() == mediaControllerImplBase2.getApplicationLooper());
            MediaController.Listener listener = mediaControllerImplBase2.listener;
            mediaControllerImplBase.getInstance();
            listener.getClass();
            ImmediateFuture immediateFutureOnSetCustomLayout = MediaController.Listener.onSetCustomLayout();
            if (!zEquals2) {
                mediaControllerImplBase.getInstance();
            }
            if (!zEquals) {
                mediaControllerImplBase.getInstance();
            }
            mediaControllerImplBase.sendControllerResultWhenReady(i, immediateFutureOnSetCustomLayout);
        }
    }

    private <T> void setControllerFutureResult(int i, T t) {
        long jClearCallingIdentity = Binder.clearCallingIdentity();
        try {
            MediaControllerImplBase mediaControllerImplBase = this.controller.get();
            if (mediaControllerImplBase == null) {
                return;
            }
            mediaControllerImplBase.sequencedFutureManager.setFutureResult(i, t);
            MediaController mediaControllerImplBase2 = mediaControllerImplBase.getInstance();
            MediaControllerImplBase$$ExternalSyntheticLambda22 mediaControllerImplBase$$ExternalSyntheticLambda22 = new MediaControllerImplBase$$ExternalSyntheticLambda22();
            mediaControllerImplBase$$ExternalSyntheticLambda22.f$0 = mediaControllerImplBase;
            mediaControllerImplBase$$ExternalSyntheticLambda22.f$1 = i;
            VarHandle.storeStoreFence();
            mediaControllerImplBase2.runOnApplicationLooper(mediaControllerImplBase$$ExternalSyntheticLambda22);
        } finally {
            Binder.restoreCallingIdentity(jClearCallingIdentity);
        }
    }

    public void destroy() {
        this.controller.clear();
    }

    @Override // androidx.media3.session.IMediaController
    public void onAvailableCommandsChangedFromPlayer(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            Player.Commands commandsFromBundle = Player.Commands.fromBundle(bundle);
            MediaControllerStub$$ExternalSyntheticLambda10 mediaControllerStub$$ExternalSyntheticLambda10 = new MediaControllerStub$$ExternalSyntheticLambda10(3);
            mediaControllerStub$$ExternalSyntheticLambda10.f$0 = commandsFromBundle;
            VarHandle.storeStoreFence();
            dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda10);
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for Commands", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onAvailableCommandsChangedFromSession(int i, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            SessionCommands sessionCommandsFromBundle = SessionCommands.fromBundle(bundle);
            try {
                Player.Commands commandsFromBundle = Player.Commands.fromBundle(bundle2);
                MediaControllerStub$$ExternalSyntheticLambda5 mediaControllerStub$$ExternalSyntheticLambda5 = new MediaControllerStub$$ExternalSyntheticLambda5(0);
                mediaControllerStub$$ExternalSyntheticLambda5.f$0 = sessionCommandsFromBundle;
                mediaControllerStub$$ExternalSyntheticLambda5.f$1 = commandsFromBundle;
                VarHandle.storeStoreFence();
                dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda5);
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for Commands", e);
            }
        } catch (RuntimeException e2) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionCommands", e2);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onChildrenChanged(int i, String str, int i2, Bundle bundle) {
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParamsFromBundle;
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "onChildrenChanged(): Ignoring empty parentId");
            return;
        }
        if (i2 < 0) {
            Log.w(TAG, "onChildrenChanged(): Ignoring negative itemCount: " + i2);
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
        MediaControllerStub$$ExternalSyntheticLambda5 mediaControllerStub$$ExternalSyntheticLambda5 = new MediaControllerStub$$ExternalSyntheticLambda5(2);
        mediaControllerStub$$ExternalSyntheticLambda5.f$0 = str;
        mediaControllerStub$$ExternalSyntheticLambda5.f$1 = mediaLibraryService$LibraryParamsFromBundle;
        VarHandle.storeStoreFence();
        dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda5);
    }

    @Override // androidx.media3.session.IMediaController
    public void onConnected(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            ConnectionState connectionStateFromBundle = ConnectionState.fromBundle(bundle);
            MediaControllerStub$$ExternalSyntheticLambda10 mediaControllerStub$$ExternalSyntheticLambda10 = new MediaControllerStub$$ExternalSyntheticLambda10(1);
            mediaControllerStub$$ExternalSyntheticLambda10.f$0 = connectionStateFromBundle;
            VarHandle.storeStoreFence();
            dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda10);
        } catch (RuntimeException e) {
            Log.w(TAG, "Malformed Bundle for ConnectionResult. Disconnected from the session.", e);
            onDisconnected(i);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onCustomCommand(int i, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            Log.w(TAG, "Ignoring custom command with null args.");
            return;
        }
        try {
            SessionCommand sessionCommandFromBundle = SessionCommand.fromBundle(bundle);
            MediaControllerStub$$ExternalSyntheticLambda9 mediaControllerStub$$ExternalSyntheticLambda9 = new MediaControllerStub$$ExternalSyntheticLambda9();
            mediaControllerStub$$ExternalSyntheticLambda9.f$0 = i;
            mediaControllerStub$$ExternalSyntheticLambda9.f$1 = sessionCommandFromBundle;
            mediaControllerStub$$ExternalSyntheticLambda9.f$2 = bundle2;
            VarHandle.storeStoreFence();
            dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda9);
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onCustomCommandProgressUpdate(int i, Bundle bundle, Bundle bundle2, Bundle bundle3) {
        if (bundle == null || bundle2 == null) {
            Log.w(TAG, "Ignoring custom command progress update with null args.");
            return;
        }
        try {
            SessionCommand sessionCommandFromBundle = SessionCommand.fromBundle(bundle);
            MediaControllerStub$$ExternalSyntheticLambda11 mediaControllerStub$$ExternalSyntheticLambda11 = new MediaControllerStub$$ExternalSyntheticLambda11();
            mediaControllerStub$$ExternalSyntheticLambda11.f$0 = i;
            mediaControllerStub$$ExternalSyntheticLambda11.f$1 = sessionCommandFromBundle;
            mediaControllerStub$$ExternalSyntheticLambda11.f$2 = bundle2;
            mediaControllerStub$$ExternalSyntheticLambda11.f$3 = bundle3;
            VarHandle.storeStoreFence();
            dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda11);
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionCommand", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onDisconnected(int i) {
        dispatchControllerTaskOnHandler(new MediaControllerStub$$ExternalSyntheticLambda6(0));
    }

    @Override // androidx.media3.session.IMediaController
    public void onError(int i, Bundle bundle) {
        try {
            SessionError sessionErrorFromBundle = SessionError.fromBundle(bundle);
            MediaControllerStub$$ExternalSyntheticLambda1 mediaControllerStub$$ExternalSyntheticLambda1 = new MediaControllerStub$$ExternalSyntheticLambda1(2);
            mediaControllerStub$$ExternalSyntheticLambda1.f$0 = i;
            mediaControllerStub$$ExternalSyntheticLambda1.f$1 = sessionErrorFromBundle;
            VarHandle.storeStoreFence();
            dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda1);
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionError", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onExtrasChanged(int i, Bundle bundle) {
        Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle);
        if (bundleConvertToNullIfInvalid == null) {
            Log.w(TAG, "Ignoring null Bundle for extras");
            return;
        }
        MediaControllerStub$$ExternalSyntheticLambda10 mediaControllerStub$$ExternalSyntheticLambda10 = new MediaControllerStub$$ExternalSyntheticLambda10(0);
        mediaControllerStub$$ExternalSyntheticLambda10.f$0 = bundleConvertToNullIfInvalid;
        VarHandle.storeStoreFence();
        dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda10);
    }

    @Override // androidx.media3.session.IMediaController
    public void onLibraryResult(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            setControllerFutureResult(i, LibraryResult.fromUnknownBundle(bundle));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for LibraryResult", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onPeriodicSessionPositionInfoChanged(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            SessionPositionInfo sessionPositionInfoFromBundle = SessionPositionInfo.fromBundle(bundle);
            MediaControllerStub$$ExternalSyntheticLambda10 mediaControllerStub$$ExternalSyntheticLambda10 = new MediaControllerStub$$ExternalSyntheticLambda10(2);
            mediaControllerStub$$ExternalSyntheticLambda10.f$0 = sessionPositionInfoFromBundle;
            VarHandle.storeStoreFence();
            dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda10);
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionPositionInfo", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    @Deprecated
    public void onPlayerInfoChanged(int i, Bundle bundle, boolean z) {
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(PlayerInfo.BundlingExclusions.FIELD_IS_TIMELINE_EXCLUDED, z);
        bundle2.putBoolean(PlayerInfo.BundlingExclusions.FIELD_ARE_CURRENT_TRACKS_EXCLUDED, true);
        onPlayerInfoChangedWithExclusions(i, bundle, bundle2);
    }

    @Override // androidx.media3.session.IMediaController
    public void onPlayerInfoChangedWithExclusions(int i, Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return;
        }
        try {
            int sessionInterfaceVersion = getSessionInterfaceVersion();
            if (sessionInterfaceVersion == -1) {
                return;
            }
            PlayerInfo playerInfoFromBundle = PlayerInfo.fromBundle(sessionInterfaceVersion, bundle);
            try {
                PlayerInfo.BundlingExclusions bundlingExclusions = new PlayerInfo.BundlingExclusions(bundle2.getBoolean(PlayerInfo.BundlingExclusions.FIELD_IS_TIMELINE_EXCLUDED, false), bundle2.getBoolean(PlayerInfo.BundlingExclusions.FIELD_ARE_CURRENT_TRACKS_EXCLUDED, false));
                MediaControllerStub$$ExternalSyntheticLambda5 mediaControllerStub$$ExternalSyntheticLambda5 = new MediaControllerStub$$ExternalSyntheticLambda5(1);
                mediaControllerStub$$ExternalSyntheticLambda5.f$0 = playerInfoFromBundle;
                mediaControllerStub$$ExternalSyntheticLambda5.f$1 = bundlingExclusions;
                VarHandle.storeStoreFence();
                dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda5);
            } catch (RuntimeException e) {
                Log.w(TAG, "Ignoring malformed Bundle for BundlingExclusions", e);
            }
        } catch (RuntimeException e2) {
            Log.w(TAG, "Ignoring malformed Bundle for PlayerInfo", e2);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onRenderedFirstFrame(int i) {
        dispatchControllerTaskOnHandler(new MediaControllerStub$$ExternalSyntheticLambda6(1));
    }

    @Override // androidx.media3.session.IMediaController
    public void onSearchResultChanged(int i, String str, int i2, Bundle bundle) {
        MediaLibraryService$LibraryParams mediaLibraryService$LibraryParamsFromBundle;
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "onSearchResultChanged(): Ignoring empty query");
            return;
        }
        if (i2 < 0) {
            Log.w(TAG, "onSearchResultChanged(): Ignoring negative itemCount: " + i2);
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
        MediaControllerStub$$ExternalSyntheticLambda5 mediaControllerStub$$ExternalSyntheticLambda5 = new MediaControllerStub$$ExternalSyntheticLambda5(2);
        mediaControllerStub$$ExternalSyntheticLambda5.f$0 = str;
        mediaControllerStub$$ExternalSyntheticLambda5.f$1 = mediaLibraryService$LibraryParamsFromBundle;
        VarHandle.storeStoreFence();
        dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda5);
    }

    @Override // androidx.media3.session.IMediaController
    public void onSessionActivityChanged(int i, PendingIntent pendingIntent) {
        MediaControllerStub$$ExternalSyntheticLambda1 mediaControllerStub$$ExternalSyntheticLambda1 = new MediaControllerStub$$ExternalSyntheticLambda1(3);
        mediaControllerStub$$ExternalSyntheticLambda1.f$0 = i;
        mediaControllerStub$$ExternalSyntheticLambda1.f$1 = pendingIntent;
        VarHandle.storeStoreFence();
        dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda1);
    }

    @Override // androidx.media3.session.IMediaController
    public void onSessionResult(int i, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            setControllerFutureResult(i, SessionResult.fromBundle(bundle));
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for SessionResult", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onSetCustomLayout(int i, List<Bundle> list) {
        if (list == null) {
            return;
        }
        try {
            int sessionInterfaceVersion = getSessionInterfaceVersion();
            if (sessionInterfaceVersion == -1) {
                return;
            }
            int i2 = 1;
            MediaControllerStub$$ExternalSyntheticLambda0 mediaControllerStub$$ExternalSyntheticLambda0 = new MediaControllerStub$$ExternalSyntheticLambda0(i2);
            mediaControllerStub$$ExternalSyntheticLambda0.f$0 = sessionInterfaceVersion;
            VarHandle.storeStoreFence();
            ImmutableList immutableListFromBundleList = BundleCollectionUtil.fromBundleList(mediaControllerStub$$ExternalSyntheticLambda0, list);
            MediaControllerStub$$ExternalSyntheticLambda1 mediaControllerStub$$ExternalSyntheticLambda1 = new MediaControllerStub$$ExternalSyntheticLambda1(i2);
            mediaControllerStub$$ExternalSyntheticLambda1.f$0 = i;
            mediaControllerStub$$ExternalSyntheticLambda1.f$1 = immutableListFromBundleList;
            VarHandle.storeStoreFence();
            dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda1);
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for CommandButton", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onSetMediaButtonPreferences(int i, List<Bundle> list) {
        if (list == null) {
            return;
        }
        try {
            int sessionInterfaceVersion = getSessionInterfaceVersion();
            if (sessionInterfaceVersion == -1) {
                return;
            }
            int i2 = 0;
            MediaControllerStub$$ExternalSyntheticLambda0 mediaControllerStub$$ExternalSyntheticLambda0 = new MediaControllerStub$$ExternalSyntheticLambda0(i2);
            mediaControllerStub$$ExternalSyntheticLambda0.f$0 = sessionInterfaceVersion;
            VarHandle.storeStoreFence();
            ImmutableList immutableListFromBundleList = BundleCollectionUtil.fromBundleList(mediaControllerStub$$ExternalSyntheticLambda0, list);
            MediaControllerStub$$ExternalSyntheticLambda1 mediaControllerStub$$ExternalSyntheticLambda1 = new MediaControllerStub$$ExternalSyntheticLambda1(i2);
            mediaControllerStub$$ExternalSyntheticLambda1.f$0 = i;
            mediaControllerStub$$ExternalSyntheticLambda1.f$1 = immutableListFromBundleList;
            VarHandle.storeStoreFence();
            dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda1);
        } catch (RuntimeException e) {
            Log.w(TAG, "Ignoring malformed Bundle for CommandButton", e);
        }
    }

    @Override // androidx.media3.session.IMediaController
    public void onSurfaceSizeChanged(int i, int i2, int i3) {
        MediaControllerStub$$ExternalSyntheticLambda3 mediaControllerStub$$ExternalSyntheticLambda3 = new MediaControllerStub$$ExternalSyntheticLambda3();
        mediaControllerStub$$ExternalSyntheticLambda3.f$0 = i2;
        mediaControllerStub$$ExternalSyntheticLambda3.f$1 = i3;
        VarHandle.storeStoreFence();
        dispatchControllerTaskOnHandler(mediaControllerStub$$ExternalSyntheticLambda3);
    }
}
