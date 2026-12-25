package com.oplus.systemui.notification.aod.notification;

import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class TextViewAodWrapper$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextViewAodWrapper f$0;

    public /* synthetic */ TextViewAodWrapper$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int color;
        int i = this.$r8$classId;
        TextViewAodWrapper textViewAodWrapper = this.f$0;
        switch (i) {
            case 0:
                color = textViewAodWrapper.context.getColor(R.color.notification_panoramic_aod_time);
                break;
            default:
                color = textViewAodWrapper.context.getColor(R.color.notification_panoramic_aod_other);
                break;
        }
        return Integer.valueOf(color);
    }
}
