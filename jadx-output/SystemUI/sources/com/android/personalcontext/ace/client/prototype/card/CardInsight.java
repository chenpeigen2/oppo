package com.android.personalcontext.ace.client.prototype.card;

import android.os.Bundle;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightId;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CardInsight extends PrototypeInsight {
    public static final Companion Companion = new Companion();
    private static final String KEY_CARD_TYPE = "cardType";
    private final ContextInsight actions;
    private final ContextInsight body;
    private final String cardType;
    private final ContextInsight footer;
    private final ContextInsight header;
    private final Set<PublishedContextHint> originHints;
    private final ContextInsight title;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion implements PrototypeInsight.Creator {
        @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight.Creator
        public PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set) {
            ContextInsight contextInsight = list.get(0);
            ContextInsight contextInsight2 = list.get(1);
            ContextInsight contextInsight3 = list.get(2);
            contextInsight3.getClass();
            return new CardInsight(contextInsight, contextInsight2, contextInsight3, list.get(3), list.get(4), bundle.getString(CardInsight.KEY_CARD_TYPE), set);
        }
    }

    public CardInsight(ContextInsight contextInsight, ContextInsight contextInsight2, ContextInsight contextInsight3, ContextInsight contextInsight4, ContextInsight contextInsight5, String str, Set<PublishedContextHint> set) {
        super(PrototypeInsightId.CardInsightId, Companion);
        this.title = contextInsight;
        this.header = contextInsight2;
        this.body = contextInsight3;
        this.footer = contextInsight4;
        this.actions = contextInsight5;
        this.cardType = str;
        this.originHints = set;
    }

    public final ContextInsight component1() {
        return this.title;
    }

    public final ContextInsight component2() {
        return this.header;
    }

    public final ContextInsight component3() {
        return this.body;
    }

    public final ContextInsight component4() {
        return this.footer;
    }

    public final ContextInsight component5() {
        return this.actions;
    }

    public final String component6() {
        return this.cardType;
    }

    public final Set<PublishedContextHint> component7() {
        return this.originHints;
    }

    public final CardInsight copy(ContextInsight contextInsight, ContextInsight contextInsight2, ContextInsight contextInsight3, ContextInsight contextInsight4, ContextInsight contextInsight5, String str, Set<PublishedContextHint> set) {
        return new CardInsight(contextInsight, contextInsight2, contextInsight3, contextInsight4, contextInsight5, str, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardInsight)) {
            return false;
        }
        CardInsight cardInsight = (CardInsight) obj;
        return Intrinsics.areEqual(this.title, cardInsight.title) && Intrinsics.areEqual(this.header, cardInsight.header) && Intrinsics.areEqual(this.body, cardInsight.body) && Intrinsics.areEqual(this.footer, cardInsight.footer) && Intrinsics.areEqual(this.actions, cardInsight.actions) && Intrinsics.areEqual(this.cardType, cardInsight.cardType) && Intrinsics.areEqual(this.originHints, cardInsight.originHints);
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public void exportDataToBundle(Bundle bundle) {
        bundle.putString(KEY_CARD_TYPE, this.cardType);
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public List<ContextInsight> exportInsightsToList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ContextInsight[]{this.title, this.header, this.body, this.footer, this.actions});
    }

    public final ContextInsight getActions() {
        return this.actions;
    }

    public final ContextInsight getBody() {
        return this.body;
    }

    public final String getCardType() {
        return this.cardType;
    }

    public final ContextInsight getFooter() {
        return this.footer;
    }

    public final ContextInsight getHeader() {
        return this.header;
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public Set<PublishedContextHint> getOriginHints() {
        return this.originHints;
    }

    public final ContextInsight getTitle() {
        return this.title;
    }

    public final int hashCode() {
        ContextInsight contextInsight = this.title;
        int iHashCode = (contextInsight == null ? 0 : contextInsight.hashCode()) * 31;
        ContextInsight contextInsight2 = this.header;
        int iHashCode2 = (this.body.hashCode() + ((iHashCode + (contextInsight2 == null ? 0 : contextInsight2.hashCode())) * 31)) * 31;
        ContextInsight contextInsight3 = this.footer;
        int iHashCode3 = (iHashCode2 + (contextInsight3 == null ? 0 : contextInsight3.hashCode())) * 31;
        ContextInsight contextInsight4 = this.actions;
        int iHashCode4 = (iHashCode3 + (contextInsight4 == null ? 0 : contextInsight4.hashCode())) * 31;
        String str = this.cardType;
        return this.originHints.hashCode() + ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31);
    }
}
