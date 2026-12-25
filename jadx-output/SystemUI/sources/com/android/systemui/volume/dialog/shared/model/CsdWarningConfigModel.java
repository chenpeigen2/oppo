package com.android.systemui.volume.dialog.shared.model;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import com.android.systemui.volume.CsdWarningAction;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CsdWarningConfigModel {
    private final List<CsdWarningAction> actions;

    public CsdWarningConfigModel(List<CsdWarningAction> list) {
        this.actions = list;
    }

    public final List<CsdWarningAction> component1() {
        return this.actions;
    }

    public final CsdWarningConfigModel copy(List<CsdWarningAction> list) {
        return new CsdWarningConfigModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CsdWarningConfigModel) && Intrinsics.areEqual(this.actions, ((CsdWarningConfigModel) obj).actions);
    }

    public final List<CsdWarningAction> getActions() {
        return this.actions;
    }

    public final int hashCode() {
        return this.actions.hashCode();
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("CsdWarningConfigModel(actions=", this.actions, ")");
    }
}
