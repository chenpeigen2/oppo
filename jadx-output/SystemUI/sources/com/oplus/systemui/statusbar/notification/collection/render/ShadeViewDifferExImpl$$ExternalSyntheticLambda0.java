package com.oplus.systemui.statusbar.notification.collection.render;

import com.android.systemui.R;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ShadeViewDifferExImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeViewDifferExImpl f$0;

    public /* synthetic */ ShadeViewDifferExImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ShadeViewDifferExImpl shadeViewDifferExImpl = this.f$0;
        switch (i) {
            case 0:
                return shadeViewDifferExImpl.context.getResources().getStringArray(R.array.move_to_first_notification_whitelist);
            default:
                return ShadeViewDifferExImpl.$r8$lambda$TZEg0eD0nvqMSxWwvZzCxMWFuyI(shadeViewDifferExImpl);
        }
    }
}
