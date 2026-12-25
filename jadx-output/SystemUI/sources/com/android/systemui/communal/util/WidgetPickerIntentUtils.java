package com.android.systemui.communal.util;

import android.content.ComponentName;
import android.content.Intent;
import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class WidgetPickerIntentUtils {
    public static final WidgetPickerIntentUtils INSTANCE = new WidgetPickerIntentUtils();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WidgetExtra {
        private final ComponentName componentName;
        private final UserHandle user;

        public WidgetExtra(ComponentName componentName, UserHandle userHandle) {
            this.componentName = componentName;
            this.user = userHandle;
        }

        public final ComponentName component1() {
            return this.componentName;
        }

        public final UserHandle component2() {
            return this.user;
        }

        public final WidgetExtra copy(ComponentName componentName, UserHandle userHandle) {
            return new WidgetExtra(componentName, userHandle);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WidgetExtra)) {
                return false;
            }
            WidgetExtra widgetExtra = (WidgetExtra) obj;
            return Intrinsics.areEqual(this.componentName, widgetExtra.componentName) && Intrinsics.areEqual(this.user, widgetExtra.user);
        }

        public final ComponentName getComponentName() {
            return this.componentName;
        }

        public final UserHandle getUser() {
            return this.user;
        }

        public final int hashCode() {
            ComponentName componentName = this.componentName;
            int iHashCode = (componentName == null ? 0 : componentName.hashCode()) * 31;
            UserHandle userHandle = this.user;
            return iHashCode + (userHandle != null ? userHandle.hashCode() : 0);
        }

        public String toString() {
            return "WidgetExtra(componentName=" + this.componentName + ", user=" + this.user + ")";
        }
    }

    public final WidgetExtra getWidgetExtraFromIntent(Intent intent) {
        return new WidgetExtra((ComponentName) intent.getParcelableExtra("android.intent.extra.COMPONENT_NAME", ComponentName.class), (UserHandle) intent.getParcelableExtra("android.intent.extra.USER", UserHandle.class));
    }
}
