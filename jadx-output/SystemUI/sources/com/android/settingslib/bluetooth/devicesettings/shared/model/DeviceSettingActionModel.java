package com.android.settingslib.bluetooth.devicesettings.shared.model;

import android.app.PendingIntent;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface DeviceSettingActionModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IntentAction implements DeviceSettingActionModel {
        private final Intent intent;

        public IntentAction(Intent intent) {
            this.intent = intent;
        }

        public final Intent component1() {
            return this.intent;
        }

        public final IntentAction copy(Intent intent) {
            return new IntentAction(intent);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IntentAction) && Intrinsics.areEqual(this.intent, ((IntentAction) obj).intent);
        }

        public final Intent getIntent() {
            return this.intent;
        }

        public final int hashCode() {
            return this.intent.hashCode();
        }

        public String toString() {
            return "IntentAction(intent=" + this.intent + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PendingIntentAction implements DeviceSettingActionModel {
        private final PendingIntent pendingIntent;

        public PendingIntentAction(PendingIntent pendingIntent) {
            this.pendingIntent = pendingIntent;
        }

        public final PendingIntent component1() {
            return this.pendingIntent;
        }

        public final PendingIntentAction copy(PendingIntent pendingIntent) {
            return new PendingIntentAction(pendingIntent);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PendingIntentAction) && Intrinsics.areEqual(this.pendingIntent, ((PendingIntentAction) obj).pendingIntent);
        }

        public final PendingIntent getPendingIntent() {
            return this.pendingIntent;
        }

        public final int hashCode() {
            return this.pendingIntent.hashCode();
        }

        public String toString() {
            return "PendingIntentAction(pendingIntent=" + this.pendingIntent + ")";
        }
    }
}
