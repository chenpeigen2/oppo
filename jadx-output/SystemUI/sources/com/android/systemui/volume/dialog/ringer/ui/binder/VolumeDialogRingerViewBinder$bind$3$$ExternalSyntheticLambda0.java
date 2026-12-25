package com.android.systemui.volume.dialog.ringer.ui.binder;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.properties.ReadWriteProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogRingerViewBinder$bind$3$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ReadWriteProperty f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ReadWriteProperty readWriteProperty = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        if (((Boolean) obj2).booleanValue()) {
            fFloatValue = 1.0f - fFloatValue;
        }
        readWriteProperty.setValue(null, VolumeDialogRingerViewBinder.$$delegatedProperties[0], Float.valueOf(fFloatValue));
        return Unit.INSTANCE;
    }
}
