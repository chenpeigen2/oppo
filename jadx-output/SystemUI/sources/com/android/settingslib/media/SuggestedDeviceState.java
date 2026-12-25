package com.android.settingslib.media;

import android.media.SuggestedDeviceInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SuggestedDeviceState {
    public final int connectionState;
    private final SuggestedDeviceInfo suggestedDeviceInfo;

    public SuggestedDeviceState(SuggestedDeviceInfo suggestedDeviceInfo, int i) {
        this.suggestedDeviceInfo = suggestedDeviceInfo;
        this.connectionState = i;
    }

    public final SuggestedDeviceInfo component1() {
        return this.suggestedDeviceInfo;
    }

    public final SuggestedDeviceState copy(SuggestedDeviceInfo suggestedDeviceInfo, int i) {
        return new SuggestedDeviceState(suggestedDeviceInfo, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestedDeviceState)) {
            return false;
        }
        SuggestedDeviceState suggestedDeviceState = (SuggestedDeviceState) obj;
        return Intrinsics.areEqual(this.suggestedDeviceInfo, suggestedDeviceState.suggestedDeviceInfo) && this.connectionState == suggestedDeviceState.connectionState;
    }

    public final int getConnectionState() {
        return this.connectionState;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable getIcon(android.content.Context r5) {
        /*
            r4 = this;
            android.media.SuggestedDeviceInfo r0 = r4.suggestedDeviceInfo
            int r0 = r0.getType()
            int r4 = r4.connectionState
            r1 = 3
            if (r4 != r1) goto Lf
            r4 = 17301684(0x10800b4, float:2.497976E-38)
            goto L62
        Lf:
            r4 = 2131234182(0x7f080d86, float:1.8084523E38)
            r1 = 1001(0x3e9, float:1.403E-42)
            r2 = 2000(0x7d0, float:2.803E-42)
            if (r0 == 0) goto L37
            r3 = 32
            if (r0 == r3) goto L37
            if (r0 == r2) goto L37
            if (r0 == r1) goto L37
            r3 = 1002(0x3ea, float:1.404E-42)
            if (r0 == r3) goto L37
            switch(r0) {
                case 1004: goto L37;
                case 1005: goto L37;
                case 1006: goto L37;
                case 1007: goto L37;
                case 1008: goto L37;
                case 1009: goto L37;
                case 1010: goto L37;
                default: goto L27;
            }
        L27:
            boolean r1 = com.android.settingslib.media.MediaDeviceUtilKt.isPhoneMediaDevice(r0)
            if (r1 == 0) goto L62
            com.android.settingslib.media.DeviceIconUtil r4 = new com.android.settingslib.media.DeviceIconUtil
            r4.<init>(r5)
            int r4 = r4.getIconResIdFromMediaRouteType(r0)
            goto L62
        L37:
            if (r0 == r1) goto L5f
            if (r0 == r2) goto L5b
            switch(r0) {
                case 1004: goto L57;
                case 1005: goto L53;
                case 1006: goto L4f;
                case 1007: goto L4b;
                case 1008: goto L47;
                case 1009: goto L43;
                case 1010: goto L3f;
                default: goto L3e;
            }
        L3e:
            goto L62
        L3f:
            r4 = 2131234539(0x7f080eeb, float:1.8085247E38)
            goto L62
        L43:
            r4 = 2131234181(0x7f080d85, float:1.808452E38)
            goto L62
        L47:
            r4 = 2131234159(0x7f080d6f, float:1.8084476E38)
            goto L62
        L4b:
            r4 = 2131234164(0x7f080d74, float:1.8084486E38)
            goto L62
        L4f:
            r4 = 2131234160(0x7f080d70, float:1.8084478E38)
            goto L62
        L53:
            r4 = 2131233976(0x7f080cb8, float:1.8084105E38)
            goto L62
        L57:
            r4 = 2131234185(0x7f080d89, float:1.8084529E38)
            goto L62
        L5b:
            r4 = 2131234165(0x7f080d75, float:1.8084488E38)
            goto L62
        L5f:
            r4 = 2131234162(0x7f080d72, float:1.8084482E38)
        L62:
            android.graphics.drawable.Drawable r4 = r5.getDrawable(r4)
            r4.getClass()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.SuggestedDeviceState.getIcon(android.content.Context):android.graphics.drawable.Drawable");
    }

    public final SuggestedDeviceInfo getSuggestedDeviceInfo() {
        return this.suggestedDeviceInfo;
    }

    public final int hashCode() {
        return Integer.hashCode(this.connectionState) + (this.suggestedDeviceInfo.hashCode() * 31);
    }

    public String toString() {
        return "SuggestedDeviceState(suggestedDeviceInfo=" + this.suggestedDeviceInfo + ", connectionState=" + this.connectionState + ")";
    }

    public SuggestedDeviceState(SuggestedDeviceInfo suggestedDeviceInfo) {
        this(suggestedDeviceInfo, 2);
    }
}
