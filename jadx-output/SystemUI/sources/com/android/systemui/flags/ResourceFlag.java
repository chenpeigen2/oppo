package com.android.systemui.flags;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ResourceFlag extends Flag {
    @Override // com.android.systemui.flags.Flag
    /* synthetic */ String getName();

    @Override // com.android.systemui.flags.Flag
    /* synthetic */ String getNamespace();

    int getResourceId();

    @Override // com.android.systemui.flags.Flag
    /* synthetic */ boolean getTeamfood();
}
