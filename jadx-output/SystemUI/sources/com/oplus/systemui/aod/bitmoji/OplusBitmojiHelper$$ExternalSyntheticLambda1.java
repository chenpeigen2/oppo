package com.oplus.systemui.aod.bitmoji;

import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusBitmojiHelper$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ OplusBitmojiHelper f$0;
    public /* synthetic */ OplusBitmojiHelper.BitmojiCallback f$1;

    @Override // java.lang.Runnable
    public final void run() {
        OplusBitmojiHelper oplusBitmojiHelper = this.f$0;
        OplusBitmojiHelper.BitmojiCallback bitmojiCallback = this.f$1;
        int bitmojiStatus = oplusBitmojiHelper.getBitmojiStatus();
        OplusBitmojiHelper$$ExternalSyntheticLambda2 oplusBitmojiHelper$$ExternalSyntheticLambda2 = new OplusBitmojiHelper$$ExternalSyntheticLambda2();
        oplusBitmojiHelper$$ExternalSyntheticLambda2.f$0 = bitmojiCallback;
        oplusBitmojiHelper$$ExternalSyntheticLambda2.f$1 = bitmojiStatus;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(oplusBitmojiHelper$$ExternalSyntheticLambda2);
    }
}
