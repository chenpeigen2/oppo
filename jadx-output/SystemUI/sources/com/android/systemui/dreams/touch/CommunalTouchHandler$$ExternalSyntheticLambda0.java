package com.android.systemui.dreams.touch;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalTouchHandler$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalTouchHandler f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        CommunalTouchHandler communalTouchHandler = this.f$0;
        switch (i) {
            case 0:
                communalTouchHandler.setIsEnabled((Boolean) obj);
                break;
            default:
                communalTouchHandler.mLayoutDirection = ((Integer) obj).intValue();
                break;
        }
    }
}
