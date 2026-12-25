package com.android.systemui.media.remedia.ui.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaGutsButtonViewModel {
    private final Function0 onClick;
    private final String text;

    public MediaGutsButtonViewModel(String str, Function0 function0) {
        this.text = str;
        this.onClick = function0;
    }

    public final String component1() {
        return this.text;
    }

    public final Function0 component2() {
        return this.onClick;
    }

    public final MediaGutsButtonViewModel copy(String str, Function0 function0) {
        return new MediaGutsButtonViewModel(str, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaGutsButtonViewModel)) {
            return false;
        }
        MediaGutsButtonViewModel mediaGutsButtonViewModel = (MediaGutsButtonViewModel) obj;
        return Intrinsics.areEqual(this.text, mediaGutsButtonViewModel.text) && Intrinsics.areEqual(this.onClick, mediaGutsButtonViewModel.onClick);
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        return this.onClick.hashCode() + (this.text.hashCode() * 31);
    }

    public String toString() {
        return "MediaGutsButtonViewModel(text=" + this.text + ", onClick=" + this.onClick + ")";
    }
}
