package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda10 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ MediaSecondaryActionViewModel f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ ElementKey f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        MediaSecondaryActionViewModel mediaSecondaryActionViewModel = this.f$1;
        Modifier modifier = this.f$2;
        String str = this.f$3;
        ElementKey elementKey = this.f$4;
        long j = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).getClass();
        MediaKt.m6114SecondaryActionV9fs2A(contentScope, mediaSecondaryActionViewModel, modifier, str, elementKey, j, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
