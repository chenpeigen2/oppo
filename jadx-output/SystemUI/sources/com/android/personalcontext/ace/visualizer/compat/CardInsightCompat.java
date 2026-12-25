package com.android.personalcontext.ace.visualizer.compat;

import android.service.personalcontext.insight.BundleInsight;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.InsightCollection;
import com.android.systemui.personalcontext.dagger.PersonalContextModuleCompat$Companion$provideCardInsightCompat$1;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface CardInsightCompat {
    default ContextInsight getActions(ContextInsight contextInsight) {
        return (ContextInsight) CollectionsKt___CollectionsKt.getOrNull(((InsightCollection) contextInsight).getInsights(), 5);
    }

    default ContextInsight getBody(ContextInsight contextInsight) {
        return (ContextInsight) ((InsightCollection) contextInsight).getInsights().get(3);
    }

    default ContextInsight getFooter(ContextInsight contextInsight) {
        return (ContextInsight) CollectionsKt___CollectionsKt.getOrNull(((InsightCollection) contextInsight).getInsights(), 4);
    }

    default ContextInsight getHeader(ContextInsight contextInsight) {
        return (ContextInsight) CollectionsKt___CollectionsKt.getOrNull(((InsightCollection) contextInsight).getInsights(), 2);
    }

    default ContextInsight getTitle(ContextInsight contextInsight) {
        return (ContextInsight) CollectionsKt___CollectionsKt.getOrNull(((InsightCollection) contextInsight).getInsights(), 1);
    }

    default boolean isCardInsight(ContextInsight contextInsight) {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        Object objM10817constructorimpl3;
        Object objM10817constructorimpl4;
        Object objM10817constructorimpl5;
        List insights;
        InsightCollection insightCollection = contextInsight instanceof InsightCollection ? (InsightCollection) contextInsight : null;
        ContextInsight contextInsight2 = (insightCollection == null || (insights = insightCollection.getInsights()) == null) ? null : (ContextInsight) CollectionsKt___CollectionsKt.firstOrNull(insights);
        BundleInsight bundleInsight = contextInsight2 instanceof BundleInsight ? (BundleInsight) contextInsight2 : null;
        if (Intrinsics.areEqual(bundleInsight != null ? bundleInsight.getInsightTypeName() : null, "CardInsight")) {
            try {
                objM10817constructorimpl = Result.m10817constructorimpl(((PersonalContextModuleCompat$Companion$provideCardInsightCompat$1) this).getTitle((InsightCollection) contextInsight));
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            if (!(objM10817constructorimpl instanceof Result.Failure)) {
                try {
                    objM10817constructorimpl2 = Result.m10817constructorimpl(((PersonalContextModuleCompat$Companion$provideCardInsightCompat$1) this).getHeader((InsightCollection) contextInsight));
                } catch (Throwable th2) {
                    objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
                }
                if (!(objM10817constructorimpl2 instanceof Result.Failure)) {
                    try {
                        objM10817constructorimpl3 = Result.m10817constructorimpl(((PersonalContextModuleCompat$Companion$provideCardInsightCompat$1) this).getBody((InsightCollection) contextInsight));
                    } catch (Throwable th3) {
                        objM10817constructorimpl3 = Result.m10817constructorimpl(ResultKt.createFailure(th3));
                    }
                    if (!(objM10817constructorimpl3 instanceof Result.Failure)) {
                        try {
                            objM10817constructorimpl4 = Result.m10817constructorimpl(((PersonalContextModuleCompat$Companion$provideCardInsightCompat$1) this).getFooter((InsightCollection) contextInsight));
                        } catch (Throwable th4) {
                            objM10817constructorimpl4 = Result.m10817constructorimpl(ResultKt.createFailure(th4));
                        }
                        if (!(objM10817constructorimpl4 instanceof Result.Failure)) {
                            try {
                                objM10817constructorimpl5 = Result.m10817constructorimpl(((PersonalContextModuleCompat$Companion$provideCardInsightCompat$1) this).getActions((InsightCollection) contextInsight));
                            } catch (Throwable th5) {
                                objM10817constructorimpl5 = Result.m10817constructorimpl(ResultKt.createFailure(th5));
                            }
                            if (!(objM10817constructorimpl5 instanceof Result.Failure)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
