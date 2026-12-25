package com.android.systemui.bouncer.ui.viewmodel;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface EntryToken extends Comparable {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static int nextSequenceNumber = 1;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Digit implements EntryToken {
        public final int input;
        public final int sequenceNumber;

        public Digit(int i, int i2) {
            this.input = i;
            this.sequenceNumber = i2;
            if (i < 0 || i >= 10) {
                Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                throw null;
            }
        }

        @Override // com.android.systemui.bouncer.ui.viewmodel.EntryToken
        public /* bridge */ /* synthetic */ int compareTo(EntryToken entryToken) {
            return super.compareTo(entryToken);
        }

        public final Digit copy(int i, int i2) {
            return new Digit(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Digit)) {
                return false;
            }
            Digit digit = (Digit) obj;
            return this.input == digit.input && this.sequenceNumber == digit.sequenceNumber;
        }

        public final int getInput() {
            return this.input;
        }

        @Override // com.android.systemui.bouncer.ui.viewmodel.EntryToken
        public int getSequenceNumber() {
            return this.sequenceNumber;
        }

        public final int hashCode() {
            return Integer.hashCode(this.sequenceNumber) + (Integer.hashCode(this.input) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("Digit(input=", this.input, this.sequenceNumber, ", sequenceNumber=", ")");
        }
    }

    @Override // java.lang.Comparable
    default int compareTo(EntryToken entryToken) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(getSequenceNumber()), Integer.valueOf(entryToken.getSequenceNumber()));
    }

    int getSequenceNumber();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClearAll implements EntryToken {
        public final int sequenceNumber;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ ClearAll() {
            int i = Companion.nextSequenceNumber;
            Companion.nextSequenceNumber = i + 1;
            this(i);
        }

        @Override // com.android.systemui.bouncer.ui.viewmodel.EntryToken
        public /* bridge */ /* synthetic */ int compareTo(EntryToken entryToken) {
            return super.compareTo(entryToken);
        }

        public final ClearAll copy(int i) {
            return new ClearAll(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ClearAll) && this.sequenceNumber == ((ClearAll) obj).sequenceNumber;
        }

        @Override // com.android.systemui.bouncer.ui.viewmodel.EntryToken
        public int getSequenceNumber() {
            return this.sequenceNumber;
        }

        public final int hashCode() {
            return Integer.hashCode(this.sequenceNumber);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.sequenceNumber, "ClearAll(sequenceNumber=", ")");
        }

        public ClearAll(int i) {
            this.sequenceNumber = i;
        }
    }
}
