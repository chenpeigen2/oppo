package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.kairos.BuildScope;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda13 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconsInteractorKairosImpl f$0;

    public /* synthetic */ MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return MobileIconsInteractorKairosImpl.m6817$r8$lambda$EV_oIMW94iCcuidqUbWLUFmTSk(mobileIconsInteractorKairosImpl, buildScope);
            default:
                return MobileIconsInteractorKairosImpl.m6816$r8$lambda$9trRB6bMS6AKXkuTDo9L8vo_C8(mobileIconsInteractorKairosImpl, buildScope);
        }
    }
}
