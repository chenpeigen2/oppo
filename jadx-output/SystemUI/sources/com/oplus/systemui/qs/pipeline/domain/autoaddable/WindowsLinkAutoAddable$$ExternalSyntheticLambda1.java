package com.oplus.systemui.qs.pipeline.domain.autoaddable;

import android.os.SystemProperties;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.qs.pipeline.domain.autoaddable.WindowsLinkAutoAddable;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowsLinkAutoAddable$$ExternalSyntheticLambda1 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WindowsLinkAutoAddable.Companion companion = WindowsLinkAutoAddable.Companion;
        return Integer.valueOf(SystemProperties.getInt(OplusWakeUpController.PROP_FIRST_API_LEVEL, -1));
    }
}
