package com.android.systemui.notifications.intelligence.rules.ui.composable;

import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AysncUriImageKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Uri f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ Function4 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Uri uri = this.f$0;
        String str = this.f$1;
        float f = this.f$2;
        Function4 function4 = this.f$3;
        Modifier modifier = this.f$4;
        Function2 function2 = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).intValue();
        AysncUriImageKt.m6137AsyncUriImageosbwsH8(uri, str, f, function4, modifier, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
