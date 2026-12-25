package androidx.media3.session;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Process;
import androidx.collection.ArrayMap;
import androidx.media3.common.util.Log;
import androidx.media3.session.LegacyConversions;
import androidx.media3.session.MediaControllerImplLegacy;
import androidx.media3.session.legacy.MediaBrowserCompat;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerImplLegacy$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControllerImplLegacy f$0;

    public /* synthetic */ MediaControllerImplLegacy$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws LegacyConversions.ConversionException {
        int i = this.$r8$classId;
        MediaControllerImplLegacy mediaControllerImplLegacy = this.f$0;
        switch (i) {
            case 0:
                if (!mediaControllerImplLegacy.released && mediaControllerImplLegacy.controllerCompat.impl.sessionToken.getExtraBinder() == null) {
                    mediaControllerImplLegacy.onConnected$1();
                    break;
                }
                break;
            default:
                Context context = mediaControllerImplLegacy.context;
                ComponentName componentName = mediaControllerImplLegacy.token.getComponentName();
                MediaControllerImplLegacy.ConnectionCallback connectionCallback = new MediaControllerImplLegacy.ConnectionCallback();
                connectionCallback.this$0 = mediaControllerImplLegacy;
                MediaBrowserCompat.ConnectionCallback.ConnectionCallbackImpl connectionCallbackImpl = new MediaBrowserCompat.ConnectionCallback.ConnectionCallbackImpl(connectionCallback);
                VarHandle.storeStoreFence();
                Bundle connectionHints = mediaControllerImplLegacy.instance.getConnectionHints();
                MediaBrowserCompat mediaBrowserCompat = new MediaBrowserCompat();
                MediaBrowserCompat.MediaBrowserImplApi26 mediaBrowserImplApi26 = new MediaBrowserCompat.MediaBrowserImplApi26();
                MediaBrowserCompat.CallbackHandler callbackHandler = new MediaBrowserCompat.CallbackHandler();
                callbackHandler.callbackImplRef = new WeakReference(mediaBrowserImplApi26);
                VarHandle.storeStoreFence();
                mediaBrowserImplApi26.handler = callbackHandler;
                mediaBrowserImplApi26.subscriptions = new ArrayMap(0);
                mediaBrowserImplApi26.context = context;
                Bundle bundle = connectionHints != null ? new Bundle(connectionHints) : new Bundle();
                mediaBrowserImplApi26.rootHints = bundle;
                bundle.putInt("extra_client_version", 1);
                bundle.putInt("extra_calling_pid", Process.myPid());
                connectionCallback.setInternalConnectionCallback(mediaBrowserImplApi26);
                MediaBrowser mediaBrowser = new MediaBrowser(context, componentName, connectionCallbackImpl, bundle);
                mediaBrowserImplApi26.browserFwk = mediaBrowser;
                mediaBrowserCompat.impl = mediaBrowserImplApi26;
                VarHandle.storeStoreFence();
                mediaControllerImplLegacy.browserCompat = mediaBrowserCompat;
                Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
                mediaBrowser.connect();
                break;
        }
    }
}
