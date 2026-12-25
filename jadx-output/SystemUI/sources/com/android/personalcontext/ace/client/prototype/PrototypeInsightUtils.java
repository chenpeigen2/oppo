package com.android.personalcontext.ace.client.prototype;

import android.service.personalcontext.Token;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.BundleInsight;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.InsightCollection;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.card.CardInsight;
import com.android.personalcontext.ace.client.prototype.clientaction.ClientActionInsight;
import com.android.personalcontext.ace.client.prototype.clientsignal.ClientSignalInsight;
import com.android.personalcontext.ace.client.prototype.embeddedscroll.EmbeddedScrollInsight;
import com.android.personalcontext.ace.client.prototype.empty.EmptyRenderInsight;
import com.android.personalcontext.ace.client.prototype.example.ExampleEmbeddedInsight;
import com.android.personalcontext.ace.client.prototype.grid.InsightGrid;
import com.android.personalcontext.ace.client.prototype.rendertoken.RenderTokenInsight;
import com.android.personalcontext.ace.client.prototype.serversideclose.ServerSideCloseInsight;
import com.android.personalcontext.ace.client.prototype.weather.WeatherInsight;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PrototypeInsightUtils {
    public static final PrototypeInsightUtils INSTANCE = new PrototypeInsightUtils();

    public final boolean isPrototypeInsight(InsightCollection insightCollection) {
        BundleInsight bundleInsight = (ContextInsight) CollectionsKt___CollectionsKt.firstOrNull(insightCollection.getInsights());
        return (bundleInsight instanceof BundleInsight) && bundleInsight.getDataBundle().getInt("prototype_insight_id_key") > 0;
    }

    public final <T extends PrototypeInsight> ContextInsight toContextInsight(T t) {
        BundleInsight.Builder insightTypeName = new BundleInsight.Builder().setInsightTypeName(t.getId().getTypeName());
        Iterator<PublishedContextHint> it = t.getOriginHints().iterator();
        while (it.hasNext()) {
            insightTypeName.addOriginHint(it.next());
        }
        Iterator<Token> it2 = t.getTokens().iterator();
        while (it2.hasNext()) {
            insightTypeName.addToken(it2.next());
        }
        BundleInsight bundleInsightBuild = insightTypeName.build();
        t.exportDataToBundle(bundleInsightBuild.getDataBundle());
        bundleInsightBuild.getDataBundle().putInt("prototype_insight_id_key", t.getId().getUid());
        List<ContextInsight> listExportInsightsToList = t.exportInsightsToList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listExportInsightsToList, 10));
        for (ContextInsight contextInsight : listExportInsightsToList) {
            if (contextInsight == null) {
                contextInsight = INSTANCE.toContextInsight(new EmptyRenderInsight(SetsKt__SetsKt.emptySet()));
            }
            arrayList.add(contextInsight);
        }
        return new InsightCollection.Builder(CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(bundleInsightBuild), (Iterable) arrayList)).build();
    }

    public final PrototypeInsight toPrototypeInsight(ContextInsight contextInsight) {
        Object next;
        PrototypeInsight.Creator creator;
        if (contextInsight instanceof InsightCollection) {
            InsightCollection insightCollection = (InsightCollection) contextInsight;
            if (isPrototypeInsight(insightCollection)) {
                BundleInsight bundleInsight = (BundleInsight) CollectionsKt___CollectionsKt.first(insightCollection.getInsights());
                List<ContextInsight> listDrop = CollectionsKt___CollectionsKt.drop(insightCollection.getInsights(), 1);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listDrop, 10));
                for (ContextInsight contextInsight2 : listDrop) {
                    PrototypeInsightUtils prototypeInsightUtils = INSTANCE;
                    contextInsight2.getClass();
                    if (prototypeInsightUtils.toPrototypeInsight(contextInsight2) instanceof EmptyRenderInsight) {
                        contextInsight2 = null;
                    }
                    arrayList.add(contextInsight2);
                }
                int i = bundleInsight.getDataBundle().getInt("prototype_insight_id_key");
                Iterator<E> it = PrototypeInsightId.getEntries().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((PrototypeInsightId) next).getUid() == i) {
                        break;
                    }
                }
                PrototypeInsightId prototypeInsightId = (PrototypeInsightId) next;
                if (prototypeInsightId == null) {
                    return null;
                }
                switch (prototypeInsightId.ordinal()) {
                    case 0:
                        creator = ExampleEmbeddedInsight.Companion;
                        break;
                    case 1:
                        creator = EmbeddedScrollInsight.Companion;
                        break;
                    case 2:
                        creator = ClientActionInsight.Companion;
                        break;
                    case 3:
                        creator = WeatherInsight.Companion;
                        break;
                    case 4:
                        creator = EmptyRenderInsight.Companion;
                        break;
                    case 5:
                        creator = CardInsight.Companion;
                        break;
                    case 6:
                        creator = InsightGrid.Companion;
                        break;
                    case 7:
                        creator = ServerSideCloseInsight.Companion;
                        break;
                    case 8:
                        creator = RenderTokenInsight.Companion;
                        break;
                    case 9:
                        creator = ClientSignalInsight.Companion;
                        break;
                    default:
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                }
                return creator.create(bundleInsight.getDataBundle(), arrayList, insightCollection.getOriginHints());
            }
        }
        return null;
    }
}
