package com.android.systemui.media.remedia.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaViewModel mediaViewModel = this.f$0;
        int i = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        if (mediaViewModel.getSelectedCardIndex() != i) {
            Path$$ExternalSyntheticBUOutline0.m$1("Can't seek on a card that's not the selected card!");
            return null;
        }
        mediaViewModel.setScrubbing(true);
        mediaViewModel.setSeekProgress(fFloatValue);
        return Unit.INSTANCE;
    }
}
