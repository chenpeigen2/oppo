package com.android.keyguard;

import android.view.ViewGroup;
import com.android.systemui.R;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityContainer$$ExternalSyntheticLambda2 implements Supplier {
    public /* synthetic */ KeyguardSecurityContainer f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.util.function.Supplier
    public final Object get() {
        return ((ViewGroup) this.f$0).mContext.getString(R.string.kg_failed_attempts_almost_at_erase_profile, Integer.valueOf(this.f$1), Integer.valueOf(this.f$2));
    }
}
