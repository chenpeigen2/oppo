package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda73 implements Function2 {
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ MediaPresentationStyle f$2;
    public /* synthetic */ MediaPresentationStyle f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MediaViewModel mediaViewModel = this.f$0;
        int i = this.f$1;
        MediaPresentationStyle mediaPresentationStyle = this.f$2;
        MediaPresentationStyle mediaPresentationStyle2 = this.f$3;
        Modifier modifier = this.f$4;
        Function0 function0 = this.f$5;
        Function0 function02 = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).getClass();
        MediaKt.Card(mediaViewModel, i, mediaPresentationStyle, mediaPresentationStyle2, modifier, function0, function02, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
