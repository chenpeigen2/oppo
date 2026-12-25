package com.oplus.systemui.aod.bitmoji;

import com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger;
import com.oplus.systemui.aod.bitmoji.triggers.base.Trigger;
import java.util.Arrays;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusBitmojiManager$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ OplusBitmojiManager f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;

    @Override // java.lang.Runnable
    public final void run() {
        CategoryTrigger categoryTrigger;
        String[] categories;
        OplusBitmojiManager oplusBitmojiManager = this.f$0;
        String str = this.f$1;
        String str2 = this.f$2;
        if (oplusBitmojiManager.mTriggers.get(str) == null || (categories = (categoryTrigger = (CategoryTrigger) ((Trigger) oplusBitmojiManager.mTriggers.get(str))).getCategories()) == null || !Arrays.asList(categories).contains(str2)) {
            return;
        }
        categoryTrigger.mCategories.put(str2, categoryTrigger.getHelper().getImagesPathByPackId(str2));
        categoryTrigger.mUsedImageCount.put(str2, 0);
    }
}
