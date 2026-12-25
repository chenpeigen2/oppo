package com.android.systemui.media;

import android.annotation.Nullable;
import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.AudioAttributes;
import android.media.IAudioService;
import android.media.IRingtonePlayer;
import android.media.Ringtone;
import android.media.VolumeShaper;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemClock;
import android.os.UserHandle;
import android.provider.MediaStore;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.DependencyEx;
import com.android.systemui.media.NotificationPlayer;
import com.oplus.channel.client.data.Action;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class RingtonePlayer implements CoreStartable {
    public final Context mContext;
    public final NotificationPlayer mAsyncPlayer = new NotificationPlayer("RingtonePlayer");
    public final HashMap mClients = new HashMap();
    public final IRingtonePlayer mCallback = new IRingtonePlayer.Stub() { // from class: com.android.systemui.media.RingtonePlayer.1
        private void enforceUriUserId(Uri uri, @Nullable IBinder iBinder) {
            int userIdFromUri = ContentProvider.getUserIdFromUri(uri, UserHandle.myUserId());
            int callingUid = Binder.getCallingUid();
            int callingPid = Binder.getCallingPid();
            if (!UserHandle.isApp(callingUid) || UserHandle.myUserId() == userIdFromUri) {
                return;
            }
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Illegal access by uid:", callingUid, callingPid, " pid:", " to uri=");
            sbM.append(uri);
            sbM.append(" content associated with user=");
            sbM.append(userIdFromUri);
            sbM.append(", current userID=");
            sbM.append(UserHandle.myUserId());
            Log.e("RingtonePlayer", sbM.toString(), new Exception());
        }

        public String getTitle(Uri uri) {
            enforceUriUserId(uri, null);
            return Ringtone.getTitle(RingtonePlayer.m6087$$Nest$mgetContextForUser(RingtonePlayer.this, Binder.getCallingUserHandle()), uri, false, false);
        }

        public boolean isPlaying(IBinder iBinder) {
            Client client;
            Log.d("RingtonePlayer", "isPlaying(token=" + iBinder + ")");
            synchronized (RingtonePlayer.this.mClients) {
                client = (Client) RingtonePlayer.this.mClients.get(iBinder);
            }
            if (client != null) {
                return client.mRingtone.isPlaying();
            }
            return false;
        }

        public ParcelFileDescriptor openRingtone(Uri uri) {
            Uri uri2;
            enforceUriUserId(uri, null);
            ContentResolver contentResolver = RingtonePlayer.m6087$$Nest$mgetContextForUser(RingtonePlayer.this, Binder.getCallingUserHandle()).getContentResolver();
            if (uri.toString().startsWith(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI.toString())) {
                uri2 = uri;
                Cursor cursorQuery = contentResolver.query(uri2, new String[]{"is_ringtone", "is_alarm", "is_notification"}, null, null, null);
                try {
                    if (cursorQuery.moveToFirst() && (cursorQuery.getInt(0) != 0 || cursorQuery.getInt(1) != 0 || cursorQuery.getInt(2) != 0)) {
                        try {
                            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri2, "r");
                            cursorQuery.close();
                            return parcelFileDescriptorOpenFileDescriptor;
                        } catch (IOException e) {
                            throw new SecurityException(e);
                        }
                    }
                    cursorQuery.close();
                } finally {
                }
            } else {
                uri2 = uri;
            }
            throw new SecurityException(FileProvider$$ExternalSyntheticOutline0.m(uri2, "Uri is not ringtone, alarm, or notification: "));
        }

        public void play(IBinder iBinder, Uri uri, AudioAttributes audioAttributes, float f, boolean z) {
            playWithVolumeShaping(iBinder, uri, audioAttributes, f, z, null);
        }

        public void playAsync(Uri uri, UserHandle userHandle, boolean z, AudioAttributes audioAttributes, float f) {
            NotificationPlayerEx notificationPlayerEx;
            Log.d("RingtonePlayer", "playAsync(uri=" + uri + ", user=" + userHandle + ")");
            if (Binder.getCallingUid() != 1000) {
                throw new SecurityException("Async playback only available from system UID.");
            }
            if (UserHandle.ALL.equals(userHandle) || ((notificationPlayerEx = RingtonePlayer.this.mEx) != null && notificationPlayerEx.needUseSystemUser(userHandle, uri))) {
                userHandle = UserHandle.SYSTEM;
            }
            RingtonePlayer ringtonePlayer = RingtonePlayer.this;
            ringtonePlayer.mAsyncPlayer.play(RingtonePlayer.m6087$$Nest$mgetContextForUser(ringtonePlayer, userHandle), uri, z, audioAttributes, f);
        }

        public void playWithVolumeShaping(IBinder iBinder, Uri uri, AudioAttributes audioAttributes, float f, boolean z, @Nullable VolumeShaper.Configuration configuration) {
            Client client;
            Log.d("RingtonePlayer", "play(token=" + iBinder + ", uri=" + uri + ", uid=" + Binder.getCallingUid() + ")");
            enforceUriUserId(uri, iBinder);
            synchronized (RingtonePlayer.this.mClients) {
                try {
                    client = (Client) RingtonePlayer.this.mClients.get(iBinder);
                    if (client == null) {
                        NotificationPlayerEx notificationPlayerEx = RingtonePlayer.this.mEx;
                        UserHandle callingUserHandle = notificationPlayerEx != null ? notificationPlayerEx.getCallingUserHandle() : Binder.getCallingUserHandle();
                        RingtonePlayer ringtonePlayer = RingtonePlayer.this;
                        Client client2 = new Client();
                        client2.this$0 = ringtonePlayer;
                        client2.mToken = iBinder;
                        Ringtone ringtone = new Ringtone(RingtonePlayer.m6087$$Nest$mgetContextForUser(ringtonePlayer, callingUserHandle), false);
                        client2.mRingtone = ringtone;
                        ringtone.setAudioAttributesField(audioAttributes);
                        ringtone.setUri(uri, configuration);
                        ringtone.createLocalMediaPlayer();
                        VarHandle.storeStoreFence();
                        iBinder.linkToDeath(client2, 0);
                        RingtonePlayer.this.mClients.put(iBinder, client2);
                        client = client2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            client.mRingtone.setLooping(z);
            client.mRingtone.setVolume(f);
            client.mRingtone.play();
        }

        public void setPlaybackProperties(IBinder iBinder, float f, boolean z, boolean z2) {
            Client client;
            synchronized (RingtonePlayer.this.mClients) {
                client = (Client) RingtonePlayer.this.mClients.get(iBinder);
            }
            if (client != null) {
                client.mRingtone.setVolume(f);
                client.mRingtone.setLooping(z);
                client.mRingtone.setHapticGeneratorEnabled(z2);
            }
        }

        public void stop(IBinder iBinder) {
            Client client;
            Log.d("RingtonePlayer", "stop(token=" + iBinder + ")");
            synchronized (RingtonePlayer.this.mClients) {
                client = (Client) RingtonePlayer.this.mClients.remove(iBinder);
            }
            if (client != null) {
                client.mToken.unlinkToDeath(client, 0);
                client.mRingtone.stop();
            }
        }

        public void stopAsync() {
            Log.d("RingtonePlayer", "stopAsync()");
            if (Binder.getCallingUid() != 1000) {
                throw new SecurityException("Async playback only available from system UID.");
            }
            NotificationPlayer notificationPlayer = RingtonePlayer.this.mAsyncPlayer;
            Log.d(notificationPlayer.mTag, Action.LIFE_CIRCLE_VALUE_STOP);
            synchronized (notificationPlayer.mCmdQueue) {
                try {
                    if (notificationPlayer.mState != 2) {
                        NotificationPlayer.Command command = new NotificationPlayer.Command();
                        command.requestTime = SystemClock.uptimeMillis();
                        command.code = 2;
                        notificationPlayer.enqueueLocked(command);
                        notificationPlayer.mState = 2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };
    public final NotificationPlayerEx mEx = (NotificationPlayerEx) DependencyEx.sDependency.getDependency(NotificationPlayerEx.class);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Client implements IBinder.DeathRecipient {
        public Ringtone mRingtone;
        public IBinder mToken;
        public /* synthetic */ RingtonePlayer this$0;

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Log.d("RingtonePlayer", "binderDied() token=" + this.mToken);
            synchronized (this.this$0.mClients) {
                this.this$0.mClients.remove(this.mToken);
            }
            this.mRingtone.stop();
        }
    }

    /* renamed from: -$$Nest$mgetContextForUser, reason: not valid java name */
    public static Context m6087$$Nest$mgetContextForUser(RingtonePlayer ringtonePlayer, UserHandle userHandle) {
        ringtonePlayer.getClass();
        try {
            Context context = ringtonePlayer.mContext;
            return context.createPackageContextAsUser(context.getPackageName(), 0, userHandle);
        } catch (PackageManager.NameNotFoundException e) {
            Status$$ExternalSyntheticBUOutline0.m(e);
            return null;
        }
    }

    public RingtonePlayer(Context context) {
        this.mContext = context;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Clients:");
        synchronized (this.mClients) {
            try {
                for (Client client : this.mClients.values()) {
                    printWriter.print("  mToken=");
                    printWriter.print(client.mToken);
                    printWriter.print(" mUri=");
                    printWriter.println(client.mRingtone.getUri());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mAsyncPlayer.setUsesWakeLock(this.mContext);
        try {
            IAudioService.Stub.asInterface(ServiceManager.getService("audio")).setRingtonePlayer(this.mCallback);
        } catch (RemoteException e) {
            Log.e("RingtonePlayer", "Problem registering RingtonePlayer: " + e);
        }
    }
}
