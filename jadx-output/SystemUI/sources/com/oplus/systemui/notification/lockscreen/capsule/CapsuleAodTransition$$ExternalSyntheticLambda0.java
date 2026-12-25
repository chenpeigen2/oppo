package com.oplus.systemui.notification.lockscreen.capsule;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CapsuleAodTransition$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View view = (View) obj;
        if (view instanceof CapsuleItemView) {
            return (CapsuleItemView) view;
        }
        return null;
    }
}
