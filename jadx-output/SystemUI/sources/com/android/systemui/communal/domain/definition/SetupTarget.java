package com.android.systemui.communal.domain.definition;

import android.content.ComponentName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface SetupTarget {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Activity implements SetupTarget {
        private final ComponentName componentName;

        /* renamed from: constructor-impl, reason: not valid java name */
        public static ComponentName m5581constructorimpl(ComponentName componentName) {
            return componentName;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof Activity) && Intrinsics.areEqual(this.componentName, ((Activity) obj).componentName);
        }

        @Override // com.android.systemui.communal.domain.definition.SetupTarget
        public ComponentName getComponentName() {
            return this.componentName;
        }

        public final int hashCode() {
            return this.componentName.hashCode();
        }

        public final String toString() {
            return "Activity(componentName=" + this.componentName + ")";
        }
    }

    ComponentName getComponentName();
}
