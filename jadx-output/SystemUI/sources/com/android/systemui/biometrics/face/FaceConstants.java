package com.android.systemui.biometrics.face;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class FaceConstants {
    public static final Map FACEAUTHREQUEST;

    static {
        HashMap map = new HashMap();
        map.put(0, "Face auth start because screen on");
        map.put(1, "Face auth start because enter into security container");
        map.put(2, "Face auth start because enter into security container");
        map.put(3, "Face auth start because occluded change to false");
        map.put(4, "Face auth start because enter into security container");
        map.put(5, "Face auth start because double tap");
        map.put(18, "Face auth start because single tap on panoramic");
        map.put(6, "Face auth start because lift hand");
        map.put(17, "Face auth start because hand up");
        map.put(7, "Face auth start because other way");
        map.put(9, "Face auth start because user switched");
        map.put(10, "Face auth start because face retry");
        map.put(11, "Face auth start because rpmb checked");
        map.put(12, "Face auth start because click bouncer icon");
        map.put(13, "Face auth start because foldable mode changed");
        map.put(14, "Face auth start because sub display");
        map.put(15, "Face auth start because stop charge anim");
        map.put(16, "Face auth start because cover wake up screen");
        FACEAUTHREQUEST = Collections.unmodifiableMap(map);
    }
}
