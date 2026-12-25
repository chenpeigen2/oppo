package com.oplus.systemui.aod.bitmoji.triggers.base;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.android.internal.util.IndentingPrintWriter;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CategoryTrigger extends Trigger {
    public final HashMap mCategories;
    public final HashMap mUsedImageCount;

    public CategoryTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        this.mTag = getClass().getSimpleName();
        this.mContext = context;
        this.mBitmojiManager = oplusBitmojiManager;
        HashMap map = new HashMap();
        this.mCategories = map;
        HashMap map2 = new HashMap();
        this.mUsedImageCount = map2;
        String[] categories = getCategories();
        map.clear();
        map2.clear();
        for (String str : categories) {
            this.mCategories.put(str, getHelper().getImagesPathByPackId(str));
            this.mUsedImageCount.put(str, 0);
        }
    }

    public final void changeTrigger(String str, boolean z) {
        Handler handler = getHandler();
        CategoryTrigger$$ExternalSyntheticLambda0 categoryTrigger$$ExternalSyntheticLambda0 = new CategoryTrigger$$ExternalSyntheticLambda0();
        categoryTrigger$$ExternalSyntheticLambda0.f$0 = this;
        categoryTrigger$$ExternalSyntheticLambda0.f$1 = str;
        categoryTrigger$$ExternalSyntheticLambda0.f$2 = z;
        VarHandle.storeStoreFence();
        handler.post(categoryTrigger$$ExternalSyntheticLambda0);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        indentingPrintWriter.println("category=" + getCurrentCategory());
    }

    public abstract String[] getCategories();

    public abstract String getCurrentCategory();

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String[] getCurrentImageArray() {
        return (String[]) this.mCategories.get(getCurrentCategory());
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getCurrentPackId() {
        return getCurrentCategory();
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getPriority() {
        return 1;
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public int getUsedImageCount() {
        String currentCategory = getCurrentCategory();
        if (TextUtils.isEmpty(currentCategory) || this.mUsedImageCount.get(currentCategory) == null) {
            return 0;
        }
        return ((Integer) this.mUsedImageCount.get(currentCategory)).intValue();
    }
}
