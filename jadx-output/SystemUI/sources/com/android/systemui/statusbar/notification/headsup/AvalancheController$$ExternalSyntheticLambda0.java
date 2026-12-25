package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AvalancheController$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AvalancheController f$0;

    public /* synthetic */ AvalancheController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        AvalancheController avalancheController = this.f$0;
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = (HeadsUpManagerImpl.HeadsUpEntry) obj;
        switch (i) {
        }
        return avalancheController.getKey(headsUpEntry);
    }
}
