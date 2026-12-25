package com.oplus.systemui.keyguard.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class GeneralFontVariationTextView extends AppCompatTextView {
    public boolean mUnSupportFontChanges;

    public /* synthetic */ GeneralFontVariationTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? -1 : i);
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.mUnSupportFontChanges) {
            return;
        }
        setTypeface(Typeface.DEFAULT);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setUnSupportFontChanges(boolean r1) {
        /*
            r0 = this;
            if (r1 == 0) goto Ld
            com.oplusos.systemui.common.util.BrandUtils r1 = com.oplusos.systemui.common.util.BrandUtils.INSTANCE
            r1.getClass()
            boolean r1 = com.oplusos.systemui.common.util.BrandUtils.isOneplus
            if (r1 == 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            r0.mUnSupportFontChanges = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.view.GeneralFontVariationTextView.setUnSupportFontChanges(boolean):void");
    }

    public GeneralFontVariationTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public GeneralFontVariationTextView(Context context) {
        this(context, null, 0, 6, null);
    }

    public GeneralFontVariationTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
