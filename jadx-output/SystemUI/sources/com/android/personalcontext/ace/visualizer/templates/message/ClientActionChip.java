package com.android.personalcontext.ace.visualizer.templates.message;

import android.graphics.drawable.Icon;
import android.service.personalcontext.insight.ContextInsight;
import android.util.Log;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.personalcontext.ace.client.prototype.clientaction.ClientActionInsight;
import com.android.personalcontext.ace.client.prototype.clientaction.ClientActionParams;
import com.android.personalcontext.ace.client.prototype.clientaction.SharePhotoParams;
import com.android.personalcontext.ace.client.prototype.clientaction.ShowCardsParams;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ClientActionChip implements MessageChip {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ClientActionChip";
    private final String contentDescription;
    private final Icon icon;
    private final ContextInsight insight;
    private final String title;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ClientActionChip toClientActionChip(ClientActionInsight clientActionInsight, ContextInsight contextInsight) {
            ClientActionParams clientActionParams = clientActionInsight.getClientActionParams();
            if (clientActionParams instanceof SharePhotoParams) {
                Log.d(ClientActionChip.TAG, "[MessagesEmbedded] receive share photo client action");
            } else {
                if (!(clientActionParams instanceof ShowCardsParams)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                Log.d(ClientActionChip.TAG, "[MessagesEmbedded] receive show cards client action");
            }
            return new ClientActionChip(String.valueOf(clientActionInsight.getInsightDisplayDetails().getTitle()), String.valueOf(clientActionInsight.getInsightDisplayDetails().getContentDescription()), clientActionInsight.getInsightDisplayDetails().getIcon(), contextInsight);
        }
    }

    public ClientActionChip(String str, String str2, Icon icon, ContextInsight contextInsight) {
        this.title = str;
        this.contentDescription = str2;
        this.icon = icon;
        this.insight = contextInsight;
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.contentDescription;
    }

    public final Icon component3() {
        return this.icon;
    }

    public final ContextInsight component4() {
        return this.insight;
    }

    public final ClientActionChip copy(String str, String str2, Icon icon, ContextInsight contextInsight) {
        return new ClientActionChip(str, str2, icon, contextInsight);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClientActionChip)) {
            return false;
        }
        ClientActionChip clientActionChip = (ClientActionChip) obj;
        return Intrinsics.areEqual(this.title, clientActionChip.title) && Intrinsics.areEqual(this.contentDescription, clientActionChip.contentDescription) && Intrinsics.areEqual(this.icon, clientActionChip.icon) && Intrinsics.areEqual(this.insight, clientActionChip.insight);
    }

    @Override // com.android.personalcontext.ace.visualizer.templates.message.MessageChip
    public String getContentDescription() {
        return this.contentDescription;
    }

    @Override // com.android.personalcontext.ace.visualizer.templates.message.MessageChip
    public Icon getIcon() {
        return this.icon;
    }

    @Override // com.android.personalcontext.ace.visualizer.templates.message.MessageChip
    public ContextInsight getInsight() {
        return this.insight;
    }

    @Override // com.android.personalcontext.ace.visualizer.templates.message.MessageChip
    public String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.contentDescription);
        Icon icon = this.icon;
        return this.insight.hashCode() + ((iM + (icon == null ? 0 : icon.hashCode())) * 31);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.contentDescription;
        Icon icon = this.icon;
        ContextInsight contextInsight = this.insight;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("ClientActionChip(title=", str, ", contentDescription=", str2, ", icon=");
        sbM.append(icon);
        sbM.append(", insight=");
        sbM.append(contextInsight);
        sbM.append(")");
        return sbM.toString();
    }
}
