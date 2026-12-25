package com.oplus.deviceplugin.sdk.ui.view.drawable;

import com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertCard;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class g {
    public static final g a;
    public static final g b;
    public static final /* synthetic */ g[] c;

    static {
        g gVar = new g(FlashlightLiveAlertCard.SHAPE_CIRCLE, 0);
        a = gVar;
        g gVar2 = new g("CAPSULE", 1);
        b = gVar2;
        g[] gVarArr = {gVar, gVar2};
        c = gVarArr;
        EnumEntriesKt.enumEntries(gVarArr);
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) c.clone();
    }
}
