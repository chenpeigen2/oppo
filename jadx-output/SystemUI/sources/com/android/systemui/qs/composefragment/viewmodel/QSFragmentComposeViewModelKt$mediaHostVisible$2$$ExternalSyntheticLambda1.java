package com.android.systemui.qs.composefragment.viewmodel;

import com.android.systemui.media.controls.ui.view.MediaHost;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ MediaHost f$0;
    public /* synthetic */ QSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeVisibilityChangeListener(this.f$1);
        return Unit.INSTANCE;
    }
}
