package com.oplus.pantanal.seedling.bean;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeedlingCardEvent {
    public final int action;
    private final SeedlingCard card;
    private final JSONObject params;

    public SeedlingCardEvent(SeedlingCard seedlingCard, int i, JSONObject jSONObject) {
        this.card = seedlingCard;
        this.action = i;
        this.params = jSONObject;
    }

    public final SeedlingCard component1() {
        return this.card;
    }

    public final JSONObject component3() {
        return this.params;
    }

    public final SeedlingCardEvent copy(SeedlingCard seedlingCard, int i, JSONObject jSONObject) {
        return new SeedlingCardEvent(seedlingCard, i, jSONObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeedlingCardEvent)) {
            return false;
        }
        SeedlingCardEvent seedlingCardEvent = (SeedlingCardEvent) obj;
        return Intrinsics.areEqual(this.card, seedlingCardEvent.card) && this.action == seedlingCardEvent.action && Intrinsics.areEqual(this.params, seedlingCardEvent.params);
    }

    public final int getAction() {
        return this.action;
    }

    public final SeedlingCard getCard() {
        return this.card;
    }

    public final JSONObject getParams() {
        return this.params;
    }

    public final int hashCode() {
        return this.params.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.action, this.card.hashCode() * 31, 31);
    }

    public String toString() {
        return "SeedlingCardEvent(card=" + this.card + ", action=" + this.action + ", params=" + this.params + ")";
    }
}
