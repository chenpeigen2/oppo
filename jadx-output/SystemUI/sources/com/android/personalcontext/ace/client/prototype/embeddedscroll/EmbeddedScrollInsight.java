package com.android.personalcontext.ace.client.prototype.embeddedscroll;

import android.os.Bundle;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightId;
import com.android.personalcontext.ace.common.EmbeddedScrollEvent;
import com.android.personalcontext.ace.common.EmbeddedScrollEventType;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmbeddedScrollInsight extends PrototypeInsight {
    public static final Companion Companion = new Companion();
    public final int axes;
    private final EmbeddedScrollEventType type;
    public final float x;
    public final float y;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion implements PrototypeInsight.Creator {
        @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight.Creator
        public PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set) {
            String string = bundle.getString("type");
            string.getClass();
            return new EmbeddedScrollInsight(EmbeddedScrollEventType.valueOf(string), bundle.getInt("axes"), bundle.getFloat(SurfaceAnimValueHolder.PROPERTY_X), bundle.getFloat(SurfaceAnimValueHolder.PROPERTY_Y));
        }

        public final EmbeddedScrollInsight toEmbeddedScrollInsight(EmbeddedScrollEvent embeddedScrollEvent) {
            return new EmbeddedScrollInsight(embeddedScrollEvent.getType(), embeddedScrollEvent.getAxes(), embeddedScrollEvent.getX(), embeddedScrollEvent.getY());
        }
    }

    public EmbeddedScrollInsight(EmbeddedScrollEventType embeddedScrollEventType, int i, float f, float f2) {
        super(PrototypeInsightId.EmbeddedScrollInsightId, Companion);
        this.type = embeddedScrollEventType;
        this.axes = i;
        this.x = f;
        this.y = f2;
    }

    public static /* synthetic */ void getAxes$annotations() {
    }

    public final EmbeddedScrollEventType component1() {
        return this.type;
    }

    public final EmbeddedScrollInsight copy(EmbeddedScrollEventType embeddedScrollEventType, int i, float f, float f2) {
        return new EmbeddedScrollInsight(embeddedScrollEventType, i, f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmbeddedScrollInsight)) {
            return false;
        }
        EmbeddedScrollInsight embeddedScrollInsight = (EmbeddedScrollInsight) obj;
        return this.type == embeddedScrollInsight.type && this.axes == embeddedScrollInsight.axes && Float.compare(this.x, embeddedScrollInsight.x) == 0 && Float.compare(this.y, embeddedScrollInsight.y) == 0;
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public void exportDataToBundle(Bundle bundle) {
        bundle.putString("type", this.type.name());
        bundle.putInt("axes", this.axes);
        bundle.putFloat(SurfaceAnimValueHolder.PROPERTY_X, this.x);
        bundle.putFloat(SurfaceAnimValueHolder.PROPERTY_Y, this.y);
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
}
