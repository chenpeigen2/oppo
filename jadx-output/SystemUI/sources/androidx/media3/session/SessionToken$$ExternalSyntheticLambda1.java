package androidx.media3.session;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.media3.session.legacy.MediaControllerCompat;
import androidx.media3.session.legacy.MediaSessionCompat;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SessionToken$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ Context f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ MediaSessionCompat.Token f$2;
    public /* synthetic */ MediaControllerCompat f$3;
    public /* synthetic */ SettableFuture f$4;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        Context context = this.f$0;
        String str = this.f$1;
        MediaSessionCompat.Token token = this.f$2;
        MediaControllerCompat mediaControllerCompat = this.f$3;
        SettableFuture settableFuture = this.f$4;
        try {
            i = context.getPackageManager().getApplicationInfo(str, 0).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            i = -1;
        }
        int i2 = i;
        Bundle sessionInfo = mediaControllerCompat.getSessionInfo();
        SessionToken sessionToken = new SessionToken();
        sessionInfo.getClass();
        sessionToken.impl = new SessionTokenImplLegacy(token, i2, 100, null, str, sessionInfo);
        VarHandle.storeStoreFence();
        settableFuture.set(sessionToken);
    }
}
