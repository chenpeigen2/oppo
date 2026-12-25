package com.android.personalcontext.ace.client.prototype.clientsignal;

import android.os.Bundle;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightId;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ClientSignalInsight extends PrototypeInsight {
    public static final Companion Companion = new Companion();
    public static final String DATA_KEY = "DATA_KEY";
    public static final String TYPE_KEY = "TYPE_KEY";
    public final boolean data;
    private final Set<PublishedContextHint> originHints;
    private final ClientSignalType type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion implements PrototypeInsight.Creator {
        @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight.Creator
        public PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set) {
            return new ClientSignalInsight((ClientSignalType) ClientSignalType.getEntries().get(bundle.getInt(ClientSignalInsight.TYPE_KEY)), bundle.getBoolean(ClientSignalInsight.DATA_KEY), set);
        }
    }

    public ClientSignalInsight(ClientSignalType clientSignalType, boolean z, Set<PublishedContextHint> set) {
        super(PrototypeInsightId.ClientSignalInsightId, Companion);
        this.type = clientSignalType;
        this.data = z;
        this.originHints = set;
    }

    public final ClientSignalType component1() {
        return this.type;
    }

    public final Set<PublishedContextHint> component3() {
        return this.originHints;
    }

    public final ClientSignalInsight copy(ClientSignalType clientSignalType, boolean z, Set<PublishedContextHint> set) {
        return new ClientSignalInsight(clientSignalType, z, set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientSignalInsight)) {
            return false;
        }
        ClientSignalInsight clientSignalInsight = (ClientSignalInsight) obj;
        return this.type == clientSignalInsight.type && this.data == clientSignalInsight.data && Intrinsics.areEqual(this.originHints, clientSignalInsight.originHints);
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public void exportDataToBundle(Bundle bundle) {
        bundle.putInt(TYPE_KEY, this.type.ordinal());
        bundle.putBoolean(DATA_KEY, this.data);
    }

    public final boolean getData() {
        return this.data;
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public Set<PublishedContextHint> getOriginHints() {
        return this.originHints;
    }

    public final ClientSignalType getType() {
        return this.type;
    }

    public final int hashCode() {
        return this.originHints.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.data);
    }
}
