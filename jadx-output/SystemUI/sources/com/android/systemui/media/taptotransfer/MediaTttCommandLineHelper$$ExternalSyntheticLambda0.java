package com.android.systemui.media.taptotransfer;

import com.android.systemui.media.taptotransfer.MediaTttCommandLineHelper;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MediaTttCommandLineHelper$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaTttCommandLineHelper f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        MediaTttCommandLineHelper mediaTttCommandLineHelper = this.f$0;
        switch (i) {
            case 0:
                MediaTttCommandLineHelper.SenderCommand senderCommand = new MediaTttCommandLineHelper.SenderCommand();
                senderCommand.this$0 = mediaTttCommandLineHelper;
                VarHandle.storeStoreFence();
                return senderCommand;
            default:
                MediaTttCommandLineHelper.ReceiverCommand receiverCommand = new MediaTttCommandLineHelper.ReceiverCommand();
                receiverCommand.this$0 = mediaTttCommandLineHelper;
                VarHandle.storeStoreFence();
                return receiverCommand;
        }
    }
}
