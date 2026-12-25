package com.android.personalcontext.ace.visualizer.templates;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.personalcontext.ace.common.wrappers.IInsightSurfaceClientInfo;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextInsight;
import com.android.personalcontext.ace.common.wrappers.IRenderToken;
import com.android.personalcontext.ace.visualizer.compat.InsightEventReporterCompat;
import com.android.personalcontext.ace.visualizer.templates.utils.trafficshaperqueue.TrafficShaperQueue;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class VisualizerTemplateKt {
    private static final ProvidableCompositionLocal<InsightEventReporterCompat> LocalInsightEventReporter;
    private static final ProvidableCompositionLocal<IInsightSurfaceClientInfo> LocalInsightSurfaceClientInfo;
    private static final ProvidableCompositionLocal<IPublishedContextInsight> LocalPublishedContextInsight;
    private static final ProvidableCompositionLocal<IRenderToken> LocalRenderToken;
    private static final ProvidableCompositionLocal<TrafficShaperQueue> LocalTrafficShaperQueue;

    static {
        final int i = 0;
        LocalInsightSurfaceClientInfo = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: com.android.personalcontext.ace.visualizer.templates.VisualizerTemplateKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        throw new IllegalStateException("No InsightSurfaceClientInfo provided");
                    case 1:
                        throw new IllegalStateException("No RenderToken provided");
                    case 2:
                        throw new IllegalStateException("No PublishedContextInsight provided");
                    case 3:
                        throw new IllegalStateException("No InsightEventReporterCompat provided");
                    default:
                        throw new IllegalStateException("No TrafficShaperQueue provided");
                }
            }
        });
        final int i2 = 1;
        LocalRenderToken = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: com.android.personalcontext.ace.visualizer.templates.VisualizerTemplateKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        throw new IllegalStateException("No InsightSurfaceClientInfo provided");
                    case 1:
                        throw new IllegalStateException("No RenderToken provided");
                    case 2:
                        throw new IllegalStateException("No PublishedContextInsight provided");
                    case 3:
                        throw new IllegalStateException("No InsightEventReporterCompat provided");
                    default:
                        throw new IllegalStateException("No TrafficShaperQueue provided");
                }
            }
        });
        final int i3 = 2;
        LocalPublishedContextInsight = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: com.android.personalcontext.ace.visualizer.templates.VisualizerTemplateKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        throw new IllegalStateException("No InsightSurfaceClientInfo provided");
                    case 1:
                        throw new IllegalStateException("No RenderToken provided");
                    case 2:
                        throw new IllegalStateException("No PublishedContextInsight provided");
                    case 3:
                        throw new IllegalStateException("No InsightEventReporterCompat provided");
                    default:
                        throw new IllegalStateException("No TrafficShaperQueue provided");
                }
            }
        });
        final int i4 = 3;
        LocalInsightEventReporter = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: com.android.personalcontext.ace.visualizer.templates.VisualizerTemplateKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        throw new IllegalStateException("No InsightSurfaceClientInfo provided");
                    case 1:
                        throw new IllegalStateException("No RenderToken provided");
                    case 2:
                        throw new IllegalStateException("No PublishedContextInsight provided");
                    case 3:
                        throw new IllegalStateException("No InsightEventReporterCompat provided");
                    default:
                        throw new IllegalStateException("No TrafficShaperQueue provided");
                }
            }
        });
        final int i5 = 4;
        LocalTrafficShaperQueue = CompositionLocalKt.compositionLocalOf(SnapshotStateKt.structuralEqualityPolicy(), new Function0() { // from class: com.android.personalcontext.ace.visualizer.templates.VisualizerTemplateKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        throw new IllegalStateException("No InsightSurfaceClientInfo provided");
                    case 1:
                        throw new IllegalStateException("No RenderToken provided");
                    case 2:
                        throw new IllegalStateException("No PublishedContextInsight provided");
                    case 3:
                        throw new IllegalStateException("No InsightEventReporterCompat provided");
                    default:
                        throw new IllegalStateException("No TrafficShaperQueue provided");
                }
            }
        });
    }

    public static final ProvidableCompositionLocal<InsightEventReporterCompat> getLocalInsightEventReporter() {
        return LocalInsightEventReporter;
    }

    public static final ProvidableCompositionLocal<IInsightSurfaceClientInfo> getLocalInsightSurfaceClientInfo() {
        return LocalInsightSurfaceClientInfo;
    }

    public static final ProvidableCompositionLocal<IPublishedContextInsight> getLocalPublishedContextInsight() {
        return LocalPublishedContextInsight;
    }

    public static final ProvidableCompositionLocal<IRenderToken> getLocalRenderToken() {
        return LocalRenderToken;
    }

    public static final ProvidableCompositionLocal<TrafficShaperQueue> getLocalTrafficShaperQueue() {
        return LocalTrafficShaperQueue;
    }
}
