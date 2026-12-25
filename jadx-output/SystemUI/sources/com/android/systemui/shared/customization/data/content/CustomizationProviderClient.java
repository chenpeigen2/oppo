package com.android.systemui.shared.customization.data.content;

import android.content.Intent;
import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CustomizationProviderClient {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Affordance {
        private final Intent configureIntent;
        private final Intent enablementActionIntent;
        private final String enablementActionText;
        private final String enablementExplanation;
        public final int iconResourceId;
        private final String id;
        public final boolean isEnabled;
        private final String name;

        public Affordance(String str, String str2, int i, boolean z, String str3, String str4, Intent intent, Intent intent2) {
            this.id = str;
            this.name = str2;
            this.iconResourceId = i;
            this.isEnabled = z;
            this.enablementExplanation = str3;
            this.enablementActionText = str4;
            this.enablementActionIntent = intent;
            this.configureIntent = intent2;
        }

        public final String component1() {
            return this.id;
        }

        public final String component2() {
            return this.name;
        }

        public final String component5() {
            return this.enablementExplanation;
        }

        public final String component6() {
            return this.enablementActionText;
        }

        public final Intent component7() {
            return this.enablementActionIntent;
        }

        public final Intent component8() {
            return this.configureIntent;
        }

        public final Affordance copy(String str, String str2, int i, boolean z, String str3, String str4, Intent intent, Intent intent2) {
            return new Affordance(str, str2, i, z, str3, str4, intent, intent2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Affordance)) {
                return false;
            }
            Affordance affordance = (Affordance) obj;
            return Intrinsics.areEqual(this.id, affordance.id) && Intrinsics.areEqual(this.name, affordance.name) && this.iconResourceId == affordance.iconResourceId && this.isEnabled == affordance.isEnabled && Intrinsics.areEqual(this.enablementExplanation, affordance.enablementExplanation) && Intrinsics.areEqual(this.enablementActionText, affordance.enablementActionText) && Intrinsics.areEqual(this.enablementActionIntent, affordance.enablementActionIntent) && Intrinsics.areEqual(this.configureIntent, affordance.configureIntent);
        }

        public final Intent getConfigureIntent() {
            return this.configureIntent;
        }

        public final Intent getEnablementActionIntent() {
            return this.enablementActionIntent;
        }

        public final String getEnablementActionText() {
            return this.enablementActionText;
        }

        public final String getEnablementExplanation() {
            return this.enablementExplanation;
        }

        public final int getIconResourceId() {
            return this.iconResourceId;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m(this.iconResourceId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, 31, this.name), 31), 31, this.isEnabled);
            String str = this.enablementExplanation;
            int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.enablementActionText;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            Intent intent = this.enablementActionIntent;
            int iHashCode3 = (iHashCode2 + (intent == null ? 0 : intent.hashCode())) * 31;
            Intent intent2 = this.configureIntent;
            return iHashCode3 + (intent2 != null ? intent2.hashCode() : 0);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.name;
            String str3 = this.enablementExplanation;
            String str4 = this.enablementActionText;
            Intent intent = this.enablementActionIntent;
            Intent intent2 = this.configureIntent;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("Affordance(id=", str, ", name=", str2, ", iconResourceId=");
            ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(this.iconResourceId, ", isEnabled=", ", enablementExplanation=", sbM, this.isEnabled);
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str3, ", enablementActionText=", str4, ", enablementActionIntent=");
            sbM.append(intent);
            sbM.append(", configureIntent=");
            sbM.append(intent2);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Flag {
        private final String name;
        public final boolean value;

        public Flag(String str, boolean z) {
            this.name = str;
            this.value = z;
        }

        public final String component1() {
            return this.name;
        }

        public final Flag copy(String str, boolean z) {
            return new Flag(str, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Flag)) {
                return false;
            }
            Flag flag = (Flag) obj;
            return Intrinsics.areEqual(this.name, flag.name) && this.value == flag.value;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getValue() {
            return this.value;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.value) + (this.name.hashCode() * 31);
        }

        public String toString() {
            return "Flag(name=" + this.name + ", value=" + this.value + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Selection {
        private final String affordanceId;
        private final String affordanceName;
        private final String slotId;

        public Selection(String str, String str2, String str3) {
            this.slotId = str;
            this.affordanceId = str2;
            this.affordanceName = str3;
        }

        public final String component1() {
            return this.slotId;
        }

        public final String component2() {
            return this.affordanceId;
        }

        public final String component3() {
            return this.affordanceName;
        }

        public final Selection copy(String str, String str2, String str3) {
            return new Selection(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Selection)) {
                return false;
            }
            Selection selection = (Selection) obj;
            return Intrinsics.areEqual(this.slotId, selection.slotId) && Intrinsics.areEqual(this.affordanceId, selection.affordanceId) && Intrinsics.areEqual(this.affordanceName, selection.affordanceName);
        }

        public final String getAffordanceId() {
            return this.affordanceId;
        }

        public final String getAffordanceName() {
            return this.affordanceName;
        }

        public final String getSlotId() {
            return this.slotId;
        }

        public final int hashCode() {
            return this.affordanceName.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.slotId.hashCode() * 31, 31, this.affordanceId);
        }

        public String toString() {
            String str = this.slotId;
            String str2 = this.affordanceId;
            return DebugInfo$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("Selection(slotId=", str, ", affordanceId=", str2, ", affordanceName="), this.affordanceName, ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Slot {
        public final int capacity;
        private final String id;

        public Slot(String str, int i) {
            this.id = str;
            this.capacity = i;
        }

        public final String component1() {
            return this.id;
        }

        public final Slot copy(String str, int i) {
            return new Slot(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Slot)) {
                return false;
            }
            Slot slot = (Slot) obj;
            return Intrinsics.areEqual(this.id, slot.id) && this.capacity == slot.capacity;
        }

        public final int getCapacity() {
            return this.capacity;
        }

        public final String getId() {
            return this.id;
        }

        public final int hashCode() {
            return Integer.hashCode(this.capacity) + (this.id.hashCode() * 31);
        }

        public String toString() {
            return ConstraintSet$$ExternalSyntheticOutline0.m(this.capacity, "Slot(id=", this.id, ", capacity=", ")");
        }
    }

    Object deleteAllSelections(String str, Continuation continuation);

    Object deleteSelection(String str, String str2, Continuation continuation);

    Object getAffordanceIcon(int i, int i2, Continuation continuation);

    Object insertSelection(String str, String str2, Continuation continuation);

    Flow observeAffordances();

    Flow observeFlags();

    Flow observeSelections();

    Flow observeSlots();

    Object queryAffordances(Continuation continuation);

    Object queryFlags(Continuation continuation);

    Object queryRuntimeValues(Continuation continuation);

    Object querySelections(Continuation continuation);

    Object querySlots(Continuation continuation);
}
