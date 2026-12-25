package com.android.systemui.notifications.intelligence.rules.shared.model;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IncludedAppsModel {
    private final List<AppModel> apps;

    public IncludedAppsModel(List<AppModel> list) {
        this.apps = list;
        if (list.isEmpty()) {
            Path$$ExternalSyntheticBUOutline0.m("Apps list cannot be empty");
            throw null;
        }
    }

    public final List<AppModel> component1() {
        return this.apps;
    }

    public final IncludedAppsModel copy(List<AppModel> list) {
        return new IncludedAppsModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IncludedAppsModel) && Intrinsics.areEqual(this.apps, ((IncludedAppsModel) obj).apps);
    }

    public final List<AppModel> getApps() {
        return this.apps;
    }

    public final int hashCode() {
        return this.apps.hashCode();
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("IncludedAppsModel(apps=", this.apps, ")");
    }
}
