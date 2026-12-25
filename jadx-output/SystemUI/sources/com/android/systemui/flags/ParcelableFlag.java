package com.android.systemui.flags;

import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ParcelableFlag extends Flag, Parcelable {
    Object getDefault();

    @Override // com.android.systemui.flags.Flag
    /* synthetic */ String getName();

    @Override // com.android.systemui.flags.Flag
    /* synthetic */ String getNamespace();

    boolean getOverridden();

    @Override // com.android.systemui.flags.Flag
    /* synthetic */ boolean getTeamfood();
}
