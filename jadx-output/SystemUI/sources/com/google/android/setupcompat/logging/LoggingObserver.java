package com.google.android.setupcompat.logging;

import android.view.View;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface LoggingObserver {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ButtonType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ButtonType[] $VALUES;
        public static final ButtonType PRIMARY;
        public static final ButtonType SECONDARY;
        public static final ButtonType TERTIARY;

        static {
            ButtonType buttonType = new ButtonType("UNKNOWN", 0);
            ButtonType buttonType2 = new ButtonType("PRIMARY", 1);
            PRIMARY = buttonType2;
            ButtonType buttonType3 = new ButtonType("SECONDARY", 2);
            SECONDARY = buttonType3;
            ButtonType buttonType4 = new ButtonType("TERTIARY", 3);
            TERTIARY = buttonType4;
            ButtonType[] buttonTypeArr = {buttonType, buttonType2, buttonType3, buttonType4};
            $VALUES = buttonTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(buttonTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ButtonType valueOf(String str) {
            return (ButtonType) Enum.valueOf(ButtonType.class, str);
        }

        public static ButtonType[] values() {
            return (ButtonType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class SetupCompatUiEvent {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ButtonInflatedEvent extends SetupCompatUiEvent {
            private final ButtonType buttonType;
            private final View view;

            public ButtonInflatedEvent(View view, ButtonType buttonType) {
                this.view = view;
                this.buttonType = buttonType;
            }

            public final View component1() {
                return this.view;
            }

            public final ButtonType component2() {
                return this.buttonType;
            }

            public final ButtonInflatedEvent copy(View view, ButtonType buttonType) {
                return new ButtonInflatedEvent(view, buttonType);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ButtonInflatedEvent)) {
                    return false;
                }
                ButtonInflatedEvent buttonInflatedEvent = (ButtonInflatedEvent) obj;
                return Intrinsics.areEqual(this.view, buttonInflatedEvent.view) && this.buttonType == buttonInflatedEvent.buttonType;
            }

            public final ButtonType getButtonType() {
                return this.buttonType;
            }

            public final View getView() {
                return this.view;
            }

            public final int hashCode() {
                return this.buttonType.hashCode() + (this.view.hashCode() * 31);
            }

            public String toString() {
                return "ButtonInflatedEvent(view=" + this.view + ", buttonType=" + this.buttonType + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class LayoutInflatedEvent extends SetupCompatUiEvent {
            private final View view;

            public LayoutInflatedEvent(View view) {
                this.view = view;
            }

            public final View component1() {
                return this.view;
            }

            public final LayoutInflatedEvent copy(View view) {
                return new LayoutInflatedEvent(view);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LayoutInflatedEvent) && Intrinsics.areEqual(this.view, ((LayoutInflatedEvent) obj).view);
            }

            public final View getView() {
                return this.view;
            }

            public final int hashCode() {
                return this.view.hashCode();
            }

            public String toString() {
                return "LayoutInflatedEvent(view=" + this.view + ")";
            }
        }
    }

    void log();
}
