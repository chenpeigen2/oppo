package com.android.systemui.tuner;

import android.provider.Settings;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class TunerServiceImpl$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ TunerServiceImpl f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.function.Supplier
    public final Object get() {
        TunerServiceImpl tunerServiceImpl = this.f$0;
        return Settings.Secure.getStringForUser(tunerServiceImpl.mContentResolver, this.f$1, tunerServiceImpl.mCurrentUser);
    }
}
