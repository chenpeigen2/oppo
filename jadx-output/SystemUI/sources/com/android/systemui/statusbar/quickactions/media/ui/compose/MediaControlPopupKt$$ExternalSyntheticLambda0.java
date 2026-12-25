package com.android.systemui.statusbar.quickactions.media.ui.compose;

import android.widget.FrameLayout;
import com.android.systemui.statusbar.quickactions.media.ui.viewmodel.MediaControlPopupViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MediaControlPopupKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MediaControlPopupViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaControlPopupViewModel mediaControlPopupViewModel = this.f$0;
        mediaControlPopupViewModel.getMediaHost().getHostView().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return mediaControlPopupViewModel.getMediaHost().getHostView();
    }
}
