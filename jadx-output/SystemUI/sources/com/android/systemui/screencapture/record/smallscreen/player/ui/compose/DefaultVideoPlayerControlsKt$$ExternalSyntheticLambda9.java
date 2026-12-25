package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ DrawableLoaderViewModel f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DrawableLoaderViewModel drawableLoaderViewModel = this.f$0;
        boolean z = this.f$1;
        Function1 function1 = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        long j = this.f$5;
        Modifier modifier = this.f$6;
        int i3 = this.f$7;
        ((Integer) obj2).getClass();
        DefaultVideoPlayerControlsKt.m6607PlayerButtoncd68TDI(drawableLoaderViewModel, z, function1, i, i2, j, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }
}
