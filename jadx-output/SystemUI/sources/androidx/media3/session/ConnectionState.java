package androidx.media3.session;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import androidx.media3.common.Player;
import androidx.media3.common.util.Util;
import androidx.media3.session.IMediaSession;
import com.google.common.collect.CollectPreconditions;
import com.google.common.collect.ImmutableList;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ConnectionState {
    public static final String FIELD_COMMAND_BUTTONS_FOR_MEDIA_ITEMS;
    public static final String FIELD_CUSTOM_LAYOUT;
    public static final String FIELD_IN_PROCESS_BINDER;
    public static final String FIELD_LIBRARY_VERSION;
    public static final String FIELD_MEDIA_BUTTON_PREFERENCES;
    public static final String FIELD_PLATFORM_TOKEN;
    public static final String FIELD_PLAYER_COMMANDS_FROM_PLAYER;
    public static final String FIELD_PLAYER_COMMANDS_FROM_SESSION;
    public static final String FIELD_PLAYER_INFO;
    public static final String FIELD_SESSION_ACTIVITY;
    public static final String FIELD_SESSION_BINDER;
    public static final String FIELD_SESSION_COMMANDS;
    public static final String FIELD_SESSION_EXTRAS;
    public static final String FIELD_SESSION_INTERFACE_VERSION;
    public static final String FIELD_TOKEN_EXTRAS;
    public ImmutableList commandButtonsForMediaItems;
    public ImmutableList customLayout;
    public int libraryVersion;
    public ImmutableList mediaButtonPreferences;
    public MediaSession.Token platformToken;
    public Player.Commands playerCommandsFromPlayer;
    public Player.Commands playerCommandsFromSession;
    public PlayerInfo playerInfo;
    public PendingIntent sessionActivity;
    public IMediaSession sessionBinder;
    public SessionCommands sessionCommands;
    public Bundle sessionExtras;
    public int sessionInterfaceVersion;
    public Bundle tokenExtras;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class InProcessBinder extends Binder {
        private InProcessBinder() {
        }

        public ConnectionState getConnectionState() {
            return ConnectionState.this;
        }
    }

    static {
        String str = Util.DEVICE_DEBUG_INFO;
        FIELD_LIBRARY_VERSION = Integer.toString(0, 36);
        FIELD_SESSION_BINDER = Integer.toString(1, 36);
        FIELD_SESSION_ACTIVITY = Integer.toString(2, 36);
        FIELD_CUSTOM_LAYOUT = Integer.toString(9, 36);
        FIELD_MEDIA_BUTTON_PREFERENCES = Integer.toString(14, 36);
        FIELD_COMMAND_BUTTONS_FOR_MEDIA_ITEMS = Integer.toString(13, 36);
        FIELD_SESSION_COMMANDS = Integer.toString(3, 36);
        FIELD_PLAYER_COMMANDS_FROM_SESSION = Integer.toString(4, 36);
        FIELD_PLAYER_COMMANDS_FROM_PLAYER = Integer.toString(5, 36);
        FIELD_TOKEN_EXTRAS = Integer.toString(6, 36);
        FIELD_SESSION_EXTRAS = Integer.toString(11, 36);
        FIELD_PLAYER_INFO = Integer.toString(7, 36);
        FIELD_SESSION_INTERFACE_VERSION = Integer.toString(8, 36);
        FIELD_IN_PROCESS_BINDER = Integer.toString(10, 36);
        FIELD_PLATFORM_TOKEN = Integer.toString(12, 36);
    }

    public static ConnectionState fromBundle(Bundle bundle) {
        ImmutableList immutableListOf;
        ImmutableList immutableListOf2;
        ImmutableList immutableListOf3;
        IBinder binder = bundle.getBinder(FIELD_IN_PROCESS_BINDER);
        if (binder instanceof InProcessBinder) {
            return ((InProcessBinder) binder).getConnectionState();
        }
        int i = bundle.getInt(FIELD_LIBRARY_VERSION, 0);
        int i2 = bundle.getInt(FIELD_SESSION_INTERFACE_VERSION, 0);
        IBinder binder2 = bundle.getBinder(FIELD_SESSION_BINDER);
        binder2.getClass();
        IBinder iBinder = binder2;
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(FIELD_SESSION_ACTIVITY);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FIELD_CUSTOM_LAYOUT);
        if (parcelableArrayList != null) {
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            CollectPreconditions.checkNonnegative(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i3 = 0;
            int i4 = 0;
            while (i3 < parcelableArrayList.size()) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i3);
                bundle2.getClass();
                CommandButton commandButtonFromBundle = CommandButton.fromBundle(i2, bundle2);
                int i5 = i4 + 1;
                int iExpandedCapacity = ImmutableList.Builder.expandedCapacity(objArrCopyOf.length, i5);
                if (iExpandedCapacity > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iExpandedCapacity);
                }
                objArrCopyOf[i4] = commandButtonFromBundle;
                i3++;
                i4 = i5;
            }
            immutableListOf = ImmutableList.asImmutableList(i4, objArrCopyOf);
        } else {
            immutableListOf = ImmutableList.of();
        }
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(FIELD_MEDIA_BUTTON_PREFERENCES);
        if (parcelableArrayList2 != null) {
            ImmutableList.Itr itr2 = ImmutableList.EMPTY_ITR;
            CollectPreconditions.checkNonnegative(4, "initialCapacity");
            Object[] objArrCopyOf2 = new Object[4];
            int i6 = 0;
            int i7 = 0;
            while (i6 < parcelableArrayList2.size()) {
                Bundle bundle3 = (Bundle) parcelableArrayList2.get(i6);
                bundle3.getClass();
                CommandButton commandButtonFromBundle2 = CommandButton.fromBundle(i2, bundle3);
                int i8 = i7 + 1;
                int iExpandedCapacity2 = ImmutableList.Builder.expandedCapacity(objArrCopyOf2.length, i8);
                if (iExpandedCapacity2 > objArrCopyOf2.length) {
                    objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iExpandedCapacity2);
                }
                objArrCopyOf2[i7] = commandButtonFromBundle2;
                i6++;
                i7 = i8;
            }
            immutableListOf2 = ImmutableList.asImmutableList(i7, objArrCopyOf2);
        } else {
            immutableListOf2 = ImmutableList.of();
        }
        ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(FIELD_COMMAND_BUTTONS_FOR_MEDIA_ITEMS);
        if (parcelableArrayList3 != null) {
            ImmutableList.Itr itr3 = ImmutableList.EMPTY_ITR;
            CollectPreconditions.checkNonnegative(4, "initialCapacity");
            Object[] objArrCopyOf3 = new Object[4];
            int i9 = 0;
            int i10 = 0;
            while (i9 < parcelableArrayList3.size()) {
                Bundle bundle4 = (Bundle) parcelableArrayList3.get(i9);
                bundle4.getClass();
                CommandButton commandButtonFromBundle3 = CommandButton.fromBundle(i2, bundle4);
                int i11 = i10 + 1;
                int iExpandedCapacity3 = ImmutableList.Builder.expandedCapacity(objArrCopyOf3.length, i11);
                if (iExpandedCapacity3 > objArrCopyOf3.length) {
                    objArrCopyOf3 = Arrays.copyOf(objArrCopyOf3, iExpandedCapacity3);
                }
                objArrCopyOf3[i10] = commandButtonFromBundle3;
                i9++;
                i10 = i11;
            }
            immutableListOf3 = ImmutableList.asImmutableList(i10, objArrCopyOf3);
        } else {
            immutableListOf3 = ImmutableList.of();
        }
        Bundle bundle5 = bundle.getBundle(FIELD_SESSION_COMMANDS);
        SessionCommands sessionCommandsFromBundle = bundle5 == null ? SessionCommands.EMPTY : SessionCommands.fromBundle(bundle5);
        Bundle bundle6 = bundle.getBundle(FIELD_PLAYER_COMMANDS_FROM_PLAYER);
        Player.Commands commandsFromBundle = bundle6 == null ? Player.Commands.EMPTY : Player.Commands.fromBundle(bundle6);
        Bundle bundle7 = bundle.getBundle(FIELD_PLAYER_COMMANDS_FROM_SESSION);
        Player.Commands commandsFromBundle2 = bundle7 == null ? Player.Commands.EMPTY : Player.Commands.fromBundle(bundle7);
        Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(bundle.getBundle(FIELD_TOKEN_EXTRAS));
        Bundle bundleConvertToNullIfInvalid2 = Util.convertToNullIfInvalid(bundle.getBundle(FIELD_SESSION_EXTRAS));
        Bundle bundle8 = bundle.getBundle(FIELD_PLAYER_INFO);
        PlayerInfo playerInfoFromBundle = bundle8 == null ? PlayerInfo.DEFAULT : PlayerInfo.fromBundle(i2, bundle8);
        MediaSession.Token token = (MediaSession.Token) bundle.getParcelable(FIELD_PLATFORM_TOKEN);
        IMediaSession iMediaSessionAsInterface = IMediaSession.Stub.asInterface(iBinder);
        if (bundleConvertToNullIfInvalid == null) {
            bundleConvertToNullIfInvalid = Bundle.EMPTY;
        }
        if (bundleConvertToNullIfInvalid2 == null) {
            bundleConvertToNullIfInvalid2 = Bundle.EMPTY;
        }
        ConnectionState connectionState = new ConnectionState();
        connectionState.libraryVersion = i;
        connectionState.sessionInterfaceVersion = i2;
        connectionState.sessionBinder = iMediaSessionAsInterface;
        connectionState.sessionActivity = pendingIntent;
        connectionState.customLayout = immutableListOf;
        connectionState.mediaButtonPreferences = immutableListOf2;
        connectionState.commandButtonsForMediaItems = immutableListOf3;
        connectionState.sessionCommands = sessionCommandsFromBundle;
        connectionState.playerCommandsFromSession = commandsFromBundle2;
        connectionState.playerCommandsFromPlayer = commandsFromBundle;
        connectionState.tokenExtras = bundleConvertToNullIfInvalid;
        connectionState.sessionExtras = bundleConvertToNullIfInvalid2;
        connectionState.playerInfo = playerInfoFromBundle;
        connectionState.platformToken = token;
        VarHandle.storeStoreFence();
        return connectionState;
    }
}
