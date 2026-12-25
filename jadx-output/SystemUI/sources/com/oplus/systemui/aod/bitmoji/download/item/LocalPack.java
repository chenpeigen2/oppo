package com.oplus.systemui.aod.bitmoji.download.item;

import android.net.Uri;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiHelper;
import com.oplus.systemui.aod.bitmoji.triggers.BatteryTrigger;
import com.oplus.utrace.lib.HLogConst;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LocalPack extends Pack {
    public static final Companion Companion = new Companion();
    private static final String[] STICKER_BATTERY_LOW = {"a5dd74df-da36-4095-9bd0-ad786f85f237"};
    private static final String[] STICKER_CHARGING = {"2b617cc0-2f81-4699-a793-5bb32e1098cc"};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String[] getSTICKER_BATTERY_LOW() {
            return LocalPack.STICKER_BATTERY_LOW;
        }

        public final String[] getSTICKER_CHARGING() {
            return LocalPack.STICKER_CHARGING;
        }
    }

    public LocalPack(String str, boolean z) {
        super(str, z);
    }

    public final HashMap<String, Sticker> getLocalStickers() {
        String str = this.mId;
        String[] strArr = str.equals(BatteryTrigger.BATTERY_LOW) ? STICKER_BATTERY_LOW : str.equals(BatteryTrigger.CHARGING) ? STICKER_CHARGING : null;
        HashMap<String, Sticker> map = new HashMap<>();
        if (strArr != null && strArr.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(strArr);
            while (it.hasNext()) {
                String str2 = (String) it.next();
                Sticker sticker = new Sticker();
                OplusBitmojiHelper.getInstance().getClass();
                Uri uriBuild = OplusBitmojiHelper.getUriInner("me", "sticker", str2).buildUpon().appendQueryParameter("image_format", "webp").appendQueryParameter(HLogConst.KEY_SIZE, "normal").build();
                sticker.mUri = uriBuild;
                sticker.mPackId = str;
                sticker.mName = uriBuild.getLastPathSegment();
                map.put(sticker.getName(), sticker);
            }
        }
        return map;
    }

    public LocalPack(JSONObject jSONObject) {
        super(jSONObject);
    }
}
