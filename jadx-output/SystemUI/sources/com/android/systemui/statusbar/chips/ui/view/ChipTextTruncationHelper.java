package com.android.systemui.statusbar.chips.ui.view;

import android.view.View;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.controls.management.StructureAdapter$StructureHolder$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChipTextTruncationHelper {
    public SysuiMeasureSpec maximumWidthMeasureSpec;
    private final SysuiMeasureSpec unlimitedWidthMeasureSpec = new SysuiMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0));
    private final View view;
    public SysuiMeasureSpec widthMeasureSpec;

    public ChipTextTruncationHelper(View view) {
        this.view = view;
        setMaxWidth(StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.ongoing_activity_chip_max_text_width, view));
    }

    private final void setMaxWidth(int i) {
        this.maximumWidthMeasureSpec = new SysuiMeasureSpec(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE));
    }

    public final SysuiMeasureSpec getUnlimitedWidthMeasureSpec() {
        return this.unlimitedWidthMeasureSpec;
    }

    public final SysuiMeasureSpec getWidthMeasureSpec() {
        SysuiMeasureSpec sysuiMeasureSpec = this.widthMeasureSpec;
        if (sysuiMeasureSpec != null) {
            return sysuiMeasureSpec;
        }
        return null;
    }

    public final void onConfigurationChanged() {
        setMaxWidth(StructureAdapter$StructureHolder$$ExternalSyntheticOutline0.m(R.dimen.ongoing_activity_chip_max_text_width, this.view));
    }

    public final void setWidthMeasureSpec(SysuiMeasureSpec sysuiMeasureSpec) {
        this.widthMeasureSpec = sysuiMeasureSpec;
    }

    public final boolean shouldShowText(int i, SysuiMeasureSpec sysuiMeasureSpec) {
        SysuiMeasureSpec sysuiMeasureSpec2 = this.maximumWidthMeasureSpec;
        if (sysuiMeasureSpec2 == null) {
            sysuiMeasureSpec2 = null;
        }
        int iResolveSize = TextView.resolveSize(i, sysuiMeasureSpec2.getSpecInt());
        int iResolveSize2 = TextView.resolveSize(i, sysuiMeasureSpec.getSpecInt());
        if (iResolveSize2 < iResolveSize) {
            setWidthMeasureSpec(sysuiMeasureSpec);
            iResolveSize = iResolveSize2;
        } else {
            SysuiMeasureSpec sysuiMeasureSpec3 = this.maximumWidthMeasureSpec;
            setWidthMeasureSpec(sysuiMeasureSpec3 != null ? sysuiMeasureSpec3 : null);
        }
        return i <= iResolveSize;
    }
}
