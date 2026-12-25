package com.android.personalcontext.ace.common;

import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.util.Arrays;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmbeddedScrollEvent {
    public final int axes;
    private final EmbeddedScrollEventType type;
    public final float x;
    public final float y;

    public /* synthetic */ EmbeddedScrollEvent(EmbeddedScrollEventType embeddedScrollEventType, int i, float f, float f2, int i2) {
        this(embeddedScrollEventType, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? 0.0f : f, (i2 & 8) != 0 ? 0.0f : f2);
    }

    public static /* synthetic */ void getAxes$annotations() {
    }

    public final EmbeddedScrollEventType component1() {
        return this.type;
    }

    public final EmbeddedScrollEvent copy(EmbeddedScrollEventType embeddedScrollEventType, int i, float f, float f2) {
        return new EmbeddedScrollEvent(embeddedScrollEventType, i, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddedScrollEvent)) {
            return false;
        }
        EmbeddedScrollEvent embeddedScrollEvent = (EmbeddedScrollEvent) obj;
        return this.type == embeddedScrollEvent.type && this.axes == embeddedScrollEvent.axes && Float.compare(this.x, embeddedScrollEvent.x) == 0 && Float.compare(this.y, embeddedScrollEvent.y) == 0;
    }

    public final int getAxes() {
        return this.axes;
    }

    public final EmbeddedScrollEventType getType() {
        return this.type;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int hashCode() {
        return Float.hashCode(this.y) + ChangeSize$$ExternalSyntheticOutline0.m(this.x, MonoSpline$$ExternalSyntheticOutline0.m(this.axes, this.type.hashCode() * 31, 31), 31);
    }

    public String toString() {
        String strJoinToString$default;
        int iOrdinal = this.type.ordinal();
        if (iOrdinal != 0) {
            float f = this.y;
            float f2 = this.x;
            if (iOrdinal == 1) {
                return String.format("EmbeddedScrollDelta(x=%.1f, y=%.1f)", Arrays.copyOf(new Object[]{Float.valueOf(f2), Float.valueOf(f)}, 2));
            }
            if (iOrdinal == 2) {
                return String.format("EmbeddedScrollStop(x=%.1f, y=%.1f)", Arrays.copyOf(new Object[]{Float.valueOf(f2), Float.valueOf(f)}, 2));
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        int i = this.axes;
        if (i == 0) {
            strJoinToString$default = "[NONE]";
        } else {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            if ((i & 1) != 0) {
                listCreateListBuilder.add("HORIZONTAL");
            }
            if ((i & 2) != 0) {
                listCreateListBuilder.add("VERTICAL");
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder), ", ", "[", "]", null, 56);
        }
        return Bundler$$ExternalSyntheticOutline0.m("EmbeddedScrollStart(axes=", strJoinToString$default, ")");
    }

    public EmbeddedScrollEvent(EmbeddedScrollEventType embeddedScrollEventType, int i, float f, float f2) {
        this.type = embeddedScrollEventType;
        this.axes = i;
        this.x = f;
        this.y = f2;
    }
}
