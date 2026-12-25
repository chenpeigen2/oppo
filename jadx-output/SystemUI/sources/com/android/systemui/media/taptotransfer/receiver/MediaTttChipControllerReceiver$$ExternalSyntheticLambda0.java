package com.android.systemui.media.taptotransfer.receiver;

import com.android.systemui.media.taptotransfer.receiver.MediaTttChipControllerReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaTttChipControllerReceiver$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ String f$0;
    public /* synthetic */ MediaTttChipControllerReceiver f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str = this.f$0;
        MediaTttChipControllerReceiver mediaTttChipControllerReceiver = this.f$1;
        MediaTttChipControllerReceiver.Companion companion = MediaTttChipControllerReceiver.Companion;
        if (str != null) {
            ((MediaTttReceiverLogger) mediaTttChipControllerReceiver.getLogger$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()).logPackageNotFound(str);
        }
        return Unit.INSTANCE;
    }
}
