package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SingleLineViewModel {
    private CharSequence contentText;
    private SingleLineViewPayload payload;
    private CharSequence summarization;
    private CharSequence titleText;

    public SingleLineViewModel(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, SingleLineViewPayload singleLineViewPayload) {
        this.titleText = charSequence;
        this.contentText = charSequence2;
        this.summarization = charSequence3;
        this.payload = singleLineViewPayload;
    }

    public final CharSequence component1() {
        return this.titleText;
    }

    public final CharSequence component2() {
        return this.contentText;
    }

    public final CharSequence component3() {
        return this.summarization;
    }

    public final SingleLineViewPayload component4() {
        return this.payload;
    }

    public final SingleLineViewModel copy(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, SingleLineViewPayload singleLineViewPayload) {
        return new SingleLineViewModel(charSequence, charSequence2, charSequence3, singleLineViewPayload);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleLineViewModel)) {
            return false;
        }
        SingleLineViewModel singleLineViewModel = (SingleLineViewModel) obj;
        return Intrinsics.areEqual(this.titleText, singleLineViewModel.titleText) && Intrinsics.areEqual(this.contentText, singleLineViewModel.contentText) && Intrinsics.areEqual(this.summarization, singleLineViewModel.summarization) && Intrinsics.areEqual(this.payload, singleLineViewModel.payload);
    }

    public final CharSequence getContentText() {
        return this.contentText;
    }

    public final SingleLineViewPayload getPayload() {
        return this.payload;
    }

    public final CharSequence getSummarization() {
        return this.summarization;
    }

    public final CharSequence getTitleText() {
        return this.titleText;
    }

    public final int hashCode() {
        CharSequence charSequence = this.titleText;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.contentText;
        int iHashCode2 = (iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.summarization;
        return this.payload.hashCode() + ((iHashCode2 + (charSequence3 != null ? charSequence3.hashCode() : 0)) * 31);
    }

    public final void setContentText(CharSequence charSequence) {
        this.contentText = charSequence;
    }

    public final void setPayload(SingleLineViewPayload singleLineViewPayload) {
        this.payload = singleLineViewPayload;
    }

    public final void setSummarization(CharSequence charSequence) {
        this.summarization = charSequence;
    }

    public final void setTitleText(CharSequence charSequence) {
        this.titleText = charSequence;
    }

    public String toString() {
        CharSequence charSequence = this.titleText;
        CharSequence charSequence2 = this.contentText;
        CharSequence charSequence3 = this.summarization;
        return "SingleLineViewModel(titleText=" + ((Object) charSequence) + ", contentText=" + ((Object) charSequence2) + ", summarization=" + ((Object) charSequence3) + ", payload=" + this.payload + ")";
    }
}
