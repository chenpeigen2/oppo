package com.android.systemui.personalcontext;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.app.slice.Slice;
import android.content.Context;
import android.content.IntentSender;
import android.os.Bundle;
import android.service.autofill.Dataset;
import android.service.autofill.Field;
import android.service.autofill.InlinePresentation;
import android.service.personalcontext.RenderToken;
import android.service.personalcontext.hint.AutofillInlineRequestHint;
import android.service.personalcontext.hint.BundleHint;
import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ActionableInsight;
import android.service.personalcontext.insight.BundleInsight;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.DisplayInsight;
import android.service.personalcontext.insight.InsightActionDetails;
import android.service.personalcontext.insight.InsightCollection;
import android.service.personalcontext.insight.InsightDisplayDetails;
import android.service.personalcontext.insight.InsightFilter;
import android.service.personalcontext.insight.InsightTraverser;
import android.service.personalcontext.insight.InsightVisitor;
import android.service.personalcontext.insight.PublishedContextInsight;
import android.service.personalcontext.renderer.InsightRendererService;
import android.util.Log;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.InlineSuggestionsRequest;
import android.widget.inline.InlinePresentationSpec;
import androidx.autofill.inline.UiVersions;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AutofillRendererService extends InsightRendererService {
    public static final Companion Companion = new Companion();
    public static final String KEY_DATASET_ID = "datasetId";
    public static final String KEY_INLINE_SUGGESTIONS_HINTS = "inlineSuggestionHints";
    private static final String TAG = "AutofillRenderService";
    private final AutofillManager autofillManager;
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class InlineSuggestionDetails {
        private final InsightActionDetails actionDetails;
        private final AutofillInlineRequestHint autofillHint;
        private final InsightDisplayDetails displayDetails;
        private final String id;
        public final int index;
        private final List<String> inlineSuggestionHints;
        private final PublishedContextInsight insight;
        private final RenderToken renderToken;

        public InlineSuggestionDetails(String str, InsightDisplayDetails insightDisplayDetails, InsightActionDetails insightActionDetails, AutofillInlineRequestHint autofillInlineRequestHint, List<String> list, PublishedContextInsight publishedContextInsight, RenderToken renderToken, int i) {
            this.id = str;
            this.displayDetails = insightDisplayDetails;
            this.actionDetails = insightActionDetails;
            this.autofillHint = autofillInlineRequestHint;
            this.inlineSuggestionHints = list;
            this.insight = publishedContextInsight;
            this.renderToken = renderToken;
            this.index = i;
        }

        public final String component1() {
            return this.id;
        }

        public final InsightDisplayDetails component2() {
            return this.displayDetails;
        }

        public final InsightActionDetails component3() {
            return this.actionDetails;
        }

        public final AutofillInlineRequestHint component4() {
            return this.autofillHint;
        }

        public final List<String> component5() {
            return this.inlineSuggestionHints;
        }

        public final PublishedContextInsight component6() {
            return this.insight;
        }

        public final RenderToken component7() {
            return this.renderToken;
        }

        public final InlineSuggestionDetails copy(String str, InsightDisplayDetails insightDisplayDetails, InsightActionDetails insightActionDetails, AutofillInlineRequestHint autofillInlineRequestHint, List<String> list, PublishedContextInsight publishedContextInsight, RenderToken renderToken, int i) {
            return new InlineSuggestionDetails(str, insightDisplayDetails, insightActionDetails, autofillInlineRequestHint, list, publishedContextInsight, renderToken, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InlineSuggestionDetails)) {
                return false;
            }
            InlineSuggestionDetails inlineSuggestionDetails = (InlineSuggestionDetails) obj;
            return Intrinsics.areEqual(this.id, inlineSuggestionDetails.id) && Intrinsics.areEqual(this.displayDetails, inlineSuggestionDetails.displayDetails) && Intrinsics.areEqual(this.actionDetails, inlineSuggestionDetails.actionDetails) && Intrinsics.areEqual(this.autofillHint, inlineSuggestionDetails.autofillHint) && Intrinsics.areEqual(this.inlineSuggestionHints, inlineSuggestionDetails.inlineSuggestionHints) && Intrinsics.areEqual(this.insight, inlineSuggestionDetails.insight) && Intrinsics.areEqual(this.renderToken, inlineSuggestionDetails.renderToken) && this.index == inlineSuggestionDetails.index;
        }

        public final InsightActionDetails getActionDetails() {
            return this.actionDetails;
        }

        public final AutofillInlineRequestHint getAutofillHint() {
            return this.autofillHint;
        }

        public final InsightDisplayDetails getDisplayDetails() {
            return this.displayDetails;
        }

        public final String getId() {
            return this.id;
        }

        public final int getIndex() {
            return this.index;
        }

        public final List<String> getInlineSuggestionHints() {
            return this.inlineSuggestionHints;
        }

        public final PublishedContextInsight getInsight() {
            return this.insight;
        }

        public final RenderToken getRenderToken() {
            return this.renderToken;
        }

        public final int hashCode() {
            int iHashCode = (this.displayDetails.hashCode() + (this.id.hashCode() * 31)) * 31;
            InsightActionDetails insightActionDetails = this.actionDetails;
            return Integer.hashCode(this.index) + ((this.renderToken.hashCode() + ((this.insight.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.autofillHint.hashCode() + ((iHashCode + (insightActionDetails == null ? 0 : insightActionDetails.hashCode())) * 31)) * 31, 31, this.inlineSuggestionHints)) * 31)) * 31);
        }

        public String toString() {
            return "InlineSuggestionDetails(id=" + this.id + ", displayDetails=" + this.displayDetails + ", actionDetails=" + this.actionDetails + ", autofillHint=" + this.autofillHint + ", inlineSuggestionHints=" + this.inlineSuggestionHints + ", insight=" + this.insight + ", renderToken=" + this.renderToken + ", index=" + this.index + ")";
        }
    }

    public AutofillRendererService(Context context, AutofillManager autofillManager) {
        this.context = context;
        this.autofillManager = autofillManager;
    }

    public static final List access$findInlineSuggestionsHints(AutofillRendererService autofillRendererService, ContextInsight contextInsight) {
        String[] stringArray;
        Iterator it = contextInsight.getOriginHints().iterator();
        while (it.hasNext()) {
            BundleHint contextHint = ((PublishedContextHint) it.next()).getContextHint();
            if ((contextHint instanceof BundleHint) && (stringArray = contextHint.getDataBundle().getStringArray(KEY_INLINE_SUGGESTIONS_HINTS)) != null) {
                return ArraysKt___ArraysKt.toList(stringArray);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final String access$getDatasetId(AutofillRendererService autofillRendererService, ContextInsight contextInsight) {
        String string;
        Iterator it = contextInsight.getOriginHints().iterator();
        while (it.hasNext()) {
            BundleHint contextHint = ((PublishedContextHint) it.next()).getContextHint();
            if ((contextHint instanceof BundleHint) && (string = contextHint.getDataBundle().getString(KEY_DATASET_ID)) != null) {
                return string;
            }
        }
        return contextInsight.getInsightId().toString();
    }

    public static AutofillInlineRequestHint findAutofillHint(ContextInsight contextInsight) {
        for (PublishedContextHint publishedContextHint : contextInsight.getOriginHints()) {
            if (publishedContextHint.getContextHint() instanceof AutofillInlineRequestHint) {
                return publishedContextHint.getContextHint();
            }
        }
        return null;
    }

    public final Dataset createDataset(InlineSuggestionDetails inlineSuggestionDetails, InlinePresentation inlinePresentation) {
        RemoteAction remoteAction;
        PendingIntent actionIntent;
        IntentSender intentSender;
        Dataset.Builder id = new Dataset.Builder(inlinePresentation).setId(inlineSuggestionDetails.getId());
        InsightActionDetails actionDetails = inlineSuggestionDetails.getActionDetails();
        if (actionDetails != null && (remoteAction = actionDetails.getRemoteAction()) != null && (actionIntent = remoteAction.getActionIntent()) != null && (intentSender = actionIntent.getIntentSender()) != null) {
            id.setAuthentication(intentSender);
        }
        id.setField(inlineSuggestionDetails.getAutofillHint().getFocusedId(), new Field.Builder().setValue(AutofillValue.forText(inlineSuggestionDetails.getDisplayDetails().getTitle())).build());
        return id.build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.app.slice.Slice createInlineSuggestionSlice(com.android.systemui.personalcontext.AutofillRendererService.InlineSuggestionDetails r15) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.personalcontext.AutofillRendererService.createInlineSuggestionSlice(com.android.systemui.personalcontext.AutofillRendererService$InlineSuggestionDetails):android.app.slice.Slice");
    }

    public final List<Dataset> createInlineSuggestions(List<InlineSuggestionDetails> list) {
        ArrayList arrayList = new ArrayList();
        InlineSuggestionsRequest inlineSuggestionsRequest = ((InlineSuggestionDetails) CollectionsKt___CollectionsKt.first((List) list)).getAutofillHint().getInlineSuggestionsRequest();
        if (!inlineSuggestionsRequest.getInlinePresentationSpecs().isEmpty()) {
            for (Pair pair : CollectionsKt___CollectionsKt.zip(inlineSuggestionsRequest.getInlinePresentationSpecs(), list)) {
                InlinePresentationSpec inlinePresentationSpec = (InlinePresentationSpec) pair.component1();
                InlineSuggestionDetails inlineSuggestionDetails = (InlineSuggestionDetails) pair.component2();
                Bundle style = inlinePresentationSpec.getStyle();
                Set set = UiVersions.UI_VERSIONS;
                ArrayList arrayList2 = new ArrayList();
                ArrayList<String> stringArrayList = style.getStringArrayList("androidx.autofill.inline.ui.version:key");
                if (stringArrayList != null) {
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        if (UiVersions.getUiVersions().contains(str2)) {
                            arrayList2.add(str2);
                        }
                    }
                }
                if (arrayList2.contains("androidx.autofill.inline.ui.version:v1")) {
                    Slice sliceCreateInlineSuggestionSlice = createInlineSuggestionSlice(inlineSuggestionDetails);
                    if (sliceCreateInlineSuggestionSlice != null) {
                        arrayList.add(createDataset(inlineSuggestionDetails, new InlinePresentation(sliceCreateInlineSuggestionSlice, inlinePresentationSpec, false)));
                    }
                } else {
                    Log.w(TAG, "createInlineSuggestions: spec version wrong");
                }
            }
        }
        return arrayList;
    }

    public InsightFilter onInitializeFilter() {
        return new InsightFilter.Builder().addInsightType(DisplayInsight.class).addInsightType(ActionableInsight.class).addInsightType(InsightCollection.class).addInsightType(BundleInsight.class).build();
    }

    public void onRender(PublishedContextInsight publishedContextInsight, RenderToken renderToken) {
        AutofillInlineRequestHint autofillInlineRequestHintFindAutofillHint;
        if (this.autofillManager == null) {
            return;
        }
        if ((publishedContextInsight.getInsight() instanceof BundleInsight) && (autofillInlineRequestHintFindAutofillHint = findAutofillHint(publishedContextInsight.getInsight())) != null) {
            this.autofillManager.notifySystemInlineSuggestions(autofillInlineRequestHintFindAutofillHint.getSessionId(), CollectionsKt__CollectionsKt.emptyList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        ContextInsight insight = publishedContextInsight.getInsight();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$inlineSuggestionDetails = arrayList;
        anonymousClass2.$publishedContextInsight = publishedContextInsight;
        anonymousClass2.$renderToken = renderToken;
        VarHandle.storeStoreFence();
        InsightTraverser.traverse(insight, anonymousClass2);
        if (arrayList.isEmpty()) {
            Log.e(TAG, "No autofill insights found");
            return;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(Integer.valueOf(((InlineSuggestionDetails) obj).getAutofillHint().getSessionId()));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
        if (set.size() > 1) {
            Log.e(TAG, "Multiple sessionIds provided in the same render call");
        } else {
            this.autofillManager.notifySystemInlineSuggestions(((Number) CollectionsKt___CollectionsKt.elementAt(set, 0)).intValue(), createInlineSuggestions(arrayList));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.personalcontext.AutofillRendererService$onRender$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass2 implements InsightVisitor {
        public /* synthetic */ List $inlineSuggestionDetails;
        public /* synthetic */ PublishedContextInsight $publishedContextInsight;
        public /* synthetic */ RenderToken $renderToken;
        public /* synthetic */ AutofillRendererService this$0;

        public final void visit(ActionableInsight actionableInsight, int i) {
            AutofillInlineRequestHint autofillInlineRequestHintFindAutofillHint = AutofillRendererService.findAutofillHint(actionableInsight);
            if (autofillInlineRequestHintFindAutofillHint != null) {
                List list = this.$inlineSuggestionDetails;
                AutofillRendererService autofillRendererService = this.this$0;
                list.add(new InlineSuggestionDetails(AutofillRendererService.access$getDatasetId(autofillRendererService, actionableInsight), actionableInsight.getDisplayDetails(), actionableInsight.getActionDetails(), autofillInlineRequestHintFindAutofillHint, AutofillRendererService.access$findInlineSuggestionsHints(autofillRendererService, actionableInsight), this.$publishedContextInsight, this.$renderToken, i));
            }
        }

        public final void visit(DisplayInsight displayInsight, int i) {
            AutofillInlineRequestHint autofillInlineRequestHintFindAutofillHint = AutofillRendererService.findAutofillHint(displayInsight);
            if (autofillInlineRequestHintFindAutofillHint != null) {
                List list = this.$inlineSuggestionDetails;
                AutofillRendererService autofillRendererService = this.this$0;
                list.add(new InlineSuggestionDetails(AutofillRendererService.access$getDatasetId(autofillRendererService, displayInsight), displayInsight.getDetails(), null, autofillInlineRequestHintFindAutofillHint, AutofillRendererService.access$findInlineSuggestionsHints(autofillRendererService, displayInsight), this.$publishedContextInsight, this.$renderToken, i));
            }
        }
    }
}
