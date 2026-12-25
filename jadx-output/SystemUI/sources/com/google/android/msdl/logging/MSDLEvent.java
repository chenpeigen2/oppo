package com.google.android.msdl.logging;

import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.InteractionProperties;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MSDLEvent {
    private final String properties;
    private final String timeStamp;
    private final String tokenName;

    public MSDLEvent(MSDLToken mSDLToken, InteractionProperties interactionProperties) {
        this(mSDLToken.name(), interactionProperties != null ? interactionProperties.toString() : null, MSDLHistoryLogger.Companion.getDATE_FORMAT().format(Long.valueOf(System.currentTimeMillis())));
    }

    public final String component1() {
        return this.tokenName;
    }

    public final String component2() {
        return this.properties;
    }

    public final String component3() {
        return this.timeStamp;
    }

    public final MSDLEvent copy(String str, String str2, String str3) {
        return new MSDLEvent(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MSDLEvent)) {
            return false;
        }
        MSDLEvent mSDLEvent = (MSDLEvent) obj;
        return Intrinsics.areEqual(this.tokenName, mSDLEvent.tokenName) && Intrinsics.areEqual(this.properties, mSDLEvent.properties) && Intrinsics.areEqual(this.timeStamp, mSDLEvent.timeStamp);
    }

    public final String getProperties() {
        return this.properties;
    }

    public final String getTimeStamp() {
        return this.timeStamp;
    }

    public final String getTokenName() {
        return this.tokenName;
    }

    public final int hashCode() {
        int iHashCode = this.tokenName.hashCode() * 31;
        String str = this.properties;
        return this.timeStamp.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        return this.timeStamp + " | token: " + this.tokenName + " | properties: " + this.properties;
    }

    public MSDLEvent(String str, String str2, String str3) {
        this.tokenName = str;
        this.properties = str2;
        this.timeStamp = str3;
    }
}
