package com.oplus.systemui.aod.bitmoji.triggers;

import com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger;
import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DateTrigger extends CategoryTrigger {
    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"weekday", "weekend"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        int i = Calendar.getInstance().get(7);
        return (i < 2 || i > 6) ? "weekend" : "weekday";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        String currentCategory = getCurrentCategory();
        currentCategory.hashCode();
        if (currentCategory.equals("weekday")) {
            return "date_weekday";
        }
        if (currentCategory.equals("weekend")) {
            return "date_weekend";
        }
        return null;
    }
}
