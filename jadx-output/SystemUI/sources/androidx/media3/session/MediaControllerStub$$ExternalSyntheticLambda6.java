package androidx.media3.session;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.ListenerSet$$ExternalSyntheticLambda1;
import androidx.media3.session.MediaControllerStub;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MediaControllerStub$$ExternalSyntheticLambda6 implements MediaControllerStub.ControllerTask {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MediaControllerStub$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        switch (this.$r8$classId) {
            case 0:
                MediaControllerStub.lambda$onDisconnected$1(mediaControllerImplBase);
                break;
            default:
                ListenerSet listenerSet = mediaControllerImplBase.listeners;
                listenerSet.verifyCurrentThread();
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(listenerSet.listeners);
                ArrayDeque arrayDeque = listenerSet.queuedEvents;
                ListenerSet$$ExternalSyntheticLambda1 listenerSet$$ExternalSyntheticLambda1 = new ListenerSet$$ExternalSyntheticLambda1();
                listenerSet$$ExternalSyntheticLambda1.f$0 = copyOnWriteArraySet;
                VarHandle.storeStoreFence();
                arrayDeque.add(listenerSet$$ExternalSyntheticLambda1);
                listenerSet.flushEvents();
                break;
        }
    }
}
