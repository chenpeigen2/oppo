package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.media.remedia.ui.compose.Media;
import com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda60 implements Function2 {
    public /* synthetic */ MediaViewModel.Factory f$0;
    public /* synthetic */ MediaPresentationStyle f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ MediaUiBehavior f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Media.Location f$7;
    public /* synthetic */ Function0 f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MediaViewModel.Factory factory = this.f$0;
        MediaPresentationStyle mediaPresentationStyle = this.f$1;
        MediaUiBehavior mediaUiBehavior = this.f$2;
        Function0 function0 = this.f$3;
        Modifier modifier = this.f$4;
        Function0 function02 = this.f$5;
        Function0 function03 = this.f$6;
        Media.Location location = this.f$7;
        Function0 function04 = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).intValue();
        MediaKt.Media(factory, mediaPresentationStyle, mediaUiBehavior, function0, modifier, function02, function03, location, function04, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
