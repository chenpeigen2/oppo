package com.android.systemui.util;

import android.view.View;
import com.android.systemui.animation.back.BackTransformation;
import com.android.systemui.animation.back.BackTransformationKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DialogKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ View f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BackTransformationKt.applyTo((BackTransformation) obj, this.f$0);
        return Unit.INSTANCE;
    }
}
