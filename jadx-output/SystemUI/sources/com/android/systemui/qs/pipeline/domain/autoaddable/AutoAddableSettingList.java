package com.android.systemui.qs.pipeline.domain.autoaddable;

import android.content.res.Resources;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.domain.autoaddable.AutoAddableSetting;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AutoAddableSettingList {
    public static final AutoAddableSettingList INSTANCE = new AutoAddableSettingList();
    private static final String SETTING_SEPARATOR = ":";
    private static final String TAG = "AutoAddableSettingList";

    public final Iterable<AutoAddable> parseSettingsResource(Resources resources, AutoAddableSetting.Factory factory) throws Resources.NotFoundException {
        String[] stringArray = resources.getStringArray(R.array.config_quickSettingsAutoAdd);
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            str.getClass();
            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{":"}, 2, 2);
            AutoAddableSetting autoAddableSettingCreate = null;
            if (listSplit$default.size() == 2) {
                String str2 = (String) listSplit$default.get(0);
                String str3 = (String) listSplit$default.get(1);
                TileSpec.Companion companion = TileSpec.Companion;
                if (Intrinsics.areEqual(companion.create(str3), TileSpec.Invalid.INSTANCE)) {
                    Log.w(TAG, "Malformed item in array: ".concat(str));
                } else {
                    autoAddableSettingCreate = factory.create(str2, companion.create(str3));
                }
            } else {
                Log.w(TAG, "Malformed item in array: ".concat(str));
            }
            if (autoAddableSettingCreate != null) {
                arrayList.add(autoAddableSettingCreate);
            }
        }
        return arrayList;
    }
}
