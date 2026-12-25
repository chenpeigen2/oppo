package androidx.profileinstaller;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.invoke.VarHandle;
import java.util.Random;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProfileInstallerInitializer$$ExternalSyntheticLambda0 implements Choreographer.FrameCallback {
    public /* synthetic */ ProfileInstallerInitializer f$0;
    public /* synthetic */ Context f$1;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Context context = this.f$1;
        Handler handlerCreateAsync = Handler.createAsync(Looper.getMainLooper());
        int iNextInt = new Random().nextInt(Math.max(1000, 1));
        ProfileInstallerInitializer$$ExternalSyntheticLambda1 profileInstallerInitializer$$ExternalSyntheticLambda1 = new ProfileInstallerInitializer$$ExternalSyntheticLambda1(0);
        profileInstallerInitializer$$ExternalSyntheticLambda1.f$0 = context;
        VarHandle.storeStoreFence();
        handlerCreateAsync.postDelayed(profileInstallerInitializer$$ExternalSyntheticLambda1, iNextInt + 5000);
    }
}
