package com.android.systemui.util.settings;

import android.database.ContentObserver;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class UserSettingsProxy$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ UserSettingsProxy f$0;
    public /* synthetic */ Uri f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ ContentObserver f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        UserSettingsProxy userSettingsProxy = this.f$0;
        userSettingsProxy.registerContentObserverForUserSync(this.f$1, this.f$2, this.f$3, userSettingsProxy.getUserId());
        return Unit.INSTANCE;
    }
}
