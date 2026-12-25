package com.android.personalcontext.ace.common.wrappers;

import android.content.res.Configuration;
import android.graphics.Color;
import android.service.personalcontext.embedded.InsightSurfaceClientInfo;
import android.service.personalcontext.insight.ContextInsight;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface IInsightSurfaceClientInfo {
    Color getBackgroundColor();

    Configuration getConfiguration();

    int getDisplayId();

    UUID getId();

    int getMeasureSpecHeight();

    int getMeasureSpecWidth();

    int getNestedScrollAxes();

    boolean getNestedScrollAxisLocked();

    String getPackageName();

    int getThemeResourceId();

    void onReceiveInsight(ContextInsight contextInsight);

    boolean shouldBlur();

    InsightSurfaceClientInfo unwrap();
}
