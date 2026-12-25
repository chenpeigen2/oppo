package com.android.systemui.scene.session.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SessionKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Session f$0;
    public /* synthetic */ Object[] f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Session session = this.f$0;
        Object[] objArr = this.f$1;
        String str = this.f$2;
        Function1 function1 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).getClass();
        SessionKt.SessionDisposableEffect(session, objArr, str, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
