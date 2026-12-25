package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.screencapture.common.ui.viewmodel.TargetViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShareContentListKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ TargetViewModel f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        ((Integer) obj2).getClass();
        ShareContentListKt.SelectorItem(this.f$0, this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
