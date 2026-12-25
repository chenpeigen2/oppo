package com.oplus.systemui.aod.bitmoji.triggers.base;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class CategoryTrigger$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ CategoryTrigger f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        CategoryTrigger categoryTrigger = this.f$0;
        categoryTrigger.mBitmojiManager.onTriggerChanged(this.f$1, this.f$2);
    }
}
