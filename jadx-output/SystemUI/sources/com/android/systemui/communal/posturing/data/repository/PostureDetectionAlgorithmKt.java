package com.android.systemui.communal.posturing.data.repository;

import com.android.systemui.communal.posturing.shared.model.ConfidenceLevel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PostureDetectionAlgorithmKt {
    public static final String access$toLogString(ConfidenceLevel confidenceLevel) {
        return (confidenceLevel instanceof ConfidenceLevel.Positive) + "(" + confidenceLevel.getConfidence() + ")";
    }
}
