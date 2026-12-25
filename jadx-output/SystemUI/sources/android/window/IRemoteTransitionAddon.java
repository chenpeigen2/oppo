package android.window;

import android.window.IRemoteTransition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface IRemoteTransitionAddon extends IRemoteTransition {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Stub extends IRemoteTransition.Stub {
        public void onTransitionAbort() {
        }
    }

    default void onTransitionAbort() {
    }
}
