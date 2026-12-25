package com.android.systemui.accessibility.keygesture.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DialogContentSection {
    private final CharSequence heading;
    private final CharSequence message;

    public DialogContentSection(CharSequence charSequence, CharSequence charSequence2) {
        this.heading = charSequence;
        this.message = charSequence2;
    }

    public final CharSequence component1() {
        return this.heading;
    }

    public final CharSequence component2() {
        return this.message;
    }

    public final DialogContentSection copy(CharSequence charSequence, CharSequence charSequence2) {
        return new DialogContentSection(charSequence, charSequence2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DialogContentSection)) {
            return false;
        }
        DialogContentSection dialogContentSection = (DialogContentSection) obj;
        return Intrinsics.areEqual(this.heading, dialogContentSection.heading) && Intrinsics.areEqual(this.message, dialogContentSection.message);
    }

    public final CharSequence getHeading() {
        return this.heading;
    }

    public final CharSequence getMessage() {
        return this.message;
    }

    public final int hashCode() {
        CharSequence charSequence = this.heading;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.message;
        return iHashCode + (charSequence2 != null ? charSequence2.hashCode() : 0);
    }

    public String toString() {
        return "DialogContentSection(heading=" + ((Object) this.heading) + ", message=" + ((Object) this.message) + ")";
    }
}
