package com.oplus.systemui.plugins.qs;

import android.content.Context;
import android.provider.Settings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusQSSpecialModeProvider$bindStub$1$2 implements Runnable {
    public /* synthetic */ Context $this_apply;
    public /* synthetic */ OplusQSSpecialModeProvider this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.colorfulSettingEnable = Settings.Secure.getIntForUser(this.$this_apply.getContentResolver(), "qs_tile_colorful_config", 0, this.$this_apply.getUserId()) == 0;
        this.this$0.updateColorfulConfigEnable();
    }
}
