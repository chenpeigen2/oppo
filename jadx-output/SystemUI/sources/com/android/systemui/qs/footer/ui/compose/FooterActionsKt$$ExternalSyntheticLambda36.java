package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.common.shared.model.Icon;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda36 implements Function2 {
    public /* synthetic */ Icon f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Icon icon = this.f$0;
        String str = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        boolean z2 = this.f$4;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        FooterActionsKt.TextButtonContent(icon, str, modifier, z, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1), i);
        return Unit.INSTANCE;
    }
}
