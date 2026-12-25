package com.coui.animatekit.view.property;

import android.view.View;
import com.coui.animatekit.core.property.SingleProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ViewProperties$TRANSLATION_Z$1 extends SingleProperty {
    @Override // com.coui.animatekit.core.property.SingleProperty
    public float getMinChange() {
        return 0.5f;
    }

    @Override // com.coui.animatekit.core.property.SingleProperty
    public void setValue(View view, float f) {
        view.setTranslationZ(f);
    }

    @Override // com.coui.animatekit.core.property.SingleProperty
    public float getValue(View view) {
        return view.getTranslationZ();
    }
}
