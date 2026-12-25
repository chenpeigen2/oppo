package com.android.wm.shell.sysui;

import android.content.Context;
import android.content.pm.UserInfo;
import android.content.res.Configuration;
import android.os.Bundle;
import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ShellInterface {
    default void addDisplayImeChangeListener(DisplayImeChangeListener displayImeChangeListener, Executor executor) {
    }

    default void createExternalInterfaces(Bundle bundle) {
    }

    default void dump(PrintWriter printWriter) {
    }

    default boolean handleCommand(String[] strArr, PrintWriter printWriter) {
        return false;
    }

    default void onConfigurationChanged(Configuration configuration) {
    }

    default void onInit() {
    }

    default void onKeyguardDismissAnimationFinished() {
    }

    default void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
    }

    default void onOverviewHidden(int i) {
    }

    default void onOverviewShown(int i) {
    }

    default void onUserChanged(int i, Context context) {
    }

    default void onUserProfilesChanged(List<UserInfo> list) {
    }

    default void removeDisplayImeChangeListener(DisplayImeChangeListener displayImeChangeListener) {
    }
}
