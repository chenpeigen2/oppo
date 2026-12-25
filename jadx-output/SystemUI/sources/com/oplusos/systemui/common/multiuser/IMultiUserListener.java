package com.oplusos.systemui.common.multiuser;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface IMultiUserListener {
    default void onPresent() {
    }

    default void onSwitched(int i) {
    }

    default void onUnlocked() {
    }
}
