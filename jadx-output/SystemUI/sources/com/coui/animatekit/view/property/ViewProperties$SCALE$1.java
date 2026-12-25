package com.coui.animatekit.view.property;

import android.view.View;
import com.coui.animatekit.core.property.ComboProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ViewProperties$SCALE$1 extends ComboProperties {
    @Override // com.coui.animatekit.core.property.ComboProperties
    public final float getMinChange$1() {
        return 3.2552084E-4f;
    }

    @Override // com.coui.animatekit.core.property.ComboProperties
    public void setValues(View view, float[] fArr) {
        view.setScaleX(fArr[0]);
        view.setScaleY(fArr[1]);
    }
}
