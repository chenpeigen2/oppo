package com.oplus.systemui.seedlingservice.mediaControl;

import android.os.Bundle;
import com.oplus.systemui.seedlingservice.eventmanager.Event;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class MediaControlTip$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaControlTip$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return MediaControlTip.cardUpdateData$lambda$7((Bundle) obj);
            case 1:
                return MediaControlTip.onEvent$lambda$0((Event) obj);
            default:
                return MediaControlTip.updateNotificationSeedling$lambda$16$lambda$15$lambda$14((SeedlingMediaData) obj);
        }
    }
}
