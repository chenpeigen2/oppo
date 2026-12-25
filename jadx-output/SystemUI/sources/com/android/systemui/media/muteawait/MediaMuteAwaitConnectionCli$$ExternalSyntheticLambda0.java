package com.android.systemui.media.muteawait;

import com.android.systemui.media.muteawait.MediaMuteAwaitConnectionCli;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class MediaMuteAwaitConnectionCli$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ MediaMuteAwaitConnectionCli f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaMuteAwaitConnectionCli mediaMuteAwaitConnectionCli = this.f$0;
        MediaMuteAwaitConnectionCli.MuteAwaitCommand muteAwaitCommand = new MediaMuteAwaitConnectionCli.MuteAwaitCommand();
        muteAwaitCommand.this$0 = mediaMuteAwaitConnectionCli;
        VarHandle.storeStoreFence();
        return muteAwaitCommand;
    }
}
