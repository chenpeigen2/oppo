package com.android.settingslib;

import com.android.systemui.R;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class RestrictedPreferenceHelper$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ RestrictedPreferenceHelper f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f$0.mContext.getString(R.string.disabled_by_admin_summary_text);
    }
}
