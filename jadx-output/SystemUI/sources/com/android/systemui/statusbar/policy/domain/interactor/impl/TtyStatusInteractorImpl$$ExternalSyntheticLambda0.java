package com.android.systemui.statusbar.policy.domain.interactor.impl;

import android.content.Intent;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TtyStatusInteractorImpl$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ TtyStatusInteractorImpl f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return Boolean.valueOf(((Intent) obj).getIntExtra("android.telecom.extra.CURRENT_TTY_MODE", 0) != 0);
    }
}
