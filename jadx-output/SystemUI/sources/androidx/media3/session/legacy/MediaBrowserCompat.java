package androidx.media3.session.legacy;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import androidx.collection.ArrayMap;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.session.MediaControllerImplLegacy;
import androidx.media3.session.legacy.IMediaSession;
import androidx.media3.session.legacy.MediaSessionCompat;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MediaBrowserCompat {
    public MediaBrowserImplApi26 impl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CallbackHandler extends Handler {
        public WeakReference callbackImplRef;
        public WeakReference callbacksMessengerRef;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            WeakReference weakReference = this.callbacksMessengerRef;
            if (weakReference == null) {
                return;
            }
            Messenger messenger = (Messenger) weakReference.get();
            MediaBrowserImplApi23 mediaBrowserImplApi23 = (MediaBrowserImplApi23) this.callbackImplRef.get();
            if (messenger == null || mediaBrowserImplApi23 == null) {
                return;
            }
            Bundle data = message.getData();
            if (data != null) {
                ClassLoader classLoader = MediaSessionCompat.class.getClassLoader();
                classLoader.getClass();
                data.setClassLoader(classLoader);
            }
            try {
                if (message.what != 3) {
                    Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                    return;
                }
                Util.convertToNullIfInvalid(data.getBundle("data_options"));
                Util.convertToNullIfInvalid(data.getBundle("data_notify_children_changed_options"));
                String string = data.getString("data_media_item_id");
                ArrayList parcelableArrayList = data.getParcelableArrayList("data_media_item_list");
                Parcelable.Creator<MediaItem> creator = MediaItem.CREATOR;
                if (parcelableArrayList != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < parcelableArrayList.size(); i++) {
                        arrayList.add(LegacyParcelableUtil.convert((Parcelable) parcelableArrayList.get(i), creator));
                    }
                }
                if (mediaBrowserImplApi23.callbacksMessenger != messenger) {
                    return;
                }
                if (string != null && mediaBrowserImplApi23.subscriptions.get(string) != null) {
                    throw new ClassCastException();
                }
                Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + string);
            } catch (BadParcelableException unused) {
                Log.e("MediaBrowserCompat", "Could not unparcel the data.");
            }
        }

        public void setCallbacksMessenger(Messenger messenger) {
            this.callbacksMessengerRef = new WeakReference(messenger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ConnectionCallback {
        public ConnectionCallbackImpl connectionCallbackFwk;
        public ConnectionCallbackInternal connectionCallbackInternal;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ConnectionCallbackImpl extends MediaBrowser.ConnectionCallback {
            public final /* synthetic */ MediaControllerImplLegacy.ConnectionCallback this$0;

            public ConnectionCallbackImpl(MediaControllerImplLegacy.ConnectionCallback connectionCallback) {
                this.this$0 = connectionCallback;
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnected() throws RemoteException {
                ConnectionCallbackInternal connectionCallbackInternal = this.this$0.connectionCallbackInternal;
                if (connectionCallbackInternal != null) {
                    MediaBrowserImplApi23 mediaBrowserImplApi23 = (MediaBrowserImplApi23) connectionCallbackInternal;
                    CallbackHandler callbackHandler = mediaBrowserImplApi23.handler;
                    try {
                        Bundle bundleConvertToNullIfInvalid = Util.convertToNullIfInvalid(mediaBrowserImplApi23.browserFwk.getExtras());
                        if (bundleConvertToNullIfInvalid != null) {
                            bundleConvertToNullIfInvalid.getInt("extra_service_version", 0);
                            IBinder binder = bundleConvertToNullIfInvalid.getBinder("extra_messenger");
                            if (binder != null) {
                                Bundle bundle = mediaBrowserImplApi23.rootHints;
                                ServiceBinderWrapper serviceBinderWrapper = new ServiceBinderWrapper();
                                Messenger messenger = new Messenger(binder);
                                serviceBinderWrapper.messenger = messenger;
                                VarHandle.storeStoreFence();
                                mediaBrowserImplApi23.serviceBinderWrapper = serviceBinderWrapper;
                                Messenger messenger2 = new Messenger(callbackHandler);
                                mediaBrowserImplApi23.callbacksMessenger = messenger2;
                                callbackHandler.setCallbacksMessenger(messenger2);
                                try {
                                    Context context = mediaBrowserImplApi23.context;
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("data_package_name", context.getPackageName());
                                    bundle2.putInt("data_calling_pid", Process.myPid());
                                    bundle2.putBundle("data_root_hints", bundle);
                                    Message messageObtain = Message.obtain();
                                    messageObtain.what = 6;
                                    messageObtain.arg1 = 1;
                                    messageObtain.setData(bundle2);
                                    messageObtain.replyTo = messenger2;
                                    messenger.send(messageObtain);
                                } catch (RemoteException unused) {
                                    Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                                }
                            }
                            IMediaSession iMediaSessionAsInterface = IMediaSession.Stub.asInterface(bundleConvertToNullIfInvalid.getBinder("extra_session_binder"));
                            if (iMediaSessionAsInterface != null) {
                                mediaBrowserImplApi23.mediaSessionToken = new MediaSessionCompat.Token(mediaBrowserImplApi23.browserFwk.getSessionToken(), iMediaSessionAsInterface, null);
                            }
                        }
                    } catch (IllegalStateException e) {
                        Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e);
                    }
                }
                MediaControllerImplLegacy mediaControllerImplLegacy = this.this$0.this$0;
                MediaBrowserCompat browserCompat = mediaControllerImplLegacy.getBrowserCompat();
                if (browserCompat != null) {
                    mediaControllerImplLegacy.connectToSession(browserCompat.getSessionToken());
                }
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionFailed() {
                this.this$0.this$0.getInstance().release();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionSuspended() {
                ConnectionCallbackInternal connectionCallbackInternal = this.this$0.connectionCallbackInternal;
                if (connectionCallbackInternal != null) {
                    MediaBrowserImplApi23 mediaBrowserImplApi23 = (MediaBrowserImplApi23) connectionCallbackInternal;
                    mediaBrowserImplApi23.serviceBinderWrapper = null;
                    mediaBrowserImplApi23.callbacksMessenger = null;
                    mediaBrowserImplApi23.mediaSessionToken = null;
                    mediaBrowserImplApi23.handler.setCallbacksMessenger(null);
                }
                this.this$0.this$0.getInstance().release();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface ConnectionCallbackInternal {
        }

        public void setInternalConnectionCallback(ConnectionCallbackInternal connectionCallbackInternal) {
            this.connectionCallbackInternal = connectionCallbackInternal;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface MediaBrowserImpl {
        Bundle getExtras();

        Bundle getNotifyChildrenChangedOptions();

        String getRoot();

        MediaSessionCompat.Token getSessionToken();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class MediaBrowserImplApi23 implements MediaBrowserImpl, ConnectionCallback.ConnectionCallbackInternal {
        public MediaBrowser browserFwk;
        public Messenger callbacksMessenger;
        public Context context;
        public CallbackHandler handler;
        public MediaSessionCompat.Token mediaSessionToken;
        public Bundle rootHints;
        public ServiceBinderWrapper serviceBinderWrapper;
        public ArrayMap subscriptions;

        @Override // androidx.media3.session.legacy.MediaBrowserCompat.MediaBrowserImpl
        public Bundle getExtras() {
            return Util.convertToNullIfInvalid(this.browserFwk.getExtras());
        }

        @Override // androidx.media3.session.legacy.MediaBrowserCompat.MediaBrowserImpl
        public Bundle getNotifyChildrenChangedOptions() {
            return null;
        }

        @Override // androidx.media3.session.legacy.MediaBrowserCompat.MediaBrowserImpl
        public String getRoot() {
            return this.browserFwk.getRoot();
        }

        @Override // androidx.media3.session.legacy.MediaBrowserCompat.MediaBrowserImpl
        public MediaSessionCompat.Token getSessionToken() {
            if (this.mediaSessionToken == null) {
                this.mediaSessionToken = new MediaSessionCompat.Token(this.browserFwk.getSessionToken(), null, null);
            }
            return this.mediaSessionToken;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaBrowserImplApi26 extends MediaBrowserImplApi23 {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new AnonymousClass1();
        public MediaDescriptionCompat description;
        public int flags;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.media3.session.legacy.MediaBrowserCompat$MediaItem$1, reason: invalid class name */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                MediaItem mediaItem = new MediaItem();
                mediaItem.flags = parcel.readInt();
                mediaItem.description = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                VarHandle.storeStoreFence();
                return mediaItem;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new MediaItem[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public MediaDescriptionCompat getDescription() {
            return this.description;
        }

        public int getFlags() {
            return this.flags;
        }

        public String getMediaId() {
            return this.description.getMediaId();
        }

        public final String toString() {
            return "MediaItem{mFlags=" + this.flags + ", mDescription=" + this.description + '}';
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.flags);
            this.description.writeToParcel(parcel, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ServiceBinderWrapper {
        public Messenger messenger;
    }

    public Bundle getExtras() {
        return this.impl.getExtras();
    }

    public Bundle getNotifyChildrenChangedOptions() {
        return this.impl.getNotifyChildrenChangedOptions();
    }

    public String getRoot() {
        return this.impl.getRoot();
    }

    public MediaSessionCompat.Token getSessionToken() {
        return this.impl.getSessionToken();
    }
}
