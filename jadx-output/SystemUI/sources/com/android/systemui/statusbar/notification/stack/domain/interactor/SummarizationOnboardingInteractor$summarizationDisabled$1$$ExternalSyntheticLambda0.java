package com.android.systemui.statusbar.notification.stack.domain.interactor;

import android.content.Intent;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SummarizationOnboardingInteractor$summarizationDisabled$1$$ExternalSyntheticLambda0 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(((Intent) obj).getIntExtra("android.intent.extra.USER_ID", 0));
    }
}
