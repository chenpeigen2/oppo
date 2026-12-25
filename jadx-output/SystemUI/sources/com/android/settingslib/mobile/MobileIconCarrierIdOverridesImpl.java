package com.android.settingslib.mobile;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Log;
import com.android.systemui.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MobileIconCarrierIdOverridesImpl implements MobileIconCarrierIdOverrides {
    public static final Companion Companion = new Companion();
    private static final Map<Integer, Integer> MAPPING = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(2032, Integer.valueOf(R.array.carrierId_2032_iconOverrides)));
    private static final String TAG = "MobileIconOverrides";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Map<String, Integer> parseNetworkIconOverrideTypedArray(TypedArray typedArray) {
            if (typedArray.length() % 2 != 0) {
                Log.w(MobileIconCarrierIdOverridesImpl.TAG, "override must contain an even number of (key, value) entries. skipping");
                return MapsKt__MapsKt.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IntProgression intProgressionStep = RangesKt___RangesKt.step(RangesKt___RangesKt.until(0, typedArray.length()), 2);
            int first = intProgressionStep.getFirst();
            int last = intProgressionStep.getLast();
            int step = intProgressionStep.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    String string = typedArray.getString(first);
                    int resourceId = typedArray.getResourceId(first + 1, 0);
                    if (string == null || resourceId == 0) {
                        Log.w(MobileIconCarrierIdOverridesImpl.TAG, "Invalid override found. Skipping");
                    } else {
                        linkedHashMap.put(string, Integer.valueOf(resourceId));
                    }
                    if (first == last) {
                        break;
                    }
                    first += step;
                }
            }
            return linkedHashMap;
        }
    }

    public static final Map<String, Integer> parseNetworkIconOverrideTypedArray(TypedArray typedArray) {
        return Companion.parseNetworkIconOverrideTypedArray(typedArray);
    }

    public final boolean carrierIdEntryExists(int i) {
        Companion companion = Companion;
        Map<Integer, Integer> map = MAPPING;
        companion.getClass();
        return map.containsKey(Integer.valueOf(i));
    }

    @Override // com.android.settingslib.mobile.MobileIconCarrierIdOverrides
    public int getOverrideFor(int i, String str, Resources resources) throws Resources.NotFoundException {
        Integer num = MAPPING.get(Integer.valueOf(i));
        if (num != null) {
            TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(num.intValue());
            Map<String, Integer> networkIconOverrideTypedArray = Companion.parseNetworkIconOverrideTypedArray(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
            Integer num2 = networkIconOverrideTypedArray.get(str);
            if (num2 != null) {
                return num2.intValue();
            }
        }
        return 0;
    }
}
