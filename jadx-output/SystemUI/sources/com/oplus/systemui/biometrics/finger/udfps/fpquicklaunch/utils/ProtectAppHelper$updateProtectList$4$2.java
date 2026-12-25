package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils;

import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.ProtectAppHelper;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ProtectAppHelper$updateProtectList$4$2 implements Consumer {
    public static final ProtectAppHelper$updateProtectList$4$2 INSTANCE = new ProtectAppHelper$updateProtectList$4$2();

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((ProtectAppHelper.ProtectListener) obj).onProtectListUpdate();
    }
}
