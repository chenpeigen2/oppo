package com.android.personalcontext.ace.client.prototype.serversideclose;

import android.os.Bundle;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightId;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ServerSideCloseInsight extends PrototypeInsight {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion implements PrototypeInsight.Creator {
        @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight.Creator
        public PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set) {
            return new ServerSideCloseInsight(PrototypeInsightId.ServerSideCloseInsightId, ServerSideCloseInsight.Companion);
        }
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public void exportDataToBundle(Bundle bundle) {
    }
}
