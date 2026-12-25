package androidx.compose.ui.semantics;

import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class Role {
    public static final Companion Companion = new Companion();
    public int value;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Companion {
        /* renamed from: getButton-o7Vup1c, reason: not valid java name */
        public final int m4074getButtono7Vup1c() {
            return 0;
        }

        /* renamed from: getCarousel-o7Vup1c, reason: not valid java name */
        public final int m4075getCarouselo7Vup1c() {
            return 8;
        }

        /* renamed from: getCheckbox-o7Vup1c, reason: not valid java name */
        public final int m4076getCheckboxo7Vup1c() {
            return 1;
        }

        /* renamed from: getDropdownList-o7Vup1c, reason: not valid java name */
        public final int m4077getDropdownListo7Vup1c() {
            return 6;
        }

        /* renamed from: getImage-o7Vup1c, reason: not valid java name */
        public final int m4078getImageo7Vup1c() {
            return 5;
        }

        /* renamed from: getRadioButton-o7Vup1c, reason: not valid java name */
        public final int m4079getRadioButtono7Vup1c() {
            return 3;
        }

        /* renamed from: getSwitch-o7Vup1c, reason: not valid java name */
        public final int m4080getSwitcho7Vup1c() {
            return 2;
        }

        /* renamed from: getTab-o7Vup1c, reason: not valid java name */
        public final int m4081getTabo7Vup1c() {
            return 4;
        }

        /* renamed from: getValuePicker-o7Vup1c, reason: not valid java name */
        public final int m4082getValuePickero7Vup1c() {
            return 7;
        }
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Role m4072boximpl(int i) {
        Role role = new Role();
        role.value = i;
        VarHandle.storeStoreFence();
        return role;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m4073toStringimpl(int i) {
        return i == 0 ? "Button" : i == 1 ? "Checkbox" : i == 2 ? "Switch" : i == 3 ? "RadioButton" : i == 4 ? "Tab" : i == 5 ? "Image" : i == 6 ? "DropdownList" : i == 7 ? "Picker" : i == 8 ? "Carousel" : "Unknown";
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Role) && this.value == ((Role) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public String toString() {
        return m4073toStringimpl(this.value);
    }
}
