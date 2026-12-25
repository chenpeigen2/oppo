package com.android.systemui.bouncer.ui.composable;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PinAccessibilityEvent {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CharacterDeleted implements PinAccessibilityEvent {
        public final int pinLengthBeforeChange;

        public CharacterDeleted(int i) {
            this.pinLengthBeforeChange = i;
        }

        public final CharacterDeleted copy(int i) {
            return new CharacterDeleted(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof CharacterDeleted) && this.pinLengthBeforeChange == ((CharacterDeleted) obj).pinLengthBeforeChange;
        }

        @Override // com.android.systemui.bouncer.ui.composable.PinAccessibilityEvent
        public int getPinLengthBeforeChange() {
            return this.pinLengthBeforeChange;
        }

        public final int hashCode() {
            return Integer.hashCode(this.pinLengthBeforeChange);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.pinLengthBeforeChange, "CharacterDeleted(pinLengthBeforeChange=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DigitAdded implements PinAccessibilityEvent {
        public final int digitAdded;
        public final int pinLengthBeforeChange;

        public DigitAdded(int i, int i2) {
            this.pinLengthBeforeChange = i;
            this.digitAdded = i2;
        }

        public final DigitAdded copy(int i, int i2) {
            return new DigitAdded(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DigitAdded)) {
                return false;
            }
            DigitAdded digitAdded = (DigitAdded) obj;
            return this.pinLengthBeforeChange == digitAdded.pinLengthBeforeChange && this.digitAdded == digitAdded.digitAdded;
        }

        public final int getDigitAdded() {
            return this.digitAdded;
        }

        @Override // com.android.systemui.bouncer.ui.composable.PinAccessibilityEvent
        public int getPinLengthBeforeChange() {
            return this.pinLengthBeforeChange;
        }

        public final int hashCode() {
            return Integer.hashCode(this.digitAdded) + (Integer.hashCode(this.pinLengthBeforeChange) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("DigitAdded(pinLengthBeforeChange=", this.pinLengthBeforeChange, this.digitAdded, ", digitAdded=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TextCleared implements PinAccessibilityEvent {
        public final int pinLengthBeforeChange;

        public TextCleared(int i) {
            this.pinLengthBeforeChange = i;
        }

        public final TextCleared copy(int i) {
            return new TextCleared(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TextCleared) && this.pinLengthBeforeChange == ((TextCleared) obj).pinLengthBeforeChange;
        }

        @Override // com.android.systemui.bouncer.ui.composable.PinAccessibilityEvent
        public int getPinLengthBeforeChange() {
            return this.pinLengthBeforeChange;
        }

        public final int hashCode() {
            return Integer.hashCode(this.pinLengthBeforeChange);
        }

        public String toString() {
            return ActionsConstraints$$ExternalSyntheticOutline0.m(this.pinLengthBeforeChange, "TextCleared(pinLengthBeforeChange=", ")");
        }
    }

    int getPinLengthBeforeChange();
}
