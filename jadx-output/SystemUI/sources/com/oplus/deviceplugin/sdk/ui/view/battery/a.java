package com.oplus.deviceplugin.sdk.ui.view.battery;

import com.oplus.flexibletask.utils.FlexibleUtils;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class a {
    public static final a a;
    public static final a b;
    public static final a c;
    public static final a d;
    public static final a e;
    public static final /* synthetic */ a[] f;

    static {
        a aVar = new a("LEFT", 0);
        a = aVar;
        a aVar2 = new a("RIGHT", 1);
        b = aVar2;
        a aVar3 = new a("CHARGING", 2);
        c = aVar3;
        a aVar4 = new a("LOW", 3);
        d = aVar4;
        a aVar5 = new a(FlexibleUtils.DEFAULT_TAG, 4);
        e = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        f = aVarArr;
        EnumEntriesKt.enumEntries(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f.clone();
    }
}
