package com.oplus.systemui.aod.bitmoji.triggers;

import com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger;
import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TimeTrigger extends CategoryTrigger {
    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"mornin", "afternoon", "evening", "night"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        int i = Calendar.getInstance().get(11);
        return (i < 6 || i >= 12) ? (i < 12 || i >= 16) ? (i < 16 || i >= 22) ? "night" : "evening" : "afternoon" : "mornin";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        String currentCategory = getCurrentCategory();
        currentCategory.hashCode();
        switch (currentCategory) {
            case "evening":
                return "time_evening";
            case "mornin":
                return "time_morning";
            case "night":
                return "time_night";
            case "afternoon":
                return "time_afternoon";
            default:
                return null;
        }
    }
}
