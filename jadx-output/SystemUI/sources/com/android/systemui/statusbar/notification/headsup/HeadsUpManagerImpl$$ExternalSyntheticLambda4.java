package com.android.systemui.statusbar.notification.headsup;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class HeadsUpManagerImpl$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ HeadsUpManagerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        HeadsUpManagerImpl headsUpManagerImpl = this.f$0;
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue() != headsUpManagerImpl.mIsShadeOrQsExpanded) {
            headsUpManagerImpl.mIsShadeOrQsExpanded = bool.booleanValue();
            if (bool.booleanValue()) {
                headsUpManagerImpl.mHeadsUpAnimatingAway.setValue(Boolean.FALSE);
            }
        }
    }
}
