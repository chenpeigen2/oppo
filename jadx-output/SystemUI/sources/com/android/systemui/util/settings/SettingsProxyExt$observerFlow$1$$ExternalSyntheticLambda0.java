package com.android.systemui.util.settings;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class SettingsProxyExt$observerFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SettingsProxy f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ SettingsProxyExt$observerFlow$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((UserSettingsProxy) this.f$0).unregisterContentObserverAsync((SettingsProxyExt$observerFlow$1$observer$1) this.f$1);
                break;
            default:
                this.f$0.unregisterContentObserverAsync((SettingsProxyExt$observerFlow$2$observer$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
