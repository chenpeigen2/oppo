package com.android.personalcontext.ace.common.wrappers;

import android.content.res.Configuration;
import android.graphics.Color;
import android.service.personalcontext.insight.ContextInsight;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InsightSurfaceClientInfoForTesting implements IInsightSurfaceClientInfo {
    private final Color backgroundColor;
    private final Configuration configuration;
    public final int displayId;
    private final UUID id;
    public final int measureSpecHeight;
    public final int measureSpecWidth;
    public final int nestedScrollAxes;
    public final boolean nestedScrollAxisLocked;
    private final Function1 onReceiveInsight;
    private final String packageName;
    public final boolean shouldBlur;
    public final int themeResourceId;

    public InsightSurfaceClientInfoForTesting() {
        this(UUID.randomUUID(), 0, 0, 0, Color.valueOf(0), 0, false, false, 0, "", new Configuration(), new InsightSurfaceClientInfoForTesting$$ExternalSyntheticLambda0());
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public Color getBackgroundColor() {
        return this.backgroundColor;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public Configuration getConfiguration() {
        return this.configuration;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public int getDisplayId() {
        return this.displayId;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public UUID getId() {
        return this.id;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public int getMeasureSpecHeight() {
        return this.measureSpecHeight;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public int getMeasureSpecWidth() {
        return this.measureSpecWidth;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public int getNestedScrollAxes() {
        return this.nestedScrollAxes;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public boolean getNestedScrollAxisLocked() {
        return this.nestedScrollAxisLocked;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public String getPackageName() {
        return this.packageName;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public int getThemeResourceId() {
        return this.themeResourceId;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public void onReceiveInsight(ContextInsight contextInsight) {
        this.onReceiveInsight.invoke(contextInsight);
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public final boolean shouldBlur() {
        return this.shouldBlur;
    }

    @Override // com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo
    public Void unwrap() {
        return null;
    }

    public InsightSurfaceClientInfoForTesting(UUID uuid, int i, int i2, int i3, Color color, int i4, boolean z, boolean z2, int i5, String str, Configuration configuration, Function1 function1) {
        this.id = uuid;
        this.displayId = i;
        this.measureSpecWidth = i2;
        this.measureSpecHeight = i3;
        this.backgroundColor = color;
        this.nestedScrollAxes = i4;
        this.nestedScrollAxisLocked = z;
        this.shouldBlur = z2;
        this.themeResourceId = i5;
        this.packageName = str;
        this.configuration = configuration;
        this.onReceiveInsight = function1;
    }
}
