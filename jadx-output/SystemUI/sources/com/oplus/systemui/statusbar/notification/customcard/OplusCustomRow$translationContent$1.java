package com.oplus.systemui.statusbar.notification.customcard;

import android.util.FloatProperty;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusCustomRow$translationContent$1 extends FloatProperty {
    @Override // android.util.Property
    public final Float get(Object obj) {
        return Float.valueOf(((OplusCustomRow) ((View) obj)).getTranslation());
    }

    @Override // android.util.FloatProperty
    public final void setValue(Object obj, float f) {
        ((OplusCustomRow) ((View) obj)).setTranslation(f);
    }
}
