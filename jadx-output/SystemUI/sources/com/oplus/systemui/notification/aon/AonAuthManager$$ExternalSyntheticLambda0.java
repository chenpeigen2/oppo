package com.oplus.systemui.notification.aon;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AonAuthManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AonAuthManager f$0;

    public /* synthetic */ AonAuthManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AonAuthManager aonAuthManager = this.f$0;
        switch (i) {
            case 0:
                return aonAuthManager.getFaceAuth().getFaceAuthHandler$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic();
            case 1:
                return AonAuthManager.m10286$r8$lambda$XGifQe7873HQw0ayLsd82hnUVk(aonAuthManager);
            case 2:
                return AonAuthManager.$r8$lambda$8Zx_j0GFnDZn7S7eKCEic1BdQe4(aonAuthManager);
            default:
                return AonAuthManager.$r8$lambda$a5fsIOMgQVzpFgI9HPjkVpOukZU(aonAuthManager);
        }
    }
}
