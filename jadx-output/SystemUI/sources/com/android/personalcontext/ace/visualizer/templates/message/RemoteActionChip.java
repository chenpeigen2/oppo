package com.android.personalcontext.ace.visualizer.templates.message;

import android.app.RemoteAction;
import android.graphics.drawable.Icon;
import android.service.personalcontext.insight.ActionableInsight;
import android.service.personalcontext.insight.ContextInsight;
import android.util.Log;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RemoteActionChip implements MessageChip {
    public static final Companion Companion = new Companion();
    private static final String TAG = "RemoteActionChip";
    private final String contentDescription;
    private final Icon icon;
    private final ContextInsight insight;
    private final RemoteAction remoteAction;
    private final String title;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final RemoteActionChip toRemoteActionChip(ActionableInsight actionableInsight) {
            Log.d(RemoteActionChip.TAG, "[MessagesEmbedded] actionDetails.remoteAction is null: " + (actionableInsight.getActionDetails().getRemoteAction() == null));
            RemoteAction remoteAction = actionableInsight.getActionDetails().getRemoteAction();
            if (remoteAction == null) {
                return null;
            }
            Log.d(RemoteActionChip.TAG, "[MessagesEmbedded] actionableInsight title: " + ((Object) remoteAction.getTitle()));
            return new RemoteActionChip(String.valueOf(actionableInsight.getDisplayDetails().getTitle()), String.valueOf(actionableInsight.getDisplayDetails().getContentDescription()), remoteAction.getIcon(), actionableInsight, remoteAction);
        }
    }

    public RemoteActionChip(String str, String str2, Icon icon, ContextInsight contextInsight, RemoteAction remoteAction) {
        this.title = str;
        this.contentDescription = str2;
        this.icon = icon;
        this.insight = contextInsight;
        this.remoteAction = remoteAction;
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

    public final RemoteAction component5() {
        return this.remoteAction;
    }

    public final RemoteActionChip copy(String str, String str2, Icon icon, ContextInsight contextInsight, RemoteAction remoteAction) {
        return new RemoteActionChip(str, str2, icon, contextInsight, remoteAction);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteActionChip)) {
            return false;
        }
        RemoteActionChip remoteActionChip = (RemoteActionChip) obj;
        return Intrinsics.areEqual(this.title, remoteActionChip.title) && Intrinsics.areEqual(this.contentDescription, remoteActionChip.contentDescription) && Intrinsics.areEqual(this.icon, remoteActionChip.icon) && Intrinsics.areEqual(this.insight, remoteActionChip.insight) && Intrinsics.areEqual(this.remoteAction, remoteActionChip.remoteAction);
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

    public final RemoteAction getRemoteAction() {
        return this.remoteAction;
    }

    @Override // com.android.personalcontext.ace.visualizer.templates.message.MessageChip
    public String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        return this.remoteAction.hashCode() + ((this.insight.hashCode() + ((this.icon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.contentDescription)) * 31)) * 31);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.contentDescription;
        Icon icon = this.icon;
        ContextInsight contextInsight = this.insight;
        RemoteAction remoteAction = this.remoteAction;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("RemoteActionChip(title=", str, ", contentDescription=", str2, ", icon=");
        sbM.append(icon);
        sbM.append(", insight=");
        sbM.append(contextInsight);
        sbM.append(", remoteAction=");
        sbM.append(remoteAction);
        sbM.append(")");
        return sbM.toString();
    }
}
