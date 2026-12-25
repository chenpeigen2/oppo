package com.android.personalcontext.ace.client.prototype.clientaction;

import android.os.Bundle;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.InsightDisplayDetails;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightId;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ClientActionInsight extends PrototypeInsight {
    public static final String CLIENT_ACTION_PARAMS_KEY = "CLIENT_ACTION_PARAMS_KEY";
    public static final Companion Companion = new Companion();
    public static final String INSIGHT_DISPLAY_DETAILS_KEY = "INSIGHT_DISPLAY_DETAILS_KEY";
    private final ClientActionParams clientActionParams;
    private final InsightDisplayDetails insightDisplayDetails;
    private final Set<PublishedContextHint> originHints;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion implements PrototypeInsight.Creator {
        @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight.Creator
        public PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set) {
            bundle.setClassLoader(ClientActionParams.class.getClassLoader());
            Object parcelable = bundle.getParcelable(ClientActionInsight.CLIENT_ACTION_PARAMS_KEY, ClientActionParams.class);
            if (parcelable == null) {
                Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
                return null;
            }
            ClientActionParams clientActionParams = (ClientActionParams) parcelable;
            Object parcelable2 = bundle.getParcelable(ClientActionInsight.INSIGHT_DISPLAY_DETAILS_KEY, InsightDisplayDetails.class);
            if (parcelable2 != null) {
                return new ClientActionInsight(clientActionParams, (InsightDisplayDetails) parcelable2, set);
            }
            Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
            return null;
        }
    }

    public ClientActionInsight(ClientActionParams clientActionParams, InsightDisplayDetails insightDisplayDetails, Set<PublishedContextHint> set) {
        super(PrototypeInsightId.ClientActionInsightId, Companion);
        this.clientActionParams = clientActionParams;
        this.insightDisplayDetails = insightDisplayDetails;
        this.originHints = set;
    }

    public final ClientActionParams component1() {
        return this.clientActionParams;
    }

    public final InsightDisplayDetails component2() {
        return this.insightDisplayDetails;
    }

    public final Set<PublishedContextHint> component3() {
        return this.originHints;
    }

    public final ClientActionInsight copy(ClientActionParams clientActionParams, InsightDisplayDetails insightDisplayDetails, Set<PublishedContextHint> set) {
        return new ClientActionInsight(clientActionParams, insightDisplayDetails, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientActionInsight)) {
            return false;
        }
        ClientActionInsight clientActionInsight = (ClientActionInsight) obj;
        return Intrinsics.areEqual(this.clientActionParams, clientActionInsight.clientActionParams) && Intrinsics.areEqual(this.insightDisplayDetails, clientActionInsight.insightDisplayDetails) && Intrinsics.areEqual(this.originHints, clientActionInsight.originHints);
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public void exportDataToBundle(Bundle bundle) {
        bundle.putParcelable(CLIENT_ACTION_PARAMS_KEY, this.clientActionParams);
        bundle.putParcelable(INSIGHT_DISPLAY_DETAILS_KEY, this.insightDisplayDetails);
    }

    public final ClientActionParams getClientActionParams() {
        return this.clientActionParams;
    }

    public final InsightDisplayDetails getInsightDisplayDetails() {
        return this.insightDisplayDetails;
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public Set<PublishedContextHint> getOriginHints() {
        return this.originHints;
    }

    public final int hashCode() {
        return this.originHints.hashCode() + ((this.insightDisplayDetails.hashCode() + (this.clientActionParams.hashCode() * 31)) * 31);
    }
}
