package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VideoPlayer$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ VideoPlayer f$0;
    public /* synthetic */ Uri f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function4 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        VideoPlayer videoPlayer = this.f$0;
        Uri uri = this.f$1;
        Modifier modifier = this.f$2;
        Function4 function4 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).getClass();
        videoPlayer.Content(uri, modifier, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
