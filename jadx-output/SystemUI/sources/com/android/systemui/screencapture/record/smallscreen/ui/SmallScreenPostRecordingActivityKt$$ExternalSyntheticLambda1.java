package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivityKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ DrawableLoaderViewModel f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        DrawableLoaderViewModel drawableLoaderViewModel = this.f$3;
        Modifier modifier = this.f$4;
        boolean z = this.f$5;
        int i3 = this.f$7;
        ((Integer) obj2).getClass();
        SmallScreenPostRecordingActivityKt.PostRecordButton(function0, i, i2, drawableLoaderViewModel, modifier, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1), i3);
        return Unit.INSTANCE;
    }
}
