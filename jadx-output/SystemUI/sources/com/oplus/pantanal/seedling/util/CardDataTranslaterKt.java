package com.oplus.pantanal.seedling.util;

import com.oplus.base.ocrscanner.oseesdk.utils.ApplicationUtil$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0;
import com.oplus.pantanal.seedling.constants.Constants;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CardDataTranslaterKt {
    private static final String CARDTYPE_SPLIT = "&";
    private static final String CARD_PREFIX = "card:";

    public static final int getCardId(String str) {
        try {
            return Integer.parseInt((String) StringsKt__StringsKt.split$default(str, new String[]{"&"}, 0, 6).get(1));
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("getCardId has error ", thM.getMessage(), Logger.INSTANCE, Constants.TAG);
            }
            return 0;
        }
    }

    public static final int getCardType(String str) {
        try {
            return Integer.parseInt((String) StringsKt__StringsKt.split$default(str, new String[]{"&"}, 0, 6).get(0));
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("getCardType has error ", thM.getMessage(), Logger.INSTANCE, Constants.TAG);
            }
            return 0;
        }
    }

    public static final int getHostId(String str) {
        try {
            return Integer.parseInt((String) StringsKt__StringsKt.split$default(str, new String[]{"&"}, 0, 6).get(2));
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("getHostId has error ", thM.getMessage(), Logger.INSTANCE, Constants.TAG);
            }
            return 0;
        }
    }

    public static final int getIdByWidgetCode(String str) {
        try {
            return Integer.parseInt(StringsKt__StringsJVMKt.replace(str, "&", "", false));
        } catch (Throwable th) {
            Throwable thM = ApplicationUtil$$ExternalSyntheticOutline0.m(th);
            if (thM != null) {
                SeedlingCardEventProvider$call$1$$ExternalSyntheticOutline0.m("get id by widget code has error ", thM.getMessage(), Logger.INSTANCE, "");
            }
            return 0;
        }
    }

    public static final String getWidgetId(int i, int i2, int i3) {
        return i + "&" + i2 + "&" + i3;
    }

    public static final String getWidgetIdByObserver(String str) {
        if (str.length() > 5) {
            return str.substring(5);
        }
        return null;
    }
}
