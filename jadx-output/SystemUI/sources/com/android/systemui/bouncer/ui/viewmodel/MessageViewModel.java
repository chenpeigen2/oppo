package com.android.systemui.bouncer.ui.viewmodel;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MessageViewModel {
    public final boolean isUpdateAnimated;
    private final String secondaryText;
    private final String text;

    public MessageViewModel(String str, String str2, boolean z) {
        this.text = str;
        this.secondaryText = str2;
        this.isUpdateAnimated = z;
    }

    public final String component1() {
        return this.text;
    }

    public final String component2() {
        return this.secondaryText;
    }

    public final MessageViewModel copy(String str, String str2, boolean z) {
        return new MessageViewModel(str, str2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageViewModel)) {
            return false;
        }
        MessageViewModel messageViewModel = (MessageViewModel) obj;
        return Intrinsics.areEqual(this.text, messageViewModel.text) && Intrinsics.areEqual(this.secondaryText, messageViewModel.secondaryText) && this.isUpdateAnimated == messageViewModel.isUpdateAnimated;
    }

    public final String getSecondaryText() {
        return this.secondaryText;
    }

    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.secondaryText;
        return Boolean.hashCode(this.isUpdateAnimated) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public String toString() {
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", ExifInterface$$ExternalSyntheticOutline1.m("MessageViewModel(text=", this.text, ", secondaryText=", this.secondaryText, ", isUpdateAnimated="), this.isUpdateAnimated);
    }
}
