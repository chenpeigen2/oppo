package com.android.personalcontext.ace.visualizer.templates.message;

import android.graphics.drawable.Icon;
import android.service.personalcontext.insight.ContextInsight;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface MessageChip {
    String getContentDescription();

    Icon getIcon();

    ContextInsight getInsight();

    String getTitle();
}
