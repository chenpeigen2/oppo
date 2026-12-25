package com.android.systemui.doze.dagger;

import com.android.systemui.doze.DozeMachine;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DozeComponent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Builder {
        DozeComponent build(DozeMachine.Service service);
    }

    DozeMachine getDozeMachine();
}
