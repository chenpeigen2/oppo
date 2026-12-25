package com.oplusos.systemui.common.blurability;

import android.graphics.Color;
import com.oplusos.systemui.common.olivelink.AndroidColor;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Scalar;
import com.oplusos.systemui.common.olivelink.Spring;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OLiveLinkGroup {
    private final String groupName;
    public final boolean isDebug;
    private final String serverName;

    public OLiveLinkGroup(String str, String str2, boolean z) {
        this.serverName = str;
        this.groupName = str2;
        this.isDebug = z;
    }

    public final AndroidColor color(String str, Color color, String str2) {
        return !this.isDebug ? new LocalAndroidColor(color) : OliveLinkConnector.INSTANCE.color(this.serverName, str, this.groupName, color, str2);
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getServerName() {
        return this.serverName;
    }

    public final <T extends Number> Scalar scalar(String str, T t, String str2) {
        return !this.isDebug ? new LocalScalar(t) : OliveLinkConnector.INSTANCE.safeScalar(this.serverName, str, this.groupName, t, str2);
    }

    public final Spring spring(String str, float f, float f2) {
        return OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, this.serverName, str, f, f2, 0.0f, 0.0f, 0.0f, null, null, this.groupName, 496);
    }
}
