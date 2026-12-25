package com.android.personalcontext.ace.visualizer.templates.message;

import android.graphics.drawable.Icon;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.DisplayInsight;
import android.util.Log;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SuggestionChip implements MessageChip {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SuggestionChip";
    private final String contentDescription;
    private final Icon icon;
    private final ContextInsight insight;
    private final String subtitle;
    private final String title;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SuggestionChip toSuggestionChip(DisplayInsight displayInsight) {
            Log.d(SuggestionChip.TAG, "[MessagesEmbedded] displayInsight title: " + ((Object) displayInsight.getDetails().getTitle()));
            return new SuggestionChip(String.valueOf(displayInsight.getDetails().getTitle()), String.valueOf(displayInsight.getDetails().getSubtitle()), String.valueOf(displayInsight.getDetails().getContentDescription()), displayInsight.getDetails().getIcon(), displayInsight);
        }
    }

    public SuggestionChip(String str, String str2, String str3, Icon icon, ContextInsight contextInsight) {
        this.title = str;
        this.subtitle = str2;
        this.contentDescription = str3;
        this.icon = icon;
        this.insight = contextInsight;
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.subtitle;
    }

    public final String component3() {
        return this.contentDescription;
    }

    public final Icon component4() {
        return this.icon;
    }

    public final ContextInsight component5() {
        return this.insight;
    }

    public final SuggestionChip copy(String str, String str2, String str3, Icon icon, ContextInsight contextInsight) {
        return new SuggestionChip(str, str2, str3, icon, contextInsight);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestionChip)) {
            return false;
        }
        SuggestionChip suggestionChip = (SuggestionChip) obj;
        return Intrinsics.areEqual(this.title, suggestionChip.title) && Intrinsics.areEqual(this.subtitle, suggestionChip.subtitle) && Intrinsics.areEqual(this.contentDescription, suggestionChip.contentDescription) && Intrinsics.areEqual(this.icon, suggestionChip.icon) && Intrinsics.areEqual(this.insight, suggestionChip.insight);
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

    public final String getSubtitle() {
        return this.subtitle;
    }

    @Override // com.android.personalcontext.ace.visualizer.templates.message.MessageChip
    public String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.subtitle), 31, this.contentDescription);
        Icon icon = this.icon;
        return this.insight.hashCode() + ((iM + (icon == null ? 0 : icon.hashCode())) * 31);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.contentDescription;
        Icon icon = this.icon;
        ContextInsight contextInsight = this.insight;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("SuggestionChip(title=", str, ", subtitle=", str2, ", contentDescription=");
        sbM.append(str3);
        sbM.append(", icon=");
        sbM.append(icon);
        sbM.append(", insight=");
        sbM.append(contextInsight);
        sbM.append(")");
        return sbM.toString();
    }
}
