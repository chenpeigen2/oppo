package com.oplus.systemui.keyguard.view;

import android.content.Context;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.view.OplusLaunchableImageView;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusLaunchableImageView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        OplusLaunchableImageView.Companion companion = OplusLaunchableImageView.Companion;
        return Integer.valueOf(KeyguardUtils.Companion.dp2px(context, 75.0f));
    }
}
