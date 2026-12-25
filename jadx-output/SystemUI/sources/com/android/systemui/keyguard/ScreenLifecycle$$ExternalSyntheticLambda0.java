package com.android.systemui.keyguard;

import com.android.systemui.keyguard.ScreenLifecycle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ScreenLifecycle$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ScreenLifecycle.Observer observer = (ScreenLifecycle.Observer) obj;
        switch (this.$r8$classId) {
            case 0:
                observer.onScreenTurnedOn();
                break;
            case 1:
                observer.onScreenTurningOn();
                break;
            case 2:
                observer.onScreenTurningOff();
                break;
            default:
                observer.onScreenTurnedOff();
                break;
        }
    }
}
