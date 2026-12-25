package com.android.systemui.screenshot.ui.viewmodel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PreviewAction {
    private final CharSequence contentDescription;
    private final Function0 onClick;

    public PreviewAction(CharSequence charSequence, Function0 function0) {
        this.contentDescription = charSequence;
        this.onClick = function0;
    }

    public final CharSequence component1() {
        return this.contentDescription;
    }

    public final Function0 component2() {
        return this.onClick;
    }

    public final PreviewAction copy(CharSequence charSequence, Function0 function0) {
        return new PreviewAction(charSequence, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreviewAction)) {
            return false;
        }
        PreviewAction previewAction = (PreviewAction) obj;
        return Intrinsics.areEqual(this.contentDescription, previewAction.contentDescription) && Intrinsics.areEqual(this.onClick, previewAction.onClick);
    }

    public final CharSequence getContentDescription() {
        return this.contentDescription;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        return this.onClick.hashCode() + (this.contentDescription.hashCode() * 31);
    }

    public String toString() {
        CharSequence charSequence = this.contentDescription;
        return "PreviewAction(contentDescription=" + ((Object) charSequence) + ", onClick=" + this.onClick + ")";
    }
}
