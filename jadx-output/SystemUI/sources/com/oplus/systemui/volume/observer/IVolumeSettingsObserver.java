package com.oplus.systemui.volume.observer;

import android.content.Context;
import com.oplusos.systemui.common.observer.IObserverListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IVolumeSettingsObserver {
    void registerObserver(Context context, IObserverListener iObserverListener);
}
