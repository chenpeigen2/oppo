package com.oplus.systemui.aod.zenmode;

import android.content.ContentResolver;
import android.content.Context;
import com.oplus.systemui.aod.zenmode.ZenAodLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ZenAodLayout$mZenAodDataObserver$1$onChange$1 implements Runnable {
    public /* synthetic */ Context $context;
    public /* synthetic */ ZenAodLayout$mZenAodDataObserver$1 this$0;
    public /* synthetic */ ZenAodLayout this$1;

    @Override // java.lang.Runnable
    public final void run() {
        ContentResolver contentResolver;
        Context context = this.$context;
        if (context != null && (contentResolver = context.getContentResolver()) != null) {
            contentResolver.unregisterContentObserver(this.this$0);
        }
        ZenAodLayout zenAodLayout = this.this$1;
        ZenAodLayout.Companion companion = ZenAodLayout.Companion;
        zenAodLayout.initZenData();
        this.this$1.performAodUpdate(false);
    }
}
