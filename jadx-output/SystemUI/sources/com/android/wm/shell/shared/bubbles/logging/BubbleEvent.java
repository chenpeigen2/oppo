package com.android.wm.shell.shared.bubbles.logging;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleEvent {
    private final String eventData;
    private final long timestamp;
    private final String title;
    private final Object[] titleParams;

    public /* synthetic */ BubbleEvent(String str, Object[] objArr, String str2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : objArr, (i & 4) != 0 ? null : str2, j);
    }

    public static /* synthetic */ BubbleEvent copy$default(BubbleEvent bubbleEvent, String str, Object[] objArr, String str2, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bubbleEvent.title;
        }
        if ((i & 2) != 0) {
            objArr = bubbleEvent.titleParams;
        }
        if ((i & 4) != 0) {
            str2 = bubbleEvent.eventData;
        }
        if ((i & 8) != 0) {
            j = bubbleEvent.timestamp;
        }
        String str3 = str2;
        return bubbleEvent.copy(str, objArr, str3, j);
    }

    public final String component1() {
        return this.title;
    }

    public final Object[] component2() {
        return this.titleParams;
    }

    public final String component3() {
        return this.eventData;
    }

    public final long component4() {
        return this.timestamp;
    }

    public final BubbleEvent copy(String str, Object[] objArr, String str2, long j) {
        return new BubbleEvent(str, objArr, str2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!BubbleEvent.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        BubbleEvent bubbleEvent = (BubbleEvent) obj;
        return this.timestamp == bubbleEvent.timestamp && Intrinsics.areEqual(this.title, bubbleEvent.title) && Arrays.equals(this.titleParams, bubbleEvent.titleParams) && Intrinsics.areEqual(this.eventData, bubbleEvent.eventData);
    }

    public final String getEventData() {
        return this.eventData;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Object[] getTitleParams() {
        return this.titleParams;
    }

    public int hashCode() {
        int iHashCode = (Arrays.hashCode(this.titleParams) + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Long.hashCode(this.timestamp) * 31, 31, this.title)) * 31;
        String str = this.eventData;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String string = Arrays.toString(this.titleParams);
        String str2 = this.eventData;
        long j = this.timestamp;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("BubbleEvent(title=", str, ", titleParams=", string, ", eventData=");
        sbM.append(str2);
        sbM.append(", timestamp=");
        sbM.append(j);
        sbM.append(")");
        return sbM.toString();
    }

    public BubbleEvent(String str, Object[] objArr, String str2, long j) {
        this.title = str;
        this.titleParams = objArr;
        this.eventData = str2;
        this.timestamp = j;
    }
}
