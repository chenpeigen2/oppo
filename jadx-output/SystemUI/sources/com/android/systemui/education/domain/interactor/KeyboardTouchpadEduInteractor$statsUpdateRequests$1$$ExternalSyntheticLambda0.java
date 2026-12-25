package com.android.systemui.education.domain.interactor;

import com.android.systemui.LauncherProxyService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyboardTouchpadEduInteractor$statsUpdateRequests$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyboardTouchpadEduInteractor f$0;
    public /* synthetic */ KeyboardTouchpadEduInteractor$statsUpdateRequests$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyboardTouchpadEduInteractor keyboardTouchpadEduInteractor = this.f$0;
        keyboardTouchpadEduInteractor.launcherProxyService.removeCallback((LauncherProxyService.LauncherProxyListener) this.f$1);
        return Unit.INSTANCE;
    }
}
