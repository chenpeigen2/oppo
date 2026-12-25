package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda36 implements Function2 {
    public /* synthetic */ MediaSecondaryActionViewModel f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MediaSecondaryActionViewModel mediaSecondaryActionViewModel = this.f$0;
        long j = this.f$1;
        String str = this.f$2;
        Modifier modifier = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).getClass();
        MediaKt.m6115SecondaryActionContentsW7UJKQ(mediaSecondaryActionViewModel, j, str, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
