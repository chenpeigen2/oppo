package com.android.systemui.util.settings;

import android.database.ContentObserver;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class UserSettingsProxy$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UserSettingsProxy f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ ContentObserver f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.registerContentObserverForUserSync((String) this.f$1, this.f$2, this.f$3);
                break;
            default:
                this.f$0.registerContentObserverForUserSync((Uri) this.f$1, this.f$2, this.f$3);
                break;
        }
        return Unit.INSTANCE;
    }
}
