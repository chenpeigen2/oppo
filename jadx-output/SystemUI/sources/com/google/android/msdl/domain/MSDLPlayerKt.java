package com.google.android.msdl.domain;

import com.google.android.msdl.data.model.HapticComposition;
import com.google.android.msdl.data.model.HapticCompositionPrimitive;
import java.util.Iterator;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class MSDLPlayerKt {
    public static final boolean shouldPlayFallback(HapticComposition hapticComposition, Map<Integer, Boolean> map) {
        Iterator<T> it = hapticComposition.getPrimitives().iterator();
        while (it.hasNext()) {
            Boolean bool = map.get(Integer.valueOf(((HapticCompositionPrimitive) it.next()).getPrimitiveId()));
            if (bool == null || bool.equals(Boolean.FALSE)) {
                return true;
            }
        }
        return false;
    }
}
