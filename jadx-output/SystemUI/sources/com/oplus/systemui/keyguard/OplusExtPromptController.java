package com.oplus.systemui.keyguard;

import android.content.Context;
import com.oplus.systemui.keyguard.wallpaper.pictorial.OplusPictorialPromptController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusExtPromptController {
    private final Context mContext;
    private final OplusPictorialPromptController mPictorialPromptController;

    public OplusExtPromptController(Context context, OplusPictorialPromptController oplusPictorialPromptController) {
        this.mContext = context;
        this.mPictorialPromptController = oplusPictorialPromptController;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final String getPromptMsg(int i) {
        return this.mPictorialPromptController.getPictorialPromptMsg(i);
    }

    public final void removePromptMsg() {
        this.mPictorialPromptController.removePictorialPromptMsg();
    }
}
