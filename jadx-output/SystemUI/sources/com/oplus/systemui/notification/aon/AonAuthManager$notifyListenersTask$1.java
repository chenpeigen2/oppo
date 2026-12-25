package com.oplus.systemui.notification.aon;

import com.oplus.systemui.notification.aon.AonAuthManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AonAuthManager$notifyListenersTask$1 implements Runnable {
    public /* synthetic */ AonAuthManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        CopyOnWriteArraySet copyOnWriteArraySet = this.this$0.authStateListeners;
        AonAuthManager aonAuthManager = this.this$0;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((AonAuthManager.IAonAuthStateListener) it.next()).onAuthStateChange(aonAuthManager.getAonAuthResult());
        }
    }
}
