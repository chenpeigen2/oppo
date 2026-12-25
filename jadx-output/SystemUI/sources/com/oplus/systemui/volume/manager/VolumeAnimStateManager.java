package com.oplus.systemui.volume.manager;

import com.oplus.systemui.navigationbar.eximpl.NavigationBarExImpl$addVolumeAnimStateChangeListener$volumeListener$1;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VolumeAnimStateManager {
    public static final VolumeAnimStateManager INSTANCE = new VolumeAnimStateManager();
    private static final CopyOnWriteArrayList<VolumeAnimStateChangeListener> stateListeners = new CopyOnWriteArrayList<>();
    public static boolean volumeAnimPlaying;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface VolumeAnimStateChangeListener {
    }

    public static void updateVolumeAnimPlay(boolean z) {
        if (volumeAnimPlaying != z) {
            volumeAnimPlaying = z;
            Iterator<T> it = stateListeners.iterator();
            while (it.hasNext()) {
                ((NavigationBarExImpl$addVolumeAnimStateChangeListener$volumeListener$1) ((VolumeAnimStateChangeListener) it.next())).onVolumeAnimStateChanged(volumeAnimPlaying);
            }
        }
    }

    public final void addStateChangeListener(VolumeAnimStateChangeListener volumeAnimStateChangeListener) {
        CopyOnWriteArrayList<VolumeAnimStateChangeListener> copyOnWriteArrayList = stateListeners;
        if (copyOnWriteArrayList.contains(volumeAnimStateChangeListener)) {
            return;
        }
        copyOnWriteArrayList.add(volumeAnimStateChangeListener);
        ((NavigationBarExImpl$addVolumeAnimStateChangeListener$volumeListener$1) volumeAnimStateChangeListener).onVolumeAnimStateChanged(volumeAnimPlaying);
    }

    public final void removeStateChangeListener(VolumeAnimStateChangeListener volumeAnimStateChangeListener) {
        stateListeners.remove(volumeAnimStateChangeListener);
    }
}
