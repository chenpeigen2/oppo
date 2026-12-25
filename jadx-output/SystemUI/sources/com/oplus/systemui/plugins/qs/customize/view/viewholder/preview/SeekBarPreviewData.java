package com.oplus.systemui.plugins.qs.customize.view.viewholder.preview;

import android.graphics.drawable.Drawable;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SeekBarPreviewData implements BasePreviewData {
    private final Drawable drawable;
    private final CharSequence label;
    private final CharSequence secondaryLabel;
    private final CharSequence spec;

    public SeekBarPreviewData(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.drawable = drawable;
        this.label = charSequence;
        this.spec = charSequence2;
        this.secondaryLabel = charSequence3;
    }

    public final Drawable component1() {
        return this.drawable;
    }

    public final CharSequence component2() {
        return this.label;
    }

    public final CharSequence component3() {
        return this.spec;
    }

    public final CharSequence component4() {
        return this.secondaryLabel;
    }

    public final SeekBarPreviewData copy(Drawable drawable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        return new SeekBarPreviewData(drawable, charSequence, charSequence2, charSequence3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeekBarPreviewData)) {
            return false;
        }
        SeekBarPreviewData seekBarPreviewData = (SeekBarPreviewData) obj;
        return Intrinsics.areEqual(this.drawable, seekBarPreviewData.drawable) && Intrinsics.areEqual(this.label, seekBarPreviewData.label) && Intrinsics.areEqual(this.spec, seekBarPreviewData.spec) && Intrinsics.areEqual(this.secondaryLabel, seekBarPreviewData.secondaryLabel);
    }

    public final Drawable getDrawable() {
        return this.drawable;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewData
    public CharSequence getLabel() {
        return this.label;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewData
    public CharSequence getSecondaryLabel() {
        return this.secondaryLabel;
    }

    @Override // com.oplus.systemui.plugins.qs.customize.view.viewholder.preview.BasePreviewData
    public CharSequence getSpec() {
        return this.spec;
    }

    public final int hashCode() {
        Drawable drawable = this.drawable;
        return this.secondaryLabel.hashCode() + KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.spec, KeyGestureConfirmInfo$$ExternalSyntheticOutline0.m(this.label, (drawable == null ? 0 : drawable.hashCode()) * 31, 31), 31);
    }

    public String toString() {
        return "SeekBarPreviewData(drawable=" + this.drawable + ", label=" + ((Object) this.label) + ", spec=" + ((Object) this.spec) + ", secondaryLabel=" + ((Object) this.secondaryLabel) + ")";
    }
}
