package com.android.wm.shell.desktopai.core;

import com.android.personalcontext.ace.visualizer.templates.message.MessageTemplateData$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopai.api.ContextData;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RecentsContext implements ContextData {
    public static final Companion Companion = new Companion(null);
    public static final String ID = "context.recents";
    private final List<String> apps;
    private final String id = ID;

    public RecentsContext(List<String> list) {
        this.apps = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecentsContext copy$default(RecentsContext recentsContext, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = recentsContext.apps;
        }
        return recentsContext.copy(list);
    }

    public final List<String> component1() {
        return this.apps;
    }

    public final RecentsContext copy(List<String> list) {
        return new RecentsContext(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RecentsContext) && Intrinsics.areEqual(this.apps, ((RecentsContext) obj).apps);
    }

    public final List<String> getApps() {
        return this.apps;
    }

    @Override // com.android.wm.shell.desktopai.api.ContextData
    public String getId() {
        return this.id;
    }

    public int hashCode() {
        return this.apps.hashCode();
    }

    public String toString() {
        return MessageTemplateData$$ExternalSyntheticOutline0.m("RecentsContext(apps=", this.apps, ")");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
