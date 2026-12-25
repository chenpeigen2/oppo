package com.android.systemui.statusbar;

import android.content.res.Resources;
import com.android.systemui.R;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda7 implements Supplier {
    public /* synthetic */ Resources f$0;
    public /* synthetic */ CharSequence f$1;

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f$0.getString(R.string.do_disclosure_with_name, this.f$1);
    }
}
