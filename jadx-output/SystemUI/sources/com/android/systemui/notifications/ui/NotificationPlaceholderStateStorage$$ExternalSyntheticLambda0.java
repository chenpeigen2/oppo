package com.android.systemui.notifications.ui;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationPlaceholderStateStorage f$0;

    public /* synthetic */ NotificationPlaceholderStateStorage$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f$r8$lambda$SJ3eQ5ZsIUkyV5C2RGaoAOiKUqc;
        int i = this.$r8$classId;
        NotificationPlaceholderStateStorage notificationPlaceholderStateStorage = this.f$0;
        Map map = (Map) obj;
        switch (i) {
            case 0:
                f$r8$lambda$SJ3eQ5ZsIUkyV5C2RGaoAOiKUqc = NotificationPlaceholderStateStorage.$r8$lambda$SJ3eQ5ZsIUkyV5C2RGaoAOiKUqc(notificationPlaceholderStateStorage, map);
                break;
            case 1:
                return NotificationPlaceholderStateStorage.$r8$lambda$UA7X2D9LdtUsdUbbJeiv97qQzwc(notificationPlaceholderStateStorage, map);
            case 2:
                return NotificationPlaceholderStateStorage.$r8$lambda$oesVVQ0Qc9jxWcRzY01K2GEcOww(notificationPlaceholderStateStorage, map);
            case 3:
                f$r8$lambda$SJ3eQ5ZsIUkyV5C2RGaoAOiKUqc = NotificationPlaceholderStateStorage.$r8$lambda$WkEhyBLZ_BQE5KJ6a6NetSSiUdU(notificationPlaceholderStateStorage, map);
                break;
            default:
                return NotificationPlaceholderStateStorage.m6149$r8$lambda$xs_XK5MqjWMqzns95nIdaxwM6M(notificationPlaceholderStateStorage, map);
        }
        return Float.valueOf(f$r8$lambda$SJ3eQ5ZsIUkyV5C2RGaoAOiKUqc);
    }
}
