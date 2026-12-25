package com.android.personalcontext.ace.visualizer.templates.message;

import android.service.personalcontext.insight.ActionableInsight;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.DisplayInsight;
import android.service.personalcontext.insight.InsightCollection;
import android.util.Log;
import com.android.personalcontext.ace.client.prototype.PrototypeInsight;
import com.android.personalcontext.ace.client.prototype.PrototypeInsightUtils;
import com.android.personalcontext.ace.client.prototype.clientaction.ClientActionInsight;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MessageTemplateData {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MessageTemplateData";
    private final List<MessageChip> messageChipList;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MessageTemplateData toMessageTemplateData(ContextInsight contextInsight) {
            MessageChip remoteActionChip;
            Log.d(MessageTemplateData.TAG, "[MessagesEmbedded] toMessageTemplateData");
            if (!(contextInsight instanceof InsightCollection)) {
                throw new IllegalStateException("[MessagesEmbedded] Expected a top-level InsightCollection, actual: ".concat(contextInsight.getClass().getSimpleName()).toString());
            }
            List insights = ((InsightCollection) contextInsight).getInsights();
            ArrayList arrayList = new ArrayList();
            Iterator it = insights.iterator();
            while (true) {
                MessageChip clientActionChip = null;
                if (!it.hasNext()) {
                    break;
                }
                DisplayInsight displayInsight = (ContextInsight) it.next();
                if (displayInsight instanceof DisplayInsight) {
                    Log.d(MessageTemplateData.TAG, "[MessagesEmbedded] Find display insight");
                    remoteActionChip = SuggestionChip.Companion.toSuggestionChip(displayInsight);
                } else if (displayInsight instanceof ActionableInsight) {
                    Log.d(MessageTemplateData.TAG, "[MessagesEmbedded] Find actionable insight");
                    remoteActionChip = RemoteActionChip.Companion.toRemoteActionChip((ActionableInsight) displayInsight);
                } else {
                    PrototypeInsightUtils prototypeInsightUtils = PrototypeInsightUtils.INSTANCE;
                    displayInsight.getClass();
                    PrototypeInsight prototypeInsight = prototypeInsightUtils.toPrototypeInsight(displayInsight);
                    if (!(prototypeInsight instanceof ClientActionInsight)) {
                        prototypeInsight = null;
                    }
                    ClientActionInsight clientActionInsight = (ClientActionInsight) prototypeInsight;
                    if (clientActionInsight != null) {
                        Log.d(MessageTemplateData.TAG, "[MessagesEmbedded] Find client action insight");
                        clientActionChip = ClientActionChip.Companion.toClientActionChip(clientActionInsight, displayInsight);
                    } else {
                        Log.w(MessageTemplateData.TAG, "[MessagesEmbedded] Find unexpected insight: ".concat(displayInsight.getClass().getSimpleName()));
                    }
                    remoteActionChip = clientActionChip;
                }
                if (remoteActionChip != null) {
                    arrayList.add(remoteActionChip);
                }
            }
            if (!arrayList.isEmpty()) {
                return new MessageTemplateData(arrayList);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("[MessagesEmbedded] messageChipList is empty");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MessageTemplateData(List<? extends MessageChip> list) {
        this.messageChipList = list;
    }

    public final List<MessageChip> component1() {
        return this.messageChipList;
    }

    public final MessageTemplateData copy(List<? extends MessageChip> list) {
        return new MessageTemplateData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MessageTemplateData) && Intrinsics.areEqual(this.messageChipList, ((MessageTemplateData) obj).messageChipList);
    }

    public final List<MessageChip> getMessageChipList() {
        return this.messageChipList;
    }

    public final int hashCode() {
        return this.messageChipList.hashCode();
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("MessageTemplateData(messageChipList=", this.messageChipList, ")");
    }
}
