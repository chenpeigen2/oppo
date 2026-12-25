package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrimShape;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NotificationScrollViewModel$$ExternalSyntheticLambda4 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShadeScrimShape shadeScrimShape = (ShadeScrimShape) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (shadeScrimShape != null) {
            return shadeScrimShape.copy(shadeScrimShape.getBounds().minus(iIntValue, 0), shadeScrimShape.topRadius, shadeScrimShape.bottomRadius);
        }
        return null;
    }
}
