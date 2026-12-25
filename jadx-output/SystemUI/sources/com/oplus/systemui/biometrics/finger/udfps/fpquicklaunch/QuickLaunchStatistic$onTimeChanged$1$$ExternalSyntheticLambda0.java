package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch;

import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class QuickLaunchStatistic$onTimeChanged$1$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        return entry.getKey() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + entry.getValue();
    }
}
