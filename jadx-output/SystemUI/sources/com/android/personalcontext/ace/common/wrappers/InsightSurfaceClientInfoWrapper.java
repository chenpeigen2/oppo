package com.android.personalcontext.ace.common.wrappers;

import android.content.res.Configuration;
import android.graphics.Color;
import android.service.personalcontext.embedded.InsightSurfaceClientInfo;
import android.service.personalcontext.insight.ContextInsight;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InsightSurfaceClientInfoWrapper implements IInsightSurfaceClientInfo {
    private final InsightSurfaceClientInfo original;

    public InsightSurfaceClientInfoWrapper(InsightSurfaceClientInfo insightSurfaceClientInfo) {
        this.original = insightSurfaceClientInfo;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public Color getBackgroundColor() {
        return this.original.getBackgroundColor();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public Configuration getConfiguration() {
        return this.original.getConfiguration();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public int getDisplayId() {
        return this.original.getDisplayId();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public UUID getId() {
        return this.original.getId();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public int getMeasureSpecHeight() {
        return this.original.getMeasureSpecHeight();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public int getMeasureSpecWidth() {
        return this.original.getMeasureSpecWidth();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public int getNestedScrollAxes() {
        return this.original.getNestedScrollAxes();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public boolean getNestedScrollAxisLocked() {
        return this.original.getNestedScrollAxisLocked();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public String getPackageName() {
        return this.original.getPackageName();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public int getThemeResourceId() {
        return this.original.getThemeResourceId();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public void onReceiveInsight(ContextInsight contextInsight) {
        this.original.onReceiveInsight(contextInsight);
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public final boolean shouldBlur() {
        return this.original.shouldBlur();
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public InsightSurfaceClientInfo unwrap() {
        return this.original;
    }
}
