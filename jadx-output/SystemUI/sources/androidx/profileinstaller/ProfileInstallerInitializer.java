package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import androidx.startup.Initializer;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class ProfileInstallerInitializer implements Initializer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Result {
    }

    @Override // androidx.startup.Initializer
    public final Object create(Context context) {
        Context applicationContext = context.getApplicationContext();
        Choreographer choreographer = Choreographer.getInstance();
        ProfileInstallerInitializer$$ExternalSyntheticLambda0 profileInstallerInitializer$$ExternalSyntheticLambda0 = new ProfileInstallerInitializer$$ExternalSyntheticLambda0();
        profileInstallerInitializer$$ExternalSyntheticLambda0.f$0 = this;
        profileInstallerInitializer$$ExternalSyntheticLambda0.f$1 = applicationContext;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallback(profileInstallerInitializer$$ExternalSyntheticLambda0);
        return new Result();
    }

    @Override // androidx.startup.Initializer
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
