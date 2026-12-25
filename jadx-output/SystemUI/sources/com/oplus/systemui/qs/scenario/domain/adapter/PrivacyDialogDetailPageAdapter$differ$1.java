package com.oplus.systemui.qs.scenario.domain.adapter;

import androidx.recyclerview.widget.DiffUtil;
import com.oplus.systemui.privacy.dialog.PrivacyGroupElement;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PrivacyDialogDetailPageAdapter$differ$1 extends DiffUtil.ItemCallback {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        return ((PrivacyGroupElement) obj).equals((PrivacyGroupElement) obj2);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(Object obj, Object obj2) {
        return Intrinsics.areEqual(((PrivacyGroupElement) obj).getPermGroupName(), ((PrivacyGroupElement) obj2).getPermGroupName());
    }
}
