package com.android.systemui.controls;

import android.content.ComponentName;
import android.graphics.drawable.Icon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ControlInterface {
    static /* synthetic */ void getDeviceType$annotations() {
    }

    ComponentName getComponent();

    String getControlId();

    Icon getCustomIcon();

    int getDeviceType();

    boolean getFavorite();

    default boolean getRemoved() {
        return false;
    }

    CharSequence getSubtitle();

    CharSequence getTitle();
}
