package com.android.systemui.statusbar.phone;

import android.app.PendingIntent;
import android.content.Intent;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class StartInKeyGuardShowParams {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class StartIntentInKeyGuardShowParam extends StartInKeyGuardShowParams {
        private final Iterator<Intent> iterator;
        public final boolean overLockscreen;
        public final boolean overrideTransition;
        private final String seedServiceId;

        /* JADX WARN: Multi-variable type inference failed */
        public StartIntentInKeyGuardShowParam(Iterator<? extends Intent> it, String str, boolean z, boolean z2) {
            this.iterator = it;
            this.seedServiceId = str;
            this.overLockscreen = z;
            this.overrideTransition = z2;
        }

        public final Iterator<Intent> component1() {
            return this.iterator;
        }

        public final String component2() {
            return this.seedServiceId;
        }

        public final StartIntentInKeyGuardShowParam copy(Iterator<? extends Intent> it, String str, boolean z, boolean z2) {
            return new StartIntentInKeyGuardShowParam(it, str, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartIntentInKeyGuardShowParam)) {
                return false;
            }
            StartIntentInKeyGuardShowParam startIntentInKeyGuardShowParam = (StartIntentInKeyGuardShowParam) obj;
            return Intrinsics.areEqual(this.iterator, startIntentInKeyGuardShowParam.iterator) && Intrinsics.areEqual(this.seedServiceId, startIntentInKeyGuardShowParam.seedServiceId) && this.overLockscreen == startIntentInKeyGuardShowParam.overLockscreen && this.overrideTransition == startIntentInKeyGuardShowParam.overrideTransition;
        }

        public final Iterator<Intent> getIterator() {
            return this.iterator;
        }

        public final boolean getOverLockscreen() {
            return this.overLockscreen;
        }

        public final boolean getOverrideTransition() {
            return this.overrideTransition;
        }

        public final String getSeedServiceId() {
            return this.seedServiceId;
        }

        public final int hashCode() {
            int iHashCode = this.iterator.hashCode() * 31;
            String str = this.seedServiceId;
            return Boolean.hashCode(this.overrideTransition) + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.overLockscreen);
        }

        public String toString() {
            Iterator<Intent> it = this.iterator;
            String str = this.seedServiceId;
            StringBuilder sb = new StringBuilder("StartIntentInKeyGuardShowParam(iterator=");
            sb.append(it);
            sb.append(", seedServiceId=");
            sb.append(str);
            sb.append(", overLockscreen=");
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", overrideTransition=", ")", sb, this.overLockscreen, this.overrideTransition);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class StartPendingIntentInKeyGuardShowParam extends StartInKeyGuardShowParams {
        public final boolean overLockscreen;
        public final boolean overrideTransition;
        private final PendingIntent pendingIntent;
        private final String seedServiceId;

        public StartPendingIntentInKeyGuardShowParam(String str, PendingIntent pendingIntent, boolean z, boolean z2) {
            this.seedServiceId = str;
            this.pendingIntent = pendingIntent;
            this.overLockscreen = z;
            this.overrideTransition = z2;
        }

        public final String component1() {
            return this.seedServiceId;
        }

        public final PendingIntent component2() {
            return this.pendingIntent;
        }

        public final StartPendingIntentInKeyGuardShowParam copy(String str, PendingIntent pendingIntent, boolean z, boolean z2) {
            return new StartPendingIntentInKeyGuardShowParam(str, pendingIntent, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartPendingIntentInKeyGuardShowParam)) {
                return false;
            }
            StartPendingIntentInKeyGuardShowParam startPendingIntentInKeyGuardShowParam = (StartPendingIntentInKeyGuardShowParam) obj;
            return Intrinsics.areEqual(this.seedServiceId, startPendingIntentInKeyGuardShowParam.seedServiceId) && Intrinsics.areEqual(this.pendingIntent, startPendingIntentInKeyGuardShowParam.pendingIntent) && this.overLockscreen == startPendingIntentInKeyGuardShowParam.overLockscreen && this.overrideTransition == startPendingIntentInKeyGuardShowParam.overrideTransition;
        }

        public final boolean getOverLockscreen() {
            return this.overLockscreen;
        }

        public final boolean getOverrideTransition() {
            return this.overrideTransition;
        }

        public final PendingIntent getPendingIntent() {
            return this.pendingIntent;
        }

        public final String getSeedServiceId() {
            return this.seedServiceId;
        }

        public final int hashCode() {
            String str = this.seedServiceId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            PendingIntent pendingIntent = this.pendingIntent;
            return Boolean.hashCode(this.overrideTransition) + ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (pendingIntent != null ? pendingIntent.hashCode() : 0)) * 31, 31, this.overLockscreen);
        }

        public String toString() {
            String str = this.seedServiceId;
            PendingIntent pendingIntent = this.pendingIntent;
            StringBuilder sb = new StringBuilder("StartPendingIntentInKeyGuardShowParam(seedServiceId=");
            sb.append(str);
            sb.append(", pendingIntent=");
            sb.append(pendingIntent);
            sb.append(", overLockscreen=");
            return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", overrideTransition=", ")", sb, this.overLockscreen, this.overrideTransition);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class StartTaskIdInKeyGuardShowParam extends StartInKeyGuardShowParams {
        private final Intent baseIntent;
        public final boolean overLockscreen;
        public final boolean overrideTransition;
        private final String seedServiceId;
        public final int taskId;

        public StartTaskIdInKeyGuardShowParam(String str, int i, Intent intent, boolean z, boolean z2) {
            this.seedServiceId = str;
            this.taskId = i;
            this.baseIntent = intent;
            this.overLockscreen = z;
            this.overrideTransition = z2;
        }

        public final String component1() {
            return this.seedServiceId;
        }

        public final Intent component3() {
            return this.baseIntent;
        }

        public final StartTaskIdInKeyGuardShowParam copy(String str, int i, Intent intent, boolean z, boolean z2) {
            return new StartTaskIdInKeyGuardShowParam(str, i, intent, z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartTaskIdInKeyGuardShowParam)) {
                return false;
            }
            StartTaskIdInKeyGuardShowParam startTaskIdInKeyGuardShowParam = (StartTaskIdInKeyGuardShowParam) obj;
            return Intrinsics.areEqual(this.seedServiceId, startTaskIdInKeyGuardShowParam.seedServiceId) && this.taskId == startTaskIdInKeyGuardShowParam.taskId && Intrinsics.areEqual(this.baseIntent, startTaskIdInKeyGuardShowParam.baseIntent) && this.overLockscreen == startTaskIdInKeyGuardShowParam.overLockscreen && this.overrideTransition == startTaskIdInKeyGuardShowParam.overrideTransition;
        }

        public final Intent getBaseIntent() {
            return this.baseIntent;
        }

        public final boolean getOverLockscreen() {
            return this.overLockscreen;
        }

        public final boolean getOverrideTransition() {
            return this.overrideTransition;
        }

        public final String getSeedServiceId() {
            return this.seedServiceId;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final int hashCode() {
            String str = this.seedServiceId;
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, (str == null ? 0 : str.hashCode()) * 31, 31);
            Intent intent = this.baseIntent;
            return Boolean.hashCode(this.overrideTransition) + ChangeSize$$ExternalSyntheticOutline0.m((iM + (intent != null ? intent.hashCode() : 0)) * 31, 31, this.overLockscreen);
        }

        public String toString() {
            String str = this.seedServiceId;
            Intent intent = this.baseIntent;
            StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(this.taskId, "StartTaskIdInKeyGuardShowParam(seedServiceId=", str, ", taskId=", ", baseIntent=");
            sbM4621m.append(intent);
            sbM4621m.append(", overLockscreen=");
            sbM4621m.append(this.overLockscreen);
            sbM4621m.append(", overrideTransition=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM4621m, this.overrideTransition);
        }
    }
}
