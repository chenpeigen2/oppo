package com.oplus.systemui.aod.bitmoji.triggers;

import android.content.Context;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TGIFTrigger extends CategoryTrigger {
    public static final Companion Companion = new Companion();
    public static final String TRIGGER_ID = "tgif";
    private final TGIFTrigger$mCallback$1 mCallback;
    public boolean mInTGIF;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TGIFTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        super(context, oplusBitmojiManager);
        TGIFTrigger$mCallback$1 tGIFTrigger$mCallback$1 = new TGIFTrigger$mCallback$1();
        tGIFTrigger$mCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = tGIFTrigger$mCallback$1;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{TRIGGER_ID};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return TRIGGER_ID;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        return TRIGGER_ID;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 2;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void init() {
        getKeyguardUpdateMonitor().registerCallback(this.mCallback);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final boolean isActive() {
        return this.mInTGIF;
    }
}
