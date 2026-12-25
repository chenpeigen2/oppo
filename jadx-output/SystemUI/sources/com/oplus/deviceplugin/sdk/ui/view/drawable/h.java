package com.oplus.deviceplugin.sdk.ui.view.drawable;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class h {
    public static final h a;
    public static final h b;
    public static final h c;
    public static final /* synthetic */ h[] d;

    static {
        h hVar = new h("GENERAL", 0);
        a = hVar;
        h hVar2 = new h("USABLE", 1);
        b = hVar2;
        h hVar3 = new h("CLASSIC", 2);
        c = hVar3;
        h[] hVarArr = {hVar, hVar2, hVar3};
        d = hVarArr;
        EnumEntriesKt.enumEntries(hVarArr);
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) d.clone();
    }
}
