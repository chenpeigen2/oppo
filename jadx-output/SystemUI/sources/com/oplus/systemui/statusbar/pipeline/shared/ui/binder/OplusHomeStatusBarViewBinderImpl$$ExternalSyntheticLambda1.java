package com.oplus.systemui.statusbar.pipeline.shared.ui.binder;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class OplusHomeStatusBarViewBinderImpl$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Ref$ObjectRef f$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f$0;
        ((View) ref$ObjectRef.element).setTranslationX(((Float) obj).floatValue());
        return Unit.INSTANCE;
    }
}
