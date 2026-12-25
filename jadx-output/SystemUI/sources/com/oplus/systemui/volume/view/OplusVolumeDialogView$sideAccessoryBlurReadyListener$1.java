package com.oplus.systemui.volume.view;

import com.oplus.systemui.volume.utils.material.VolumeBgBlurRuntime;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final /* synthetic */ class OplusVolumeDialogView$sideAccessoryBlurReadyListener$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((VolumeBgBlurRuntime) this.receiver).bindAccessoryIfReady((OplusVolumeSideAccessoryButton) obj);
        return Unit.INSTANCE;
    }
}
