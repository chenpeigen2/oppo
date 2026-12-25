package com.android.systemui.communal.data.repository;

import androidx.compose.foundation.text.selection.MultiSelectionLayout$$ExternalSyntheticOutline0;
import java.time.Instant;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface SetupState {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String COMPLETED = "COMPLETED";
        private static final String DISMISSED = "DISMISSED";
        private static final String SNOOZED_PREFIX = "SNOOZED:";

        public final SetupState deserialize(String str) {
            if (!StringsKt__StringsJVMKt.startsWith(str, SNOOZED_PREFIX, false)) {
                return Intrinsics.areEqual(str, COMPLETED) ? Completed.INSTANCE : Intrinsics.areEqual(str, DISMISSED) ? Dismissed.INSTANCE : NotStarted.INSTANCE;
            }
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(StringsKt__StringsKt.removePrefix(str, (CharSequence) SNOOZED_PREFIX));
            return new Snoozed(Instant.ofEpochMilli(longOrNull != null ? longOrNull.longValue() : 0L));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Completed implements SetupState {
        public static final Completed INSTANCE = new Completed();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Completed);
        }

        public final int hashCode() {
            return -144090320;
        }

        @Override // com.android.systemui.communal.data.repository.SetupState
        public /* bridge */ /* synthetic */ String toStorageValue() {
            return super.toStorageValue();
        }

        public String toString() {
            return "Completed";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dismissed implements SetupState {
        public static final Dismissed INSTANCE = new Dismissed();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Dismissed);
        }

        public final int hashCode() {
            return 1418307982;
        }

        @Override // com.android.systemui.communal.data.repository.SetupState
        public /* bridge */ /* synthetic */ String toStorageValue() {
            return super.toStorageValue();
        }

        public String toString() {
            return "Dismissed";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class NotStarted implements SetupState {
        public static final NotStarted INSTANCE = new NotStarted();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof NotStarted);
        }

        public final int hashCode() {
            return 1533747689;
        }

        @Override // com.android.systemui.communal.data.repository.SetupState
        public /* bridge */ /* synthetic */ String toStorageValue() {
            return super.toStorageValue();
        }

        public String toString() {
            return "NotStarted";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Snoozed implements SetupState {
        private final Instant expirationTime;

        public Snoozed(Instant instant) {
            this.expirationTime = instant;
        }

        public final Instant component1() {
            return this.expirationTime;
        }

        public final Snoozed copy(Instant instant) {
            return new Snoozed(instant);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Snoozed) && Intrinsics.areEqual(this.expirationTime, ((Snoozed) obj).expirationTime);
        }

        public final Instant getExpirationTime() {
            return this.expirationTime;
        }

        public final int hashCode() {
            return this.expirationTime.hashCode();
        }

        @Override // com.android.systemui.communal.data.repository.SetupState
        public /* bridge */ /* synthetic */ String toStorageValue() {
            return super.toStorageValue();
        }

        public String toString() {
            return "Snoozed(expirationTime=" + this.expirationTime + ")";
        }
    }

    default String toStorageValue() {
        if (this instanceof NotStarted) {
            return null;
        }
        if (this instanceof Snoozed) {
            return MultiSelectionLayout$$ExternalSyntheticOutline0.m(((Snoozed) this).getExpirationTime().toEpochMilli(), "SNOOZED:");
        }
        if (this instanceof Completed) {
            return "COMPLETED";
        }
        if (this instanceof Dismissed) {
            return "DISMISSED";
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
