package com.android.systemui.volume;

import android.content.Context;
import com.android.systemui.volume.domain.interactor.AudioSharingInteractor;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ AudioSharingInteractor f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return this.f$0.audioSharingVolumeBarAvailable((Context) obj, (Continuation) obj2);
    }
}
