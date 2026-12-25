package androidx.constraintlayout.core.motion.utils;

import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyCache {
    public final HashMap mMap = new HashMap();

    public final float getFloatValue(Object obj, String str) {
        HashMap map;
        float[] fArr;
        if (this.mMap.containsKey(obj) && (map = (HashMap) this.mMap.get(obj)) != null && map.containsKey(str) && (fArr = (float[]) map.get(str)) != null && fArr.length > 0) {
            return fArr[0];
        }
        return Float.NaN;
    }
}
