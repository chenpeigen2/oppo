package androidx.fragment.app;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class FragmentManager$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ FragmentManagerImpl f$0;

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f$0.mBackStackChangeListeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
    }
}
