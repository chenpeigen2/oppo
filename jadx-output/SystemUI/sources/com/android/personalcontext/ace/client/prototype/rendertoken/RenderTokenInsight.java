package com.android.personalcontext.ace.client.prototype.rendertoken;

import android.os.Bundle;
import android.service.personalcontext.RenderToken;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightId;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RenderTokenInsight extends PrototypeInsight {
    public static final Companion Companion = new Companion();
    private static final String KEY_RENDER_TOKEN = "render_token";
    private final RenderToken renderToken;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion implements PrototypeInsight.Creator {
        @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight.Creator
        public PrototypeInsight create(Bundle bundle, List<? extends ContextInsight> list, Set<PublishedContextHint> set) {
            RenderToken renderToken = (RenderToken) bundle.getParcelable("render_token", RenderToken.class);
            if (renderToken != null) {
                return new RenderTokenInsight(renderToken);
            }
            Path$$ExternalSyntheticBUOutline0.m("RenderToken is null");
            return null;
        }
    }

    public RenderTokenInsight(RenderToken renderToken) {
        super(PrototypeInsightId.RenderTokenInsightId, Companion);
        this.renderToken = renderToken;
    }

    public final RenderToken component1() {
        return this.renderToken;
    }

    public final RenderTokenInsight copy(RenderToken renderToken) {
        return new RenderTokenInsight(renderToken);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RenderTokenInsight) && Intrinsics.areEqual(this.renderToken, ((RenderTokenInsight) obj).renderToken);
    }

    @Override // com.android.personalcontext.ace.client.prototype.PrototypeInsight
    public void exportDataToBundle(Bundle bundle) {
        bundle.putParcelable("render_token", this.renderToken);
    }

    public final RenderToken getRenderToken() {
        return this.renderToken;
    }

    public final int hashCode() {
        return this.renderToken.hashCode();
    }
}
