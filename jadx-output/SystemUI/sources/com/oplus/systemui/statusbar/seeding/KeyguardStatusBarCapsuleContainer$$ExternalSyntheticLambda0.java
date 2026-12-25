package com.oplus.systemui.statusbar.seeding;

import android.content.Context;
import com.android.systemui.R;
import com.oplus.systemui.statusbar.seeding.KeyguardStatusBarCapsuleContainer;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class KeyguardStatusBarCapsuleContainer$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        KeyguardStatusBarCapsuleContainer.Companion companion = KeyguardStatusBarCapsuleContainer.Companion;
        return Integer.valueOf((int) context.getResources().getDimension(R.dimen.oplus_carrier_padding));
    }
}
